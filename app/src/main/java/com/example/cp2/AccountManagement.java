package com.example.cp2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AccountManagement extends AppCompatActivity {

    EditText email, password;
    LinearLayout Password;
    Button reset, delete;
    DatabaseHandler db;
    String[] messages = new String[]{"Enter Email", "Account Deleted Successfully", "Account Does Not Exist", "New Password Missing", "Password Reset Successfully"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_account_management);

        email = findViewById(R.id.email);
        Password = findViewById(R.id.Password);
        password = findViewById(R.id.password);
        reset = findViewById(R.id.resetpassword);
        delete = findViewById(R.id.deleteaccount);

        db = new DatabaseHandler(getApplicationContext());

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Toast.makeText(getApplicationContext(), "Hold to Delete Account", Toast.LENGTH_SHORT).show();
            }
        });

        delete.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                String EMAIL = email.getText().toString();
                String PASSWORD = password.getText().toString();

                if (EMAIL.isEmpty()) {
                    Toast.makeText(getApplicationContext(), messages[0], Toast.LENGTH_SHORT).show();
                    return true;
                }
                if (db.DeleteAccount(EMAIL))
                    Toast.makeText(getApplicationContext(), messages[1], Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(getApplicationContext(), messages[2], Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        reset.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                String state = reset.getText().toString();
                String EMAIL = email.getText().toString();

                if (EMAIL.isEmpty()) {
                    Toast.makeText(getApplicationContext(), messages[0], Toast.LENGTH_SHORT).show();
                    return;
                }

                if (state.equals("Reset")) {
                    reset.setText("Save");
                    Password.setVisibility(View.VISIBLE);
                } else if (state.equals("Save")) {
                    String PASSWORD = password.getText().toString();
                    if (PASSWORD.isEmpty()) {
                        Toast.makeText(getApplicationContext(), messages[3], Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if(db.UpdatePassword(EMAIL, PASSWORD))
                        Toast.makeText(getApplicationContext(), messages[4], Toast.LENGTH_SHORT).show();
                    else
                        Toast.makeText(getApplicationContext(), messages[2], Toast.LENGTH_SHORT).show();
                    reset.setText("Reset");
                    Password.setVisibility(View.INVISIBLE);
                }

            }
        });
    }
}