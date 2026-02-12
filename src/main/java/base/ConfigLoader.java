package base;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigLoader {

    private static Properties prop;

    public static Properties loadConfig() {

        try {

            prop = new Properties();

            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");

            prop.load(fis);

        } catch (Exception e) {

            System.out.println("Unable to load config.properties");
        }

        return prop;
    }

    public static String getBrowser() {

        return loadConfig().getProperty("browser");
    }

    public static String getURL() {

        return loadConfig().getProperty("url");
    }
}
