package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class JsonUtils {

    public static Map<String, String> getLoginData() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        InputStream is = JsonUtils.class
                .getClassLoader()
                .getResourceAsStream("testdata/loginData.json");

        return mapper.readValue(is, new TypeReference<Map<String, String>>() {});
    }
}
