package com.example.pharmacyapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pharmacyapp.R;
import com.example.pharmacyapp.data.AppDatabase;
import com.example.pharmacyapp.data.model.Medicine;
import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.util.AppExecutors;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class PharmacyDetailActivity extends AppCompatActivity {

    private int pharmacyId;
    private TextView headerName, headerAddr;
    private RecyclerView recycler;
    private MedicineAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pharmacy_detail);

        pharmacyId = getIntent().getIntExtra("pharmacy_id", -1);

        headerName = findViewById(R.id.header_name);
        headerAddr = findViewById(R.id.header_address);
        recycler = findViewById(R.id.recycler_meds);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.addItemDecoration(
                new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        adapter = new MedicineAdapter(new ArrayList<>(), new MedicineAdapter.Listener() {
            @Override
            public void onEdit(Medicine m) {
                Intent i = new Intent(PharmacyDetailActivity.this, AddEditMedicineActivity.class);
                i.putExtra("pharmacy_id", pharmacyId);
                i.putExtra("medicine_id", m.id);
                startActivity(i);
            }

            @Override
            public void onDelete(Medicine m) {
                new AlertDialog.Builder(PharmacyDetailActivity.this)
                        .setMessage(R.string.confirm_delete)
                        .setPositiveButton(R.string.ok, (dialog, which) -> deleteMedicine(m))
                        .setNegativeButton(R.string.cancel, null)
                        .show();
            }
        });

        recycler.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fab_add_med);
        fab.setOnClickListener(v -> {
            Intent i = new Intent(this, AddEditMedicineActivity.class);
            i.putExtra("pharmacy_id", pharmacyId);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        reload();
    }

    private void reload() {
        AppExecutors.io().execute(() -> {
            Pharmacy p = AppDatabase
                    .getInstance(getApplicationContext())
                    .pharmacyDao()
                    .getById(pharmacyId);

            List<Medicine> meds = AppDatabase
                    .getInstance(getApplicationContext())
                    .medicineDao()
                    .getByPharmacy(pharmacyId);

            runOnUiThread(() -> {
                if (p != null) {
                    headerName.setText(p.name);
                    headerAddr.setText(p.address);
                }
                adapter.submit(meds);
            });
        });
    }

    private void deleteMedicine(Medicine m) {
        AppExecutors.io().execute(() -> {
            int c = AppDatabase
                    .getInstance(getApplicationContext())
                    .medicineDao()
                    .delete(m);

            runOnUiThread(() -> {
                Snackbar.make(
                        recycler,
                        c > 0 ? "Médicament supprimé" : "Échec de la suppression",
                        Snackbar.LENGTH_SHORT).show();
                reload();
            });
        });
    }

    // ---- Adapter interne ----
    private static class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.VH> {

        interface Listener {
            void onEdit(Medicine m);

            void onDelete(Medicine m);
        }

        private final List<Medicine> data;
        private final Listener listener;

        MedicineAdapter(List<Medicine> data, Listener listener) {
            this.data = data;
            this.listener = listener;
        }

        void submit(List<Medicine> list) {
            data.clear();
            data.addAll(list);
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_medicine, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Medicine m = data.get(position);
            holder.name.setText(m.name);
            holder.stock.setText("Stock : " + m.stock);
            holder.btnEdit.setOnClickListener(v -> listener.onEdit(m));
            holder.btnDelete.setOnClickListener(v -> listener.onDelete(m));
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        static class VH extends RecyclerView.ViewHolder {

            TextView name, stock;
            ImageButton btnEdit, btnDelete;

            VH(@NonNull View itemView) {
                super(itemView);
                name = itemView.findViewById(R.id.txt_med_name);
                stock = itemView.findViewById(R.id.txt_med_stock);
                btnEdit = itemView.findViewById(R.id.btn_edit_med);
                btnDelete = itemView.findViewById(R.id.btn_delete_med);
            }
        }
    }
}
