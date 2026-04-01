package com.example.afinal.activity;

import android.os.Bundle;
import com.example.afinal.R;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.afinal.DatabaseManager;
import com.example.afinal.adapter.CinemaAdapter;

public class CinemaActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DatabaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cinema);

        recyclerView = findViewById(R.id.recycler_cinema);

        dbManager = new DatabaseManager(this);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false)
        );

        recyclerView.setAdapter(
                new CinemaAdapter(this,dbManager.getAllCinema())
        );
    }
}