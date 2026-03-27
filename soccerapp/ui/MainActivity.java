package com.example.soccerapp.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.soccerapp.R;
import com.example.soccerapp.ui.fragments.MatchFragment;
import com.example.soccerapp.ui.fragments.PlayerFragment;
import com.example.soccerapp.ui.fragments.TeamFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private final String[] titles = {"Players", "Teams", "Matches"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        viewPager.setAdapter(new ViewPagerAdapter());

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(titles[position])
        ).attach();
    }

    // ✅ ADAPTER CLASS
    private class ViewPagerAdapter extends FragmentStateAdapter {

        public ViewPagerAdapter() {
            super(MainActivity.this);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {

            switch (position) {
                case 0:
                    return new PlayerFragment();
                case 1:
                    return new TeamFragment();
                case 2:
                    return new MatchFragment();
                default:
                    return new PlayerFragment(); // ✅ FIXED (no duplicate)
            }
        }

        @Override
        public int getItemCount() {
            return titles.length;
        }
    }
}