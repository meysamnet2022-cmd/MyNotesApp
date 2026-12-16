package com.example.personalnotes;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends Activity {
    private DatabaseHelper database;
    private NotesAdapter adapter;
    private ListView notesList;
    private TextView emptyText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        database = new DatabaseHelper(this);
        notesList = findViewById(R.id.notesList);
        emptyText = findViewById(R.id.emptyText);

        Button addButton = findViewById(R.id.addButton);
        Button aboutButton = findViewById(R.id.aboutButton);

        addButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddNoteActivity.class)));
        aboutButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class)));

        notesList.setOnItemClickListener((parent, view, position, id) -> {
            Note note = adapter.getItem(position);
            if (note != null) {
                Intent intent = new Intent(MainActivity.this, NoteDetailActivity.class);
                intent.putExtra("note_id", note.getId());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        List<Note> notes = database.getAllNotes();
        adapter = new NotesAdapter(this, notes);
        notesList.setAdapter(adapter);
        emptyText.setVisibility(notes.isEmpty() ? View.VISIBLE : View.GONE);
        notesList.setVisibility(notes.isEmpty() ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (database != null) database.close();
    }
}
