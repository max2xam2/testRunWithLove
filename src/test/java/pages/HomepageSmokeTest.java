package pages;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Run With Love")
@Feature("Главная страница")
public class HomepageSmokeTest extends BaseTest {

  @Test
  @Story("Страница открывается и SPA рендерит контент")
  @Severity(SeverityLevel.BLOCKER)
  @DisplayName("Главная страница загружается и отрисовывает содержимое")
  void homePageLoadsAndRenders() {
    HomePage home = new HomePage(driver).open(BASE_URL);

    assertAll(
            () -> assertTrue(home.isAppRendered(),
                    "SPA не отрисовала контент — страница осталась пустой"),
            () -> assertFalse(home.getPageTitle().isBlank(),
                    "Заголовок страницы пустой")
    );
  }

  @Test
  @Story("Заголовок страницы корректный")
  @Severity(SeverityLevel.NORMAL)
  @DisplayName("Title содержит название проекта")
  void titleContainsProjectName() {
    HomePage home = new HomePage(driver).open(BASE_URL);
    assertTrue(home.getPageTitle().contains("Run With Love"),
            "Ожидали 'Run With Love' в title, получили: " + home.getPageTitle());
  }

  @Test
  @Disabled("Включить после подстановки реального локатора навигации")
  @Story("На странице есть навигация/шапка")
  @DisplayName("Отображается меню навигации")
  void navigationIsVisible() {
    HomePage home = new HomePage(driver).open(BASE_URL);
    assertTrue(home.isNavigationVisible(), "Навигация/шапка не найдена");
  }

  @Test
  @Disabled("Включить после подстановки реального локатора кнопки регистрации")
  @Story("Пользователь может перейти к регистрации на забег")
  @Severity(SeverityLevel.CRITICAL)
  @DisplayName("Кнопка регистрации присутствует и кликабельна")
  void registerButtonWorks() {
    HomePage home = new HomePage(driver).open(BASE_URL);
    assertTrue(home.isRegisterButtonPresent(), "Кнопка регистрации не найдена");
    home.clickRegister();
  }

  @Test
  @Story("Ссылка на VK ведёт на сообщество проекта")
  @DisplayName("Ссылка VK имеет правильный href и открывается в новой вкладке")
  void vkLinkHasCorrectAttributes() {
    new HomePage(driver).open(BASE_URL);

    WebElement vk = driver.findElement(By.cssSelector("a[href*='vk.ru']"));

    assertAll(
            () -> assertEquals("https://vk.ru/runwithlove", vk.getAttribute("href")),
            () -> assertEquals("_blank", vk.getAttribute("target")),
            () -> assertTrue(vk.getAttribute("rel").contains("noopener"),
                    "rel должен содержать noopener для безопасности")
    );
  }
}
