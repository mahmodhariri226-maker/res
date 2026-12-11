package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        if (bottomNavigation != null) {
            bottomNavigation.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    showHomeFragment();
                    return true;
                } else if (id == R.id.nav_cart) {
                    showCartFragment();
                    return true;
                } else if (id == R.id.nav_booking) {
                    showBookingFragment(null);
                    return true;
                } else if (id == R.id.nav_profile) {
                    showProfileFragment();
                    return true;
                }
                return false;
            });
        }

        if (savedInstanceState == null) {
            showHomeFragment();
        }
    }

    public void showHomeFragment() {
        showFragment(new HomeFragment(), false);
    }

    public void showCartFragment() {
        showFragment(new CartFragment(), false);
    }

    public void showBookingFragment(Restaurant restaurant) {
        showFragment(TableBookingFragment.newInstance(restaurant), true);
    }

    public void showRestaurantDetailFragment(Restaurant restaurant) {
        showFragment(RestaurantDetailFragment.newInstance(restaurant), true);
    }

    public void showProfileFragment() {
        showFragment(new LoginFragment(), false);
    }

    public void goBack() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            showHomeFragment();
        }
    }

    public void showFragment(Fragment fragment, boolean addToBackStack) {
        var transaction = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment);
        
        if (addToBackStack) {
            transaction.addToBackStack(null);
        }
        transaction.commit();
    }

    public void showFragment(Fragment fragment) {
        showFragment(fragment, false);
    }
}
