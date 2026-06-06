package autotests.clients;

import autotests.payloads.DuckCreateRequest;
import com.consol.citrus.TestCaseRunner;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class DuckActionsClient extends DuckClient {
    protected void createDuck(TestCaseRunner runner, DuckCreateRequest duck) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .post("/api/duck/create")
                        .message()
                        .contentType("application/json")
                        .body("{\n" +
                                "  \"color\": \"" + duck.color() + "\",\n" +
                                "  \"height\": " + duck.height() + ",\n" +
                                "  \"material\": \"" + duck.material() + "\",\n" +
                                "  \"sound\": \"" + duck.sound() + "\",\n" +
                                "  \"wingsState\": \"" + duck.wingsState() + "\"\n" +
                                "}")
        );
    }
    protected void fly(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .get("/api/duck/action/fly")
                        .queryParam("id", id)
        );
    }
    protected void swim(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .get("/api/duck/action/swim")
                        .queryParam("id", id)
        );
    }
    protected void quack(TestCaseRunner runner, String id, int repetitionCount, int soundCount) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .get("/api/duck/action/quack")
                        .queryParam("id", id)
                        .queryParam("repetitionCount", String.valueOf(repetitionCount))
                        .queryParam("soundCount", String.valueOf(soundCount))
        );
    }
    protected void getProperties(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .get("/api/duck/action/properties")
                        .queryParam("id", id)
        );
    }
    protected void deleteDuck(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .delete("/api/duck/delete")
                        .queryParam("id", id)
        );
    }
    protected void updateDuck(TestCaseRunner runner, String id, String color, double height, String material, String sound, String wingsState) {
        runner.$(
                http()
                        .client(duckService)
                        .send()
                        .put("/api/duck/update")
                        .queryParam("color", color)
                        .queryParam("height", String.valueOf(height))
                        .queryParam("id", id)
                        .queryParam("material", material)
                        .queryParam("sound", sound)
                        .queryParam("wingsState", wingsState)
        );
    }
}