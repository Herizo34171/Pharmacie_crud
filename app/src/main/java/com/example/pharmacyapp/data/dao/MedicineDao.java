package com.example.pharmacyapp.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.pharmacyapp.data.model.Medicine;

import java.util.List;

@Dao
public interface MedicineDao {

    @Query("SELECT * FROM medicines WHERE pharmacyId = :pharmacyId ORDER BY name ASC")
    List<Medicine> getByPharmacy(int pharmacyId);

    @Query("SELECT * FROM medicines WHERE id = :id LIMIT 1")
    Medicine getById(int id);

    @Insert
    long insert(Medicine med);

    @Update
    int update(Medicine med);

    @Delete
    int delete(Medicine med);
}
