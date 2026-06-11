package io.github.axolo.qsql;

import jakarta.servlet.http.HttpServletRequest;
import io.github.axolo.qsql.parser.IncludeParser;
import io.github.axolo.qsql.parser.LimitParser;
import io.github.axolo.qsql.parser.OrderParser;
import io.github.axolo.qsql.parser.WhereParser;
import java.util.Enumeration;

public class QueryWrapper<T> extends com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<T> {

    public QueryWrapper(HttpServletRequest request) {
        this(request, new QueryWrapperConfig.Builder().build());
    }

    public QueryWrapper(HttpServletRequest request, QueryWrapperConfig config) {
        IncludeParser includeParser = new IncludeParser();
        OrderParser orderParser = new OrderParser();
        LimitParser limitParser = new LimitParser(config.getOffset(), config.getLimit());
        WhereParser whereParser = new WhereParser();

        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String key = parameterNames.nextElement();
            String value = request.getParameter(key);

            if (config.getReservedKeys().contains(key)) {
                continue;
            }

            if (!config.getKeepEmpty() && (value == null || value.trim().isEmpty())) {
                continue;
            }

            String column = key;
            if (config.getCamelCaseToUnderscore()) {
                column = toUnderscore(key);
            }

            if (!config.getDisableInclude() && includeParser.isIncludeKey(key)) {
                includeParser.parse(this, value);
            } else if (orderParser.isOrderKey(key)) {
                orderParser.parse(this, value);
            } else if (limitParser.isLimitKey(key)) {
                limitParser.parse(key, value);
            } else {
                whereParser.parse(this, column, value);
            }
        }

        limitParser.apply(this);
    }

    private String toUnderscore(String camelCase) {
        if (camelCase == null || camelCase.isEmpty()) {
            return camelCase;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camelCase.length(); i++) {
            char c = camelCase.charAt(i);
            if (Character.isUpperCase(c)) {
                sb.append("_");
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}