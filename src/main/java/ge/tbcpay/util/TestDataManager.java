package ge.tbcpay.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ge.tbcpay.config.FrameworkConfig;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class TestDataManager {
    private static final Logger log = LoggerFactory.getLogger(TestDataManager.class);
    private final FrameworkConfig config;
    private final ObjectMapper objectMapper;
    private final Map<String, Object> testData;
    private final Properties environmentProperties;

    public TestDataManager(FrameworkConfig config) {
        this.config = config;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.testData = new HashMap<>();
        this.environmentProperties = new Properties();
        
        loadTestData();
        loadEnvironmentProperties();
    }

    private void loadTestData() {
        try {
            String testDataPath = config.testDataPath();
            if (StringUtils.isNotBlank(testDataPath)) {
                File testDataDir = new File(testDataPath);
                if (testDataDir.exists() && testDataDir.isDirectory()) {
                    File[] jsonFiles = testDataDir.listFiles((dir, name) -> name.endsWith(".json"));
                    if (jsonFiles != null) {
                        for (File file : jsonFiles) {
                            String fileName = file.getName().replace(".json", "");
                            String content = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
                            Object data = objectMapper.readValue(content, Object.class);
                            testData.put(fileName, data);
                            log.debug("Loaded test data from: {}", file.getName());
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warn("Failed to load test data: {}", e.getMessage());
        }
    }

    private void loadEnvironmentProperties() {
        try {
            String env = config.environment();
            if (StringUtils.isNotBlank(env)) {
                String envFile = String.format("src/main/resources/%s.properties", env);
                File file = new File(envFile);
                if (file.exists()) {
                    environmentProperties.load(FileUtils.openInputStream(file));
                    log.debug("Loaded environment properties for: {}", env);
                }
            }
        } catch (Exception e) {
            log.warn("Failed to load environment properties: {}", e.getMessage());
        }
    }

    public Object getTestData(String key) {
        return testData.get(key);
    }

    public <T> T getTestData(String key, Class<T> clazz) {
        Object data = testData.get(key);
        if (data != null) {
            return objectMapper.convertValue(data, clazz);
        }
        return null;
    }

    public String getEnvironmentProperty(String key) {
        return environmentProperties.getProperty(key);
    }

    public String getEnvironmentProperty(String key, String defaultValue) {
        return environmentProperties.getProperty(key, defaultValue);
    }

    public void setTestData(String key, Object value) {
        testData.put(key, value);
        log.debug("Set test data: {} = {}", key, value);
    }

    public void clearTestData() {
        testData.clear();
        log.debug("Cleared all test data");
    }

    public Map<String, Object> getAllTestData() {
        return new HashMap<>(testData);
    }

    public boolean hasTestData(String key) {
        return testData.containsKey(key);
    }

    public void saveTestData(String fileName) {
        try {
            String testDataPath = config.testDataPath();
            if (StringUtils.isNotBlank(testDataPath)) {
                File dir = new File(testDataPath);
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                
                File file = new File(dir, fileName + ".json");
                String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(testData);
                FileUtils.writeStringToFile(file, json, StandardCharsets.UTF_8);
                log.info("Saved test data to: {}", file.getAbsolutePath());
            }
        } catch (IOException e) {
            log.error("Failed to save test data: {}", e.getMessage(), e);
        }
    }
}
