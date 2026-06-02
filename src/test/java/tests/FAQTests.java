package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FAQTests {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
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
     * Параметризованный тест для проверки всех вопросов из раздела "Вопросы о важном"
     * Используем параметризацию: индекс вопроса и ожидаемый текст ответа
     */
    @ParameterizedTest
    @CsvSource({
            "0, Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "1, 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",
            "2, 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",
            "3, Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "4, 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",
            "5, 'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.'",
            "6, 'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.'",
            "7, 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'"
    })


    public void faqQuestionsShouldShowCorrectAnswerWhenClickingArrow(int questionIndex, String expectedAnswerText) {
        // Прокручиваем до раздела "Вопросы о важном"
        mainPage.scrollToFaqSection();

        // Кликаем на стрелку вопроса
        mainPage.clickFaqArrow(questionIndex);

        // Получаем текст ответа
        String actualAnswerText = mainPage.getFaqAnswerText(questionIndex);

        // Проверяем, что текст ответа соответствует ожидаемому
        assertEquals(expectedAnswerText, actualAnswerText,
                "Текст ответа для вопроса " + (questionIndex + 1) + " не совпадает");
    }

    /**
     * Дополнительный тест: проверяем, что при клике на стрелку ответ появляется
     * (не пустой и не null)
     */
    @ParameterizedTest
    @CsvSource({"0", "1", "2", "3", "4", "5", "6", "7"})
    public void answerShouldBeNotEmptyAfterClickingArrow(int questionIndex) {
        mainPage.scrollToFaqSection();
        mainPage.clickFaqArrow(questionIndex);
        String answerText = mainPage.getFaqAnswerText(questionIndex);

        assertTrue(answerText != null && !answerText.isEmpty(),
                "Ответ на вопрос " + (questionIndex + 1) + " пустой или отсутствует");
    }
}