package com.example.personalnotes;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddNoteActivity extends Activity {
    private EditText titleInput;
    private EditText contentInput;
    private DatabaseHelper database;
    private int noteId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        database = new DatabaseHelper(this);
        titleInput = findViewById(R.id.titleInput);
        contentInput = findViewById(R.id.contentInput);
        Button saveButton = findViewById(R.id.saveButton);
        Button backButton = findViewById(R.id.backButton);

        noteId = getIntent().getIntExtra("note_id", -1);
        if (noteId != -1) {
            setTitle("ویرایش یادداشت");
            Note note = database.getNote(noteId);
            if (note != null) {
                titleInput.setText(note.getTitle());
                contentInput.setText(note.getContent());
            }
            saveButton.setText("ذخیره تغییرات");
        }

        saveButton.setOnClickListener(v -> saveNote());
        backButton.setOnClickListener(v -> finish());
    }

    private void saveNote() {
        String title = titleInput.getText().toString().trim();
        String content = contentInput.getText().toString().trim();

        if (title.isEmpty()) {
            titleInput.setError("لطفاً عنوان یادداشت را وارد کنید");
            titleInput.requestFocus();
            return;
        }
        if (content.isEmpty()) {
            contentInput.setError("لطفاً متن یادداشت را وارد کنید");
            contentInput.requestFocus();
            return;
        }

        if (noteId == -1) {
            database.addNote(title, content);
            Toast.makeText(this, "یادداشت ذخیره شد", Toast.LENGTH_SHORT).show();
        } else {
            database.updateNote(noteId, title, content);
            Toast.makeText(this, "تغییرات ذخیره شد", Toast.LENGTH_SHORT).show();
        }
        setResult(RESULT_OK);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (database != null) database.close();
    }
}
