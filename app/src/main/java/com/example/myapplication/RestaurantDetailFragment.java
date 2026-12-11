package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RestaurantDetailFragment extends Fragment implements FoodAdapter.OnFoodAddToCartListener {

    private static final String ARG_RESTAURANT = "arg_restaurant";
    private Restaurant restaurant;

    public static RestaurantDetailFragment newInstance(Restaurant restaurant) {
        RestaurantDetailFragment fragment = new RestaurantDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_RESTAURANT, restaurant);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_restaurant_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            restaurant = (Restaurant) getArguments().getSerializable(ARG_RESTAURANT);
        }

        TextView btnBack = view.findViewById(R.id.btnBack);
        TextView tvDetailName = view.findViewById(R.id.tvDetailName);
        TextView tvDetailType = view.findViewById(R.id.tvDetailType);
        TextView tvDetailLocation = view.findViewById(R.id.tvDetailLocation);
        Button btnDetailBookTable = view.findViewById(R.id.btnDetailBookTable);
        RecyclerView rvFoodMenu = view.findViewById(R.id.rvFoodMenu);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    activity.goBack();
                }
            });
        }

        if (restaurant != null) {
            tvDetailName.setText(restaurant.getName());
            tvDetailType.setText(restaurant.getType());
            tvDetailLocation.setText(restaurant.getLocation());

            btnDetailBookTable.setOnClickListener(v -> {
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    activity.showBookingFragment(restaurant);
                }
            });

            rvFoodMenu.setLayoutManager(new LinearLayoutManager(getContext()));
            List<FoodItem> menu = NazarethData.getMenuForRestaurant(restaurant.getId());
            FoodAdapter adapter = new FoodAdapter(menu, this);
            rvFoodMenu.setAdapter(adapter);
        }
    }

    @Override
    public void onAddToCart(FoodItem foodItem) {
        CartManager.addToCart(foodItem);
        Toast.makeText(getContext(), "تمت إضافة " + foodItem.getName() + " إلى السلة 🛒", Toast.LENGTH_SHORT).show();
    }
}
