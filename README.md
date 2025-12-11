# Trip Planner

A budget-optimized trip planning application that automatically generates skeleton itineraries based on web-scraped travel data.

## Installation

### 1. Clone the Repository

```bash
git clone github@cherryyypham/PDP-itineraryMaker.git
cd PDP-itineraryMaker
```

### 2. Set Up Python Environment

```bash
# Navigate to Python directory
cd src/main/python

# Create virtual environment (recommended)
python -m venv venv

# Activate virtual environment
# On Windows:
venv\Scripts\activate
# On Mac/Linux:
source venv/bin/activate

# Install dependencies
pip install -r src/main/python/requirements.txt
```

### 3. Build Java Application

```bash
# Navigate back to project root
cd -

# Build with Maven
mvn clean install
```

## Usage

### Step 1: Scrape Travel Data

Run the Python scraper to collect transportation and lodging data:

```bash
cd src/main/python

python scraper.py --locations "New York,Boston,Portland" \
                  --days "3,2,2" \
                  --travelers 2 \
                  --output ../../output/trip_data.json
```

**Parameters:**
- `--locations`: Comma-separated list of cities
- `--days`: Number of days per location (matches location order)
- `--travelers`: Number of people traveling
- `--output`: Output file path for JSON data

### Step 2: Run the Java Application

```bash
mvn javafx:run
```

### Step 3: Plan Your Trip

1. **Launch the application** - The JavaFX UI will open
2. **Enter trip details:**
    - Locations: e.g., "New York, Boston, Portland"
    - Days per location: e.g., "3, 2, 2"
    - Number of travelers: e.g., "2"
    - Total budget: e.g., "2000"
3. **Click "Plan Trip"** - The app will:
    - Load the scraped data from `trip_data.json`
    - Optimize transportation and lodging
    - Generate a skeleton itinerary
4. **View your itinerary** - See daily breakdown with:
    - Transportation details
    - Lodging information
    - Daily costs

## Configuration

### Optimization Strategy

You can change the optimization strategy in `TripPlanningService.java`:

```java
// Budget optimization (default)
TripPlanningService service = new TripPlanningService(
    new BudgetOptimizationStrategy()
);

// Time optimization
TripPlanningService service = new TripPlanningService(
    new TimeOptimizationStrategy()
);

// Comfort optimization
TripPlanningService service = new TripPlanningService(
    new ComfortOptimizationStrategy()
);
```

### Scraper Configuration

Edit `src/main/python/config/settings.py` to customize:

```python
# Rate limiting
MAX_REQUESTS_PER_MINUTE = 10

# Timeout settings
REQUEST_TIMEOUT = 10  # seconds

# Data sources
FLIGHT_SOURCES = ['kayak.com', 'skyscanner.com']
HOTEL_SOURCES = ['booking.com', 'hotels.com']
```
