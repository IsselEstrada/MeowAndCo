package com.example.example;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.example.R;
import com.example.example.ShoppingCart;
import com.example.example.Student;
import com.google.gson.Gson;

public class LoginActivity extends AppCompatActivity {

    EditText etId, etPass;
    Button btnLogin;
    TextView tvCreate;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_login);

        ShoppingCart.init(this);

        etId = findViewById(R.id.etId);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvCreate = findViewById(R.id.tvCreateAccount);

        btnLogin.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String pass = etPass.getText().toString();

            if (TextUtils.isEmpty(id) || TextUtils.isEmpty(pass)) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("users", Context.MODE_PRIVATE);
            if (!prefs.contains(id)) {
                Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
                return;
            }

            Gson gson = new Gson();
            String json = prefs.getString(id, null);
            Student st = gson.fromJson(json, Student.class);

            if (!st.getPassword().equals(pass)) {
                Toast.makeText(this, "Invalid password", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(this, MenuActivity.class);
            i.putExtra("studentName", st.getName());
            startActivity(i);
            finish();
        });

        tvCreate.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}
