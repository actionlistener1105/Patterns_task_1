package ru.netology.delivery.test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.delivery.data.DataGenerator;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static ru.netology.delivery.data.DataGenerator.*;

import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;

class DeliveryTest {

    @BeforeEach
    void setup() {
        open("http://localhost:9999");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        Configuration.browserCapabilities = options;
        Configuration.headless = true;
    }

    @Test
    @DisplayName("Should successful plan and replan meeting")
    void shouldSuccessfulPlanAndReplanMeeting() {
        var validUser = DataGenerator.Registration.generateUser("ru");

        var daysToAddForFirstMeeting = 4;
        var firstMeetingDate = generateDate(daysToAddForFirstMeeting);
        var daysToAddForSecondMeeting = 7;
        var secondMeetingDate = generateDate(daysToAddForSecondMeeting);
        // TODO: добавить логику теста в рамках которого будет выполнено планирование и перепланирование встречи.
        // Для заполнения полей формы можно использовать пользователя validUser и строки с датами в переменных
        // firstMeetingDate и secondMeetingDate. Можно также вызывать методы generateCity(locale),
        // generateName(locale), generatePhone(locale) для генерации и получения в тесте соответственно города,
        // имени и номера телефона без создания пользователя в методе generateUser(String locale) в датагенераторе

        $(".form").$("[data-test-id='city'] input").setValue(validUser.getCity());

        // Планируем на первую дату
        $(".form").$("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(firstMeetingDate);

        $(".form").$("[data-test-id='name'] input").setValue(validUser.getName());

        $(".form").$("[data-test-id='phone'] input").setValue(validUser.getPhone());

        SelenideElement agreement = $(".form").$("[data-test-id='agreement']");
        if (!agreement.$("input").isSelected()) {
            agreement.click();
        }
        agreement.$("input").shouldBe(selected);

        $$("button").find(exactText("Запланировать")).click();

        SelenideElement notification = $("[data-test-id='success-notification']");
        notification.shouldBe(visible, Duration.ofSeconds(15));
        notification.$(".notification__title").shouldHave(exactText("Успешно!"));

        notification.$(".notification__content")
                .shouldHave(text("Встреча успешно запланирована на " + firstMeetingDate));

        // Планируем на вторую дату
        $(".form").$("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(secondMeetingDate);
        $$("button").find(exactText("Запланировать")).click();
        $$("button").find(exactText("Перепланировать"))
                .shouldBe(visible, Duration.ofSeconds(15))
                .click();
        $("[data-test-id='success-notification']")
                .shouldBe(visible, Duration.ofSeconds(15))
                .$(".notification__content")
                .shouldHave(text("Встреча успешно запланирована на " + secondMeetingDate));
    }
}
