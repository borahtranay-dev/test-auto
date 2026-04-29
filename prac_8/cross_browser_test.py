from selenium import webdriver
from selenium.webdriver.chrome.service import Service as ChromeService
from selenium.webdriver.firefox.service import Service as FirefoxService
import time


def run_test(browser):

    if browser == "chrome":
        service = ChromeService("drivers/chromedriver.exe")
        driver = webdriver.Chrome(service=service)

    elif browser == "firefox":
        service = FirefoxService("drivers/geckodriver.exe")
        driver = webdriver.Firefox(service=service)

    else:
        print("Invalid browser")
        return

    driver.maximize_window()

    # Open website
    driver.get("https://example.com")

    # Print title
    print(f"{browser} Title:", driver.title)

    time.sleep(3)

    driver.quit()


# Run test on both browsers
browsers = ["chrome", "firefox"]

print("Starting Cross Browser Testing...\n")

for browser in browsers:
    print(f"Running test on {browser}")
    run_test(browser)

print("\nExecution Completed")
