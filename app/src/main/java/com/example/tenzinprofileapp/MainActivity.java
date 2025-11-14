package com.example.tenzinprofileapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAddress, etInput;
    Button btnSave, btnSubmit;
    ImageView profileImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        profileImage = findViewById(R.id.profileImage);
        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        btnSave = findViewById(R.id.btnSave);

        etInput = findViewById(R.id.etInput);
        btnSubmit = findViewById(R.id.btnSubmit);


        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String address = etAddress.getText().toString().trim();

                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(address)) {
                    Toast.makeText(MainActivity.this, "These fields are required", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Profile saved successfully!", Toast.LENGTH_SHORT).show();
                }
            }
        });


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputValue = etInput.getText().toString().trim();

                if (TextUtils.isEmpty(inputValue)) {
                    Toast.makeText(MainActivity.this, "Please enter your age", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Age entered: " + inputValue, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
