package com.apps.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Counter extends AppCompatActivity {
    TextView count;
    Button inc_btn;
    Button dec_btn;
    Button clear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_counter);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inc_btn = findViewById(R.id.inc_btn);
        dec_btn = findViewById(R.id.dec_btn);
        clear = findViewById(R.id.clear_btn);
        count = findViewById(R.id.count);

        inc_btn.setOnClickListener(v -> {
            int currentcount = Integer.parseInt(count.getText().toString());
            count.setText(String.valueOf(currentcount + 1));
        });

        dec_btn.setOnClickListener(v -> {
         int currentcount = Integer.parseInt(count.getText().toString());
         if (currentcount > 0) {
             count.setText(String.valueOf(currentcount - 1));
         }
        });
        clear.setOnClickListener(v -> {
            count.setText("0");
        });
    }
}