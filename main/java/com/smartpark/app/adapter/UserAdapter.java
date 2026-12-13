package com.smartpark.app.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.smartpark.app.R;
import com.smartpark.app.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Displays registered users (Customers and Admins) inside the Admin Dashboard.
 */
public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private final List<User> users = new ArrayList<>();

    public void setUsers(List<User> newUsers) {
        users.clear();
        if (newUsers != null) {
            users.addAll(newUsers);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = users.get(position);
        String name = user.getName() == null ? "User" : user.getName();
        holder.tvUserName.setText(name);
        holder.tvUserAvatar.setText(name.isEmpty() ? "U" : name.substring(0, 1).toUpperCase(Locale.ROOT));
        holder.tvUserContact.setText(user.getEmail() + "  •  " + user.getPhone());
        holder.tvUserRole.setText(user.getRole());
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        final TextView tvUserAvatar;
        final TextView tvUserName;
        final TextView tvUserContact;
        final TextView tvUserRole;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUserAvatar = itemView.findViewById(R.id.tvUserAvatar);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvUserContact = itemView.findViewById(R.id.tvUserContact);
            tvUserRole = itemView.findViewById(R.id.tvUserRole);
        }
    }
}
