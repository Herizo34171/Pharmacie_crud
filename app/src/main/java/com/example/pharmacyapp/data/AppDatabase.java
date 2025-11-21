package com.example.pharmacyapp.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.pharmacyapp.data.dao.MedicineDao;
import com.example.pharmacyapp.data.dao.PharmacyDao;
import com.example.pharmacyapp.data.model.Medicine;
import com.example.pharmacyapp.data.model.Pharmacy;

@Database(entities = { Pharmacy.class, Medicine.class }, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract PharmacyDao pharmacyDao();

    public abstract MedicineDao medicineDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "pharmacy.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
