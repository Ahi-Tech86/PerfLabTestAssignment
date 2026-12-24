import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Task3 {
    private final static String JSON_FORMAT_EXTENSION_NAME = "json";
    private final static ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Передано некорректное количество параметров");
            System.exit(1);
        }

        String valuesJsonFilePath = args[0];
        String testsJsonFilePath = args[1];
        String resultJsonFilePath = args[2];

        Map<Integer, String> map = readValuesJson(valuesJsonFilePath);
        TestReportJsonTree testReportJsonTree = readTestsJson(testsJsonFilePath);

        if (testReportJsonTree == null || testReportJsonTree.tests == null) return;
        for (TestNode testNode : testReportJsonTree.tests) {
            processNode(testNode, map);
        }

        makeReport(resultJsonFilePath, testReportJsonTree);
    }

    private static void processNode(TestNode testNode, Map<Integer, String> map) {
        if (testNode == null) return;

        String testValue = map.get(testNode.getId());
        if (testValue != null) testNode.setValue(testValue);

        if (testNode.getValues() != null) {
            for (TestNode child : testNode.getValues()) {
                processNode(child, map);
            }
        }
    }

    private static Map<Integer, String> readValuesJson(String path) {
        Map<Integer, String> testValuesMap = new HashMap<>();

        TestValuesJsonTree jsonTree;
        File jsonFile = new File(path);
        validateFile(jsonFile);
        if (!isFileInJsonFormat(jsonFile)) {
            throw new IllegalArgumentException(String.format("Файл %s не является файлом в JSON формате", jsonFile));
        }

        try {
            jsonTree = objectMapper.readValue(new File(path), TestValuesJsonTree.class);
        } catch (JsonProcessingException e) {
            throw new JsonReadException(path ,"Не удалось прочитать JSON файл", e);
        } catch (IOException e) {
            throw new JsonReadException(path ,"Произошла ошибка при чтении JSON файла", e);
        }

        jsonTree.values.forEach(((testValue) -> {
            Integer id = testValue.id();

            if (id == null) {
                throw new IllegalArgumentException("В файле values.json найден элемент без id");
            }

            if (testValuesMap.containsKey(id)) {
                throw new IllegalArgumentException("В файле values.json не должно быть неуникальных id");
            }

            testValuesMap.put(id, testValue.value());
        }));

        return testValuesMap;
    }

    private static TestReportJsonTree readTestsJson(String path) {
        TestReportJsonTree testReportJsonTree;
        File jsonFile = new File(path);
        validateFile(jsonFile);
        if (!isFileInJsonFormat(jsonFile)) {
            throw new IllegalArgumentException(String.format("Файл %s не является файлом в JSON формате", jsonFile));
        }

        try {
            testReportJsonTree = objectMapper.readValue(new File(path), TestReportJsonTree.class);
        } catch (JsonProcessingException e) {
            throw new JsonReadException(path, "Не удалось прочитать JSON файл", e);
        } catch (IOException e) {
            throw new JsonReadException(path, "Произошла ошибка при чтении файла", e);
        }
        return testReportJsonTree;
    }

    private static void makeReport(String outputPath, TestReportJsonTree testReportJsonTree) {
        File outputReportPath = new File(outputPath);

        if (outputReportPath.isDirectory())
            throw new IllegalArgumentException("Переданный путь является директорией: " + outputReportPath.getPath());

        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        try {
            objectMapper.writeValue(new File(outputPath), testReportJsonTree);
        } catch (JsonProcessingException e) {
            throw new JsonWriteException(outputPath, "Не удалось записать данные в JSON файл", e);
        } catch (IOException e) {
            throw new JsonWriteException(outputPath, "Ошибка записи файла", e);
        }
    }

    private static boolean isFileInJsonFormat(File file) {
        if (file == null) return false;

        String fileName = file.getName();
        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex <= 0 || dotIndex == fileName.length() - 1) return false;

        String fileExtension = fileName.substring(dotIndex + 1);
        return JSON_FORMAT_EXTENSION_NAME.equals(fileExtension);
    }

    private static void validateFile(File file) {
        if (file == null) {
            throw new IllegalArgumentException("Файл не был передан");
        }

        if (!file.exists()) {
            throw new IllegalArgumentException("Файл не был найден: " + file.getPath());
        }

        if (file.isDirectory()) {
            throw new IllegalArgumentException("Переданный путь является директорией: " + file.getPath());
        }
    }
}