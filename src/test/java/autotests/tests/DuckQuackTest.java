package autotests.tests;

import autotests.clients.DuckActionsClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckQuackTest extends DuckActionsClient {
    @Test(description = "Проверка кряканья для корректного нечетного id и корректного звука")
    @CitrusTest
    public void shouldQuackForOddId(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(true, "yellow", 0.05, "rubber", "quack", "FIXED");
        quack(runner, String.valueOf(duckId), 3, 2);
        validateSoundResponse(runner, HttpStatus.OK, "quack-quack, quack-quack, quack-quack");
    }
    @Test(description = "Проверка кряканья для корректного четного id и корректного звука")
    @CitrusTest
    public void shouldQuackForEvenId(@Optional @CitrusResource TestCaseRunner runner) {
        long duckId = createDuckWithParity(false, "brown", 0.05, "wood", "quack", "ACTIVE");
        quack(runner, String.valueOf(duckId), 3, 2);
        validateSoundResponse(runner, HttpStatus.OK, "quack-quack, quack-quack, quack-quack");
    }
}