
package com.example.passwordmanager.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.passwordmanager.AddEditPasswordActivity;
import com.example.passwordmanager.R;
import com.example.passwordmanager.database.PasswordDatabase;
import com.example.passwordmanager.database.PasswordEntity;

import java.util.List;

public class PasswordAdapter extends RecyclerView.Adapter<PasswordAdapter.ViewHolder> {

    List<PasswordEntity> list;
    Context context;

    public PasswordAdapter(Context context, List<PasswordEntity> list){
        this.context = context;
        this.list = list;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView siteText, userText, passText;
        Button showBtn, editBtn, deleteBtn;

        public ViewHolder(View v){
            super(v);

            siteText = v.findViewById(R.id.siteText);
            userText = v.findViewById(R.id.userText);
            passText = v.findViewById(R.id.passText);

            showBtn = v.findViewById(R.id.showBtn);
            editBtn = v.findViewById(R.id.editBtn);
            deleteBtn = v.findViewById(R.id.deleteBtn);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_password, parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        PasswordEntity p = list.get(position);

        holder.siteText.setText(p.siteName);
        holder.userText.setText(p.username);
        holder.passText.setText("******");

        // SHOW PASSWORD
        holder.showBtn.setOnClickListener(v -> {
            holder.passText.setText(p.password);
        });

        // DELETE
        holder.deleteBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Password")
                    .setMessage("Are you sure you want to delete this password?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        PasswordDatabase.getInstance(context).passwordDao().delete(p);
                        list.remove(position);
                        notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // EDIT
        holder.editBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditPasswordActivity.class);
            intent.putExtra("id", p.id);
            intent.putExtra("site", p.siteName);
            intent.putExtra("username", p.username);
            intent.putExtra("password", p.password);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}