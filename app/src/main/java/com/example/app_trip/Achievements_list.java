package com.example.app_trip;

public class Achievements_list {
    private long triggerTimeMillis;
    private String title;
    private String message;
    private String ID;

    private double latitude;       // ✅ 위치 정보
    private double longitude;      // ✅ 위치 정보
    private float radiusMeters = 500f; // ✅ 기본 반경 500m

    // 생성자
    public Achievements_list(long triggerTimeMillis, String title, String message, String ID,
                             double latitude, double longitude) {
        this.triggerTimeMillis = triggerTimeMillis;
        this.title = title;
        this.message = message;
        this.ID = ID;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // 기존 생성자 (필요한 경우를 위해 유지)
    public Achievements_list(long triggerTimeMillis, String title, String message, String ID) {
        this(triggerTimeMillis, title, message, ID, 0.0, 0.0);
    }

    // getter
    public long getTriggerTimeMillis() {
        return triggerTimeMillis;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getID() {
        return ID;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public float getRadiusMeters() {
        return radiusMeters;
    }

    // setter (진척도 업데이트용)
    public void setTriggerTimeMillis(long triggerTimeMillis) {
        this.triggerTimeMillis = triggerTimeMillis;
    }
}
