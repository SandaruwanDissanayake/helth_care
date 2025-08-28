package lk.dp.healthcare.healthcare.model.staff;

import lk.dp.healthcare.healthcare.security.Permission;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

public class StaffMember implements StaffComponent {
    private final String name;
    private final EnumSet<Permission> own = EnumSet.noneOf(Permission.class);
    private StaffGroup parent; // optional, to compute inherited perms

    public StaffMember(String name) { this.name = name; }

    public StaffMember with(Permission... perms) {
        own.addAll(EnumSet.of(perms[0], perms));
        return this;
    }

    void setParent(StaffGroup p) { this.parent = p; }

    @Override public String getName() { return name; }
    @Override public Set<Permission> getOwnPermissions() { return own; }

    public Set<Permission> getEffectivePermissions() {
        EnumSet<Permission> eff = EnumSet.copyOf(own);
        StaffGroup cur = parent;
        while (cur != null) {
            eff.addAll(cur.getOwnPermissions());
            cur = cur.getParent();
        }
        return eff;
    }

    @Override public String toString() {
        return name;
    }
    @Override public int hashCode() {
        return Objects.hash(name);
    }
}
