package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class responsible for reading test data and configuration files.
 */

public class Helper {
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Reads test data from a JSON file and maps the specified test case
     *
     * @param fileName  JSON file name (in testdata folder)
     * @param testCase  JSON node representing the test case
     * @param pojoClass Target POJO class to map data
     * @param <T>       Generic type of the POJO class (to allow any POJO class to use this method)
     * @return          Output POJO containing test data
     */
    public static <T> T getData(
            String fileName,
            String testCase,
            Class<T> pojoClass) {

        try {
            /*
             * Load JSON file from classpath using ClassLoader.
             * This avoids hardcoded paths
             * Allows compatibility across different environments/ CI pipelines.
             */
            InputStream input =
                    Helper.class
                            .getClassLoader()
                            .getResourceAsStream("testdata/" + fileName + ".json");

            // Fail if the JSON file isn't found
            if (input == null) {
                throw new RuntimeException("JSON file not found: " + fileName);
            }
            /*
             * Parse JSON into a tree structure
             * Support multiple test cases within the same file
             */
            JsonNode rootNode = mapper.readTree(input);
            JsonNode testCaseNode = rootNode.get(testCase);

            // Check requested test case exists
            if (testCaseNode == null) {
                throw new RuntimeException("Test case not found: " + testCase);
            }

            // Convert the selected JSON node into the target POJO
            return mapper.treeToValue(testCaseNode, pojoClass);

        } catch (Exception e) {
            // Wrap checked exceptions to provide a clear failure reason
            throw new RuntimeException("Failed to read JSON test data", e);
        }
    }

    /**
     * Reads test configuration values from a properties file
     *
     * @param filename  Properties file name (in config folder)
     * @param key       key in the properties file
     * @return          Output Value that corresponds to the key
     */
    public static String getProperty(String filename, String key) {
        try (InputStream input =
                     Helper.class
                             .getClassLoader()
                             .getResourceAsStream(
                                     "config/" + filename + ".properties")) {
            Properties prop = new Properties();
            prop.load(input);
            return prop.getProperty(key);

        } catch (Exception e) {
            throw new RuntimeException("Failed to read property", e);
        }
    }
}
