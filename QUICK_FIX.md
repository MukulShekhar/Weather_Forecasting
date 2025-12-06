# ⚠️ QUICK FIX: API Key Not Working

## The Problem
Your API key is set in `application.properties`, but Spring Boot only reads properties when it **starts**. If you added the key while the app was running, it won't see it.

## ✅ Solution: Restart the Backend

### Step 1: Stop the Backend
1. Find the terminal/command prompt where Spring Boot is running
2. Press `Ctrl + C` to stop it
3. Wait until you see the process stop

### Step 2: Restart the Backend
```bash
cd apps
.\mvnw.cmd spring-boot:run
```

### Step 3: Verify It's Working
1. Wait for "Started AppsApplication" message
2. Check the logs - you should see: `✅ Weather API key is configured`
3. Test: Open `http://localhost:8080/api/weather/config/info` in browser
4. You should see: `{"status":"CONFIGURED","apiKey":"configured",...}`

### Step 4: Test in React App
1. Go to your React app (http://localhost:3000)
2. Search for "Goa" or any city
3. It should work now! 🎉

## Still Not Working?

If it still doesn't work after restarting:

1. **Check the logs** when the app starts - look for the API key status message
2. **Verify the property file** is at: `apps/src/main/resources/application.properties`
3. **Check the API key** - make sure there are no extra spaces:
   ```properties
   weather.api.key=4005b221f0143d5f0d39affc6cb624cc
   ```
4. **Test the endpoint**: `http://localhost:8080/api/weather/config/info`

## Why This Happens
Spring Boot reads `application.properties` **only once** when the application starts. Any changes require a restart.



