
package com.example.myapplication55;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextTask;
    Button buttonAdd, buttonEdit, buttonDelete;
    ListView listViewTasks;

    ArrayList<String> tasks;
    ArrayAdapter<String> adapter;

    int selectedIndex = -1;
    boolean isEditing = false; // track edit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTask = findViewById(R.id.editTextTask);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonEdit = findViewById(R.id.buttonEdit);
        buttonDelete = findViewById(R.id.buttonDelete);
        listViewTasks = findViewById(R.id.listViewTasks);

        tasks = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_activated_1,
                tasks);

        listViewTasks.setAdapter(adapter);
        listViewTasks.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // CLICK = SELECT ONLY (NO AUTO EDIT)
        listViewTasks.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedIndex = position;
                listViewTasks.setItemChecked(position, true);
            }
        });

        // ADD BUTTON
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Prevent adding if currently editing
                if (isEditing) {
                    Toast.makeText(MainActivity.this, "Finish editing first before adding new note", Toast.LENGTH_SHORT).show();
                    return;
                }

                String task = editTextTask.getText().toString().trim();

                if (!task.isEmpty()) {
                    tasks.add(task);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(MainActivity.this, "Note added", Toast.LENGTH_SHORT).show();
                    resetSelection();

                } else {
                    Toast.makeText(MainActivity.this, "Please enter a note", Toast.LENGTH_SHORT).show();
                }
            }
        });

        
        buttonEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (selectedIndex == -1) {
                    Toast.makeText(MainActivity.this, "Select a note first", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!isEditing) {
                    // STEP 1: LOAD TEXT AND DISABLE ADD BUTTON
                    editTextTask.setText(tasks.get(selectedIndex));
                    isEditing = true;
                    buttonAdd.setEnabled(false); // disable Add button during edit
                    Toast.makeText(MainActivity.this, "Now edit and press EDIT again", Toast.LENGTH_SHORT).show();
                } else {
                    // STEP 2: SAVE EDIT AND ENABLE ADD BUTTON
                    String updatedTask = editTextTask.getText().toString().trim();

                    if (!updatedTask.isEmpty()) {
                        tasks.set(selectedIndex, updatedTask);
                        adapter.notifyDataSetChanged();

                        Toast.makeText(MainActivity.this, "Note updated", Toast.LENGTH_SHORT).show();
                        resetSelection();
                    } else {
                        Toast.makeText(MainActivity.this, "Enter updated note", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // DELETE BUTTON
        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (selectedIndex != -1) {
                    tasks.remove(selectedIndex);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(MainActivity.this, "Note deleted", Toast.LENGTH_SHORT).show();
                    resetSelection();
                } else {
                    Toast.makeText(MainActivity.this, "Select a note first", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // RESET SELECTION AND STATE
    private void resetSelection() {
        editTextTask.setText("");
        listViewTasks.clearChoices();
        selectedIndex = -1;
        isEditing = false;
        buttonAdd.setEnabled(true); // enable Add button after reset
    }
}