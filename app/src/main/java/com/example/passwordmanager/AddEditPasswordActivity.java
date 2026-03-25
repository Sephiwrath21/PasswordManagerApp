
package com.example.passwordmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.passwordmanager.database.PasswordDatabase;
import com.example.passwordmanager.database.PasswordEntity;

public class AddEditPasswordActivity extends AppCompatActivity {

    EditText siteInput, usernameInput, passwordInput;
    Button saveBtn;

    int id = -1;

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_password);

        siteInput = findViewById(R.id.siteInput);
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        saveBtn = findViewById(R.id.saveBtn);

        if(getIntent().hasExtra("id")){
            id = getIntent().getIntExtra("id",-1);
            siteInput.setText(getIntent().getStringExtra("site"));
            usernameInput.setText(getIntent().getStringExtra("username"));
            passwordInput.setText(getIntent().getStringExtra("password"));
        }

        saveBtn.setOnClickListener(v -> {

            PasswordEntity p = new PasswordEntity();
            p.siteName = siteInput.getText().toString();
            p.username = usernameInput.getText().toString();
            p.password = passwordInput.getText().toString();

            if(id == -1){
                PasswordDatabase.getInstance(this).passwordDao().insert(p);
            }else{
                p.id = id;
                PasswordDatabase.getInstance(this).passwordDao().update(p);
            }

            finish();
        });
    }
}