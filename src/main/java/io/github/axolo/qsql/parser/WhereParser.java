package io.github.axolo.qsql.parser;

import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;

public class WhereParser {

    public void parse(AbstractWrapper<?, String, ?> wrapper, String column, String value) {
        if (value == null || value.isEmpty()) {
            return;
        }
        if ("null".equals(value)) {
            wrapper.isNull(column);
        } else if ("!null".equals(value)) {
            wrapper.isNotNull(column);
        } else if ("true".equals(value)) {
            wrapper.eq(column, Boolean.TRUE);
        } else if ("false".equals(value)) {
            wrapper.eq(column, Boolean.FALSE);
        } else if (value.contains("~")) {
            String[] parts = value.split("~");
            if (parts.length == 2) {
                Object start = parseValue(parts[0].trim());
                Object end = parseValue(parts[1].trim());
                wrapper.between(column, start, end);
            }
        } else if (value.contains(",")) {
            String[] parts = value.split(",");
            Object[] values = new Object[parts.length];
            for (int i = 0; i < parts.length; i++) {
                values[i] = parseValue(parts[i].trim());
            }
            wrapper.in(column, values);
        } else if (value.startsWith(">")) {
            Object val = parseValue(value.substring(1).trim());
            wrapper.gt(column, val);
        } else if (value.startsWith("<")) {
            Object val = parseValue(value.substring(1).trim());
            wrapper.lt(column, val);
        } else if (value.startsWith("!>")) {
            Object val = parseValue(value.substring(2).trim());
            wrapper.le(column, val);
        } else if (value.startsWith("!<")) {
            Object val = parseValue(value.substring(2).trim());
            wrapper.ge(column, val);
        } else if (value.startsWith("!")) {
            Object val = parseValue(value.substring(1).trim());
            wrapper.ne(column, val);
        } else if (value.contains("%")) {
            wrapper.like(column, value);
        } else {
            Object val = parseValue(value);
            wrapper.eq(column, val);
        }
    }

    private Object parseValue(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ignored) {
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException ignored) {
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ignored) {
        }
        try {
            return Boolean.parseBoolean(value);
        } catch (Exception ignored) {
        }
        return value;
    }
}