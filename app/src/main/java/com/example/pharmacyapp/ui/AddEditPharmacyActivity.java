package com.example.pharmacyapp.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pharmacyapp.R;
import com.example.pharmacyapp.data.AppDatabase;
import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.util.AppExecutors;
import com.google.android.material.snackbar.Snackbar;

public class AddEditPharmacyActivity extends AppCompatActivity {

    private EditText edtName, edtAddr;
    private int pharmacyId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_pharmacy);

        edtName = findViewById(R.id.edt_name);
        edtAddr = findViewById(R.id.edt_address);
        Button btnSave = findViewById(R.id.btn_save);

        pharmacyId = getIntent().getIntExtra("pharmacy_id", -1);
        if (pharmacyId != -1) {
            setTitle(R.string.edit_pharmacy);
            loadPharmacy();
        } else {
            setTitle(R.string.add_pharmacy);
        }

        btnSave.setOnClickListener(v -> save());
    }

    private void loadPharmacy() {
        AppExecutors.io().execute(() -> {
            Pharmacy p = AppDatabase
                    .getInstance(getApplicationContext())
                    .pharmacyDao()
                    .getById(pharmacyId);

            if (p != null) {
                runOnUiThread(() -> {
                    edtName.setText(p.name);
                    edtAddr.setText(p.address);
                });
            }
        });
    }

    private void save() {
        String name = edtName.getText().toString().trim();
        String addr = edtAddr.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(addr)) {
            Snackbar.make(edtName, "Nom et adresse requis", Snackbar.LENGTH_SHORT).show();
            return;
        }

        AppExecutors.io().execute(() -> {
            if (pharmacyId == -1) {
                AppDatabase.getInstance(getApplicationContext())
                        .pharmacyDao()
                        .insert(new Pharmacy(name, addr));
            } else {
                Pharmacy p = new Pharmacy(name, addr);
                p.id = pharmacyId;
                AppDatabase.getInstance(getApplicationContext())
                        .pharmacyDao()
                        .update(p);
            }
            finish();
        });
    }
}
