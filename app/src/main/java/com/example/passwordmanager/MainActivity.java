
package com.example.passwordmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.passwordmanager.adapter.PasswordAdapter;
import com.example.passwordmanager.database.PasswordDatabase;
import com.example.passwordmanager.database.PasswordEntity;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button addBtn;

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        addBtn = findViewById(R.id.addBtn);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadData();

        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddEditPasswordActivity.class));
        });
    }

    private void loadData(){
        List<PasswordEntity> list = PasswordDatabase.getInstance(this).passwordDao().getAllPasswords();
        recyclerView.setAdapter(new PasswordAdapter(this, list));
    }

    protected void onResume(){
        super.onResume();
        loadData();
    }
}
