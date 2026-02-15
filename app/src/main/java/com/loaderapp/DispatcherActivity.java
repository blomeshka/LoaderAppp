package com.loaderapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class DispatcherActivity extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private OrderAdapter adapter;
    private DatabaseHelper dbHelper;
    private List<Order> orders;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dispatcher);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Диспетчер");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        dbHelper = new DatabaseHelper(this);
        orders = new ArrayList<>();
        
        recyclerView = findViewById(R.id.recyclerViewOrders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderAdapter(orders, false, null);
        recyclerView.setAdapter(adapter);
        
        MaterialButton btnCreateOrder = findViewById(R.id.btnCreateOrder);
        btnCreateOrder.setOnClickListener(v -> {
            Intent intent = new Intent(DispatcherActivity.this, CreateOrderActivity.class);
            startActivity(intent);
        });
        
        loadOrders();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }
    
    private void loadOrders() {
        orders = dbHelper.getAllOrders();
        adapter.updateOrders(orders);
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        } else if (item.getItemId() == R.id.action_logout) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
