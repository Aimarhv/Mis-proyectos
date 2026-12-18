package com.ikasle.androidadibideaiigo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import androidx.room.RoomDatabase;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvErregistroak = findViewById(R.id.tvErregistroak);

        // 'DBRoom' datu-basea Room bidez sortu (1. bertsioa)
        AppDatabase db = Room.databaseBuilder(this, AppDatabase.class, "DBRoom")
                .allowMainThreadQueries()
                .setJournalMode(RoomDatabase.JournalMode.TRUNCATE)
                .build();
        ErabiltzaileaDao dao = db.erabiltzaileaDao();

        // Berriro exekutatzean erregistroak bikoiztu ez daitezen
        dao.ezabatuGuztiak();

        // 5 erabiltzaile txertatu
        for (int i = 1; i <= 5; i++) {
            dao.txertatu(new Erabiltzailea(i, "Erabiltzailea " + i));
        }

        // Egiaztatzeko: erregistroak pantailan erakutsi
        StringBuilder testua = new StringBuilder();
        for (Erabiltzailea e : dao.guztiak()) {
            testua.append(e.kodea).append(" - ").append(e.izena).append("\n");
        }
        tvErregistroak.setText(testua.toString());
    }
}
