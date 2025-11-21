package com.example.pharmacyapp.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pharmacyapp.R;
import com.example.pharmacyapp.data.AppDatabase;
import com.example.pharmacyapp.data.model.Medicine;
import com.example.pharmacyapp.util.AppExecutors;
import com.google.android.material.snackbar.Snackbar;

public class AddEditMedicineActivity extends AppCompatActivity {

    private EditText edtName, edtStock;
    private int pharmacyId = -1;
    private int medId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_medicine);

        edtName = findViewById(R.id.edt_med_name);
        edtStock = findViewById(R.id.edt_med_stock);
        Button btnSave = findViewById(R.id.btn_save_med);

        pharmacyId = getIntent().getIntExtra("pharmacy_id", -1);
        medId = getIntent().getIntExtra("medicine_id", -1);

        if (medId != -1) {
            setTitle(R.string.edit_medicine);
            loadMedicine();
        } else {
            setTitle(R.string.add_medicine);
        }

        btnSave.setOnClickListener(v -> save());
    }

    private void loadMedicine() {
        AppExecutors.io().execute(() -> {
            Medicine m = AppDatabase
                    .getInstance(getApplicationContext())
                    .medicineDao()
                    .getById(medId);

            if (m != null) {
                runOnUiThread(() -> {
                    edtName.setText(m.name);
                    edtStock.setText(String.valueOf(m.stock));
                });
            }
        });
    }

    private void save() {
        String name = edtName.getText().toString().trim();
        String stockStr = edtStock.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(stockStr)) {
            Snackbar.make(edtName, "Nom et stock requis", Snackbar.LENGTH_SHORT).show();
            return;
        }

        int stock;
        try {
            stock = Integer.parseInt(stockStr);
        } catch (NumberFormatException e) {
            stock = 0;
        }

        // RENDRE LES VALEURS "effectivement finales" POUR LA LAMBDA
        final int pid = pharmacyId;
        final int mid = medId;
        final int stockFinal = stock;
        final String nameFinal = name;

        AppExecutors.io().execute(() -> {
            if (mid == -1) {
                // insertion
                AppDatabase.getInstance(getApplicationContext())
                        .medicineDao()
                        .insert(new Medicine(pid, nameFinal, stockFinal));
            } else {
                // mise à jour
                Medicine m = new Medicine(pid, nameFinal, stockFinal);
                m.id = mid;
                AppDatabase.getInstance(getApplicationContext())
                        .medicineDao()
                        .update(m);
            }

            // retourner sur le thread UI pour fermer l'activité
            runOnUiThread(this::finish);
        });
    }
}
