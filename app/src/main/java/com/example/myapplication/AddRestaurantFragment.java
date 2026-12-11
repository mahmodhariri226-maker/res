package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.storage.StorageReference;

public class AddRestaurantFragment extends Fragment {
    private EditText etName, etType, etDescription, etLocation;
    private ImageView ivLogo;
    private Button btnAdd;

    private Uri selectedImageUri;
    private FirebaseServices fbs;

    private final ActivityResultLauncher<String> pickImage =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    ivLogo.setImageURI(uri);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_restaurant, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        fbs = FirebaseServices.getInstance();

        etName = view.findViewById(R.id.etName);
        etType = view.findViewById(R.id.etType);
        etDescription = view.findViewById(R.id.etDescription);
        etLocation = view.findViewById(R.id.etLocation);
        ivLogo = view.findViewById(R.id.ivLogo);
        btnAdd = view.findViewById(R.id.btnAdd);

        ivLogo.setOnClickListener(v -> pickImage.launch("image/*"));
        btnAdd.setOnClickListener(v -> addRestaurant());
    }

    private void addRestaurant() {
        String name = etName.getText().toString().trim();
        String type = etType.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String location = etLocation.getText().toString().trim();

        if (name.isEmpty() || type.isEmpty() || location.isEmpty()) {
            Toast.makeText(getContext(), "يرجى كتابة الاسم والنوع والموقع للتحقق",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        btnAdd.setEnabled(false);

        String id = "naz_" + System.currentTimeMillis();
        String logoUrl = selectedImageUri != null ? selectedImageUri.toString() : "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600";

        if (selectedImageUri != null) {
            DocumentReference doc = fbs.getDb().collection("restaurants").document(id);
            StorageReference logoRef = fbs.getStorage().getReference().child("logos/" + id + ".jpg");

            logoRef.putFile(selectedImageUri)
                    .addOnSuccessListener(snapshot -> logoRef.getDownloadUrl()
                            .addOnSuccessListener(uri -> saveRestaurant(id, name, type, description, location, uri.toString()))
                            .addOnFailureListener(e -> saveRestaurant(id, name, type, description, location, logoUrl)))
                    .addOnFailureListener(e -> saveRestaurant(id, name, type, description, location, logoUrl));
        } else {
            saveRestaurant(id, name, type, description, location, logoUrl);
        }
    }

    private void saveRestaurant(String id, String name, String type,
                                String description, String location, String logoUrl) {
        Restaurant restaurant = new Restaurant(id, name, type, description, location, logoUrl, 4.8, "04-655-0000");

        NazarethData.addRestaurant(restaurant);

        fbs.getDb().collection("restaurants").document(id)
                .set(restaurant)
                .addOnSuccessListener(unused -> finishAdd())
                .addOnFailureListener(e -> finishAdd());
    }

    private void finishAdd() {
        if (!isAdded()) return;
        Toast.makeText(getContext(), "تمت إضافة المطعم بنجاح! 🎉", Toast.LENGTH_SHORT).show();
        MainActivity activity = (MainActivity) getActivity();
        if (activity != null) {
            activity.showHomeFragment();
        }
    }
}
