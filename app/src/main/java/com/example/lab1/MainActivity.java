package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView textFio, textGroup;
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textFio = findViewById(R.id.textFio);
        textGroup = findViewById(R.id.textGroup);
        Button hideTextButton = findViewById(R.id.hideTextButton);
        Button hideImageButton = findViewById(R.id.hideImageButton);
        imageView = findViewById(R.id.imageView);

        hideTextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (textFio.getVisibility() == View.VISIBLE) {
                    textFio.setVisibility(View.INVISIBLE);
                    textGroup.setVisibility(View.INVISIBLE);
                }
                else {
                    textFio.setVisibility(View.VISIBLE);
                    textGroup.setVisibility(View.VISIBLE);
                }
            }
        });

        hideImageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageView.getVisibility() == View.VISIBLE) {
                    imageView.setVisibility(View.INVISIBLE);
                }
                else {
                    imageView.setVisibility(View.VISIBLE);
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}