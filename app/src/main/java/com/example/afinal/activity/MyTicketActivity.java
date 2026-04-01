package com.example.afinal.activity;

import android.content.SharedPreferences;
import android.os.Bundle;

import com.example.afinal.DatabaseManager;
import com.example.afinal.R;
import com.example.afinal.adapter.MyticketAdapter;
import com.example.afinal.model.User;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MyTicketActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_ticket);

        recyclerView = findViewById(R.id.recycler_ticket);

        SharedPreferences pref = getSharedPreferences("USER_FILE",MODE_PRIVATE);
        String username = pref.getString("username", null);


        DatabaseManager db = new DatabaseManager(this);
        User user = db.getUserByUserName(username);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(
                new MyticketAdapter(this,db.getBookedCinema(user.getId_user()))
        );
    }
}