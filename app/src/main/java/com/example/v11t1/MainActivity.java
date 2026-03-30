package com.example.v11t1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {
    private Button AddContactActivityButton;
    private Button SortAlphabeticallyButton;
    private Button SortByGroupButton;
    private RecyclerView ListContactsRV;

    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AddContactActivityButton = findViewById(R.id.AddContactActivityButton);
        SortAlphabeticallyButton = findViewById(R.id.SortAlphabeticallyButton);
        SortByGroupButton = findViewById(R.id.SortByGroupButton);
        ListContactsRV = findViewById(R.id.ListContactsRV);

        ListContactsRV.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContactAdapter(ContactStorage.getInstance().getContacts());
        ListContactsRV.setAdapter(adapter);

        AddContactActivityButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });

        SortAlphabeticallyButton.setOnClickListener(v -> {
            Collections.sort(ContactStorage.getInstance().getContacts(),
                    Comparator.comparing(Contact::getFirstName, String.CASE_INSENSITIVE_ORDER));
            adapter.notifyDataSetChanged();
        });

        SortByGroupButton.setOnClickListener(v -> {
            Collections.sort(ContactStorage.getInstance().getContacts(), (c1, c2) -> {
                if (c1.getContactGroup().equals(c2.getContactGroup())) {
                    return c1.getFirstName().compareToIgnoreCase(c2.getFirstName());
                }
                if (c1.getContactGroup().equals("Työt")) return -1;
                if (c2.getContactGroup().equals("Työt")) return 1;
                return c1.getContactGroup().compareToIgnoreCase(c2.getContactGroup());
            });
            adapter.notifyDataSetChanged();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}