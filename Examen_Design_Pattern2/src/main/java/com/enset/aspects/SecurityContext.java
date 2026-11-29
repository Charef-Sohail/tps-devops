package com.enset.aspects;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SecurityContext {
    private static String username = null;
    private static final Set<String> roles = new HashSet<>();

    public static void authenticate(String user, String password, String... userRoles) {
        if (("admin".equals(user) && "1234".equals(password)) ||
                ("user".equals(user) && "0000".equals(password))) {
            username = user;
            roles.clear();
            roles.addAll(Arrays.asList(userRoles));
            System.out.println("[Security] Connexion réussie : " + username + " | Rôles : " + roles);
        } else {
            throw new SecurityException("Échec d'authentification : username ou mot de passe incorrect.");
        }
    }

    public static void logout() {
        username = null;
        roles.clear();
        System.out.println("[Security] Utilisateur déconnecté.");
    }

    public static boolean isAuthenticated() {
        return username != null;
    }

    public static boolean hasRole(String role) {
        return roles.contains(role);
    }

    public static String getUsername() {
        return username != null ? username : "anonymous";
    }
}