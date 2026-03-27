package com.example.soccerapp.model;

public class Team implements SoccerEntity {

    private String name, country, league, stadium;
    private int founded;

    public Team(String name, String country, String league, String stadium, int founded) {
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.founded = founded;
    }

    @Override
    public String getId() { return name; }

    @Override
    public String getName() { return name; }

    public String getLeague() { return league; }
}