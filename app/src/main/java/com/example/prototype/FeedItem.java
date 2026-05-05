package com.example.prototype;

public class FeedItem {
    private int id;
    private String title;      // getTitle()과 매칭
    private String gameName;   // getGameName()과 매칭
    private String timeAgo;    // getTimeAgo()과 매칭
    private String category;   // getCategory()과 매칭 (이미지에서 tag 대신 category 사용 중)
    private String source;     // getSource()과 매칭
    private int likeCount;

    public FeedItem(int id, String gameName, String timeAgo, String title, int likeCount, String source, String category) {
        this.id = id;
        this.gameName = gameName;
        this.timeAgo = timeAgo;
        this.title = title;
        this.likeCount = likeCount;
        this.source = source;
        this.category = category;
    }

    // 어댑터에서 빨간 줄이 안 뜨도록 아래 Getter들을 확인하세요
    public String getTitle() { return title; }
    public String getGameName() { return gameName; }
    public String getTimeAgo() { return timeAgo; }
    public String getCategory() { return category; }
    public String getSource() { return source; }
    public int getLikeCount() { return likeCount; }
}
