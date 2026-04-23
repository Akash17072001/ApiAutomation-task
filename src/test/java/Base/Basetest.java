package Base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class Basetest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://dummyjson.com";
    }
}