package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import autotests.payloads.MessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckSwimTest extends DuckActionsClient {
    @Test(description = "Проверка плавания для существующего id")
    @CitrusTest
    public void shouldSwimForExistingId(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        long duckId = createDuckAndReturnId(duck);
        swim(runner, String.valueOf(duckId));
        MessageResponse expected = new MessageResponse().message("I'm swimming");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка плавания для несуществующего id")
    @CitrusTest
    public void shouldHandleNonExistingId(@Optional @CitrusResource TestCaseRunner runner) {
        swim(runner, "999999");
        MessageResponse expected = new MessageResponse().message("I'm swimming");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
}