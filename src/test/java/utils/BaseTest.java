package utils;

import auth.Auth;
import org.testng.annotations.BeforeSuite;

public class BaseTest extends Auth {

    protected static String authToken;

    @BeforeSuite
    public void globalSetUp() {
        authToken = getAuthToken();
    }
}
