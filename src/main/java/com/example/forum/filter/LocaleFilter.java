package com.example.forum.filter;

import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.jsp.jstl.core.Config;

import java.io.IOException;
import java.util.Locale;

/**
 * Sets request/session locale for i18n from parameter ?lang=fr|en or Accept-Language.
 * Uses Jakarta JSTL 3.0 Config.FMT_LOCALE so fmt:message resolves the bundle correctly.
 */
public class LocaleFilter extends HttpFilter {

    private static final String PARAM_LANG = "lang";

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        String lang = req.getParameter(PARAM_LANG);
        HttpSession session = req.getSession(true);
        Locale locale = null;
        if (lang != null && !lang.isEmpty()) {
            if ("fr".equalsIgnoreCase(lang)) {
                locale = Locale.FRENCH;
            } else if ("en".equalsIgnoreCase(lang)) {
                locale = Locale.ENGLISH;
            }
            if (locale != null) {
                Config.set(session, Config.FMT_LOCALE, locale);
                Config.set(req, Config.FMT_LOCALE, locale);
            }
        }
        if (Config.get(session, Config.FMT_LOCALE) == null) {
            Locale preferred = req.getLocale();
            if (preferred.getLanguage().startsWith("fr")) {
                locale = Locale.FRENCH;
            } else {
                locale = Locale.ENGLISH;
            }
            Config.set(session, Config.FMT_LOCALE, locale);
            Config.set(req, Config.FMT_LOCALE, locale);
        } else {
            Object sessionLocale = Config.get(session, Config.FMT_LOCALE);
            Config.set(req, Config.FMT_LOCALE, sessionLocale);
        }
        chain.doFilter(req, res);
    }
}
