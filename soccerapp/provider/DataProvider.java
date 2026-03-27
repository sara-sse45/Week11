package com.example.soccerapp.provider;

import com.example.soccerapp.model.*;
import java.util.*;

public class DataProvider {

    public List<Team> createTeams() {
        List<Team> teams = new ArrayList<>();

        teams.add(new Team("Barcelona","Spain","La Liga","Camp Nou",1899));
        teams.add(new Team("Real Madrid","Spain","La Liga","Bernabeu",1902));
        teams.add(new Team("Bayern Munich","Germany","Bundesliga","Allianz Arena",1900));
        teams.add(new Team("Liverpool","England","Premier League","Anfield",1892));
        teams.add(new Team("Manchester City","England","Premier League","Etihad",1880));

        return teams;
    }

    public List<Player> createPlayers() {
        List<Player> players = new ArrayList<>();

        players.add(new Player("Lionel Messi",34,"Argentina","Forward","Barcelona",10));
        players.add(new Player("Cristiano Ronaldo",36,"Portugal","Forward","Manchester United",7));
        players.add(new Player("Neymar",29,"Brazil","Forward","PSG",10));
        players.add(new Player("Mbappe",22,"France","Forward","PSG",7));
        players.add(new Player("Lewandowski",32,"Poland","Forward","Bayern Munich",9));
        players.add(new Player("De Bruyne",29,"Belgium","Midfielder","Manchester City",17));

        return players;
    }

    public List<Match> createMatches() {
        List<Match> matches = new ArrayList<>();

        matches.add(new Match("Barcelona","Real Madrid","2-1","La Liga"));
        matches.add(new Match("Bayern Munich","Dortmund","3-1","Bundesliga"));
        matches.add(new Match("Liverpool","Man City","1-1","Premier League"));

        return matches;
    }
}