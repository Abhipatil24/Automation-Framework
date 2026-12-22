package utils;

import java.io.FileInputStream;

import java.util.Properties;

public class PropertyReader {

    public static String getPropertyValue(String value)  {

        FileInputStream fp = null;
        Properties prop;

      try {
           fp = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
      }catch (Exception e){
          e.printStackTrace();
      }
        prop = new Properties();
        try {
            prop.load(fp);
        }catch (Exception e){
            e.printStackTrace();
        }
        return prop.getProperty(value);





    }
}
