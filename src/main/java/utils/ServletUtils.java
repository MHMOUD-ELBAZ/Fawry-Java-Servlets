package utils;

import jakarta.servlet.http.HttpServletRequest;

public class ServletUtils {
    public static String getParameter(HttpServletRequest req, String name, String def) {
        String v = req.getParameter(name);
        return (v == null || v.isBlank()) ? def : v.trim();
    }
}
