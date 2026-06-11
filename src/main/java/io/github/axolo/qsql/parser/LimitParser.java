package io.github.axolo.qsql.parser;

import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;

public class LimitParser {

    private static final String OFFSET_KEY = "_offset";
    private static final String LIMIT_KEY = "_limit";

    private Integer offset;
    private Integer limit;

    public LimitParser(Integer defaultOffset, Integer defaultLimit) {
        this.offset = defaultOffset;
        this.limit = defaultLimit;
    }

    public void parse(String key, String value) {
        if (OFFSET_KEY.equals(key)) {
            try {
                this.offset = Integer.parseInt(value);
            } catch (NumberFormatException ignored) {
            }
        } else if (LIMIT_KEY.equals(key)) {
            try {
                this.limit = Integer.parseInt(value);
            } catch (NumberFormatException ignored) {
            }
        }
    }

    public void apply(AbstractWrapper<?, String, ?> wrapper) {
        wrapper.last("LIMIT " + offset + ", " + limit);
    }

    public boolean isLimitKey(String key) {
        return OFFSET_KEY.equals(key) || LIMIT_KEY.equals(key);
    }

    public Integer getOffset() {
        return offset;
    }

    public Integer getLimit() {
        return limit;
    }
}