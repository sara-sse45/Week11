package com.example.soccerapp.model;

public class Match implements SoccerEntity {

    private String home, away, score, league;

    public Match(String home, String away, String score, String league) {
        this.home = home;
        this.away = away;
        this.score = score;
        this.league = league;
    }

    @Override
    public String getId() { return home + "-" + away; }

    @Override
    public String getName() { return home + " vs " + away; }

    public String getLeague() { return league; }
}