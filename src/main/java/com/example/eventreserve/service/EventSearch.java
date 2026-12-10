package com.example.eventreserve.service;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 掲示板の検索条件。画面の検索フォーム（GET）からそのまま受け取る。
 * 何も入れなければ全件。
 */
public class EventSearch {

    /** キーワード（イベント名・企業名・会場・説明のどれかにふくまれていればヒット） */
    private String q;

    /** 開催日がこの日以降 */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate from;

    /** 開催日がこの日以前 */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate to;

    /** 空きがあるイベントだけ */
    private boolean available;

    /** 地方（例：中国）。左の絞り込みで地方名を押したとき */
    private String region;

    /** 都道府県（例：広島県、オンライン）。左の絞り込みで都道府県を押したとき */
    private String pref;

    /** 何か条件が入っているか（「条件をクリア」リンクの表示用） */
    public boolean isFiltered() {
        return (q != null && !q.isBlank()) || from != null || to != null || available || hasArea();
    }

    /** 地方か都道府県で絞り込んでいるか */
    public boolean hasArea() {
        return (region != null && !region.isBlank()) || (pref != null && !pref.isBlank());
    }

    /** 今選んでいる地域の表示（「中国地方」「広島県」など） */
    public String getAreaLabel() {
        if (pref != null && !pref.isBlank()) return pref;
        if (region != null && !region.isBlank()) return Regions.label(region);
        return "すべての地域";
    }

    /**
     * 左の絞り込みのリンク先。キーワード・開催日・空きありの条件はそのままにして、地域だけ変える。
     * region と pref が両方 null なら「すべての地域」。
     */
    public String areaLink(String newRegion, String newPref) {
        StringBuilder sb = new StringBuilder("/events");
        java.util.List<String> params = new java.util.ArrayList<>();
        add(params, "q", q);
        if (from != null) add(params, "from", from.toString());
        if (to != null) add(params, "to", to.toString());
        if (available) add(params, "available", "true");
        add(params, "region", newRegion);
        add(params, "pref", newPref);
        if (!params.isEmpty()) sb.append('?').append(String.join("&", params));
        return sb.toString();
    }

    private static void add(java.util.List<String> params, String key, String value) {
        if (value != null && !value.isBlank()) {
            params.add(key + "=" + java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8));
        }
    }

    public String getQ() { return q; }
    public void setQ(String q) { this.q = q; }
    public LocalDate getFrom() { return from; }
    public void setFrom(LocalDate from) { this.from = from; }
    public LocalDate getTo() { return to; }
    public void setTo(LocalDate to) { this.to = to; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getPref() { return pref; }
    public void setPref(String pref) { this.pref = pref; }
}
