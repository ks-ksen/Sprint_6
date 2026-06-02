package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;
import pages.OrderPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTests {

    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.open();
        mainPage.acceptCookiesIfPresent();
    }
    /*@BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.get("https://qa-scooter.education-services.ru/");
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.acceptCookiesIfPresent();
    }*/

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Параметризованный тест позитивного сценария заказа самоката
     * Параметры:
     * - buttonLocation: "top" или "bottom" - какая кнопка заказа используется
     * - name, surname, address, metroStation, phone - данные для первого шага
     * - deliveryDate, rentalPeriod, color, comment - данные для второго шага
     */
    @ParameterizedTest
    @CsvSource({
            // 1: Заказ через верхнюю кнопку, черный самокат
            "top, Иван, Петров, ул. Ленина 10, Лубянка, 89001234567, 10.12.2024, сутки, черный, Приехать после обеда",

            // 2: Заказ через верхнюю кнопку, серый самокат
            "top, Мария, Иванова, пр. Мира 25, Курская, 89123456789, 15.12.2024, двое суток, серый, Домофон не работает",

            // 3: Заказ через нижнюю кнопку, черный самокат
            "bottom, Петр, Сидоров, ул. Гагарина 5, Парк культуры, 89234567890, 20.12.2024, трое суток, черный, Позвонить за час",

            // 4: Заказ через нижнюю кнопку, серый самокат
            "bottom, Елена, Смирнова, бульвар Рокоссовского 15, Сокольники, 89345678901, 25.12.2024, четверо суток, серый, Оставьте у двери"
    })
    public void positiveOrderFlowTestTopButton(String buttonLocation, String name, String surname, String address,
                                               String metroStation, String phone, String deliveryDate,
                                               String rentalPeriod, String color, String comment) {

        // Клик по кнопке "Заказать"
        boolean isTopButton = buttonLocation.equals("top");
        mainPage.clickOrderButton(isTopButton);

        //  Заполнение первой формы
        orderPage.fillFirstForm(name, surname, address, metroStation, phone);
        orderPage.clickNext();

        // Заполнение второй формы
        orderPage.fillSecondForm(deliveryDate, rentalPeriod, color, comment);
        orderPage.clickOrder();

        //  Подтверждение заказа во всплывающем окне
        orderPage.confirmOrder();

        //  Проверка, что появилось сообщение об успешном создании заказа
        boolean isOrderSuccess = orderPage.isOrderSuccess();

        // Подтверждение
        assertTrue(isOrderSuccess, "Заказ не был успешно создан. Сообщение об успехе не появилось.");

    }

    /**
     * Тест проверяет, что обе кнопки заказа (верхняя и нижняя) работают
     * Используем минимальный набор данных для ускорения теста
     */
    @ParameterizedTest
    @CsvSource({
            "top, Тест, Тестов, Тестовая 1, Лубянка, 89991112233, 01.01.2025, сутки, черный, Тест верхней кнопки",
            "bottom, Тест, Тестов, Тестовая 2, Курская, 89991114455, 02.01.2025, сутки, серый, Тест нижней кнопки"
    })
    public void bothOrderButtonsShouldWorkTest(String buttonLocation, String name, String surname,
                                               String address, String metroStation, String phone,
                                               String deliveryDate, String rentalPeriod, String color,
                                               String comment) {

        // Кликаем по указанной кнопке заказа
        boolean isTopButton = buttonLocation.equals("top");
        mainPage.clickOrderButton(isTopButton);

        // Заполняем форму и оформляем заказ
        orderPage.fillFirstForm(name, surname, address, metroStation, phone);
        orderPage.clickNext();
        orderPage.fillSecondForm(deliveryDate, rentalPeriod, color, comment);
        orderPage.clickOrder();
        orderPage.confirmOrder();

        // Проверяем успешность заказа
        assertTrue(orderPage.isOrderSuccess(),
                "Заказ через " + (isTopButton ? "верхнюю" : "нижнюю") + " кнопку не удался");
    }


}