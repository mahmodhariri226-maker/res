package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LoginFragment extends Fragment {

    private EditText etPhoneNumber, etOtpCode;
    private Button btnLogin, btnAdminLogin;
    private TextView tvLoginStatus;
    private boolean isOtpSent = false;

    public static String getSavedPhone(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE);
        return prefs.getString("phone", null);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etPhoneNumber = view.findViewById(R.id.etPhoneNumber);
        etOtpCode = view.findViewById(R.id.etOtpCode);
        btnLogin = view.findViewById(R.id.btnLogin);
        btnAdminLogin = view.findViewById(R.id.btnAdminLogin);
        tvLoginStatus = view.findViewById(R.id.tvLoginStatus);

        String currentPhone = getSavedPhone(requireContext());
        if (currentPhone != null) {
            boolean isAdmin = AdminManager.isAdminLoggedIn(requireContext());
            tvLoginStatus.setText(isAdmin ? "مسجل الدخول حالياً كأدمن (0501234567)" : "مسجل الدخول حالياً برقم: " + currentPhone);
            etPhoneNumber.setText(currentPhone);
        }

        btnAdminLogin.setOnClickListener(v -> {
            SharedPreferences prefs = requireContext().getSharedPreferences("user_session", Context.MODE_PRIVATE);
            prefs.edit().putString("phone", "0501234567").apply();
            Toast.makeText(getContext(), "تم تسجيل الدخول كمسؤول النظام (أدمن)! 🔑", Toast.LENGTH_SHORT).show();
            
            MainActivity activity = (MainActivity) getActivity();
            if (activity != null) {
                activity.showHomeFragment();
            }
        });

        btnLogin.setOnClickListener(v -> {
            if (!isOtpSent) {
                String phone = etPhoneNumber.getText().toString().trim();
                if (phone.length() < 9) {
                    Toast.makeText(getContext(), "يرجى إدخال رقم هاتف صحيح", Toast.LENGTH_SHORT).show();
                    return;
                }
                isOtpSent = true;
                etOtpCode.setVisibility(View.VISIBLE);
                btnLogin.setText("تأكيد الرمز ورقم الهاتف ✅");
                tvLoginStatus.setText("تم إرسال الرمز التجريبي (1234) إلى " + phone);
                Toast.makeText(getContext(), "رمز التحقق هو 1234", Toast.LENGTH_LONG).show();
            } else {
                String code = etOtpCode.getText().toString().trim();
                if (code.equals("1234") || code.length() >= 4) {
                    String phone = etPhoneNumber.getText().toString().trim();
                    SharedPreferences prefs = requireContext().getSharedPreferences("user_session", Context.MODE_PRIVATE);
                    prefs.edit().putString("phone", phone).apply();

                    Toast.makeText(getContext(), "تم تسجيل الدخول بنجاح! مرحباً بك في الناصرة", Toast.LENGTH_SHORT).show();
                    
                    MainActivity activity = (MainActivity) getActivity();
                    if (activity != null) {
                        activity.showHomeFragment();
                    }
                } else {
                    Toast.makeText(getContext(), "رمز التحقق غير صحيح! استخدم 1234", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
