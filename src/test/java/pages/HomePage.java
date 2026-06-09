package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
  private final WebDriver driver;
  private final WebDriverWait wait;

  private static final By APP_ROOT = By.cssSelector("#root, #app, [data-reactroot], main");

  private static final By REGISTER_BUTTON = By.xpath("//*[contains(text(),'Регистрация') or contains(text(),'Участвовать')]");
  private static final By NAV_MENU = By.cssSelector("nav, header");

  public HomePage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  }

  @Step("Открыть главную страницу: {url}")
  public HomePage open(String url) {
    driver.get(url);
    waitForAppToRender();
    return this;
  }

  @Step("Дождаться рендера приложения")
  public HomePage waitForAppToRender() {
    wait.until(d -> "complete".equals(
            ((JavascriptExecutor) d).executeScript("return document.readyState")));
    wait.until(d -> {
      try {
        WebElement root = d.findElement(APP_ROOT);
        String text = root.getText();
        return text != null && !text.isBlank();
      } catch (Exception e) {
        String bodyText = (String) ((JavascriptExecutor) d)
                .executeScript("return document.body ? document.body.innerText : ''");
        return bodyText != null && !bodyText.isBlank();
      }
    });
    return this;
  }

  @Step("Получить заголовок страницы")
  public String getPageTitle() {
    return driver.getTitle();
  }

  @Step("Проверить, что приложение отрисовало контент")
  public boolean isAppRendered() {
    String bodyText = (String) ((JavascriptExecutor) driver)
            .executeScript("return document.body ? document.body.innerText : ''");
    return bodyText != null && !bodyText.isBlank();
  }

  @Step("Проверить наличие навигации/шапки")
  public boolean isNavigationVisible() {
    return !driver.findElements(NAV_MENU).isEmpty();
  }

  @Step("Кликнуть по кнопке регистрации")
  public void clickRegister() {
    wait.until(ExpectedConditions.elementToBeClickable(REGISTER_BUTTON)).click();
  }

  public boolean isRegisterButtonPresent() {
    return !driver.findElements(REGISTER_BUTTON).isEmpty();
  }
}
