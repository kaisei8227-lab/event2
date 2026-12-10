package com.example.eventreserve.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 地方と都道府県の一覧（イベント一覧の左の絞り込みと、イベント作成の選択欄で使う）。
 * 並び順はこの順で表示される。
 */
public final class Regions {

    /** 会場がオンラインのイベント用 */
    public static final String ONLINE = "オンライン";

    private static final Map<String, List<String>> MAP = new LinkedHashMap<>();

    static {
        MAP.put("北海道", List.of("北海道"));
        MAP.put("東北", List.of("青森県", "岩手県", "宮城県", "秋田県", "山形県", "福島県"));
        MAP.put("関東", List.of("茨城県", "栃木県", "群馬県", "埼玉県", "千葉県", "東京都", "神奈川県"));
        MAP.put("中部", List.of("新潟県", "富山県", "石川県", "福井県", "山梨県", "長野県", "岐阜県", "静岡県", "愛知県"));
        MAP.put("近畿", List.of("三重県", "滋賀県", "京都府", "大阪府", "兵庫県", "奈良県", "和歌山県"));
        MAP.put("中国", List.of("鳥取県", "島根県", "岡山県", "広島県", "山口県"));
        MAP.put("四国", List.of("徳島県", "香川県", "愛媛県", "高知県"));
        MAP.put("九州・沖縄", List.of("福岡県", "佐賀県", "長崎県", "熊本県", "大分県", "宮崎県", "鹿児島県", "沖縄県"));
    }

    private Regions() {
    }

    /** 地方 → その地方の都道府県（表示順） */
    public static Map<String, List<String>> all() {
        return Collections.unmodifiableMap(MAP);
    }

    /** 地方の都道府県。知らない地方なら空 */
    public static List<String> prefecturesOf(String region) {
        return MAP.getOrDefault(region, List.of());
    }

    /** イベント作成で選べる値（都道府県＋オンライン） */
    public static List<String> choices() {
        List<String> list = new ArrayList<>();
        MAP.values().forEach(list::addAll);
        list.add(ONLINE);
        return list;
    }

    /** 選べる値かどうか（画面を書き換えて変な値を送られても保存しないため） */
    public static boolean isValid(String prefecture) {
        return prefecture != null && choices().contains(prefecture);
    }

    /** 地方名の表示（北海道だけは「地方」を付けない） */
    public static String label(String region) {
        return switch (region) {
            case "北海道", "九州・沖縄" -> region;
            default -> region + "地方";
        };
    }
}
