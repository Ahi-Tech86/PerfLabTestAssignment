import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Main {
    private final static ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) {
        String valuesJsonPath = args[0];
        String testsJsonPath = args[1];
        String outputResultPath = args[2];

        Map<Integer, String> map = parseValuesJson(valuesJsonPath);
        Root root = parseTestsJson(testsJsonPath);

        if (root == null || root.tests == null) return;
        for (Node node : root.tests) {
            processNode(node, map);
        }

        makeReport(outputResultPath, root);
    }

    private static void processNode(Node node, Map<Integer, String> map) {
        if (node == null) return;

        String testValue = map.get(node.getId());
        if (testValue != null) node.setValue(testValue);

        if (node.getValues() != null) {
            for (Node child : node.getValues()) {
                processNode(child, map);
            }
        }
    }

    private static Map<Integer, String> parseValuesJson(String path) {
        Map<Integer, String> map = new HashMap<>();

        RootValues data;
        try {
            data = objectMapper.readValue(new File(path), RootValues.class);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось десериализовать объект", e);
        }

        data.values.forEach((testValue) -> {
            map.put(testValue.id(), testValue.value());
        });

        return map;
    }

    private static Root parseTestsJson(String path) {
        Root root;
        try {
            root = objectMapper.readValue(new File(path), Root.class);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось десериализовать объект", e);
        }
        return root;
    }

    private static void makeReport(String outputPath, Root root) {
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        try {
            objectMapper.writeValue(new File(outputPath), root);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось сериализовать объект", e);
        }
    }
}