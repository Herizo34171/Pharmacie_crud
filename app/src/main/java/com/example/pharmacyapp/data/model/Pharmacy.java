package com.example.pharmacyapp.data.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "pharmacies")
public class Pharmacy {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String name;

    @NonNull
    public String address;

    public Pharmacy(@NonNull String name, @NonNull String address) {
        this.name = name;
        this.address = address;
    }
}
