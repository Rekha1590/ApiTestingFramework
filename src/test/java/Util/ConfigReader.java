package com.api.utilities;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {

        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
        } catch (FileNotFoundException e)
        {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static String getProperties(String key) {
        return properties.getProperty(key);
    }


}
