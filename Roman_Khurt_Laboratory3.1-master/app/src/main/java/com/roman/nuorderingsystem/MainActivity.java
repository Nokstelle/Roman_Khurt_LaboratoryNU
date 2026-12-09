
package com.roman.nuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // REGISTER BUTTON
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, Registration.class);

            startActivity(intent);
        });

        // LOGIN FIELDS
        EditText usernameEditText = findViewById(R.id.username);
        EditText passwordEditText = findViewById(R.id.password);

        Button loginButton = findViewById(R.id.loginButton);

        // LOGIN BUTTON
        loginButton.setOnClickListener(v -> {

            String email = usernameEditText.getText()
                    .toString().trim();

            String password = passwordEditText.getText()
                    .toString();

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(this,
                        "Please enter email and password",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            if (AccountStorage.login(this, email, password)) {

                Toast.makeText(this,
                        "Login successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        MainActivity.this, HomeActivity.class);

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK
                                | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);

            } else {

                Toast.makeText(this,
                        "Invalid email or password",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // SHOW PASSWORD
        CheckBox cbShowPassword =
                findViewById(R.id.cbShowPassword);

        cbShowPassword.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        passwordEditText.setInputType(
                                android.text.InputType.TYPE_CLASS_TEXT
                                        | android.text.InputType
                                        .TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

                    } else {

                        passwordEditText.setInputType(
                                android.text.InputType.TYPE_CLASS_TEXT
                                        | android.text.InputType
                                        .TYPE_TEXT_VARIATION_PASSWORD);
                    }

                    passwordEditText.setSelection(
                            passwordEditText.getText().length());
                });
    }
}
