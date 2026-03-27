package com.example.soccerapp.ui.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.iterator.TeamIterator;
import com.example.soccerapp.model.Team;
import com.example.soccerapp.provider.DataProvider;
import com.example.soccerapp.repository.TeamRepository;
import com.example.soccerapp.ui.adapters.TeamAdapter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TeamFragment extends Fragment {

    private TeamRepository repo;
    private TeamAdapter adapter;
    private List<Team> displayList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_team, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        EditText searchBar = view.findViewById(R.id.searchBar);
        Button sortBtn = view.findViewById(R.id.sortBtn);
        Button filterBtn = view.findViewById(R.id.filterBtn);

        repo = new TeamRepository();
        DataProvider provider = new DataProvider();

        repo.getAll().addAll(provider.createTeams());

        displayList = new ArrayList<>(repo.getAll());

        // 🔁 ITERATOR
        TeamIterator iterator = new TeamIterator(displayList);
        while (iterator.hasNext()) {
            System.out.println(iterator.next().getName());
        }

        adapter = new TeamAdapter(displayList);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        // 🔍 SEARCH
        searchBar.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            public void afterTextChanged(Editable s) {
                String query = s.toString().toLowerCase();

                List<Team> filtered = repo.filter(t ->
                        t.getName().toLowerCase().contains(query)
                );

                displayList.clear();
                displayList.addAll(filtered);

                adapter.updateList(displayList);
            }
        });

        // 🔥 SORT
        sortBtn.setOnClickListener(v -> {
            Collections.sort(displayList, (a, b) ->
                    a.getName().compareTo(b.getName())
            );
            adapter.updateList(displayList);
        });

        // 🎯 FILTER USING SEARCH TEXT
        filterBtn.setOnClickListener(v -> {

            String query = searchBar.getText().toString().toLowerCase();

            List<Team> filtered = repo.filter(t ->
                    t.getLeague().toLowerCase().contains(query)
            );

            displayList.clear();
            displayList.addAll(filtered);

            adapter.updateList(displayList);
        });
    }
}