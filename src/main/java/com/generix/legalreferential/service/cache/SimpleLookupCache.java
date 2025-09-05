package com.generix.legalreferential.service.cache;

import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Cache intelligent et sélectif pour les lookups vraiment répétés
 * Évite les requêtes répétées avec overhead minimal
 */
@Component
public class SimpleLookupCache {

    // Cache pour les validations SIREN (seulement si répétées)
    private final Map<String, Boolean> sirenValidCache = new ConcurrentHashMap<>();
    private final Map<String, Integer> sirenHitCount = new ConcurrentHashMap<>();

    // Cache pour les validations SIRET
    private final Map<String, Boolean> siretValidCache = new ConcurrentHashMap<>();

    // Cache pour les instance IDs trouvés
    private final Map<String, Long> instanceIdCache = new ConcurrentHashMap<>();

    // Limite de taille pour éviter la fuite mémoire
    private static final int MAX_CACHE_SIZE = 500;
    private static final int MIN_HITS_TO_CACHE = 2; // Cache seulement après 2 hits

    public Optional<Boolean> getSirenValid(String siren) {
        // Incrémenter le compteur de hits
        sirenHitCount.merge(siren, 1, Integer::sum);
        return Optional.ofNullable(sirenValidCache.get(siren));
    }

    public void putSirenValid(String siren, boolean isValid) {
        // Cache seulement si répété et si pas plein
        int hits = sirenHitCount.getOrDefault(siren, 0);
        if (hits >= MIN_HITS_TO_CACHE && sirenValidCache.size() < MAX_CACHE_SIZE) {
            sirenValidCache.put(siren, isValid);
        }
    }

    public Optional<Boolean> getSiretValid(String siret) {
        return Optional.ofNullable(siretValidCache.get(siret));
    }

    public void putSiretValid(String siret, boolean isValid) {
        if (siretValidCache.size() < MAX_CACHE_SIZE) {
            siretValidCache.put(siret, isValid);
        }
    }

    public Optional<Long> getInstanceId(String key) {
        return Optional.ofNullable(instanceIdCache.get(key));
    }

    public void putInstanceId(String key, Long instanceId) {
        if (instanceIdCache.size() < MAX_CACHE_SIZE) {
            instanceIdCache.put(key, instanceId);
        }
    }

    // Méthodes de maintenance
    public void clearAll() {
        sirenValidCache.clear();
        siretValidCache.clear();
        instanceIdCache.clear();
    }

    public int getTotalCacheSize() {
        return sirenValidCache.size() + siretValidCache.size() + instanceIdCache.size();
    }
}
