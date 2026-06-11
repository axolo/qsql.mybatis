package io.github.axolo.qsql.parser;

import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;

public class OrderParser {

    private static final String ORDER_KEY = "_order";

    public void parse(AbstractWrapper<?, String, ?> wrapper, String value) {
        if (value == null || value.trim().isEmpty()) {
            return;
        }
        String[] orders = value.split(",");
        for (String order : orders) {
            order = order.trim();
            if (order.isEmpty()) {
                continue;
            }
            if (order.startsWith("!")) {
                String column = order.substring(1).trim();
                if (!column.isEmpty()) {
                    wrapper.orderByDesc(column);
                }
            } else {
                wrapper.orderByAsc(order);
            }
        }
    }

    public boolean isOrderKey(String key) {
        return ORDER_KEY.equals(key);
    }
}