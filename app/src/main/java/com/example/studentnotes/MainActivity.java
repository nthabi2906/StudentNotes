package com.example.studentnotes;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

public class                                                                                                                                                                   MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect Java to XML components
        EditText studentName = findViewById(R.id.studentName);
        EditText studentNote = findViewById(R.id.studentNote);

        Button saveButton = findViewById(R.id.saveButton);
        Button clearButton = findViewById(R.id.clearButton);

        TextView displayNote = findViewById(R.id.displayNote);

        // Save button functionality
        saveButton.setOnClickListener(v -> {

            String name = studentName.getText().toString();
            String note = studentNote.getText().toString();
            if(name.isEmpty() && note.isEmpty()){
                Toast.makeText(this, "Please enter your name and your notes.",Toast.LENGTH_SHORT).show();
            }
            else if(!name.isEmpty() && note.isEmpty()){
                Toast.makeText(this, "Please enter your notes.",Toast.LENGTH_SHORT).show();
            }
            else if(name.isEmpty() && !note.isEmpty()){
                Toast.makeText(this, "Please enter your notes.",Toast.LENGTH_SHORT).show();
            }
            else{
                displayNote.setText("Student: " + name +
                        "\nNote: " + note);
                Snackbar.make(v,"Note saved successfully!",Snackbar.LENGTH_LONG).show();
            }

        });

        // Clear button functionality
        clearButton.setOnClickListener(v -> {

            studentName.setText("");
            studentNote.setText("");

            displayNote.setText("Your saved note will appear here.");
            Toast.makeText(this,"You have cleared your notes😁",Toast.LENGTH_SHORT).show();

        });
    }
}