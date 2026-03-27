package com.example.soccerapp.ui.fragments;

import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import com.example.soccerapp.R;
import com.example.soccerapp.model.Match;
import com.example.soccerapp.provider.DataProvider;
import com.example.soccerapp.repository.MatchRepository;
import com.example.soccerapp.ui.adapters.MatchAdapter;

import java.util.*;

public class MatchFragment extends Fragment {

    private MatchRepository repo;
    private MatchAdapter adapter;
    private List<Match> displayList;

    private boolean isAscending = true;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_match, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        EditText searchBar = view.findViewById(R.id.searchBar);
        Button sortBtn = view.findViewById(R.id.sortBtn);
        Button filterBtn = view.findViewById(R.id.filterBtn);

        repo = new MatchRepository();
        DataProvider provider = new DataProvider();

        repo.getAll().addAll(provider.createMatches());
        displayList = new ArrayList<>(repo.getAll());

        adapter = new MatchAdapter(displayList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        // 🔍 SEARCH
        searchBar.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            public void onTextChanged(CharSequence s,int start,int before,int count){}

            public void afterTextChanged(Editable s) {
                String query = s.toString().toLowerCase();

                List<Match> filtered = repo.filter(m ->
                        m.getName().toLowerCase().contains(query)
                );

                displayList.clear();
                displayList.addAll(filtered);
                adapter.updateList(displayList);
            }
        });

        // 🔥 SORT TOGGLE
        sortBtn.setOnClickListener(v -> {

            if (isAscending) {
                Collections.sort(displayList, (a, b) ->
                        a.getLeague().compareTo(b.getLeague())
                );
                sortBtn.setText("Sort Z-A");
            } else {
                Collections.sort(displayList, (a, b) ->
                        b.getLeague().compareTo(a.getLeague())
                );
                sortBtn.setText("Sort A-Z");
            }

            isAscending = !isAscending;
            adapter.updateList(displayList);
        });

        // 🎯 FILTER USING SEARCH TEXT (FIXED)
        filterBtn.setOnClickListener(v -> {

            String query = searchBar.getText().toString().toLowerCase();

            List<Match> filtered = repo.filter(m ->
                    m.getLeague().toLowerCase().contains(query)
            );

            displayList.clear();
            displayList.addAll(filtered);
            adapter.updateList(displayList);
        });
    }
}