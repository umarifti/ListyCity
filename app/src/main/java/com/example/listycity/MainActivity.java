package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    Button addButton, deleteButton, confirmButton;
    EditText cityEditText;
    LinearLayout bottomBar;

    int selectedIndex = -1;  // -1 means city is selected

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList      = findViewById(R.id.listView);
        addButton     = findViewById(R.id.addButton);
        deleteButton  = findViewById(R.id.deleteButton);
        confirmButton = findViewById(R.id.confirmButton);
        cityEditText  = findViewById(R.id.cityEditText);
        bottomBar     = findViewById(R.id.bottomBar);

        String[] cities = {"Sargodha", "Lahore", "Faisalabad", "Multan",
                "Gujranwala", "Rawalpindi", "Hyderabad",
                "Islamabad", "Peshawar", "Quetta"};
        dataList = new ArrayList<>(Arrays.asList(cities));
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;

            Toast.makeText(this,
                    "Selected: " + dataList.get(position),
                    Toast.LENGTH_SHORT).show();
        });

        addButton.setOnClickListener(v -> {
            bottomBar.setVisibility(View.VISIBLE);
            cityEditText.setText("");
            cityEditText.requestFocus();
        });

        confirmButton.setOnClickListener(v -> {
            String newCity = cityEditText.getText().toString().trim();
            if (newCity.isEmpty()) {
                Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();
            cityEditText.setText("");
            bottomBar.setVisibility(View.GONE);
        });

        deleteButton.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Tap a city to select it", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.remove(selectedIndex);
            cityAdapter.notifyDataSetChanged();
            selectedIndex = -1; // reset selection
        });
    }
}