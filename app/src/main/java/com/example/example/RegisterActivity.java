package com.example.example;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.example.R;
import com.example.example.Student;
import com.google.gson.Gson;

public class RegisterActivity extends AppCompatActivity {
    Spinner spCareer;
    EditText etName, etId, etEmail, etPass;
    Button btnCreate;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);

        spCareer = findViewById(R.id.spCareer);
        etName = findViewById(R.id.etName);
        etId = findViewById(R.id.etRegId);
        etEmail = findViewById(R.id.etRegEmail);
        etPass = findViewById(R.id.etRegPassword);
        btnCreate = findViewById(R.id.btnCreate);

        String[] careers = {"Select career", "IDGS", "LI", "DDA", "MMF", "MA", "CDIA", "TIDSM", "DNAM"};
        spCareer.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, careers));

        btnCreate.setOnClickListener(v -> {
            String c = spCareer.getSelectedItem().toString();
            String n = etName.getText().toString().trim();
            String id = etId.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String p = etPass.getText().toString();

            if (c.equals("Select career") || TextUtils.isEmpty(n)
                    || TextUtils.isEmpty(id) || TextUtils.isEmpty(email)
                    || TextUtils.isEmpty(p)) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!id.matches("\\d{4,8}")) {
                Toast.makeText(this, "ID must be 4-8 digits", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Enter a valid email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (p.length() < 8) {
                Toast.makeText(this, "Password >=8 chars", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("users", Context.MODE_PRIVATE);

            if (prefs.contains(id)) {
                Toast.makeText(this, "ID already registered", Toast.LENGTH_SHORT).show();
                return;
            }

            Student st = new Student(id, n, c, email, p);
            Gson gson = new Gson();
            String json = gson.toJson(st);

            prefs.edit().putString(id, json).apply();

            Toast.makeText(this, "Account created successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
