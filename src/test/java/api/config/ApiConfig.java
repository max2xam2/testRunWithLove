package api.config;

import org.junit.jupiter.api.BeforeAll;
import io.restassured.RestAssured;

public class ApiConfig {
  @BeforeAll
  public static void globalSetUp(){
    RestAssured.baseURI = "http://runwithlove.up.railway.app/";
  }
}
