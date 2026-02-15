package com.loaderapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class CreateOrderActivity extends AppCompatActivity {
    
    private TextInputEditText etAddress, etDateTime, etDescription, etPrice;
    private MaterialButton btnSubmit;
    private DatabaseHelper dbHelper;
    private NotificationHelper notificationHelper;
    
    private int year, month, day, hour, minute;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_order);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Создать заказ");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        dbHelper = new DatabaseHelper(this);
        notificationHelper = new NotificationHelper(this);
        
        etAddress = findViewById(R.id.etAddress);
        etDateTime = findViewById(R.id.etDateTime);
        etDescription = findViewById(R.id.etDescription);
        etPrice = findViewById(R.id.etPrice);
        btnSubmit = findViewById(R.id.btnSubmit);
        
        // Настройка выбора даты и времени
        etDateTime.setOnClickListener(v -> showDateTimePicker());
        
        btnSubmit.setOnClickListener(v -> createOrder());
    }
    
    private void showDateTimePicker() {
        Calendar calendar = Calendar.getInstance();
        year = calendar.get(Calendar.YEAR);
        month = calendar.get(Calendar.MONTH);
        day = calendar.get(Calendar.DAY_OF_MONTH);
        hour = calendar.get(Calendar.HOUR_OF_DAY);
        minute = calendar.get(Calendar.MINUTE);
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    year = selectedYear;
                    month = selectedMonth;
                    day = selectedDay;
                    
                    TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                            (timeView, selectedHour, selectedMinute) -> {
                                hour = selectedHour;
                                minute = selectedMinute;
                                
                                String dateTime = String.format(Locale.getDefault(),
                                        "%02d.%02d.%d %02d:%02d",
                                        day, month + 1, year, hour, minute);
                                etDateTime.setText(dateTime);
                            }, hour, minute, true);
                    timePickerDialog.show();
                }, year, month, day);
        
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }
    
    private void createOrder() {
        String address = etAddress.getText().toString().trim();
        String dateTime = etDateTime.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String price = etPrice.getText().toString().trim();
        
        if (address.isEmpty() || dateTime.isEmpty() || description.isEmpty() || price.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Order order = new Order(address, dateTime, description, price);
        boolean success = dbHelper.addOrder(order);
        
        if (success) {
            Toast.makeText(this, "Заказ создан!", Toast.LENGTH_SHORT).show();
            
            // Отправляем уведомление
            notificationHelper.sendOrderNotification(
                    "Новый заказ!",
                    "Адрес: " + address + " | " + price + " ₽/час"
            );
            
            finish();
        } else {
            Toast.makeText(this, "Ошибка при создании заказа", Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
