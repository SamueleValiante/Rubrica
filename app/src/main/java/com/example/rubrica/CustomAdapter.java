package com.example.rubrica;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;
import java.util.zip.Inflater;

public class CustomAdapter extends ArrayAdapter<Contatto>
{
    private LayoutInflater inflater;

    public CustomAdapter(Context ctx, int reside, List<Contatto> contatti)
    {
        super(ctx, reside, contatti);

        inflater = LayoutInflater.from(ctx);
    }

    @Override
    public View getView(int position, View v, ViewGroup parent)
    {
        v = inflater.inflate(R.layout.listelement, null);

        Contatto c = getItem(position);

        TextView nomecognome = v.findViewById(R.id.nomecognomelist);

        TextView telefono = v.findViewById(R.id.tellist);

        ImageView img = v.findViewById(R.id.image);

        String textNome = c.getNome() + " " + c.getCognome();

        String texttel = "" + c.getTelefono();

        nomecognome.setText(textNome);

        telefono.setText(texttel);

        img.setImageDrawable(c.getImg());

        nomecognome.setTag(position);
        telefono.setTag(position);
        img.setTag(position);

        return v;
    }
}
