package com.example.passwordmanager.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface PasswordDao {

    @Insert
    void insert(PasswordEntity p);

    @Delete
    void delete(PasswordEntity p);

    @Update
    void update(PasswordEntity p);

    @Query("SELECT * FROM passwords")
    List<PasswordEntity> getAllPasswords();
}
