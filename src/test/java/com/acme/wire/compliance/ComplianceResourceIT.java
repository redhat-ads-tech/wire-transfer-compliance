package com.acme.wire.compliance;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class ComplianceResourceIT {

    @Test
    void checkDomesticSmallTransaction() {
        String tx = """
            {
              "transactionId": "IT-001",
              "amount": 500.00,
              "currency": "USD",
              "source": { "name": "Test User", "country": "US" },
              "destination": { "name": "Test Payee", "country": "US" }
            }
            """;
        given()
            .contentType("application/json")
            .body(tx)
        .when()
            .post("/api/compliance/check")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
            .body("[0].status", equalTo("PASS"));
    }

    @Test
    void checkLargeTransactionFlagged() {
        String tx = """
            {
              "transactionId": "IT-002",
              "amount": 50000.00,
              "currency": "USD",
              "source": { "name": "Big Sender", "country": "US" },
              "destination": { "name": "Big Receiver", "country": "US" }
            }
            """;
        given()
            .contentType("application/json")
            .body(tx)
        .when()
            .post("/api/compliance/check")
        .then()
            .statusCode(200)
            .body("find { it.ruleId == 'AML-001' }.status", equalTo("FAIL"));
    }

    @Test
    void checkInternationalTransferReview() {
        String tx = """
            {
              "transactionId": "IT-003",
              "amount": 2000.00,
              "currency": "EUR",
              "source": { "name": "Euro Corp", "country": "DE" },
              "destination": { "name": "US Corp", "country": "US" }
            }
            """;
        given()
            .contentType("application/json")
            .body(tx)
        .when()
            .post("/api/compliance/check")
        .then()
            .statusCode(200)
            .body("find { it.ruleId == 'KYC-001' }.status", equalTo("REVIEW"));
    }

    @Test
    void listRules() {
        given()
        .when()
            .get("/api/compliance/rules")
        .then()
            .statusCode(200)
            .body("size()", equalTo(3));
    }

    @Test
    void getReport() {
        given()
        .when()
            .get("/api/compliance/report")
        .then()
            .statusCode(200)
            .body(containsString("totalChecks"));
    }
}
