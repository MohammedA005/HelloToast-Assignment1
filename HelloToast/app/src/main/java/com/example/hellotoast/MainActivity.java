package com.example.hellotoast;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void showToast(View view) {
        Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show();
    }

    public void showCount(View view) {
        TextView showCountTextView = findViewById(R.id.show_count);
        Button zeroButton = findViewById(R.id.button_zero);
        Button countButton = findViewById(R.id.button_count);

        count++;
        showCountTextView.setText(String.valueOf(count));

        if (count % 2 == 0) {
            countButton.setBackgroundTintList(ColorStateList.valueOf(Color.BLUE));
        } else {
            countButton.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
        }

        zeroButton.setBackgroundTintList(ColorStateList.valueOf(Color.rgb(255,165,0)));
    }

    public void showZero(View view) {
        TextView showCountTextView = findViewById(R.id.show_count);
        Button zeroButton = findViewById(R.id.button_zero);

        count = 0;
        showCountTextView.setText(String.valueOf(count));

        zeroButton.setBackgroundTintList(ColorStateList.valueOf(Color.GRAY));
    }
}