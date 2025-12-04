package com.jspiders.dto;

import com.jspiders.enums.MovieStatus;

public class MovieDto {
    private String title;
    private String language;
    private Integer duration;
    private String certification;
    private MovieStatus status;
    private Long createdby;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public MovieStatus getStatus() {
        return status;
    }

    public void setStatus(MovieStatus status) {
        this.status = status;
    }

    public Long getCreated() {
        return createdby;
    }

    public void setCreated(Long created) {
        this.createdby = createdby;
    }
}
