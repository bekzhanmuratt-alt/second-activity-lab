package com.example.second_activity_lab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityTwo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_two);

        Button btnBack = findViewById(R.id.btnBack);
        TextView txtHello = findViewById(R.id.txtHello);

        btnBack.setOnClickListener(v -> finish());

        String name = getIntent().getStringExtra("name");

        if (name == null || name.isEmpty()) {
            name = "гость";
        }

        txtHello.setText("Привет, " + name + ", Добро пожаловать!");
    }
}