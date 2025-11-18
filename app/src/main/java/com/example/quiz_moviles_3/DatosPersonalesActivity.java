package com.example.quiz_moviles_3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;

public class DatosPersonalesActivity extends AppCompatActivity {

    private TextView tvNombre, tvEdad, tvEmail, tvTelefono;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos_personales);

        tvNombre = findViewById(R.id.tvNombre);
        tvEdad = findViewById(R.id.tvEdad);
        tvEmail = findViewById(R.id.tvEmail);
        tvTelefono = findViewById(R.id.tvTelefono);

        // Parse datos_personales.xml
        parseDatosPersonales();
    }

    private void parseDatosPersonales() {
        try {
            XmlPullParser parser = getResources().getXml(R.xml.datos_personales);

            int eventType = parser.getEventType();
            String nombre = "", edad = "", email = "", telefono = "";
            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG) {
                    String tagName = parser.getName();
                    if ("nombre".equals(tagName)) {
                        nombre = parser.nextText();
                    } else if ("edad".equals(tagName)) {
                        edad = parser.nextText();
                    } else if ("email".equals(tagName)) {
                        email = parser.nextText();
                    } else if ("telefono".equals(tagName)) {
                        telefono = parser.nextText();
                    }
                }
                eventType = parser.next();
            }

            tvNombre.setText("Nombre: " + nombre);
            tvEdad.setText("Edad: " + edad);
            tvEmail.setText("Email: " + email);
            tvTelefono.setText("Teléfono: " + telefono);
        } catch (XmlPullParserException | IOException e) {
            e.printStackTrace();
        }
    }
}
