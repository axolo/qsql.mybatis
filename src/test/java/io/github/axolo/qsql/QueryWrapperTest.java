package io.github.axolo.qsql;

import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("QueryWrapper 测试")
class QueryWrapperTest {

    private HttpServletRequest createMockRequest(Map<String, String> params) {
        HttpServletRequest mock = mock(HttpServletRequest.class);
        when(mock.getParameterNames()).thenReturn(Collections.enumeration(params.keySet()));
        params.forEach((key, value) -> when(mock.getParameter(key)).thenReturn(value));
        return mock;
    }

    @Test
    @DisplayName("测试基本查询条件 - 等于")
    void testBasicEqualCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("name", "test");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("name"), "SQL应包含name字段");
        assertTrue(sqlSegment.contains("="), "SQL应包含等于符号");
    }

    @Test
    @DisplayName("测试驼峰转下划线")
    void testCamelCaseToUnderscore() {
        Map<String, String> params = new HashMap<>();
        params.put("userName", "admin");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("user_name"), "SQL应包含下划线格式的字段名");
    }

    @Test
    @DisplayName("测试禁用驼峰转下划线")
    void testDisableCamelCaseToUnderscore() {
        Map<String, String> params = new HashMap<>();
        params.put("userName", "admin");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapperConfig config = QueryWrapperConfig.builder()
            .camelCaseToUnderscore(false)
            .build();
        QueryWrapper<Object> wrapper = new QueryWrapper<>(request, config);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("userName"), "SQL应保持原始驼峰格式");
    }

    @Test
    @DisplayName("测试排序 - 升序")
    void testOrderByAsc() {
        Map<String, String> params = new HashMap<>();
        params.put("_order", "id");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("ORDER BY"), "SQL应包含ORDER BY");
        assertTrue(sqlSegment.contains("id ASC"), "SQL应包含升序排序");
    }

    @Test
    @DisplayName("测试排序 - 降序")
    void testOrderByDesc() {
        Map<String, String> params = new HashMap<>();
        params.put("_order", "!id");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("ORDER BY"), "SQL应包含ORDER BY");
        assertTrue(sqlSegment.contains("id DESC"), "SQL应包含降序排序");
    }

    @Test
    @DisplayName("测试范围查询 - between")
    void testBetweenCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("age", "18~30");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("BETWEEN"), "SQL应包含BETWEEN");
    }

    @Test
    @DisplayName("测试IN查询")
    void testInCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("status", "1,2,3");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("IN"), "SQL应包含IN");
    }

    @Test
    @DisplayName("测试大于条件")
    void testGreaterThan() {
        Map<String, String> params = new HashMap<>();
        params.put("age", ">18");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains(">"), "SQL应包含大于符号");
    }

    @Test
    @DisplayName("测试不等于条件")
    void testNotEqual() {
        Map<String, String> params = new HashMap<>();
        params.put("status", "!0");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("<>"), "SQL应包含不等于符号");
    }

    @Test
    @DisplayName("测试模糊查询")
    void testLikeCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("name", "%test%");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("LIKE"), "SQL应包含LIKE");
    }

    @Test
    @DisplayName("测试NULL判断")
    void testNullCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("deleted", "null");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("IS NULL"), "SQL应包含IS NULL");
    }

    @Test
    @DisplayName("测试非NULL判断")
    void testNotNullCondition() {
        Map<String, String> params = new HashMap<>();
        params.put("deleted", "!null");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertTrue(sqlSegment.contains("IS NOT NULL"), "SQL应包含IS NOT NULL");
    }

    @Test
    @DisplayName("测试保留关键字过滤")
    void testReservedKeyFilter() {
        Map<String, String> params = new HashMap<>();
        params.put("access_token", "abc123");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertFalse(sqlSegment.contains("access_token"), "SQL不应包含保留关键字access_token");
    }

    @Test
    @DisplayName("测试空值过滤")
    void testEmptyValueFilter() {
        Map<String, String> params = new HashMap<>();
        params.put("name", "");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapper<Object> wrapper = new QueryWrapper<>(request);
        String sqlSegment = wrapper.getSqlSegment();

        assertFalse(sqlSegment.contains("name"), "SQL不应包含空值字段");
    }

    @Test
    @DisplayName("测试自定义保留关键字")
    void testCustomReservedKeys() {
        Map<String, String> params = new HashMap<>();
        params.put("token", "test-token");
        HttpServletRequest request = createMockRequest(params);

        QueryWrapperConfig config = QueryWrapperConfig.builder()
            .reservedKeys(java.util.Arrays.asList("access_token", "token"))
            .build();
        QueryWrapper<Object> wrapper = new QueryWrapper<>(request, config);
        String sqlSegment = wrapper.getSqlSegment();

        assertFalse(sqlSegment.contains("token"), "SQL不应包含自定义保留关键字");
    }
}
