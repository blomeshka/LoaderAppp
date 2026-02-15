package com.loaderapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        MaterialButton btnDispatcher = findViewById(R.id.btnDispatcher);
        MaterialButton btnLoader = findViewById(R.id.btnLoader);
        
        btnDispatcher.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DispatcherActivity.class);
            startActivity(intent);
        });
        
        btnLoader.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoaderActivity.class);
            startActivity(intent);
        });
    }
}
