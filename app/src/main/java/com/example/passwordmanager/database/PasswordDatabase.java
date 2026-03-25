
package com.example.passwordmanager.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities={PasswordEntity.class},version=2)
public abstract class PasswordDatabase extends RoomDatabase {

    public abstract PasswordDao passwordDao();

    private static PasswordDatabase instance;

    public static synchronized PasswordDatabase getInstance(Context context){
        if(instance==null){
            instance= Room.databaseBuilder(context.getApplicationContext(),
                    PasswordDatabase.class,"password_db")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
