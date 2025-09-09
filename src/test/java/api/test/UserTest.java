package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {

    Faker fake;
    User user;
    int createdUserId;

    @BeforeClass
    public void setupdata() {
        fake = new Faker();
        user = new User();

        // generate dummy user details
        user.setId(fake.number().numberBetween(1000, 99999));
        user.setUsername("user" + fake.number().digits(5));
        user.setFirstName(fake.name().firstName());
        user.setLastName(fake.name().lastName());
        user.setEmail(fake.internet().emailAddress());
        user.setPassword(fake.internet().password());
        user.setPhone(fake.phoneNumber().cellPhone());

        System.out.println("Generated Username: " + user.getUsername());
    }

    @Test(priority = 1)
    public void postuser() {
        Response res = UserEndPoints.CreateUser(user);

        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(), 200);

        // ✅ store ID from response → API returns id inside "message"
        createdUserId = Integer.parseInt(res.jsonPath().getString("message"));
        System.out.println("Created User ID: " + createdUserId);
    }

    @Test(priority = 2, dependsOnMethods = "postuser")
    public void getuser() {
        Response res = UserEndPoints.ReadUser(createdUserId); // still same method name
        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 3, dependsOnMethods = "getuser")
    public void updateuser() {
        user.setFirstName(fake.name().firstName());
        user.setLastName(fake.name().lastName());

        Response res = UserEndPoints.UpdateUser(createdUserId, user); // same method name
        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test(priority = 4, dependsOnMethods = "updateuser")
    public void deleteuser() {
        Response res = UserEndPoints.DeleteUser(createdUserId); // same method name
        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(), 200);

        // confirm deletion
        Response check = UserEndPoints.ReadUser(createdUserId);
        Assert.assertEquals(check.getStatusCode(), 404, "User should be deleted!");
    }
}
