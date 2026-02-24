package com.example.informationalforcps;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VacanciesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacancies);

        Button btnApply1 = findViewById(R.id.btn_apply_1);
        Button btnApply2 = findViewById(R.id.btn_apply_2);
        Button btnApply3 = findViewById(R.id.btn_apply_3);
        Button btnApply4 = findViewById(R.id.btn_apply_4);

        btnApply1.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Toast.makeText(VacanciesActivity.this,
                        "Запись на собеседование для Ведущий программист (Тимлид) пока недоступна",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnApply2.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Toast.makeText(VacanciesActivity.this,
                        "Запись на собеседование для Инженер‑электрик пока недоступна",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnApply3.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Toast.makeText(VacanciesActivity.this,
                        "Запись на собеседование для Инженер пока недоступна",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnApply4.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Toast.makeText(VacanciesActivity.this,
                        "Запись на собеседование для Специалист по защите информации пока недоступна",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}