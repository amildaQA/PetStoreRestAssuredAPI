package api.test;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPointsUsingPropertiesFile;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class UserTestsUsingPropertiesFile {


        Faker faker; //Faker library is a tool used to automatically generate mock data
        User userPayload; // Pass faker data to User pojo class

        public Logger logger;

        @BeforeClass //Generate data using faker library --> this data passed to POJO class --> This will be sent to POST request
        public void setupData() // it will generate the data which needs to be passed to post request
        {
            faker = new Faker();
            userPayload = new User(); //data passed to POJO class

            userPayload.setId(faker.idNumber().hashCode());
            userPayload.setUsername(faker.name().username());
            userPayload.setFirstName(faker.name().firstName());
            userPayload.setLastName(faker.name().lastName());
            userPayload.setEmail(faker.internet().safeEmailAddress());
            userPayload.setPassword(faker.internet().password(5,10));
            userPayload.setPhone(faker.phoneNumber().cellPhone());

            //logs
            logger = LogManager.getLogger(this.getClass());


        }

        @Test(priority=1)
        public void testPostUser()
        {
            logger.info("----Creating user----");
            Response response = UserEndPointsUsingPropertiesFile.createUser(userPayload); //passing the entire POJO object and creates a new user
            response.then().log().all(); //validations
            Assert.assertEquals(response.getStatusCode(),200);
        }

        @Test(priority=2)
        public void testGetUserByName()
        {
            logger.info("----Getting user info----");
            Response response=UserEndPointsUsingPropertiesFile.readUser(this.userPayload.getUsername()); // we use getters when you want to retrieve the values stored in POJO object
            response.then().log().all();
            Assert.assertEquals(response.getStatusCode(),200);
        }

    @Test(priority=3)
    public void testUpdateUserByName()
    {
        //Based on Username, we are Updating the data of firstname,lastname and email using payload
        logger.info("----Updating user info----");
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());

        Response response =UserEndPointsUsingPropertiesFile.updateUser(this.userPayload.getUsername(),userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);

        //Check if data is updated
        Response responseAfterUpdate =UserEndPointsUsingPropertiesFile.readUser(this.userPayload.getUsername());
        responseAfterUpdate.then().log().all();
        Assert.assertEquals(responseAfterUpdate.getStatusCode(),200);

    }

    @Test(priority = 4)
    public void testDeleteUserByName()
    {
        logger.info("----Deleting user----");
        Response response=UserEndPointsUsingPropertiesFile.deleteUser(this.userPayload.getUsername());
        Assert.assertEquals(response.getStatusCode(),200);
    }


    }

