package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;

import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== ЛОКАТОРЫ ЭЛЕМЕНТОВ СТРАНИЦЫ ЗАКАЗА =====

    // --- Шаг 1: Форма "Для кого самокат" ---

    // Поле "Имя"
    private By nameField = By.xpath("//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро" (клик открывает выпадающий список)
    private By metroStationField = By.xpath("//input[@placeholder='* Станция метро']");

    // Поле "Телефон"
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее" на первом шаге
    private By nextButton = By.xpath("//button[text()='Далее']");

    // --- Шаг 2: Форма "Про аренду" ---

    // Поле "Когда привезти самокат" (дата)
    private By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Поле "Срок аренды" (выпадающий список)
    private By rentalPeriodField = By.xpath("//div[@class='Dropdown-control']");

    // Опции срока аренды (по тексту)
    private By getRentalPeriodOption(String periodText) {
        return By.xpath("//div[@class='Dropdown-option' and text()='" + periodText + "']");
    }

    // Чекбокс "Цвет самоката" (черный)
    private By blackColorCheckbox = By.xpath("//input[@id='black']");

    // Чекбокс "Цвет самоката" (серый)
    private By greyColorCheckbox = By.xpath("//input[@id='grey']");

    // Поле "Комментарий для курьера"
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" на втором шаге
    private By orderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // --- Модальное окно подтверждения ---

    // Кнопка "Да" в модальном окне подтверждения
    private By confirmYesButton = By.xpath("//button[text()='Да']");

    // Сообщение об успешном создании заказа
    private By successMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader__3FDaJ') and text()='Заказ оформлен']");

    // ===== МЕТОДЫ ДЛЯ РАБОТЫ СО СТРАНИЦЕЙ ЗАКАЗА =====

    // Заполнение первого шага формы
    public void fillFirstForm(String name, String surname, String address, String metroStation, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        // Выбор станции метро из выпадающего списка
        driver.findElement(metroStationField).click();
        By metroOption = By.xpath("//div[text()='" + metroStation + "']");
        wait.until(ExpectedConditions.elementToBeClickable(metroOption)).click();

        driver.findElement(phoneField).sendKeys(phone);
    }

    // Клик по кнопке "Далее"
    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    // Заполнение второго шага формы
    public void fillSecondForm(String deliveryDate, String rentalPeriod, String color, String comment) {
        // Выбор даты доставки
        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateField));
        dateField.sendKeys(deliveryDate);
        dateField.sendKeys(Keys.ENTER);

        // Выбор срока аренды
        driver.findElement(rentalPeriodField).click();
        wait.until(ExpectedConditions.elementToBeClickable(getRentalPeriodOption(rentalPeriod))).click();

        // Выбор цвета самоката
        if (color.equals("черный")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.equals("серый")) {
            driver.findElement(greyColorCheckbox).click();
        }

        // Комментарий для курьера
        driver.findElement(commentField).sendKeys(comment);
    }

    // Клик по кнопке "Заказать"
    public void clickOrder() {
        driver.findElement(orderButton).click();
    }

    // Подтверждение заказа в модальном окне
    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmYesButton)).click();
    }

    // Проверка, что заказ успешно создан
    public boolean isOrderSuccess() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}