package com.enset.aspects;

public class SecurityContext {
    private static String username = "anonymous";
    private static String role = "GUEST";

    public static void authenticate(String user, String password, String userRole) {
        if ("admin".equals(user) && "1234".equals(password)) {
            username = user;
            role = userRole;
            System.out.println("[Security] Authentification réussie pour : " + username + " (" + role + ")");
        } else {
            throw new SecurityException("Échec d'authentification : identifiants invalides.");
        }
    }

    public static void logout() {
        username = "anonymous";
        role = "GUEST";
    }

    public static boolean hasRole(String requiredRole) {
        return requiredRole.equals(role);
    }

    public static String getUsername() {
        return username;
    }
}