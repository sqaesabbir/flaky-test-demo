package utils;
import java.io.*; import java.util.Properties;
public class ConfigReader {
  private static final Properties p=new Properties();
  static{ try(FileInputStream f=new FileInputStream("config/config.properties")){p.load(f);}catch(IOException e){throw new RuntimeException(e);} }
  public static String get(String k){return p.getProperty(k);}
}
