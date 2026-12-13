package com.smartpark.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Room Database holding users, vehicles, parking slots, bookings, and simulated payments.
 */
@Database(
        entities = {
                UserEntity.class,
                VehicleEntity.class,
                ParkingSlotEntity.class,
                BookingEntity.class,
                PaymentEntity.class
        },
        version = 1,
        exportSchema = true
)
public abstract class SmartParkDatabase extends RoomDatabase {

    private static volatile SmartParkDatabase INSTANCE;

    public abstract UserDao userDao();

    public abstract VehicleDao vehicleDao();

    public abstract ParkingSlotDao parkingSlotDao();

    public abstract BookingDao bookingDao();

    public abstract PaymentDao paymentDao();

    public static SmartParkDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (SmartParkDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    SmartParkDatabase.class,
                                    "smartpark_db"
                            )
                            .allowMainThreadQueries()
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
