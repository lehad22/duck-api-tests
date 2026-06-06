package autotests.tests;
import autotests.clients.DuckActionsClient;
import autotests.payloads.DuckCreateRequest;
import autotests.payloads.SoundResponse;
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
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("yellow")
                .height(0.05)
                .material("rubber")
                .sound("quack")
                .wingsState("FIXED");
        long duckId = createDuckWithParity(true, duck);
        quack(runner, String.valueOf(duckId), 3, 2);
        SoundResponse expected = new SoundResponse().sound("quack-quack, quack-quack, quack-quack");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
    @Test(description = "Проверка кряканья для корректного четного id и корректного звука")
    @CitrusTest
    public void shouldQuackForEvenId(@Optional @CitrusResource TestCaseRunner runner) {
        DuckCreateRequest duck = new DuckCreateRequest()
                .color("brown")
                .height(0.05)
                .material("wood")
                .sound("quack")
                .wingsState("ACTIVE");
        long duckId = createDuckWithParity(false, duck);
        quack(runner, String.valueOf(duckId), 3, 2);
        SoundResponse expected = new SoundResponse().sound("quack-quack, quack-quack, quack-quack");
        validateResponseFromPayload(runner, HttpStatus.OK, expected);
    }
}