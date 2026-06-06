package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import autotests.payloads.DuckResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckPropertiesTest extends DuckActionsClient {
    @Test(description = "Проверка характеристик для нечетного id и material = rubber")
    @CitrusTest
    public void shouldReturnPropertiesForOddRubberDuck(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        long duckId = createDuckWithParity(true, duck);
        getProperties(runner, String.valueOf(duckId));
        DuckResponse expected = new DuckResponse()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка характеристик для четного id и material = wood")
    @CitrusTest
    public void shouldReturnEmptyJsonForEvenWoodDuck(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("brown")
                .height(0.05)
                .material("wood")
                .sound("knock")
                .wingsState("ACTIVE");
        long duckId = createDuckWithParity(false, duck);
        getProperties(runner, String.valueOf(duckId));
        validateResponseFromResource(runner, HttpStatus.OK, "DuckPropertiesTest/evenWoodDuckResponse.json");
    }
}