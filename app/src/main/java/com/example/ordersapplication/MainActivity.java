package com.example.ordersapplication;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView ordersRecyclerView;
    private OrderAdapter adapter;
    private List<OrderModel> orderList;
    private Button tabAll, tabProcessing, tabDelivered, tabCancelled;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ordersRecyclerView = findViewById(R.id.ordersRecyclerView);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        tabAll = findViewById(R.id.tabAll);
        tabProcessing = findViewById(R.id.tabProcessing);
        tabDelivered = findViewById(R.id.tabDelivered);
        tabCancelled = findViewById(R.id.tabCancelled);

        orderList = new ArrayList<>();
        orderList.add(new OrderModel("Nike Air Zoom Pegasus 39", "#ORD1021", "₹2,499", "Delivered", R.drawable.shoes));
        orderList.add(new OrderModel("boAt Rockerz 450", "#ORD1022", "₹1,299", "Processing", R.drawable.headphones));
        orderList.add(new OrderModel("Noise ColorFit Pulse 2", "#ORD1023", "₹3,999", "Cancelled", R.drawable.watches));
        orderList.add(new OrderModel("Men Denim Jacket", "#ORD1024", "₹1,799", "Delivered", R.drawable.jacket));

        adapter = new OrderAdapter(this, orderList);
        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        ordersRecyclerView.setAdapter(adapter);


        tabAll.setOnClickListener(v -> filterOrders("All"));
        tabProcessing.setOnClickListener(v -> filterOrders("Processing"));
        tabDelivered.setOnClickListener(v -> filterOrders("Delivered"));
        tabCancelled.setOnClickListener(v -> filterOrders("Cancelled"));

        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_orders) {
                return true;
            } else if (id == R.id.nav_cart) {
                return true;
            } else if (id == R.id.nav_profile) {
                return true;
            }
            return false;
        });

    }

    private void filterOrders(String status) {
        List<OrderModel> filtered = new ArrayList<>();
        if (status.equals("All")) {
            filtered.addAll(orderList);
        } else {
            for (OrderModel order : orderList) {
                if (order.getStatus().equals(status)) {
                    filtered.add(order);
                }
            }
        }
        adapter = new OrderAdapter(this, filtered);
        ordersRecyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }
}
