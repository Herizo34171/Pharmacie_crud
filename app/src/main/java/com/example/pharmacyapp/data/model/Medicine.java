package com.example.pharmacyapp.data.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "medicines", foreignKeys = @ForeignKey(entity = Pharmacy.class, parentColumns = "id", childColumns = "pharmacyId", onDelete = ForeignKey.CASCADE), indices = {
        @Index("pharmacyId") })
public class Medicine {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int pharmacyId;

    @NonNull
    public String name;

    public int stock;

    public Medicine(int pharmacyId, @NonNull String name, int stock) {
        this.pharmacyId = pharmacyId;
        this.name = name;
        this.stock = stock;
    }
}
