package com.example.pharmacyapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.pharmacyapp.data.model.Medicine;
import com.example.pharmacyapp.data.model.Pharmacy;
import com.example.pharmacyapp.util.AppExecutors;

/**
 * Insère des données de démo (5 pharmacies + médicaments) au premier lancement.
 */
public final class DemoDataSeeder {

        private static final String PREFS_NAME = "demo_seed_prefs";
        private static final String KEY_DEMO_INSERTED = "demo_inserted";

        private DemoDataSeeder() {
                // classe utilitaire, pas d'instance
        }

        public static void seed(Context context) {
                Context appContext = context.getApplicationContext();

                SharedPreferences prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

                // Si déjà inséré une fois, on ne refait pas
                if (prefs.getBoolean(KEY_DEMO_INSERTED, false)) {
                        return;
                }

                AppExecutors.io().execute(() -> {
                        AppDatabase db = AppDatabase.getInstance(appContext);

                        // ─────────────── Pharmacie 1 ───────────────
                        Pharmacy p1 = new Pharmacy(
                                        "Pharmacie Centrale Anosy",
                                        "Anosy, Antananarivo – Tél : 034 12 345 67");
                        int p1Id = (int) db.pharmacyDao().insert(p1);

                        db.medicineDao().insert(new Medicine(p1Id, "Paracétamol 500 mg cp", 200));
                        db.medicineDao().insert(new Medicine(p1Id, "Amoxicilline 500 mg gélules", 150));
                        db.medicineDao().insert(new Medicine(p1Id, "Ibuprofène 400 mg cp", 120));
                        db.medicineDao().insert(new Medicine(p1Id, "Metformine 850 mg cp", 80));
                        db.medicineDao().insert(new Medicine(p1Id, "Oméprazole 20 mg gélules", 60));

                        // ─────────────── Pharmacie 2 ───────────────
                        Pharmacy p2 = new Pharmacy(
                                        "Pharmacie Manjakaray",
                                        "Manjakaray, Antananarivo – Tél : 034 22 111 22");
                        int p2Id = (int) db.pharmacyDao().insert(p2);

                        db.medicineDao().insert(new Medicine(p2Id, "Céfixime 200 mg cp", 90));
                        db.medicineDao().insert(new Medicine(p2Id, "Cotrimoxazole 480 mg cp", 130));
                        db.medicineDao().insert(new Medicine(p2Id, "Azithromycine 500 mg cp", 70));
                        db.medicineDao().insert(new Medicine(p2Id, "Sérum physiologique 500 ml", 40));
                        db.medicineDao().insert(new Medicine(p2Id, "ORS sachet", 200));

                        // ─────────────── Pharmacie 3 ───────────────
                        Pharmacy p3 = new Pharmacy(
                                        "Pharmacie Fianar Santé",
                                        "Centre-ville, Fianarantsoa – Tél : 034 67 890 12");
                        int p3Id = (int) db.pharmacyDao().insert(p3);

                        db.medicineDao().insert(new Medicine(p3Id, "Salbutamol inhalateur", 40));
                        db.medicineDao().insert(new Medicine(p3Id, "Prednisolone 20 mg cp", 60));
                        db.medicineDao().insert(new Medicine(p3Id, "Hydrochlorothiazide 25 mg cp", 50));
                        db.medicineDao().insert(new Medicine(p3Id, "Amlodipine 5 mg cp", 80));
                        db.medicineDao().insert(new Medicine(p3Id, "Insuline NPH flacon", 30));

                        // ─────────────── Pharmacie 4 ───────────────
                        Pharmacy p4 = new Pharmacy(
                                        "Pharmacie Mahajanga Plage",
                                        "Bord de mer, Mahajanga – Tél : 034 55 667 89");
                        int p4Id = (int) db.pharmacyDao().insert(p4);

                        db.medicineDao().insert(new Medicine(p4Id, "Loratadine 10 mg cp", 100));
                        db.medicineDao().insert(new Medicine(p4Id, "Cétirizine 10 mg cp", 80));
                        db.medicineDao().insert(new Medicine(p4Id, "Crème hydrocortisone 1%", 35));
                        db.medicineDao().insert(new Medicine(p4Id, "Pommade antiseptique", 60));
                        db.medicineDao().insert(new Medicine(p4Id, "Solution ORL désinfectante", 25));

                        // ─────────────── Pharmacie 5 ───────────────
                        Pharmacy p5 = new Pharmacy(
                                        "Pharmacie Toamasina Port",
                                        "Quartier du Port, Toamasina – Tél : 034 98 765 43");
                        int p5Id = (int) db.pharmacyDao().insert(p5);

                        db.medicineDao().insert(new Medicine(p5Id, "Ciprofloxacine 500 mg cp", 90));
                        db.medicineDao().insert(new Medicine(p5Id, "Doxycycline 100 mg cp", 70));
                        db.medicineDao().insert(new Medicine(p5Id, "Albendazole 400 mg cp", 110));
                        db.medicineDao().insert(new Medicine(p5Id, "Vitamine B Complexe", 60));
                        db.medicineDao().insert(new Medicine(p5Id, "Fer + acide folique", 75));

                        // On marque comme déjà inséré pour ne pas dupliquer au prochain lancement
                        prefs.edit().putBoolean(KEY_DEMO_INSERTED, true).apply();
                });
        }
}
