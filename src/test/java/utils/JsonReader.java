package utils; import java.nio.file.*; import org.json.*;
public class JsonReader{
 static JSONObject obj;
 static{ try{ obj=new JSONObject(Files.readString(Paths.get("src/test/resources/testdata.json"))); }catch(Exception e){ throw new RuntimeException(e);} }
 public static String get(String key){ return obj.getString(key); }
}
