
package com.example.passwordmanager.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName="passwords")
public class PasswordEntity {

    @PrimaryKey(autoGenerate=true)
    public int id;

    public String siteName;
    public String username;
    public String password;
}
