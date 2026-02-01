package Utils;

import java.io.FileReader;
import java.util.Properties;

public class ConfigFileReader {

    public static String properties(String data) throws Exception{
        String propertiesData = null;

        try{
            String filePath = System.getProperty("user.dir") + "//src//main//resources//Configure.properties";

            FileReader fileReader = new FileReader(filePath);
            Properties p = new Properties();
            p.load(fileReader);
            propertiesData = p.getProperty(data);

        } catch (Exception e) {
            System.out.println("Properties: "+e);
        }

        return propertiesData;
    }

}
