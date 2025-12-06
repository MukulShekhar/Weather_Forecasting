# Weather App

A modern, full-stack weather application built with Spring Boot 3.5.8 (Backend) and React 18 (Frontend).

## Features

- 🌤️ Beautiful, responsive web interface (React + HTML/Thymeleaf)
- 🔍 Search weather by city name
- 📊 Display real-time temperature, humidity, wind speed, and weather description
- 🌍 Real-time weather data from OpenWeatherMap API
- 🎨 Modern gradient UI design
- 🚀 RESTful API endpoints
- ⚛️ React frontend with component-based architecture

## Tech Stack

### Backend
- **Framework**: Spring Boot 3.5.8
- **Java Version**: 21
- **Build Tool**: Maven
- **Template Engine**: Thymeleaf (for HTML version)

### Frontend
- **Framework**: React 18.2.0
- **HTTP Client**: Axios
- **Styling**: CSS3 with animations

## Project Structure

```
apps/
├── apps/                                    # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/weather/apps/
│   │   │   │   ├── controller/
│   │   │   │   │   ├── WeatherController.java  # REST API endpoints
│   │   │   │   │   └── WebController.java      # Web page controller
│   │   │   │   ├── model/
│   │   │   │   │   └── Weather.java           # Weather data model
│   │   │   │   ├── service/
│   │   │   │   │   └── WeatherService.java     # Business logic
│   │   │   │   └── AppsApplication.java        # Main application class
│   │   │   └── resources/
│   │   │       ├── templates/
│   │   │       │   └── index.html              # HTML/Thymeleaf UI
│   │   │       └── application.properties      # Configuration
│   │   └── test/
│   └── pom.xml                               # Maven dependencies
└── weather-frontend/                         # React Frontend
    ├── src/
    │   ├── components/
    │   │   ├── SearchBar.js                  # Search component
    │   │   └── WeatherCard.js                 # Weather display component
    │   ├── services/
    │   │   └── weatherService.js              # API service
    │   ├── App.js                             # Main React component
    │   └── index.js                           # React entry point
    └── package.json                           # npm dependencies
```

## Getting Started

### Prerequisites

**Backend:**
- Java 21 or higher
- Maven 3.6+ (or use the included Maven wrapper)
- OpenWeatherMap API key (free at https://openweathermap.org/api)

**Frontend:**
- Node.js 14+ and npm (or yarn)

### API Key Setup

1. **Get a free API key from OpenWeatherMap:**
   - Visit: https://openweathermap.org/api
   - Sign up for a free account
   - Navigate to API keys section
   - Copy your API key

2. **Configure the API key:**
   - Open `apps/src/main/resources/application.properties`
   - Replace `YOUR_API_KEY_HERE` with your actual API key:
     ```properties
     weather.api.key=your_actual_api_key_here
     ```

### Running the Application

#### Option 1: React Frontend (Recommended)

1. **Start the Backend** (Terminal 1):
   ```bash
   cd apps
   # Windows
   .\mvnw.cmd spring-boot:run
   
   # Linux/Mac
   ./mvnw spring-boot:run
   ```

2. **Start the React Frontend** (Terminal 2):
   ```bash
   cd weather-frontend
   npm install
   npm start
   ```

3. **Access the Application**:
   - React App: `http://localhost:3000` (opens automatically)
   - Backend API: `http://localhost:8080`

#### Option 2: HTML/Thymeleaf Frontend

1. **Start the Backend**:
   ```bash
   cd apps
   .\mvnw.cmd spring-boot:run
   ```

2. **Access the Application**:
   - Web Interface: `http://localhost:8080`
   - API Health Check: `http://localhost:8080/api/weather/health`
   - Weather API: `http://localhost:8080/api/weather/{city}`

### API Endpoints

- `GET /api/weather/{city}` - Get weather for a city
- `GET /api/weather/{city}/{country}` - Get weather for a city and country
- `GET /api/weather/health` - Health check endpoint

### Example API Usage

```bash
# Get weather for London
curl http://localhost:8080/api/weather/London

# Get weather for Paris, France
curl http://localhost:8080/api/weather/Paris/France
```

## Real-Time Weather Data

This application uses **OpenWeatherMap API** to fetch real-time weather data. The service:
- Fetches current weather conditions for any city worldwide
- Provides accurate temperature, humidity, wind speed, and weather descriptions
- Handles errors gracefully with user-friendly messages
- Supports both city-only and city+country queries

### API Configuration

You can customize the API settings in `application.properties`:

```properties
# OpenWeatherMap API Configuration
weather.api.key=your_api_key_here
weather.api.url=https://api.openweathermap.org/data/2.5
weather.api.units=metric  # Options: metric, imperial, kelvin
```

### Error Handling

The application handles various error scenarios:
- **City not found**: Returns 404 with error message
- **Invalid API key**: Returns 500 with configuration error
- **API unavailable**: Returns appropriate error message
- **Network issues**: Provides user-friendly error feedback

## Notes

- The application uses real-time weather data from OpenWeatherMap
- Free tier allows 60 calls/minute and 1,000,000 calls/month
- The application runs on port 8080 by default
- Thymeleaf cache is disabled for development (hot reload enabled)
- Temperature is displayed in Celsius (metric) by default

## License

This is a demo project for educational purposes.

