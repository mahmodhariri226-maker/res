package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment implements NazarethRestaurantAdapter.OnRestaurantClickListener {

    private RecyclerView rvRestaurants;
    private EditText etSearch;
    private LinearLayout layoutAdminBar;
    private Button btnAddRestaurantAdmin;
    private NazarethRestaurantAdapter adapter;
    private final List<Restaurant> allRestaurants = new ArrayList<>();
    private final List<Restaurant> filteredList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvRestaurants = view.findViewById(R.id.rvNazarethRestaurants);
        etSearch = view.findViewById(R.id.etSearch);
        layoutAdminBar = view.findViewById(R.id.layoutAdminBar);
        btnAddRestaurantAdmin = view.findViewById(R.id.btnAddRestaurantAdmin);

        rvRestaurants.setLayoutManager(new LinearLayoutManager(getContext()));
        
        boolean isAdmin = AdminManager.isAdminLoggedIn(requireContext());
        if (isAdmin) {
            layoutAdminBar.setVisibility(View.VISIBLE);
            btnAddRestaurantAdmin.setOnClickListener(v -> {
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    activity.showFragment(new AddRestaurantFragment(), true);
                }
            });
        } else {
            layoutAdminBar.setVisibility(View.GONE);
        }

        loadData();

        adapter = new NazarethRestaurantAdapter(filteredList, this);
        rvRestaurants.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadData() {
        allRestaurants.clear();
        allRestaurants.addAll(NazarethData.getNazarethRestaurants());
        filteredList.clear();
        filteredList.addAll(allRestaurants);
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }

    private void filter(String text) {
        filteredList.clear();
        if (text.trim().isEmpty()) {
            filteredList.addAll(allRestaurants);
        } else {
            for (Restaurant r : allRestaurants) {
                if (r.getName().contains(text) || r.getType().contains(text) || r.getLocation().contains(text)) {
                    filteredList.add(r);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onBookTable(Restaurant restaurant) {
        MainActivity activity = (MainActivity) getActivity();
        if (activity != null) {
            activity.showBookingFragment(restaurant);
        }
    }

    @Override
    public void onViewMenu(Restaurant restaurant) {
        MainActivity activity = (MainActivity) getActivity();
        if (activity != null) {
            activity.showRestaurantDetailFragment(restaurant);
        }
    }

    @Override
    public void onDeleteRestaurant(Restaurant restaurant) {
        new AlertDialog.Builder(requireContext())
                .setTitle("حذف المطعم")
                .setMessage("هل أنت تأكد من حذفك لمطعم (" + restaurant.getName() + ") من التطبيق؟")
                .setPositiveButton("نعم، احذف", (dialog, which) -> {
                    NazarethData.deleteRestaurant(restaurant.getId());
                    FirebaseServices.getInstance().getDb()
                            .collection("restaurants").document(restaurant.getId())
                            .delete();
                    Toast.makeText(getContext(), "تم حذف المطعم بنجاح", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }
}
