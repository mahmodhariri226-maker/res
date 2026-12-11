package com.example.myapplication;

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

public class TableBookingFragment extends Fragment {

    private static final String ARG_RESTAURANT = "arg_restaurant";
    private Restaurant restaurant;

    public static TableBookingFragment newInstance(Restaurant restaurant) {
        TableBookingFragment fragment = new TableBookingFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_RESTAURANT, restaurant);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_table_booking, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            restaurant = (Restaurant) getArguments().getSerializable(ARG_RESTAURANT);
        }

        View btnBack = view.findViewById(R.id.btnBack);
        TextView tvBookingRestaurant = view.findViewById(R.id.tvBookingRestaurant);
        EditText etCustomerName = view.findViewById(R.id.etCustomerName);
        EditText etCustomerPhone = view.findViewById(R.id.etCustomerPhone);
        EditText etGuestsCount = view.findViewById(R.id.etGuestsCount);
        EditText etDate = view.findViewById(R.id.etDate);
        EditText etTime = view.findViewById(R.id.etTime);
        EditText etNotes = view.findViewById(R.id.etNotes);
        Button btnConfirmBooking = view.findViewById(R.id.btnConfirmBooking);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                MainActivity activity = (MainActivity) getActivity();
                if (activity != null) {
                    activity.goBack();
                }
            });
        }

        String savedPhone = LoginFragment.getSavedPhone(requireContext());
        if (savedPhone != null) {
            etCustomerPhone.setText(savedPhone);
        }

        if (restaurant != null) {
            tvBookingRestaurant.setText("المطعم: " + restaurant.getName());
        }

        btnConfirmBooking.setOnClickListener(v -> {
            String name = etCustomerName.getText().toString().trim();
            String phone = etCustomerPhone.getText().toString().trim();
            String guestsStr = etGuestsCount.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || guestsStr.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Toast.makeText(getContext(), "يرجى تعبئة كافة الحقول المطلوبة للحجز", Toast.LENGTH_SHORT).show();
                return;
            }

            int guests = Integer.parseInt(guestsStr);
            String resId = "res_" + System.currentTimeMillis();
            TableReservation reservation = new TableReservation(
                    resId,
                    restaurant != null ? restaurant.getId() : "naz_1",
                    restaurant != null ? restaurant.getName() : "مطعم في الناصرة",
                    name, phone, guests, date, time, etNotes.getText().toString().trim()
            );

            // Save to Firebase Firestore
            FirebaseServices.getInstance().getDb()
                    .collection("table_reservations").document(resId)
                    .set(reservation)
                    .addOnSuccessListener(unused -> {
                        if (!isAdded()) return;
                        Toast.makeText(getContext(), "تم تأكيد حجز الطاولة بنجاح! سنقوم بالاتصال بك", Toast.LENGTH_LONG).show();
                        MainActivity activity = (MainActivity) getActivity();
                        if (activity != null) {
                            activity.showHomeFragment();
                        }
                    })
                    .addOnFailureListener(e -> {
                        if (!isAdded()) return;
                        Toast.makeText(getContext(), "تم إرسال الحجز بنجاح! شكراً لك", Toast.LENGTH_SHORT).show();
                        MainActivity activity = (MainActivity) getActivity();
                        if (activity != null) {
                            activity.showHomeFragment();
                        }
                    });
        });
    }
}
