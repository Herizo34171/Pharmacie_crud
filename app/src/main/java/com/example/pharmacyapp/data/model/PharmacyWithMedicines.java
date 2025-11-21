package com.example.pharmacyapp.data.model;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class PharmacyWithMedicines {

    @Embedded
    public Pharmacy pharmacy;

    @Relation(parentColumn = "id", entityColumn = "pharmacyId")
    public List<Medicine> medicines;
}
