package com.example.pharmacyapp.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.data.model.PharmacyWithMedicines;

import java.util.List;

@Dao
public interface PharmacyDao {

    @Query("SELECT * FROM pharmacies ORDER BY name ASC")
    List<Pharmacy> getAll();

    @Query("SELECT * FROM pharmacies WHERE id = :id LIMIT 1")
    Pharmacy getById(int id);

    @Transaction
    @Query("SELECT * FROM pharmacies WHERE id = :id LIMIT 1")
    PharmacyWithMedicines getWithMedicines(int id);

    @Insert
    long insert(Pharmacy pharmacy);

    @Update
    int update(Pharmacy pharmacy);

    @Delete
    int delete(Pharmacy pharmacy);
}
