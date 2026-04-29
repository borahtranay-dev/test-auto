from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

# Launch browser
driver = webdriver.Chrome()
driver.maximize_window()

# Open website
driver.get("https://www.amazon.in")

# Wait for search box
wait = WebDriverWait(driver, 10)
search_box = wait.until(
    EC.presence_of_element_located((By.ID, "twotabsearchtextbox"))
)

# Enter product
search_box.send_keys("Laptop")

# Click search
search_box.send_keys(Keys.RETURN)

# Wait for results
wait.until(
    EC.presence_of_all_elements_located(
        (By.CSS_SELECTOR,
         "div.s-main-slot div[data-component-type='s-search-result']")
    )
)

# Validate results
results = driver.find_elements(
    By.CSS_SELECTOR,
    "div.s-main-slot div[data-component-type='s-search-result']"
)

if len(results) > 0:
    print("Search Successful – Results are displayed")
else:
    print("Search Failed – No results found")

# Close browser
driver.quit()
