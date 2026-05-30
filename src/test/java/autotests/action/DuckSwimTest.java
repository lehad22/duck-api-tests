package autotests.action;

import autotests.common.BaseTest;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckSwimTest extends BaseTest {
    @Test(description = "Проверка плавания для существующего id")
    @CitrusTest
    public void shouldSwimForExistingId(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckAndReturnId("yellow", 0.09, "rubber", "quack", "ACTIVE");
        swim(runner, String.valueOf(duckId));
        validateMessageResponse(runner, HttpStatus.OK, "I'm swimming");
    }
}