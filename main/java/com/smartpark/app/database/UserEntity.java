package com.smartpark.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "users", indices = {@Index(value = {"email"}, unique = true)})
public class UserEntity {

    @PrimaryKey
    @NonNull
    public String userId;
    public String name;
    public String phone;
    public String email;
    public String password;
    public String role;

    public UserEntity(@NonNull String userId, String name, String phone, String email, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
