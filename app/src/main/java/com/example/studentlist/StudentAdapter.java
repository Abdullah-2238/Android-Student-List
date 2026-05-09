package com.example.studentlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    Context context;
    List<Student> studentList;

    // Constructor
    public StudentAdapter(Context context, List<Student> studentList) {
        this.context = context;
        this.studentList = studentList;
    }

    // Step A — inflate the item layout
    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    // Step B — bind data to the views for each item
    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        String initial = String.valueOf(student.getName().charAt(0)).toUpperCase();

        holder.tvInitial.setText(initial);
        holder.tvName.setText(student.getName());
        holder.tvUniversity.setText(student.getUniversity());
    }

    // Step C — tell RecyclerView how many items exist
    @Override
    public int getItemCount() {
        return studentList.size();
    }

    // ViewHolder — holds references to each item's views
    public class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvInitial, tvName, tvUniversity;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInitial    = itemView.findViewById(R.id.tvInitial);
            tvName       = itemView.findViewById(R.id.tvName);
            tvUniversity = itemView.findViewById(R.id.tvUniversity);
        }
    }
}