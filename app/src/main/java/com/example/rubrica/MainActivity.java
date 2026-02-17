package com.example.rubrica;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ModelView modelView = new ViewModelProvider(this).get(ModelView.class);

        ArrayList<Contatto> contatti = new ArrayList<>();

        if(!modelView.getContatti().isEmpty())
            contatti = modelView.getContatti();

        ListView listView = findViewById(R.id.listView);

        CustomAdapter ca = new CustomAdapter(this, R.layout.listelement, contatti);

        listView.setAdapter(ca);

        Button inserisci = findViewById(R.id.inserisci);

        EditText nome = findViewById(R.id.nomeEdit);

        if(!modelView.getName().isEmpty())
            nome.setText(modelView.getName());

        nome.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {}
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                modelView.setName(""+charSequence);
            }
        });

        EditText cognome = findViewById(R.id.cognomeEdit);

        if(!modelView.getCognome().isEmpty())
            cognome.setText(modelView.getCognome());

        cognome.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {}
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                modelView.setCognome(""+charSequence);
            }
        });

        EditText telefono = findViewById(R.id.telEdit);

        if(!modelView.getTelefono().isEmpty())
            telefono.setText(modelView.getTelefono());

        telefono.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {}
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                modelView.setTelefono(""+charSequence);
            }
        });

        inserisci.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nomeS = nome.getText().toString();
                String cognomeS = cognome.getText().toString();
                Long tel = Long.valueOf(telefono.getText().toString());

                if(!nomeS.isEmpty() && !cognomeS.isEmpty() && tel > 0)
                {
                    Contatto c = new Contatto(nomeS, cognomeS, tel, getResources().getDrawable(R.drawable.contacts));

                    contatti.add(c);

                    ca.notifyDataSetChanged();
                }

            }
        });

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Conferma azione").setMessage("Sei sicuro di voler procedere con l'operazione?").setCancelable(false);


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Contatto c = (Contatto)listView.getItemAtPosition(i);

                builder.setPositiveButton("Sì", new DialogInterface.OnClickListener()
                {
                    public void onClick(DialogInterface dialog, int id)
                    {
                        contatti.remove(c);
                        ca.notifyDataSetChanged();
                    }
                });

                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        //
                    }
                });

                AlertDialog alert = builder.create();
                alert.show();
            }
        });
    }
}