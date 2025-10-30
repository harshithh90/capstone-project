package com.example.config;

public final class Constants {
    private Constants() {}

    public static final String APP_URL = "https://www.demoblaze.com/";
    public static final String DEFAULT_BROWSER = "chrome";
    public static final int IMPLICIT_WAIT_SECONDS = 10;
    public static final int EXPLICIT_WAIT_SECONDS = 15;

    // Test data files (can be .xlsx or .csv). If xlsx exists, ExcelUtils will load it, otherwise CSV is used.
    public static final String PRODUCTS_DATA = "src/test/resources/products.csv";
    public static final String USERS_DATA = "src/test/resources/users.csv";
}
