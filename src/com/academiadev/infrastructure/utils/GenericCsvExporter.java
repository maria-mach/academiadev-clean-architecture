package com.academiadev.infrastructure.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GenericCsvExporter {

    public <T> String export(List<T> data, List<String> selectedColumns) {
        if (selectedColumns == null || selectedColumns.isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos uma coluna para exportacao.");
        }

        List<String> normalizedColumns = selectedColumns.stream()
                .map(String::trim)
                .filter(col -> !col.isEmpty())
                .toList();

        if (normalizedColumns.isEmpty()) {
            throw new IllegalArgumentException("Selecione ao menos uma coluna valida para exportacao.");
        }

        StringBuilder csv = new StringBuilder();
        csv.append(String.join(",", normalizedColumns)).append(System.lineSeparator());

        if (data == null || data.isEmpty()) {
            return csv.toString();
        }

        Class<?> targetClass = data.get(0).getClass();
        Map<String, Field> availableFields = collectInstanceFields(targetClass);

        List<Field> resolvedFields = new ArrayList<>();
        for (String column : normalizedColumns) {
            Field field = availableFields.get(column);
            if (field == null) {
                throw new IllegalArgumentException(
                        "Coluna invalida '" + column + "'. Colunas disponiveis: " + availableFields.keySet());
            }
            field.setAccessible(true);
            resolvedFields.add(field);
        }

        for (T item : data) {
            List<String> values = new ArrayList<>();
            for (Field field : resolvedFields) {
                try {
                    Object value = field.get(item);
                    values.add(escapeCsv(value == null ? "" : value.toString()));
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Erro ao acessar o campo '" + field.getName() + "'.", e);
                }
            }
            csv.append(String.join(",", values)).append(System.lineSeparator());
        }

        return csv.toString();
    }

    public List<String> getAvailableFields(Class<?> clazz) {
        return new ArrayList<>(collectInstanceFields(clazz).keySet());
    }

    private Map<String, Field> collectInstanceFields(Class<?> clazz) {
        List<Class<?>> hierarchy = new ArrayList<>();
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            hierarchy.add(0, current);
            current = current.getSuperclass();
        }

        Map<String, Field> fields = new LinkedHashMap<>();
        for (Class<?> type : hierarchy) {
            for (Field field : type.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                    fields.put(field.getName(), field);
                }
            }
        }
        return fields;
    }

    private String escapeCsv(String raw) {
        if (raw.contains(",") || raw.contains("\"") || raw.contains("\n") || raw.contains("\r")) {
            return "\"" + raw.replace("\"", "\"\"") + "\"";
        }
        return raw;
    }
}
