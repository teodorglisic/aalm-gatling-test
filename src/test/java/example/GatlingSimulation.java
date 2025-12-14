package example;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

public class GatlingSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http.baseUrl("http://localhost:8080")
            .acceptHeader("application/json")
            .userAgentHeader("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36");


    ScenarioBuilder scenario =
            scenario("Scenario").exec(http("Session").get("/api/books/search?keyword="));

    {
        setUp(
                scenario.injectOpen(
                        atOnceUsers(100)   // ← genau 100 Anfragen
                )
        ).protocols(httpProtocol);
    }
}