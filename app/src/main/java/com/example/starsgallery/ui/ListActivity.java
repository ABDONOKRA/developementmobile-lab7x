package com.example.starsgallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.app.ShareCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starsgallery.R;
import com.example.starsgallery.adapter.CelebrityAdapter;
import com.example.starsgallery.service.CelebrityProvider;

/**
 * Activité principale affichant la liste des célébrités avec recherche et partage.
 */
public class ListActivity extends AppCompatActivity {

    private CelebrityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        configureRecycler();
    }

    private void configureRecycler() {
        RecyclerView recyclerView = findViewById(R.id.celebrity_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new CelebrityAdapter(this, CelebrityProvider.get().getAll());
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.gallery_menu, menu);

        MenuItem searchItem = menu.findItem(R.id.menu_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (adapter != null) {
                    adapter.getFilter().filter(newText);
                }
                return true;
            }
        });

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_share) {
            shareApp();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void shareApp() {
        String shareMsg = "Découvrez ma Galerie de Stars !";
        ShareCompat.IntentBuilder.from(this)
                .setType("text/plain")
                .setChooserTitle("Partager via")
                .setText(shareMsg)
                .startChooser();
    }
}
