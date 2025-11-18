package com.example.quiz_moviles_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ComponentesActivity extends AppCompatActivity {

    private ListView lvComponentes;
    private List<String> componentes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_componentes);

        lvComponentes = findViewById(R.id.lvComponentes);
        componentes = new ArrayList<>();

        // Parse componentes.xml
        parseComponentes();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, componentes);
        lvComponentes.setAdapter(adapter);

        lvComponentes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Go to Componentes detail
                startActivity(new Intent(ComponentesActivity.this, ComponentesDetailActivity.class));
            }
        });
    }

    private void parseComponentes() {
        try {
            XmlPullParser parser = getResources().getXml(R.xml.componentes);

            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG && "componente".equals(parser.getName())) {
                    String nombre = parser.getAttributeValue(null, "nombre");
                    String descripcion = parser.getAttributeValue(null, "descripcion");
                    if (nombre != null) {
                        componentes.add(nombre + ": " + descripcion);
                    }
                }
                eventType = parser.next();
            }
        } catch (XmlPullParserException | IOException e) {
            e.printStackTrace();
        }
    }
}
