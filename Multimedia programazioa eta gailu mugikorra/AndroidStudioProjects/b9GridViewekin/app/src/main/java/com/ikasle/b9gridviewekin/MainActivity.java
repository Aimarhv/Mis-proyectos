package com.ikasle.b9gridviewekin;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] hizkuntzak = {
            "Gaztelania", "Euskara", "Ingelesa", "Alemana", "Norvegiera",
            "Frantsesa", "Italiera", "Portugesa", "Katalana", "Galiziera",
            "Nederlandera", "Suediera", "Daniera", "Finlandiera", "Poloniera",
            "Txekiera", "Errumaniera", "Hungariera", "Grekoa", "Errusiera",
            "Ukrainera", "Turkiera", "Arabiera", "Hebreera", "Hindia",
            "Txinera", "Japoniera", "Koreera", "Esperantoa", "Irlandera"
    };

    private final String[] esaldiak = {
            "No hay sábado sin sol, ni mofeta sin olor",
            "Ez dago larunbatik eguzkirik gabe, ezta mofetarik usainik gabe",
            "There is no Saturday without sun, nor skunk without smell",
            "Es gibt keinen Samstag ohne Sonne und kein Stinktier ohne Geruch",
            "Det finnes ingen lørdag uten sol, og ingen stinkdyr uten lukt",
            "Il n'y a pas de samedi sans soleil, ni de mouffette sans odeur",
            "Non c'è sabato senza sole, né moffetta senza odore",
            "Não há sábado sem sol, nem gambá sem cheiro",
            "No hi ha dissabte sense sol, ni mofeta sense olor",
            "Non hai sábado sen sol, nin mofeta sen cheiro",
            "Er is geen zaterdag zonder zon, en geen stinkdier zonder geur",
            "Det finns ingen lördag utan sol, och ingen skunk utan lukt",
            "Der er ingen lørdag uden sol, og intet stinkdyr uden lugt",
            "Ei ole lauantaita ilman aurinkoa, eikä haisunäätää ilman hajua",
            "Nie ma soboty bez słońca ani skunksa bez zapachu",
            "Není sobota bez slunce ani skunk bez zápachu",
            "Nu există sâmbătă fără soare, nici sconcs fără miros",
            "Nincs szombat napsütés nélkül, sem bűzös borz szag nélkül",
            "Δεν υπάρχει Σάββατο χωρίς ήλιο, ούτε μεφίτιδα χωρίς μυρωδιά",
            "Нет субботы без солнца и скунса без запаха",
            "Немає суботи без сонця, ні скунса без запаху",
            "Güneşsiz cumartesi, kokusuz kokarca olmaz",
            "لا يوجد سبت بلا شمس، ولا ظربان بلا رائحة",
            "אין שבת בלי שמש, ואין בואש בלי ריח",
            "धूप के बिना कोई शनिवार नहीं, और गंध के बिना कोई स्कंक नहीं",
            "没有不出太阳的星期六，也没有不臭的臭鼬",
            "太陽のない土曜日はなく、においのないスカンクもいない",
            "해 없는 토요일은 없고, 냄새 없는 스컹크도 없다",
            "Ne estas sabato sen suno, nek mefito sen odoro",
            "Níl Satharn gan ghrian, ná scúnc gan bholadh"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hizkuntzarik aukeratu gabe: "Ez da larunbata eta euria ari du" (layout-ean)
        TextView tvEsaldia = findViewById(R.id.tvEsaldia);
        GridView gvHizkuntzak = findViewById(R.id.gvHizkuntzak);

        // Grid-ean hizkuntzaren izena bakarrik
        ArrayAdapter<String> adaptadorea = new ArrayAdapter<>(
                this, R.layout.listado, R.id.tvHizkuntza, hizkuntzak);
        gvHizkuntzak.setAdapter(adaptadorea);

        gvHizkuntzak.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tvEsaldia.setText(esaldiak[position]);
            }
        });
    }
}
