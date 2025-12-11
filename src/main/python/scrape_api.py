from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.support import expected_conditions as EC
from webdriver_manager.chrome import ChromeDriverManager
from selenium.webdriver.chrome.options import Options


class TripDataScraper:
    dest = "src/main/java/data/"

    def __init__(self):
        self.transportation_sources = []
        self.lodging_sources = []

    def scrape_transportation(self, from_city, to_city, date):
        """Scrape transportation options from various sources"""
        results = []

        flights = self._scrape_flights(from_city, to_city, date)
        results.extend(flights)

        trains = self._scrape_trains(from_city, to_city, date)
        results.extend(trains)

        return results

    def scrape_lodging(self, city, check_in, check_out):
        """Scrape lodging options"""
        results = []

        # Scrape hotels, hostels, airbnb, etc.
        hotels = self._scrape_hotels(city, check_in, check_out)
        results.extend(hotels)

        return results

    def make_driver(headless=True):
        options = Options()
        if headless:
            options.add_argument("--headless=new")
        options.add_argument("--no-sandbox")
        options.add_argument("--disable-dev-shm-usage")
        options.add_argument("--disable-blink-features=AutomationControlled")
        options.add_argument("--disable-gpu")
        options.add_argument("--window-size=1920,1080")
        options.add_argument("start-maximized")
        options.add_argument(
            "user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
        )

        options.add_experimental_option("excludeSwitches", ["enable-automation"])
        options.add_experimental_option("useAutomationExtension", False)
        service = Service(ChromeDriverManager().install())
        driver = webdriver.Chrome(service=service, options=options)
        return service, driver


def main():
    origin = input("From (e.g. new-york-ny): ").strip().lower().replace(" ", "-")
    dest = input("To (e.g. boston-ma): ").strip().lower().replace(" ", "-")

    print("\nScraping... this may take up to ~30 seconds.\n")

    all_results = {
        "wanderu": scrape_wanderu(origin, dest),
        "ourbus": scrape_ourbus(origin, dest),
        "flixbus": scrape_flixbus(origin, dest),
        "greyhound": scrape_greyhound(origin, dest),
        "amtrak": scrape_amtrak(origin, dest),
    }

    for provider, results in all_results.items():
        print(f"\n=== {provider.upper()} ===")
        if not results:
            print("No results or parsing not implemented yet.")
        for r in results:
            print(r)


if __name__ == "__main__":
    main()
