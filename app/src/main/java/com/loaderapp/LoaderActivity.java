package com.loaderapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class LoaderActivity extends AppCompatActivity implements OrderAdapter.OnOrderClickListener {
    
    private RecyclerView recyclerView;
    private TextView tvNoOrders;
    private OrderAdapter adapter;
    private DatabaseHelper dbHelper;
    private List<Order> orders;
    private static final int NOTIFICATION_PERMISSION_CODE = 100;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loader);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Грузчик");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        dbHelper = new DatabaseHelper(this);
        orders = new ArrayList<>();
        
        recyclerView = findViewById(R.id.recyclerViewOrders);
        tvNoOrders = findViewById(R.id.tvNoOrders);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderAdapter(orders, true, this);
        recyclerView.setAdapter(adapter);
        
        // Запрос разрешения на уведомления для Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE);
            }
        }
        
        loadOrders();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }
    
    private void loadOrders() {
        orders = dbHelper.getAvailableOrders();
        adapter.updateOrders(orders);
        
        if (orders.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            tvNoOrders.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            tvNoOrders.setVisibility(View.GONE);
        }
    }
    
    @Override
    public void onTakeOrderClick(Order order) {
        // Показываем диалог для ввода имени
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Введите ваше имя");
        
        final EditText input = new EditText(this);
        input.setHint("Ваше имя");
        builder.setView(input);
        
        builder.setPositiveButton("Взять заказ", (dialog, which) -> {
            String loaderName = input.getText().toString().trim();
            if (!loaderName.isEmpty()) {
                boolean success = dbHelper.takeOrder(order.getId(), loaderName);
                if (success) {
                    Toast.makeText(this, "Заказ взят!", Toast.LENGTH_SHORT).show();
                    loadOrders();
                } else {
                    Toast.makeText(this, "Ошибка", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Введите имя", Toast.LENGTH_SHORT).show();
            }
        });
        
        builder.setNegativeButton("Отмена", (dialog, which) -> dialog.cancel());
        builder.show();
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
