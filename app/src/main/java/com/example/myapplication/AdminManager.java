package com.example.myapplication;

import android.content.Context;

public class AdminManager {

    public static boolean isAdminLoggedIn(Context context) {
        String phone = LoginFragment.getSavedPhone(context);
        if (phone == null) return false;
        return phone.equals("0501234567") || phone.equals("0500000000") || phone.endsWith("0000") || phone.equalsIgnoreCase("admin");
    }
}
