package com.zazashop.demo.config;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZazashopLocaleResolverTest {

    private final ZazashopLocaleResolver resolver = new ZazashopLocaleResolver();

    @Test
    void defaultsToVietnamese() {
        assertEquals("vi", resolver.resolveLocale(new MockHttpServletRequest("GET", "/")).getLanguage());
    }

    @Test
    void usesEnglishFromCookie() {
        MockHttpServletRequest req = new MockHttpServletRequest("GET", "/men");
        req.setRequestURI("/men");
        req.setCookies(new Cookie(ZazashopLocaleResolver.COOKIE, "en"));
        assertEquals("en", resolver.resolveLocale(req).getLanguage());
    }

    @Test
    void dashboardIsAlwaysVietnamese() {
        MockHttpServletRequest req = new MockHttpServletRequest("GET", "/dashboard/don-hang");
        req.setRequestURI("/dashboard/don-hang");
        req.setCookies(new Cookie(ZazashopLocaleResolver.COOKIE, "en"));
        assertEquals("vi", resolver.resolveLocale(req).getLanguage());
    }

    @Test
    void ignoresUnsupportedLanguage() {
        MockHttpServletRequest req = new MockHttpServletRequest("GET", "/");
        MockHttpServletResponse res = new MockHttpServletResponse();
        resolver.setLocale(req, res, Locale.FRENCH);
        assertNull(res.getHeader("Set-Cookie"));
    }

    @Test
    void storesChosenLanguageInCookie() {
        MockHttpServletRequest req = new MockHttpServletRequest("GET", "/");
        MockHttpServletResponse res = new MockHttpServletResponse();
        resolver.setLocale(req, res, Locale.ENGLISH);
        String header = res.getHeader("Set-Cookie");
        assertNotNull(header);
        assertTrue(header.contains(ZazashopLocaleResolver.COOKIE + "=en"), header);
    }

    @Test
    void newLanguageAppliesToTheSameRequest() {
        MockHttpServletRequest req = new MockHttpServletRequest("GET", "/");
        MockHttpServletResponse res = new MockHttpServletResponse();
        resolver.setLocale(req, res, Locale.ENGLISH);
        assertEquals("en", resolver.resolveLocale(req).getLanguage());
    }
}
