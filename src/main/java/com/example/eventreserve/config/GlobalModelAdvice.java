package com.example.eventreserve.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * どの画面でもヘッダーに「〇〇さん」「ログアウト」を出せるよう、
 * ログイン中の会員を loginUser という名前で画面に渡す。
 */
@ControllerAdvice
public class GlobalModelAdvice {

    /**
     * 今開いているページのパス（?以降もふくむ）。
     * お気に入りボタンを押したあと、同じページ（検索条件もそのまま）に戻るために使う。
     */
    @ModelAttribute("currentPath")
    public String currentPath(HttpServletRequest request) {
        String path = request.getRequestURI().substring(request.getContextPath().length());
        String query = request.getQueryString();
        return (query == null) ? path : path + "?" + query;
    }

    /**
     * CSS・JavaScript の読み込みURLに付ける番号（例：style.css?v=1765331234567）。
     * アプリが起動した時刻なので、デプロイするたびに変わる。
     * URLが変わるとブラウザは古いファイルを使わずに読み直すので、Ctrl+F5 をしなくても新しいデザインになる。
     */
    private static final String ASSET_VERSION = String.valueOf(System.currentTimeMillis());

    @ModelAttribute("assetVersion")
    public String assetVersion() {
        return ASSET_VERSION;
    }

    /** 地方と都道府県の一覧（イベント一覧の絞り込み・イベント作成の選択欄で使う） */
    @ModelAttribute("regions")
    public java.util.List<RegionView> regions() {
        return com.example.eventreserve.service.Regions.all().entrySet().stream()
                .map(e -> new RegionView(e.getKey(), com.example.eventreserve.service.Regions.label(e.getKey()), e.getValue()))
                .toList();
    }

    /** 画面に渡す1地方分（name=中国、label=中国地方、prefectures=鳥取県…） */
    public static class RegionView {
        private final String name;
        private final String label;
        private final java.util.List<String> prefectures;

        public RegionView(String name, String label, java.util.List<String> prefectures) {
            this.name = name;
            this.label = label;
            this.prefectures = prefectures;
        }

        public String getName() { return name; }
        public String getLabel() { return label; }
        public java.util.List<String> getPrefectures() { return prefectures; }
    }

    @ModelAttribute("loginUser")
    public LoginUser loginUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return (session == null) ? null : (LoginUser) session.getAttribute(LoginUser.SESSION_KEY);
    }
}
