package com.example.cp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText username, email, password, dob;
    Button signup;
    TextView alreadyhaveanaccount;
    DatabaseHandler db;
    String[] messages = new String[]{"Missing Data in Fields", "Account Already Exists", "Account Created Successfully"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        dob = findViewById(R.id.dob);

        signup = findViewById(R.id.signup);
        alreadyhaveanaccount = findViewById(R.id.alreadyhaveaccount);
        db = new DatabaseHandler(getApplicationContext());

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String USERNAME = username.getText().toString();
                String EMAIL = email.getText().toString();
                String PASSWORD = password.getText().toString();
                String DOB = dob.getText().toString();

                if(USERNAME.isEmpty() || EMAIL.isEmpty() || PASSWORD.isEmpty() || DOB.isEmpty()) {
                    Toast.makeText(getApplicationContext(), messages[0], Toast.LENGTH_SHORT).show();
                    return;
                }
                if (db.AddUser(USERNAME, EMAIL, PASSWORD, DOB))
                    Toast.makeText(getApplicationContext(), messages[2], Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(getApplicationContext(), messages[1], Toast.LENGTH_SHORT).show();
            }
        });

        alreadyhaveanaccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, Login.class);
                startActivity(i);
            }
        });
    }
}