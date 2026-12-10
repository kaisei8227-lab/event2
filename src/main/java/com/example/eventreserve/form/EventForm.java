package com.example.eventreserve.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

/**
 * 企業がイベントを作成するときの入力。
 * 日時の形と前後関係（予約期限 ≦ イベント日時 など）は AdminController でチェックする。
 */
public class EventForm {

    @NotBlank(message = "イベント名を入力してください")
    @Size(max = 100, message = "イベント名は100文字以内にしてください")
    private String title;

    @NotNull(message = "何人まで参加できるかを入力してください")
    @Min(value = 1, message = "参加人数は1人以上にしてください")
    @Max(value = 1000, message = "参加人数は1000人以下にしてください")
    private Integer capacity;

    @Size(max = 1000, message = "イベント説明は1000文字以内にしてください")
    private String description;

    @NotBlank(message = "会場を入力してください")
    @Size(max = 100, message = "会場は100文字以内にしてください")
    private String location;

    /** 開催地の都道府県（または「オンライン」）。選べる値かどうかは AdminController でチェック */
    @NotBlank(message = "開催地（都道府県）を選んでください")
    private String prefecture;

    /**
     * イベント日時。<input type="datetime-local"> から届いた文字（例：2026-12-10T13:00）をそのまま持つ。
     * 日時の型ではなく文字で持つことで、エラーで画面に戻ったときも、入力したとおりの値が欄に残る。
     * 日時として使うときは startAtValue() を呼ぶ。
     */
    @NotBlank(message = "イベント日時を入力してください")
    private String startAt;

    /** 予約期限（startAt と同じく文字で持つ） */
    @NotBlank(message = "予約期限を入力してください")
    private String deadline;

    /** datetime-local の値を作る形（秒なし） */
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    /** 編集画面を開くとき、今のイベントの内容をフォームに入れる */
    public static EventForm from(com.example.eventreserve.entity.Event e) {
        EventForm f = new EventForm();
        f.title = e.getTitle();
        f.capacity = e.getCapacity();
        f.description = e.getDescription();
        f.location = e.getLocation();
        f.prefecture = e.getPrefecture();
        f.startAt = e.getStartAt().format(INPUT_FORMAT);
        f.deadline = e.getDeadline().format(INPUT_FORMAT);
        return f;
    }

    /** イベント日時を日時として取り出す。空や形がおかしいときは null */
    public LocalDateTime startAtValue() {
        return parse(startAt);
    }

    /** 予約期限を日時として取り出す。空や形がおかしいときは null */
    public LocalDateTime deadlineValue() {
        return parse(deadline);
    }

    /**
     * 「2026-12-10T13:00」も「2026-12-10T13:00:00」も受け付ける。秒は切り捨てる。
     */
    private static LocalDateTime parse(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return LocalDateTime.parse(text.trim()).truncatedTo(ChronoUnit.MINUTES);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public String getPrefecture() { return prefecture; }
    public void setPrefecture(String prefecture) { this.prefecture = prefecture; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStartAt() { return startAt; }
    public void setStartAt(String startAt) { this.startAt = startAt; }
    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
}
