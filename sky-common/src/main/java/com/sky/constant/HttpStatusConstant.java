package com.sky.constant;

public class HttpStatusConstant {
    private HttpStatusConstant() {
    }

    // ===================== 后端运行异常状态码（1xx）=====================
    /*
    * 后端代码运行异常（通用）
    * */
    public static final int ERROR = 100;

    // ===================== 成功状态码（2xx）=====================
    /**
     * 请求成功（通用）
     */
    public static final int OK = 200;


    // ===================== 客户端错误状态码（4xx）=====================
    /**
     * 请求参数错误/格式错误
     */
    public static final int BAD_REQUEST = 400;

    /**
     * 未授权（未登录/Token失效）
     */
    public static final int UNAUTHORIZED = 401;

    /**
     * 已授权但无权限访问
     */
    public static final int FORBIDDEN = 403;

    /**
     * 资源不存在/接口路径错误
     */
    public static final int NOT_FOUND = 404;

    /**
     * 请求方法不支持
     */
    public static final int METHOD_NOT_ALLOWED = 405;

    /**
     * 资源冲突（如重复创建唯一资源）
     */
    public static final int CONFLICT = 409;

    // ===================== 服务器错误状态码（5xx）=====================
    /**
     * 服务器内部错误
     */
    public static final int INTERNAL_SERVER_ERROR = 500;

    /**
     * 网关错误
     */
    public static final int BAD_GATEWAY = 502;

    /**
     * 服务不可用
     */
    public static final int SERVICE_UNAVAILABLE = 503;
}
