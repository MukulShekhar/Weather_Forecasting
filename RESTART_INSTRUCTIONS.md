# How to Fix "API Key Not Configured" Error

## The Problem
After adding your API key to `application.properties`, the backend needs to be **restarted** to load the new configuration.

## Solution: Restart the Backend

### Step 1: Stop the Current Backend
1. Go to the terminal where the Spring Boot app is running
2. Press `Ctrl + C` to stop it
3. Wait for it to fully stop

### Step 2: Restart the Backend
```bash
cd apps
.\mvnw.cmd spring-boot:run
```

### Step 3: Verify It's Working
1. Wait for the app to start (you'll see "Started AppsApplication")
2. Test the API: Open `http://localhost:8080/api/weather/config/check` in your browser
3. You should see: `{"status":"ok","message":"API key is configured and working"}`

### Step 4: Test in React Frontend
1. Make sure your React frontend is running (`npm start` in weather-frontend)
2. Try searching for a city like "Goa" or "London"
3. It should now work!

## Quick Check
Your `application.properties` should have:
```properties
weather.api.key=4005b221f0143d5f0d39affc6cb624cc
```

If it does, just restart the backend and it will work!



