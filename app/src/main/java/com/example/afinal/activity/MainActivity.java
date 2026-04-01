package com.example.afinal.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.afinal.DatabaseManager;
import com.example.afinal.adapter.MovieAdapter;
import com.example.afinal.R;
import com.example.afinal.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    DatabaseManager dbManager;
    TextView tvUser;
    TextView btnCinema;

    Button btnLogin, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbManager = new DatabaseManager(this);
        dbManager.getWritableDatabase();


        setupSection(R.id.section_popular, "Funny", dbManager.getMoviesByGenre(1));
        setupSection(R.id.section_trending, "Horror", dbManager.getMoviesByGenre(2));
        setupSection(R.id.section_watch_again, "Love", dbManager.getMoviesByGenre(3));

        btnCinema = findViewById(R.id.btn_cinema);

        btnCinema.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, CinemaActivity.class);
            startActivity(intent);

        });

        btnLogin = findViewById(R.id.btn_login);

        btnLogin.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);

        });

        Button btnTicket = findViewById(R.id.btn_my_ticket);

        btnTicket.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, MyTicketActivity.class);
            startActivity(intent);

        });

        btnLogout = findViewById(R.id.btn_logout);

        btnLogout.setOnClickListener(v -> {
            SharedPreferences pref = getSharedPreferences("USER_FILE", MODE_PRIVATE);
            pref.edit().clear().apply();

            btnLogin.setVisibility(View.VISIBLE);
            btnLogout.setVisibility(View.GONE);
            tvUser = findViewById(R.id.tv_user);
//            tvUser.setText("");
        });

        SharedPreferences pref = getSharedPreferences("USER_FILE", MODE_PRIVATE);
        String username = pref.getString("username", null);
        if (username != null) {
            tvUser = findViewById(R.id.tv_user);
            btnLogin.setVisibility(View.GONE);
//            tvUser.setText(username);
        } else {
            btnLogout.setVisibility(View.GONE);
            btnTicket.setVisibility(View.GONE);
        }


    }

    private void setupSection(int sectionId, String title, List<Movie> movies) {

        View sectionView = findViewById(sectionId);

        TextView tvTitle = sectionView.findViewById(R.id.tv_section_title);
        RecyclerView recyclerView = sectionView.findViewById(R.id.rv_movies);

        tvTitle.setText(title);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        recyclerView.setAdapter(new MovieAdapter(this, movies));
    }
}