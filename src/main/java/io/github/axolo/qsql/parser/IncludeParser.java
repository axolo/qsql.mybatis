package io.github.axolo.qsql.parser;

import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;

public class IncludeParser {

    private static final String INCLUDE_KEY = "_include";

    public void parse(AbstractWrapper<?, String, ?> wrapper, String value) {
        if (value == null || value.trim().isEmpty()) {
            return;
        }
        String[] includes = value.split(",");
        for (String include : includes) {
            include = include.trim();
            if (!include.isEmpty()) {
                String tableName = include;
                String joinColumn = include + "Id";
                String onClause = "`" + include + "`.id = " + wrapColumn(joinColumn);
                wrapper.apply("LEFT OUTER JOIN `" + tableName + "` ON " + onClause);
            }
        }
    }

    public boolean isIncludeKey(String key) {
        return INCLUDE_KEY.equals(key);
    }

    private String wrapColumn(String column) {
        if (column == null || column.isEmpty()) {
            return column;
        }
        if (column.contains(".")) {
            String[] parts = column.split("\\.");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) {
                    sb.append(".");
                }
                sb.append("`").append(parts[i]).append("`");
            }
            return sb.toString();
        }
        return "`" + column + "`";
    }
}