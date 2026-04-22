package com.example.starsgallery.service;

import com.example.starsgallery.beans.Celebrity;
import com.example.starsgallery.dao.IRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire centralisé des données de célébrités.
 * Implémente le pattern Singleton pour un accès global unique.
 */
public class CelebrityProvider implements IRepository<Celebrity> {
    private final List<Celebrity> people;
    private static CelebrityProvider instance;

    private CelebrityProvider() {
        people = new ArrayList<>();
        initializeData();
    }

    public static synchronized CelebrityProvider get() {
        if (instance == null) {
            instance = new CelebrityProvider();
        }
        return instance;
    }

    private void initializeData() {
        people.add(new Celebrity("Emma Watson", "https://i.imgur.com/EmWat.jpg", 4.8f));
        people.add(new Celebrity("Tom Cruise", "https://i.imgur.com/TomCr.jpg", 4.1f));
        people.add(new Celebrity("Scarlett Johansson", "https://i.imgur.com/ScarJo.jpg", 4.9f));
        people.add(new Celebrity("Leonardo DiCaprio", "https://i.imgur.com/LeoD.jpg", 4.5f));
        people.add(new Celebrity("Meryl Streep", "https://i.imgur.com/MerylS.jpg", 5.0f));
        people.add(new Celebrity("Robert Downey Jr.", "https://i.imgur.com/RDJ.jpg", 4.6f));
    }

    @Override
    public void add(Celebrity item) {
        people.add(item);
    }

    @Override
    public boolean edit(Celebrity item) {
        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).getIdentifier() == item.getIdentifier()) {
                people.set(i, item);
                return true;
            }
        }
        return false;
    }

    @Override
    public void remove(Celebrity item) {
        people.remove(item);
    }

    @Override
    public Celebrity getById(int id) {
        for (Celebrity c : people) {
            if (c.getIdentifier() == id) return c;
        }
        return null;
    }

    @Override
    public List<Celebrity> getAll() {
        return new ArrayList<>(people);
    }
}
