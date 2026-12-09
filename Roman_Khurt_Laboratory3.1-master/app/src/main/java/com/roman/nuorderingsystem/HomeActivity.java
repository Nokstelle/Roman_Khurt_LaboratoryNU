
package com.roman.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView txtAddress = findViewById(R.id.txtAddress);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtContact = findViewById(R.id.txtContact);

        txtAddress.setText(
                AccountStorage.getAccount(this, "address"));

        txtEmail.setText(
                AccountStorage.getAccount(this, "email"));

        txtContact.setText(
                AccountStorage.getAccount(this, "contact"));

        Button btnLogout = findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this, MainActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();
        });
    }
}
