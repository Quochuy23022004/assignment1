package com.example.afinal.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.afinal.DatabaseManager;
import com.example.afinal.R;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.afinal.activity.LoginActivity;
import com.example.afinal.model.Cinema;
import com.example.afinal.model.User;

import java.util.List;

public class MyticketAdapter extends RecyclerView.Adapter<MyticketAdapter.MyticketViewHolder> {

    Context context;
    List<Cinema> list;

    public MyticketAdapter(Context context, List<Cinema> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public MyticketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_myticket, parent, false);

        return new MyticketViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyticketViewHolder holder, int position) {

        Cinema cinema = list.get(position);

        holder.tvName.setText(cinema.getName());
        holder.tvLocation.setText(cinema.getLocation());
        holder.tvPhone.setText(cinema.getPhone());

        int imgId = context.getResources().getIdentifier(
                cinema.getImage(),
                "drawable",
                context.getPackageName()
        );

        holder.imgCinema.setImageResource(imgId);

        holder.btnCancel.setOnClickListener(v -> {

            SharedPreferences pref = context.getSharedPreferences("USER_FILE", Context.MODE_PRIVATE);

            String username = pref.getString("username", null);
            if (username == null) {
                Intent intent = new Intent(context, LoginActivity.class);
                context.startActivity(intent);

                Toast.makeText(context, "Please login first!", Toast.LENGTH_SHORT).show();

                return;
            }

            DatabaseManager db = new DatabaseManager(context);
            User user = db.getUserByUserName(username);
            db.deleteBooking(cinema.getId(),user.getId_user());
            list.clear();
            list.addAll(db.getBookedCinema(user.getId_user()));
            notifyDataSetChanged();
            Toast.makeText(context, "Cancel ticket successfully!", Toast.LENGTH_SHORT).show();

        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyticketViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCinema;
        TextView tvName, tvLocation, tvPhone;
        Button btnCancel;

        public MyticketViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCinema = itemView.findViewById(R.id.img_cinema);
            tvName = itemView.findViewById(R.id.tv_name);
            tvLocation = itemView.findViewById(R.id.tv_location);
            tvPhone = itemView.findViewById(R.id.tv_phone);
            btnCancel = itemView.findViewById(R.id.btn_cancel);
        }
    }
}