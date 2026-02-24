package com.example.informationalforcps;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим LinearLayout, которые теперь выполняют роль кнопок
        LinearLayout btnNews = findViewById(R.id.btnNews);
        LinearLayout btnVacancies = findViewById(R.id.btnVacancies);
        LinearLayout btnContacts = findViewById(R.id.btnContacts);

        // Клик по Новости
        btnNews.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, NewsActivity.class)));

        // Клик по Вакансии
        btnVacancies.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, VacanciesActivity.class)));

        // Клик по Контакты
        btnContacts.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ContactsActivity.class)));
    }
}