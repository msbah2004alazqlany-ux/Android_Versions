package com.student.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AndroidVersionAdapter adapter;
    private boolean sortedByName = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.versionsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AndroidVersionAdapter(createVersions());
        recyclerView.setAdapter(adapter);

        Button sortButton = findViewById(R.id.sortButton);
        sortButton.setOnClickListener(v -> {
            if (sortedByName) {
                adapter.restoreOriginalOrder();
                sortButton.setText(R.string.sort_button);
            } else {
                adapter.sortByCodeName();
                sortButton.setText(R.string.sort_button_active);
            }
            sortedByName = !sortedByName;
            recyclerView.scrollToPosition(0);
        });
    }

    private List<AndroidVersion> createVersions() {
        int logo = R.drawable.ic_android_logo;
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion(logo, "Donut", "1.6"));
        list.add(new AndroidVersion(logo, "Éclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(logo, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(logo, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(logo, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(logo, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(logo, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(logo, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(logo, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(logo, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(logo, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(logo, "Oreo", "8.0 – 8.1"));
        return list;
    }
}
