package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Click1(View view) {
        Toast.makeText(MainActivity3.this, "Неправильно!",  Toast.LENGTH_SHORT).show();
        view.setBackgroundColor(Color.RED);;
    }

    public void Click2(View view) {
        Toast.makeText(MainActivity3.this, "Неправильно!",  Toast.LENGTH_SHORT).show();
        view.setBackgroundColor(Color.RED);;
    }

    public void Click3(View view) {
        Toast.makeText(MainActivity3.this, "Правильно!",Toast.LENGTH_SHORT).show();
        view.setBackgroundColor(Color.GREEN);

        Intent intent = new Intent(MainActivity3.this, MainActivity7.class);
        startActivity(intent);
    }

    public void Click4(View view) {
        Toast.makeText(MainActivity3.this, "Неправильно!",  Toast.LENGTH_SHORT).show();
        view.setBackgroundColor(Color.RED);;
    }
}
