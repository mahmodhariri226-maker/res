package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class NazarethRestaurantAdapter extends RecyclerView.Adapter<NazarethRestaurantAdapter.ViewHolder> {

    public interface OnRestaurantClickListener {
        void onBookTable(Restaurant restaurant);
        void onViewMenu(Restaurant restaurant);
        void onDeleteRestaurant(Restaurant restaurant);
    }

    private final List<Restaurant> restaurants;
    private final OnRestaurantClickListener listener;

    public NazarethRestaurantAdapter(List<Restaurant> restaurants, OnRestaurantClickListener listener) {
        this.restaurants = restaurants;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nazareth_restaurant, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Restaurant restaurant = restaurants.get(position);

        holder.tvName.setText(restaurant.getName());
        holder.tvType.setText(restaurant.getType());
        holder.tvLocation.setText(restaurant.getLocation());
        holder.tvDescription.setText(restaurant.getDescription());
        holder.tvRating.setText("★ " + restaurant.getRating());

        boolean isAdmin = AdminManager.isAdminLoggedIn(holder.itemView.getContext());
        if (isAdmin) {
            holder.btnDeleteRestaurant.setVisibility(View.VISIBLE);
            holder.btnDeleteRestaurant.setOnClickListener(v -> listener.onDeleteRestaurant(restaurant));
        } else {
            holder.btnDeleteRestaurant.setVisibility(View.GONE);
        }

        Glide.with(holder.itemView.getContext())
                .load(restaurant.getLogoUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.ivLogo);

        holder.btnBookTable.setOnClickListener(v -> listener.onBookTable(restaurant));
        holder.btnViewMenu.setOnClickListener(v -> listener.onViewMenu(restaurant));
    }

    @Override
    public int getItemCount() {
        return restaurants.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivLogo;
        TextView tvName, tvType, tvLocation, tvDescription, tvRating;
        Button btnBookTable, btnViewMenu, btnDeleteRestaurant;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvName = itemView.findViewById(R.id.tvName);
            tvType = itemView.findViewById(R.id.tvType);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvRating = itemView.findViewById(R.id.tvRating);
            btnBookTable = itemView.findViewById(R.id.btnBookTable);
            btnViewMenu = itemView.findViewById(R.id.btnViewMenu);
            btnDeleteRestaurant = itemView.findViewById(R.id.btnDeleteRestaurant);
        }
    }
}
