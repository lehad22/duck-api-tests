package autotests.tests;

import autotests.BaseTest;
import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckDeleteTest extends DuckActionsClient {
    @Test(description = "Проверка удаления утки")
    @CitrusTest
    public void shouldDeleteDuck(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("ACTIVE");
        long duckId = createDuckAndReturnId(duck);
        deleteDuck(runner, String.valueOf(duckId));
        validateResponse(runner, HttpStatus.OK, "{ \"message\": \"Duck is deleted\" }");
    }
}