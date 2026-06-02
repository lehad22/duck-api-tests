package autotests.tests;

import autotests.clients.DuckActionsClient;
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
        long duckId = createDuckAndReturnId("yellow", 0.05, "rubber", "quack", "ACTIVE");
        deleteDuck(runner, String.valueOf(duckId));
        validateMessageResponse(runner, HttpStatus.OK, "Duck is deleted");
    }
}