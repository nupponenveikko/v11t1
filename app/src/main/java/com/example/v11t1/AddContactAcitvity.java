package com.example.v11t1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends AppCompatActivity {

    private EditText FirstNameEdit;
    private EditText LastNameEdit;
    private EditText PhoneNumberEdit;
    private RadioGroup ContactTypeRadioGroup;
    private RadioButton PersonalRadioButton;
    private RadioButton WorkRadioButton;
    private Button AddContactButton;
    private Button BackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        FirstNameEdit = findViewById(R.id.FirstNameEdit);
        LastNameEdit = findViewById(R.id.LastNameEdit);
        PhoneNumberEdit = findViewById(R.id.PhoneNumberEdit);
        ContactTypeRadioGroup = findViewById(R.id.ContactTypeRadioGroup);
        PersonalRadioButton = findViewById(R.id.PersonalRadioButton);
        WorkRadioButton = findViewById(R.id.WorkRadioButton);
        AddContactButton = findViewById(R.id.AddContactButton);
        BackButton = findViewById(R.id.BackButton);

        AddContactButton.setOnClickListener(v -> addContact());
        BackButton.setOnClickListener(v -> finish());
    }

    private void addContact() {
        String firstName = FirstNameEdit.getText().toString().trim();
        String lastName = LastNameEdit.getText().toString().trim();
        String phone = PhoneNumberEdit.getText().toString().trim();

        if (TextUtils.isEmpty(firstName) || TextUtils.isEmpty(lastName) || TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "Täytä kaikki kentät", Toast.LENGTH_SHORT).show();
            return;
        }

        String group = "";
        int selectedId = ContactTypeRadioGroup.getCheckedRadioButtonId();

        if (selectedId == R.id.PersonalRadioButton) {
            group = "Henkilökohtainen";
        } else if (selectedId == R.id.WorkRadioButton) {
            group = "Työt";
        } else {
            Toast.makeText(this, "Valitse ryhmä", Toast.LENGTH_SHORT).show();
            return;
        }

        Contact newContact = new Contact(firstName, lastName, phone, group);
        ContactStorage.getInstance().addContact(newContact);

        Toast.makeText(this, "Yhteystieto lisätty", Toast.LENGTH_SHORT).show();
        finish();
    }
}