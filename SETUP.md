# Weather App Setup Guide

## Quick Setup for Real-Time Weather

### 1. Get Your OpenWeatherMap API Key

1. Go to https://openweathermap.org/api
2. Click "Sign Up" (it's free!)
3. Complete the registration
4. Once logged in, go to "API keys" tab
5. Copy your API key (it may take a few minutes to activate)

### 2. Configure the API Key

1. Open `src/main/resources/application.properties`
2. Find the line: `weather.api.key=YOUR_API_KEY_HERE`
3. Replace `YOUR_API_KEY_HERE` with your actual API key:
   ```properties
   weather.api.key=abc123def456ghi789
   ```
4. Save the file

### 3. Run the Application

```bash
cd apps
.\mvnw.cmd spring-boot:run
```

### 4. Test the API

Open your browser and try:
- http://localhost:8080/api/weather/London
- http://localhost:8080/api/weather/New York
- http://localhost:8080/api/weather/Tokyo

### Troubleshooting

**Error: "Weather API key is not configured"**
- Make sure you've set `weather.api.key` in `application.properties`
- Restart the application after changing the configuration

**Error: "Invalid API key"**
- Verify your API key is correct
- Wait a few minutes if you just created the key (activation delay)
- Check your OpenWeatherMap account for any issues

**Error: "City not found"**
- Make sure the city name is spelled correctly
- Try using the format: `city,country` (e.g., "London,GB")

**Error: "Unable to connect to the server"**
- Check your internet connection
- Verify OpenWeatherMap API is accessible
- Check if you've exceeded the free tier rate limits

### API Configuration Options

You can customize these settings in `application.properties`:

```properties
# API Base URL (usually don't need to change)
weather.api.url=https://api.openweathermap.org/data/2.5

# Temperature units: metric (Celsius), imperial (Fahrenheit), or kelvin
weather.api.units=metric
```

### Free Tier Information

- **60 calls per minute** - Perfect for development
- **1,000,000 calls per month** - More than enough for personal use
- **Current weather data** - Real-time conditions
- **No credit card required** - Completely free

For production use with higher limits, consider upgrading to a paid plan.



