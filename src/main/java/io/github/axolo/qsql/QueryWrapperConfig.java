package io.github.axolo.qsql;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QueryWrapperConfig {

    private Integer offset = 0;
    private Integer limit = 1000;
    private List<String> reservedKeys = new ArrayList<>(Arrays.asList("access_token"));
    private Boolean camelCaseToUnderscore = true;
    private Boolean keepEmpty = false;
    private Boolean disableInclude = false;

    public QueryWrapperConfig() {
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public List<String> getReservedKeys() {
        return reservedKeys;
    }

    public void setReservedKeys(List<String> reservedKeys) {
        this.reservedKeys = reservedKeys;
    }

    public Boolean getCamelCaseToUnderscore() {
        return camelCaseToUnderscore;
    }

    public void setCamelCaseToUnderscore(Boolean camelCaseToUnderscore) {
        this.camelCaseToUnderscore = camelCaseToUnderscore;
    }

    public Boolean getKeepEmpty() {
        return keepEmpty;
    }

    public void setKeepEmpty(Boolean keepEmpty) {
        this.keepEmpty = keepEmpty;
    }

    public Boolean getDisableInclude() {
        return disableInclude;
    }

    public void setDisableInclude(Boolean disableInclude) {
        this.disableInclude = disableInclude;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final QueryWrapperConfig config = new QueryWrapperConfig();

        public Builder offset(Integer offset) {
            config.offset = offset;
            return this;
        }

        public Builder limit(Integer limit) {
            config.limit = limit;
            return this;
        }

        public Builder reservedKeys(List<String> reservedKeys) {
            config.reservedKeys = reservedKeys;
            return this;
        }

        public Builder camelCaseToUnderscore(Boolean camelCaseToUnderscore) {
            config.camelCaseToUnderscore = camelCaseToUnderscore;
            return this;
        }

        public Builder keepEmpty(Boolean keepEmpty) {
            config.keepEmpty = keepEmpty;
            return this;
        }

        public Builder disableInclude(Boolean disableInclude) {
            config.disableInclude = disableInclude;
            return this;
        }

        public QueryWrapperConfig build() {
            return config;
        }
    }
}