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

public class Login extends AppCompatActivity {
    EditText username, password;
    Button signin;
    TextView[] Go = new TextView[2];
    DatabaseHandler db;
    String[] messages = new String[]{"Missing Fields!", "Welcome Back! ", "Invalid Credentials"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);

        signin = findViewById(R.id.signin);

        Go[0] = findViewById(R.id.deleteaccount);
        Go[1] = findViewById(R.id.resetpassword);

        db = new DatabaseHandler(getApplicationContext());

        signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String USERNAME = username.getText().toString();
                String PASSWORD = password.getText().toString();

                if (USERNAME.isEmpty() || PASSWORD.isEmpty()) {
                    Toast.makeText(getApplicationContext(), messages[0] + USERNAME, Toast.LENGTH_SHORT).show();
                    return;
                }
                if (db.VerifyUser(USERNAME, PASSWORD))
                    Toast.makeText(getApplicationContext(), messages[1] + USERNAME, Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(getApplicationContext(), messages[2], Toast.LENGTH_SHORT).show();
            }
        });

        for (TextView t : Go)
            t.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(getApplicationContext(), AccountManagement.class);
                    startActivity(i);
                }
            });
    }
}