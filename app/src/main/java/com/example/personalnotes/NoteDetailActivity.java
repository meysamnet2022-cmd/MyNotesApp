package com.example.personalnotes;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class NoteDetailActivity extends Activity {
    private DatabaseHelper database;
    private int noteId;
    private TextView titleView;
    private TextView contentView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_detail);

        database = new DatabaseHelper(this);
        noteId = getIntent().getIntExtra("note_id", -1);
        titleView = findViewById(R.id.detailTitle);
        contentView = findViewById(R.id.detailContent);

        Button editButton = findViewById(R.id.editButton);
        Button deleteButton = findViewById(R.id.deleteButton);
        Button backButton = findViewById(R.id.detailBackButton);

        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(NoteDetailActivity.this, AddNoteActivity.class);
            intent.putExtra("note_id", noteId);
            startActivity(intent);
        });

        deleteButton.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("حذف یادداشت")
                .setMessage("آیا از حذف این یادداشت مطمئن هستید؟")
                .setNegativeButton("انصراف", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("حذف", (dialog, which) -> {
                    database.deleteNote(noteId);
                    Toast.makeText(this, "یادداشت حذف شد", Toast.LENGTH_SHORT).show();
                    finish();
                }).show());

        backButton.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        Note note = database.getNote(noteId);
        if (note == null) {
            finish();
            return;
        }
        titleView.setText(note.getTitle());
        contentView.setText(note.getContent());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (database != null) database.close();
    }
}
