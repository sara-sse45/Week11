package com.example.soccerapp.repository;

import com.example.soccerapp.model.Match;
import java.util.List;

public class MatchRepository extends Repository<Match> {

    public List<Match> filterByLeague(String league) {
        return filter(m -> m.getLeague().equalsIgnoreCase(league));
    }
}