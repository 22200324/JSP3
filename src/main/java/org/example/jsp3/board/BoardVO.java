package org.example.jsp3.board;

import java.sql.Timestamp;

public class BoardVO {
    private int id;
    private String title;
    private String writer;
    private String content;
    private Timestamp regdate;
    private int cnt;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getWriter() { return writer; }
    public void setWriter(String writer) { this.writer = writer; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Timestamp getRegdate() { return regdate; }
    public void setRegdate(Timestamp regdate) { this.regdate = regdate; }

    public int getCnt() { return cnt; }
    public void setCnt(int cnt) { this.cnt = cnt; }
}
