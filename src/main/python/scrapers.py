import time
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.wait import WebDriverWait

from scrape_api import make_driver

service, driver = make_driver(headless=True)


def scrape_wanderu(origin, dest, date):
    """
    Scrape bus/train results from Wanderu.

    Args:
        origin: Origin city code (e.g., 'new-york-ny')
        dest: Destination city code (e.g., 'boston-ma')
        date: Date in YYYY-MM-DD format

    Returns:
        List of dictionaries containing trip information
    """
    url = f"https://www.wanderu.com/en-us/depart/{origin}/{dest}/{date}/"

    try:
        driver.get(url)

        # Wait
        wait = WebDriverWait(driver, 15)
        wait.until(
            EC.presence_of_element_located((By.CSS_SELECTOR, "div.gPwYYvClbIG4"))
        )

        # Wait
        time.sleep(3)

        cards = driver.find_elements(By.CSS_SELECTOR, "div.gPwYYvClbIG4")
        results = []

        for card in cards:
            try:
                # Provider name
                provider = "Unknown"
                try:
                    provider_elem = card.find_element(
                        By.CSS_SELECTOR, "div._2nswdy5H41iJ"
                    )
                    provider = driver.execute_script(
                        "return arguments[0].textContent;", provider_elem
                    ).strip()
                except:
                    pass

                # if not provider or provider == "Unknown":
                #     try:
                #         provider = card.find_element(By.CSS_SELECTOR, "img[alt]").get_attribute("alt")
                #     except:
                #         pass

                # if not provider or provider == "Unknown":
                #     try:
                #         provider = card.find_element(By.CSS_SELECTOR, "img[title]").get_attribute("title")
                #     except:
                #         pass

                # Price
                price = card.find_element(
                    By.CSS_SELECTOR, "span[aria-label='Price']"
                ).text

                # Departure time (first time element)
                depart_time = card.find_element(
                    By.CSS_SELECTOR,
                    "div[aria-label='depart'] span[data-testid='formatted-time']",
                ).text

                # Departure location (first location address)
                depart_location = card.find_element(
                    By.CSS_SELECTOR, "div.vOYTPmXXfHQj div.sBWqDSLKqS7H"
                ).text

                # Arrival time (second time element)
                arrive_time = card.find_element(
                    By.CSS_SELECTOR,
                    "div[aria-label='arrive'] span[data-testid='formatted-time']",
                ).text

                # Arrival location (second location address)
                arrive_location = card.find_element(
                    By.CSS_SELECTOR, "div._4zYpnJ4WGKVm div.sBWqDSLKqS7H"
                ).text

                # Duration
                try:
                    duration = card.find_element(
                        By.CSS_SELECTOR, "span[aria-label='Duration']"
                    ).text
                except:
                    duration = "N/A"

                # Transfers
                try:
                    transfers = card.find_element(
                        By.CSS_SELECTOR, "button._1rL0XxwQZNlD span"
                    ).text
                except:
                    transfers = "N/A"

                results.append(
                    {
                        "provider": provider,
                        "price": price,
                        "depart_time": depart_time,
                        "depart_location": depart_location,
                        "arrive_time": arrive_time,
                        "arrive_location": arrive_location,
                        "duration": duration,
                        "transfers": transfers,
                    }
                )

            except Exception as e:
                print(f"Error parsing card: {e}")
                continue

        return results

    finally:
        driver.quit()


def scrape_ourbus(origin, dest):
    url = f"https://ourbus.com/search/{origin}/{dest}"
    resp = requests.get(url, timeout=15)
    soup = BeautifulSoup(resp.text, "html.parser")

    results = []

    for row in soup.select("div.search-card"):
        try:
            price = row.select_one(".fare").get_text(strip=True)
            depart = row.select_one(".depart").get_text(strip=True)
            arrive = row.select_one(".arrive").get_text(strip=True)

            results.append(
                {
                    "provider": "OurBus",
                    "price": price,
                    "depart": depart,
                    "arrive": arrive,
                }
            )
        except:
            pass

    return results


def scrape_flixbus(origin, dest):
    driver = make_driver()
    url = f"https://www.flixbus.com/bus-routes/{origin}/{dest}"
    driver.get(url)

    time.sleep(5)

    results = []

    try:
        cards = driver.find_elements(By.CSS_SELECTOR, "div.result-item")
        for c in cards:
            try:
                price = c.find_element(By.CSS_SELECTOR, ".price").text
                depart = c.find_element(By.CSS_SELECTOR, ".time-origin").text
                arrive = c.find_element(By.CSS_SELECTOR, ".time-dest").text

                results.append(
                    {
                        "provider": "FlixBus",
                        "price": price,
                        "depart": depart,
                        "arrive": arrive,
                    }
                )
            except:
                pass
    except:
        pass

    driver.quit()
    return results


def scrape_greyhound(origin, dest):
    driver = make_driver()
    url = f"https://www.greyhound.com/en-us/bus-from-{origin}-to-{dest}"
    driver.get(url)
    time.sleep(5)
    results = []

    try:
        cards = driver.find_elements(By.CSS_SELECTOR, ".results-card")
        for c in cards:
            try:
                price = c.find_element(By.CSS_SELECTOR, ".results-price").text
                times = c.find_elements(By.CSS_SELECTOR, ".time")
                depart = times[0].text
                arrive = times[1].text

                results.append(
                    {
                        "provider": "Greyhound",
                        "price": price,
                        "depart": depart,
                        "arrive": arrive,
                    }
                )
            except:
                pass
    except:
        pass

    driver.quit()
    return results


def scrape_amtrak(origin, dest):
    driver = make_driver()
    url = "https://www.amtrak.com/tickets/reservation-search"
    driver.get(url)

    # --- Fill form ---
    time.sleep(4)
    try:
        frm = driver.find_element(By.ID, "origin")
        frm.clear()
        frm.send_keys(origin)

        to = driver.find_element(By.ID, "destination")
        to.clear()
        to.send_keys(dest)

        submit = driver.find_element(By.CSS_SELECTOR, "button.search")
        submit.click()
    except:
        pass

    time.sleep(8)

    results = []

    try:
        rows = driver.find_elements(By.CSS_SELECTOR, ".ride-item")
        for r in rows:
            try:
                depart = r.find_element(By.CSS_SELECTOR, ".depart-time").text
                arrive = r.find_element(By.CSS_SELECTOR, ".arrive-time").text
                price = r.find_element(By.CSS_SELECTOR, ".fare-price").text

                results.append(
                    {
                        "provider": "Amtrak",
                        "price": price,
                        "depart": depart,
                        "arrive": arrive,
                    }
                )
            except:
                pass
    except:
        pass

    driver.quit()
    return results
