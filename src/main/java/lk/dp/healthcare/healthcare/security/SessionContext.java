package lk.dp.healthcare.healthcare.security;

import java.util.EnumSet;
import java.util.Set;

public final class SessionContext {
    private static String username;
    private static Role role;
    private static final EnumSet<Permission> effective = EnumSet.noneOf(Permission.class);

    private SessionContext() {}

    public static void init(String user, Role r) {
        username = user;
        role = r;
        effective.clear();
        effective.addAll(RbacPolicy.permissionsFor(r));
    }

    public static String getUsername() { return username; }
    public static Role getRole() { return role; }
    public static Set<Permission> getPermissions() { return effective; }

    public static boolean has(Permission p) { return effective.contains(p); }

    public static void clear() {
        username = null;
        role = null;
        effective.clear();
    }
}

