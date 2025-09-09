package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {

    // Create User
    public static Response CreateUser(User payload) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
            .when()
                .post("/user");
    }

    // Read User (using id instead of username)
    public static Response ReadUser(Object id) {
        return given()
                .pathParam("id", id)
            .when()
                .get("/user/{id}");
    }

    // Update User (using id)
    public static Response UpdateUser(Object id, User payload) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("id", id)
                .body(payload)
            .when()
                .put("/user/{id}");
    }

    // Delete User (using id)
    public static Response DeleteUser(Object id) {
        return given()
                .pathParam("id", id)
            .when()
                .delete("/user/{id}");
    }
}
