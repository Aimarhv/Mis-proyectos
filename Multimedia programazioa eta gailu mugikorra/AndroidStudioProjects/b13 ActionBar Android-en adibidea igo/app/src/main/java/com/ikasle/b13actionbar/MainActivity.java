package com.ikasle.b13actionbar;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

public class MainActivity extends AppCompatActivity {

    private TextView txtMezua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtMezua = findViewById(R.id.txtMezua);
    }

    // ActionBar-eko menua sortu (menu_main.xml kargatu)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);

        // Bilatzailea konfiguratu
        MenuItem bilatuItem = menu.findItem(R.id.action_bilatu);
        SearchView bilatzailea = (SearchView) bilatuItem.getActionView();
        if (bilatzailea != null) {
            bilatzailea.setQueryHint(getString(R.string.bilatu_iradokizuna));
            bilatzailea.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    String mezua = getString(R.string.bilaketa_bidalita, query);
                    txtMezua.setText(mezua);
                    Toast.makeText(MainActivity.this, mezua, Toast.LENGTH_SHORT).show();
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    return false;
                }
            });
        }
        return true;
    }

    // ActionBar-eko aukera bat sakatzean
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_irten) {
            finish();
            return true;
        }

        if (id == R.id.action_bilatu) {
            // SearchView-ak berak kudeatzen du hedatzea
            return super.onOptionsItemSelected(item);
        }

        String mezua = getString(R.string.hautatutakoa, item.getTitle());
        txtMezua.setText(mezua);
        Toast.makeText(this, mezua, Toast.LENGTH_SHORT).show();
        return true;
    }
}
