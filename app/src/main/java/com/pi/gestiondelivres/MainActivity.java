package com.pi.gestiondelivres;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    SQLiteDatabase db;
    Button btnAjouterLivre;
    EditText edtISBN, edtTitre;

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

        btnAjouterLivre = findViewById(R.id.btnAjouterLivre);
        edtISBN = findViewById(R.id.edtISBN);
        edtTitre = findViewById(R.id.edtTitre);

        db=openOrCreateDatabase("BDLivres",MODE_PRIVATE,null);
        //création de table
        db.execSQL("create table if not exists livres(id integer primary key, isbn varchar, titre varchar)");
        //tester si la table livres est vide
     /*   Cursor li = db.rawQuery("select * from livres",null);
        if(li.getCount()==0){
            Toast.makeText(getApplicationContext(),"Table livres vide",Toast.LENGTH_LONG).show();
        }*/
        SQLiteStatement s = db.compileStatement("select count(*) from livres");
        long count = s.simpleQueryForLong();
        if (count ==0){
            Toast.makeText(getApplicationContext(),"Table livres vide",Toast.LENGTH_LONG).show();
            Toast.makeText(getApplicationContext(),String.valueOf(NewID()),Toast.LENGTH_LONG).show();
                   db.execSQL("insert into livres values(1,'619-23654','Le langage C')");
            db.execSQL("insert into livres values(2,'235-78965','Systèmes Temps Réel')");

        }
        btnAjouterLivre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteStatement s = db.compileStatement("select count(*) from livres where isbn=?");
                s.bindString(1, edtISBN.getText().toString());
                long count = s.simpleQueryForLong();
                if (count >0) {
                    Toast.makeText(getApplicationContext(),"Livre Existant!",Toast.LENGTH_LONG).show();

                }else {


                    String isbn = edtISBN.getText().toString();
                    String titre = edtTitre.getText().toString();
                    db.execSQL("insert into livres values(?,?,?)", new String[]{String.valueOf(NewID()), isbn, titre});
                    Toast.makeText(getApplicationContext(),"Livre ajouté avec succès!",Toast.LENGTH_LONG).show();

                }
            }
        });


    }
   long NewID(){
       Cursor a = db.rawQuery("select max(id) from livres",null);
       a.moveToFirst();
       return a.getLong(0)+1;
   }
}