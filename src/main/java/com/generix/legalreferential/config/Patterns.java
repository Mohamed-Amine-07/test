package com.generix.legalreferential.config;

public class Patterns {

    /**
     * Expression régulière pour valider un code pays parmi les valeurs autorisées :
     * - "FR" (France)
     * - "NC" (Nouvelle-Calédonie)
     * - "WF" (Wallis-et-Futuna)
     * - "PF" (Polynésie française)
     *
     * Cette contrainte est utilisée pour s'assurer que seuls ces codes pays sont acceptés.
     */
    public static final String CODE_PAYS = "^(FR|NC|WF|PF)$";

    /**
     * Expression régulière pour valider un numéro SIRET.
     * Un SIRET est un identifiant unique de 14 chiffres attribué aux établissements en France.
     *
     * - Doit contenir exactement 14 chiffres.
     * - Ne doit contenir que des caractères numériques.
     *
     * Exemple valide : "12345678901234"
     */
    public static final String SIRET = "\\d{14}";

    /**
     * Expression régulière pour valider un numéro SIREN.
     * Un SIREN est un identifiant unique de 9 chiffres attribué aux entreprises en France.
     *
     * - Doit contenir exactement 9 chiffres.
     * - Ne doit contenir que des caractères numériques.
     *
     * Exemple valide : "123456789"
     */
    public static final String SIREN = "\\d{9}";

    /**
     * Expression régulière permettant de valider une chaîne contenant uniquement :
     * - Des lettres (majuscules et minuscules) sans accents
     * - Des chiffres (0-9)
     * - Des espaces
     * - Des tirets (-)
     * - Des underscores (_)
     *
     * Utilisée notamment pour les identifiants comme l'identifiant de routage ou le suffixe d'adressage.
     */
    public static final String REGEX_ALPHANUMERIC_EXTENDED = "^[0-9A-Za-z \\-_]+$";

    /**
     * Expression régulière pour valider un matricule plateforme pour Flux 13.
     *
     * Contraintes :
     * - Doit contenir exactement 4 chiffres.
     * - Ne peut pas être "9999" ni "0000" (valeurs interdites en Flux 13).
     *
     * Exemple de valeurs valides : "1234", "5678", "0001", "9998"
     * Exemple de valeurs non valides : "9999", "0000", "12", "12345", "abcd"
     */
    public static final String REGEX_MATRICULE_PLATEFORME_FLUX13 = "^(?!0000$|9999$)\\d{4}$";

    /**
     * Expression régulière pour valider un matricule plateforme pour Flux 14.
     *
     * Contraintes :
     * - Doit contenir exactement 4 chiffres.
     * - Toutes les valeurs sont autorisées, y compris "0000" et "9999".
     *
     * Exemple de valeurs valides : "1234", "5678", "0000", "9999"
     * Exemple de valeurs non valides : "12", "12345", "abcd"
     */
    public static final String REGEX_MATRICULE_PLATEFORME_FLUX14 = "^\\d{4}$";

    /**
     * Expression régulière pour valider un matricule plateforme (legacy - utilisé par défaut pour Flux 13).
     * @deprecated Utiliser REGEX_MATRICULE_PLATEFORME_FLUX13 ou REGEX_MATRICULE_PLATEFORME_FLUX14 selon le contexte
     */
    @Deprecated
    public static final String REGEX_MATRICULE_PLATEFORME = REGEX_MATRICULE_PLATEFORME_FLUX13;

    /**
     * Format de date utilisé pour valider les dates au format "yyyy-MM-dd".
     *
     * Ce format correspond à :
     * - Année sur 4 chiffres (exemple : 2025)
     * - Mois sur 2 chiffres (exemple : 02 pour février)
     * - Jour sur 2 chiffres (exemple : 11 pour le 11 du mois)
     *
     * Exemple valide : "2025-02-11"
     * Exemple invalide : "25-02-11", "2025-2-11", "2025/02/11"
     */
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

    /**
     * Expression régulière pour valider une chaîne contenant uniquement des chiffres.
     *
     * - Correspond à une ou plusieurs occurrences de chiffres (0 à 9).
     * - La chaîne entière doit être composée uniquement de chiffres, sans autres caractères.
     * - Utilisée pour valider des champs numériques comme les identifiants ou les codes.
     *
     * Exemple valide : "123", "456789", "0"
     * Exemple invalide : "12a", "123.45", "abc"
     */
    public static final String DIGITS_ONLY_REGEX = "^\\d+$";

    public Patterns() {}
}
