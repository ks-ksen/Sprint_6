package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== ЛОКАТОРЫ ЭЛЕМЕНТОВ ГЛАВНОЙ СТРАНИЦЫ =====

    // 1. Кнопка "Заказать" вверху страницы
    private By topOrderButton = By.xpath("//button[@class='Button_Button__ra12g' and text()='Заказать']");

    // 2. Кнопка "Заказать" внизу страницы
    private By bottomOrderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // 3. Заголовок страницы "Самокат на час"
    private By pageHeader = By.xpath("//div[@class='Home_Header__iJKdX']");

    // 4. Раздел "Вопросы о важном" (заголовок раздела)
    private By faqSection = By.xpath("//div[text()='Вопросы о важном']");

    // 5. Кнопки-стрелки для раскрытия вопросов (все стрелки)
    // Локатор для конкретной стрелки по индексу (индексы: 0-7)
    private By getFaqArrowButton(int index) {
        return By.xpath("(//div[@class='accordion__button'])[" + (index + 1) + "]");
    }

    // 6. Текст ответа на вопрос (панель с ответом)
    private By getFaqAnswerPanel(int index) {
        return By.xpath("(//div[@class='accordion__panel'])[" + (index + 1) + "]");
    }

    // 7. Кнопка принятия куки (если появляется)
    private By cookieAcceptButton = By.xpath("//button[text()='да все привыкли']");

    // ===== МЕТОДЫ ДЛЯ РАБОТЫ С ГЛАВНОЙ СТРАНИЦЕЙ =====

    // Открыть главную страницу
    public void open() {
        driver.get("https://qa-scooter.education-services.ru/");
    }

    // Закрыть всплывашку с куки, если она есть
    public void acceptCookiesIfPresent() {
        try {
            WebElement cookieButton = driver.findElement(cookieAcceptButton);
            if (cookieButton.isDisplayed()) {
                cookieButton.click();
            }
        } catch (Exception e) {
            // Куки уже приняты или их нет
        }
    }

    // Прокрутить до раздела "Вопросы о важном"
    public void scrollToFaqSection() {
        WebElement element = driver.findElement(faqSection);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Кликнуть на стрелку вопроса по индексу
    public void clickFaqArrow(int index) {
        // Ожидаем, что стрелка станет кликабельной, затем кликаем
        wait.until(ExpectedConditions.elementToBeClickable(getFaqArrowButton(index))).click();
    }

    // Получить текст ответа на вопрос по индексу
    public String getFaqAnswerText(int index) {
        // Ожидаем появления ответа (панель становится видимой)
        WebElement answerPanel = wait.until(ExpectedConditions.visibilityOfElementLocated(getFaqAnswerPanel(index)));
        return answerPanel.getText();
    }



    // Кликнуть на кнопку заказа (верхняя или нижняя)
    // isTop: true - верхняя кнопка, false - нижняя
    public void clickOrderButton(boolean isTop) {
        WebElement button;
        if (isTop) {
            button = driver.findElement(topOrderButton);
        } else {
            // Для нижней кнопки нужно прокрутить страницу вниз
            button = driver.findElement(bottomOrderButton);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        }
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }
}