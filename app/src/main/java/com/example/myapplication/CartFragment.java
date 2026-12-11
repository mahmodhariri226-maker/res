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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartFragment extends Fragment {

    private TextView tvTotalAmount;
    private CartAdapter adapter;
    private List<CartItem> items;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cart, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView rvCartItems = view.findViewById(R.id.rvCartItems);
        tvTotalAmount = view.findViewById(R.id.tvTotalAmount);
        EditText etDeliveryAddress = view.findViewById(R.id.etDeliveryAddress);
        Button btnCheckout = view.findViewById(R.id.btnCheckout);

        items = CartManager.getCartItems();
        rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CartAdapter(items);
        rvCartItems.setAdapter(adapter);

        updateTotal();

        btnCheckout.setOnClickListener(v -> {
            if (items.isEmpty()) {
                Toast.makeText(getContext(), "سلة الطلبات فارغة! أضف بعض الوجبات أولاً", Toast.LENGTH_SHORT).show();
                return;
            }

            String address = etDeliveryAddress.getText().toString().trim();
            if (address.isEmpty()) {
                Toast.makeText(getContext(), "يرجى تحديد عنوان التوصيل بالناصرة", Toast.LENGTH_SHORT).show();
                return;
            }

            CartManager.clearCart();
            adapter.notifyDataSetChanged();
            updateTotal();

            Toast.makeText(getContext(), "تم إرسال الطلب بنجاح! سيتم التوصيل إلى: " + address, Toast.LENGTH_LONG).show();
            
            MainActivity activity = (MainActivity) getActivity();
            if (activity != null) {
                activity.showHomeFragment();
            }
        });
    }

    private void updateTotal() {
        if (tvTotalAmount != null) {
            tvTotalAmount.setText(CartManager.getTotalAmount() + " ₪");
        }
    }
}
