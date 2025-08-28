package lk.dp.healthcare.healthcare.security;

import java.util.*;

public final class RbacPolicy {
    private static final EnumMap<Role, EnumSet<Permission>> MAP = new EnumMap<>(Role.class);

    static {
        MAP.put(Role.ADMIN, EnumSet.allOf(Permission.class));

        MAP.put(Role.DOCTOR, EnumSet.of(
                Permission.VIEW_DASHBOARD,
                Permission.VIEW_APPOINTMENTS,
                Permission.MANAGE_APPOINTMENTS,
                Permission.VIEW_PATIENTS,
                Permission.VIEW_DOCTORS

        ));

        MAP.put(Role.NURSE, EnumSet.of(
                Permission.VIEW_DASHBOARD,
                Permission.VIEW_APPOINTMENTS,
                Permission.VIEW_PATIENTS
        ));

        MAP.put(Role.RECEPTIONIST, EnumSet.of(
                Permission.VIEW_DASHBOARD,
                Permission.VIEW_APPOINTMENTS,
                Permission.MANAGE_APPOINTMENTS,
                Permission.VIEW_PATIENTS,
                Permission.MANAGE_PATIENTS,
                Permission.VIEW_PAYMENTS
        ));

        MAP.put(Role.ACCOUNTANT, EnumSet.of(
                Permission.VIEW_DASHBOARD,
                Permission.VIEW_PAYMENTS,
                Permission.MANAGE_PAYMENTS,
                Permission.VIEW_REPORTS,
                Permission.GENERATE_REPORTS
        ));
    }

    private RbacPolicy() {}

    public static Set<Permission> permissionsFor(Role role) {
        return Collections.unmodifiableSet(MAP.getOrDefault(role, EnumSet.noneOf(Permission.class)));
    }
}
