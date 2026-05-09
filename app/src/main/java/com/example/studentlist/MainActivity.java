package com.example.studentlist;

import android.os.Bundle;

import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    RecyclerView rvStudentList;
    List<Student> studentList;
    StudentAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvStudentList = findViewById(R.id.rvStudentList);

        studentList = new ArrayList<>();
        studentList.add(new Student("Abdullah Ashfaq", "University of Karachi"));
        studentList.add(new Student("Hafiz Umar Ahmed", "Fast NUCES"));
        studentList.add(new Student("Syed Rafay", "Dawood University"));
        studentList.add(new Student("Ali Hassan", "LUMS"));
        studentList.add(new Student("Fatima Khan", "NED University"));
        studentList.add(new Student("Omar Farooq", "IBA Karachi"));
        studentList.add(new Student("Zainab Ali", "Aga Khan University"));
        studentList.add(new Student("Ahmed Raza", "NUST"));
        studentList.add(new Student("Muhammad Muneeb Ul Haq", "University of Karachi"));
        studentList.add(new Student("Maryam Shahid", "Sir Syed University"));
        studentList.add(new Student("Fatima Sajid", "SZABIST"));

        adapter = new StudentAdapter(this, studentList);

        rvStudentList.setLayoutManager(new LinearLayoutManager(this));
        rvStudentList.setAdapter(adapter);
    }
}