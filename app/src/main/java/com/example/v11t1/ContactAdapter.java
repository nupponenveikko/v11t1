package com.example.v11t1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private ArrayList<Contact> contacts;

    public ContactAdapter(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView ContactNameText;
        TextView ContactNumberText;
        TextView ContactGroupText;
        Button ContactDetailsButton;
        Button ContactDeleteButton;

        boolean detailsVisible = false;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            ContactNameText = itemView.findViewById(R.id.ContactNameText);
            ContactNumberText = itemView.findViewById(R.id.ContactNumberText);
            ContactGroupText = itemView.findViewById(R.id.ContactGroupText);
            ContactDetailsButton = itemView.findViewById(R.id.ContactDetailsButton);
            ContactDeleteButton = itemView.findViewById(R.id.ContactDeleteButton);
        }
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);

        holder.ContactNameText.setText(contact.getFullName());
        holder.ContactNumberText.setText(contact.getNumber());
        holder.ContactGroupText.setText(contact.getContactGroup());

        holder.ContactNumberText.setVisibility(holder.detailsVisible ? View.VISIBLE : View.GONE);
        holder.ContactGroupText.setVisibility(holder.detailsVisible ? View.VISIBLE : View.GONE);

        holder.ContactDetailsButton.setOnClickListener(v -> {
            holder.detailsVisible = !holder.detailsVisible;
            holder.ContactNumberText.setVisibility(holder.detailsVisible ? View.VISIBLE : View.GONE);
            holder.ContactGroupText.setVisibility(holder.detailsVisible ? View.VISIBLE : View.GONE);
        });

        holder.ContactDeleteButton.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                ContactStorage.getInstance().removeContact(currentPosition);
                contacts = ContactStorage.getInstance().getContacts();
                notifyItemRemoved(currentPosition);
                notifyItemRangeChanged(currentPosition, contacts.size());
            }
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }
}