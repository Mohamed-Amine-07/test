package com.generix.legalreferential.service.cache;

import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Cache simple et léger pour les lookups fréquents
 * Évite les requêtes répétées sans overhead complexe
 */
@Component
public class SimpleLookupCache {

    // Cache pour les validations SIREN (TTL implicite par redémarrage)
    private final Map<String, Boolean> sirenValidCache = new ConcurrentHashMap<>();
    
    // Cache pour les validations SIRET
    private final Map<String, Boolean> siretValidCache = new ConcurrentHashMap<>();
    
    // Cache pour les instance IDs trouvés
    private final Map<String, Long> instanceIdCache = new ConcurrentHashMap<>();
    
    // Limite de taille pour éviter la fuite mémoire
    private static final int MAX_CACHE_SIZE = 1000;

    public Optional<Boolean> getSirenValid(String siren) {
        return Optional.ofNullable(sirenValidCache.get(siren));
    }

    public void putSirenValid(String siren, boolean isValid) {
        if (sirenValidCache.size() < MAX_CACHE_SIZE) {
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
