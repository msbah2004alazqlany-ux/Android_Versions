package com.student.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private enum SortMode { NONE, NAME, VERSION }

    private AndroidVersionAdapter adapter;
    private SortMode sortMode = SortMode.NONE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.versionsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AndroidVersionAdapter(createVersions());
        recyclerView.setAdapter(adapter);

        Button sortButton = findViewById(R.id.sortButton);
        Button versionButton = findViewById(R.id.sortVersionButton);

        sortButton.setOnClickListener(v -> {
            if (sortMode == SortMode.NAME) {
                adapter.restoreOriginalOrder();
                sortMode = SortMode.NONE;
            } else {
                adapter.sortByCodeName();
                sortMode = SortMode.NAME;
            }
            updateButtons(sortButton, versionButton);
            recyclerView.scrollToPosition(0);
        });

        versionButton.setOnClickListener(v -> {
            if (sortMode == SortMode.VERSION) {
                adapter.restoreOriginalOrder();
                sortMode = SortMode.NONE;
            } else {
                adapter.sortByVersionDescending();
                sortMode = SortMode.VERSION;
            }
            updateButtons(sortButton, versionButton);
            recyclerView.scrollToPosition(0);
        });
    }

    private void updateButtons(Button nameButton, Button versionButton) {
        nameButton.setText(sortMode == SortMode.NAME
                ? R.string.sort_button_active : R.string.sort_button);
        versionButton.setText(sortMode == SortMode.VERSION
                ? R.string.sort_version_active : R.string.sort_version_button);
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