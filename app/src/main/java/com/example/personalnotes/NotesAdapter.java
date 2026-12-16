package com.example.personalnotes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class NotesAdapter extends ArrayAdapter<Note> {
    public NotesAdapter(Context context, List<Note> notes) {
        super(context, 0, notes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_note, parent, false);
        }
        Note note = getItem(position);
        TextView title = view.findViewById(R.id.noteItemTitle);
        TextView preview = view.findViewById(R.id.noteItemPreview);
        title.setText(note == null ? "" : note.getTitle());
        String content = note == null ? "" : note.getContent().replace('\n', ' ');
        preview.setText(content.length() > 75 ? content.substring(0, 75) + "…" : content);
        return view;
    }
}
