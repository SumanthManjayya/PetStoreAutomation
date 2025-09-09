package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import api.utilities.DataProviders;
import api.utilities.ExtentReportManager;
import io.restassured.response.Response;

// 🔹 Log4j2
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DDTests {

    // ✅ Create a logger instance
    private static final Logger logger = LogManager.getLogger(DDTests.class);

    @Test(priority = 1, dataProvider="AllUserData", dataProviderClass = DataProviders.class)
    public void testPostUser(String userID, String userName, String firstName, String lastName, String email, String password, String phone) {

        User user = new User();
        user.setId(Integer.parseInt(userID));
        user.setUsername(userName);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);

        logger.info("Starting test: testPostUser for user → " + userName);

        Response res = UserEndPoints2.CreateUser(user);

        // ✅ Log to Extent Report
        ExtentReportManager.test.log(Status.INFO, "Request Payload: " + user.toString());
        ExtentReportManager.test.log(Status.INFO, "Response: " + res.getBody().asString());

        // ✅ Log to file/console
        logger.info("Request Payload → " + user.toString());
        logger.info("Response → " + res.getBody().asString());

        Assert.assertEquals(res.getStatusCode(), 200);

        ExtentReportManager.test.log(Status.PASS, "User created successfully: " + userName);
        logger.info("User created successfully: " + userName);
    }

    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteUser(String username) {

        logger.info("Starting test: testDeleteUser for user → " + username);

        Response response = UserEndPoints2.DeleteUser(username);

        // ✅ Log to Extent Report
        ExtentReportManager.test.log(Status.INFO, "Deleting User: " + username);
        ExtentReportManager.test.log(Status.INFO, "Response: " + response.getBody().asString());

        // ✅ Log to file/console
        logger.info("Deleting User → " + username);
        logger.info("Response → " + response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 200);

        ExtentReportManager.test.log(Status.PASS, "User deleted successfully: " + username);
        logger.info("User deleted successfully: " + username);
    }
}
