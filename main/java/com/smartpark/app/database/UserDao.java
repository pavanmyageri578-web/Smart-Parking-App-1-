package com.smartpark.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insert(UserEntity user);

    @Update
    void update(UserEntity user);

    @Query("SELECT * FROM users WHERE LOWER(email) = LOWER(:email) AND password = :password LIMIT 1")
    UserEntity authenticate(String email, String password);

    @Query("SELECT * FROM users WHERE LOWER(email) = LOWER(:email) LIMIT 1")
    UserEntity findByEmail(String email);

    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    UserEntity findById(String userId);

    @Query("SELECT * FROM users ORDER BY role ASC, name ASC")
    List<UserEntity> getAllUsers();

    @Query("SELECT COUNT(*) FROM users")
    int getUserCount();
}
