package com.womenssports.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "leagues")
public class LeagueDocument {

    @Id
    private String id;

    @Indexed
    private String sport;

    private String name;
    private String country;
    private String seasonType;
    private boolean active;
    private String logoURL;
    private String[] defaultWatchOptions;

    public LeagueDocument() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSeasonType() {
        return seasonType;
    }

    public void setSeasonType(String seasonType) {
        this.seasonType = seasonType;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getLogoURL() {
        return logoURL;
    }

    public void setLogoURL(String logoURL) {
        this.logoURL = logoURL;
    }

    public String[] getDefaultWatchOptions() {
        return defaultWatchOptions;
    }

    public void setDefaultWatchOptions(String[] defaultWatchOptions) {
        this.defaultWatchOptions = defaultWatchOptions;
    }
}
