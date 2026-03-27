package com.example.soccerapp.ui.fragments;

import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import com.example.soccerapp.R;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.provider.DataProvider;
import com.example.soccerapp.repository.PlayerRepository;
import com.example.soccerapp.ui.adapters.PlayerAdapter;

import java.util.*;

public class PlayerFragment extends Fragment {

    private PlayerRepository repo;
    private PlayerAdapter adapter;
    private List<Player> displayList;

    private boolean isAscending = true; // 🔥 toggle sort

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_player, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        EditText searchBar = view.findViewById(R.id.searchBar);
        Button sortBtn = view.findViewById(R.id.sortBtn);
        Button filterBtn = view.findViewById(R.id.filterBtn);

        repo = new PlayerRepository();
        DataProvider provider = new DataProvider();

        repo.getAll().addAll(provider.createPlayers());
        displayList = new ArrayList<>(repo.getAll());

        adapter = new PlayerAdapter(displayList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        // 🔍 SEARCH (LIVE FILTER)
        searchBar.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            public void onTextChanged(CharSequence s,int start,int before,int count){}

            public void afterTextChanged(Editable s) {
                String query = s.toString().toLowerCase();

                List<Player> filtered = repo.filter(p ->
                        p.getName().toLowerCase().contains(query)
                );

                displayList.clear();
                displayList.addAll(filtered);
                adapter.updateList(displayList);
            }
        });

        // 🔥 SORT TOGGLE (A-Z / Z-A)
        sortBtn.setOnClickListener(v -> {

            if (isAscending) {
                Collections.sort(displayList, (a, b) ->
                        a.getName().compareTo(b.getName())
                );
                sortBtn.setText("Sort Z-A");
            } else {
                Collections.sort(displayList, (a, b) ->
                        b.getName().compareTo(a.getName())
                );
                sortBtn.setText("Sort A-Z");
            }

            isAscending = !isAscending;
            adapter.updateList(displayList);
        });

        // 🎯 FILTER USING SEARCH TEXT (FIXED)
        filterBtn.setOnClickListener(v -> {

            String query = searchBar.getText().toString().toLowerCase();

            List<Player> filtered = repo.filter(p ->
                    p.getTeam().toLowerCase().contains(query)
            );

            displayList.clear();
            displayList.addAll(filtered);
            adapter.updateList(displayList);
        });
    }
}