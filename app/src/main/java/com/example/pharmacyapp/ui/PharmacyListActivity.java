package com.example.pharmacyapp.ui;

import com.example.pharmacyapp.data.DemoDataSeeder;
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
import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.util.AppExecutors;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class PharmacyListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PharmacyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pharmacy_list);
        DemoDataSeeder.seed(this);

        recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(
                new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        adapter = new PharmacyAdapter(new ArrayList<>(), new PharmacyAdapter.Listener() {
            @Override
            public void onOpen(Pharmacy p) {
                Intent i = new Intent(PharmacyListActivity.this, PharmacyDetailActivity.class);
                i.putExtra("pharmacy_id", p.id);
                startActivity(i);
            }

            @Override
            public void onEdit(Pharmacy p) {
                Intent i = new Intent(PharmacyListActivity.this, AddEditPharmacyActivity.class);
                i.putExtra("pharmacy_id", p.id);
                startActivity(i);
            }

            @Override
            public void onDelete(Pharmacy p) {
                new AlertDialog.Builder(PharmacyListActivity.this)
                        .setMessage(R.string.confirm_delete)
                        .setPositiveButton(R.string.ok, (dialog, which) -> deletePharmacy(p))
                        .setNegativeButton(R.string.cancel, null)
                        .show();
            }
        });

        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddEditPharmacyActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        AppExecutors.io().execute(() -> {
            List<Pharmacy> list = AppDatabase
                    .getInstance(getApplicationContext())
                    .pharmacyDao()
                    .getAll();

            runOnUiThread(() -> adapter.submit(list));
        });
    }

    private void deletePharmacy(Pharmacy p) {
        AppExecutors.io().execute(() -> {
            int count = AppDatabase
                    .getInstance(getApplicationContext())
                    .pharmacyDao()
                    .delete(p);

            runOnUiThread(() -> {
                Snackbar.make(
                        recyclerView,
                        count > 0 ? "Pharmacie supprimée" : "Échec de la suppression",
                        Snackbar.LENGTH_SHORT).show();
                loadData();
            });
        });
    }

    // ---- Adapter interne ----
    private static class PharmacyAdapter extends RecyclerView.Adapter<PharmacyAdapter.VH> {

        interface Listener {
            void onOpen(Pharmacy p);

            void onEdit(Pharmacy p);

            void onDelete(Pharmacy p);
        }

        private final List<Pharmacy> data;
        private final Listener listener;

        PharmacyAdapter(List<Pharmacy> data, Listener listener) {
            this.data = data;
            this.listener = listener;
        }

        void submit(List<Pharmacy> list) {
            data.clear();
            data.addAll(list);
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_pharmacy, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Pharmacy p = data.get(position);
            holder.name.setText(p.name);
            holder.addr.setText(p.address);

            holder.itemView.setOnClickListener(v -> listener.onOpen(p));
            holder.btnEdit.setOnClickListener(v -> listener.onEdit(p));
            holder.btnDelete.setOnClickListener(v -> listener.onDelete(p));
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        static class VH extends RecyclerView.ViewHolder {

            TextView name, addr;
            ImageButton btnEdit, btnDelete;

            VH(@NonNull View itemView) {
                super(itemView);
                name = itemView.findViewById(R.id.txt_name);
                addr = itemView.findViewById(R.id.txt_address);
                btnEdit = itemView.findViewById(R.id.btn_edit);
                btnDelete = itemView.findViewById(R.id.btn_delete);
            }
        }
    }
}
