package autotests.tests;
import autotests.clients.DuckQuackClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Duck quack")
public class DuckQuackTest extends DuckQuackClient {

    @Test(description = "Кряканье для even id")
    @CitrusTest
    public void shouldQuackForEvenId(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "6002";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "brown", "0.05", "wood", "quack", "ACTIVE");
        quack(runner, duckId, "3", "2");
        validateQuackResponse(runner, HttpStatus.OK, "moo-moo-moo, moo-moo-moo");
    }
}