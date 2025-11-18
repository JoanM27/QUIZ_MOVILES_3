package com.example.quiz_moviles_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private LinearLayout llMenuOptions;
    private List<String> menuItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        llMenuOptions = findViewById(R.id.llMenuOptions);
        menuItems = new ArrayList<>();

        // Parse menu.xml
        parseMenuXml();

        // Add buttons for each menu item
        for (String item : menuItems) {
            Button button = new Button(this);
            button.setText(item);
            button.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String text = ((Button) v).getText().toString();
                    if (text.equals("Datos Personales")) {
                        startActivity(new Intent(MenuActivity.this, DatosPersonalesActivity.class));
                    } else if (text.equals("Componentes no programados")) {
                        startActivity(new Intent(MenuActivity.this, ComponentesActivity.class));
                    }
                }
            });
            llMenuOptions.addView(button);
        }
    }

    private void parseMenuXml() {
        try {
            XmlPullParser parser = getResources().getXml(R.xml.menu);

            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG && "item".equals(parser.getName())) {
                    String name = parser.getAttributeValue(null, "name");
                    if (name != null) {
                        menuItems.add(name);
                    }
                }
                eventType = parser.next();
            }
        } catch (XmlPullParserException | IOException e) {
            e.printStackTrace();
        }
    }
}
