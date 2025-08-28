package lk.dp.healthcare.healthcare.model.staff;

import lk.dp.healthcare.healthcare.security.Permission;
import java.util.*;

public class StaffGroup implements StaffComponent {
    private final String name;
    private final EnumSet<Permission> own = EnumSet.noneOf(Permission.class);
    private final List<StaffComponent> children = new ArrayList<>();
    private StaffGroup parent;

    public StaffGroup(String name) { this.name = name; }

    public StaffGroup with(Permission... perms) {
        own.addAll(EnumSet.of(perms[0], perms));
        return this;
    }

    void setParent(StaffGroup p) { this.parent = p; }
    public StaffGroup getParent() { return parent; }

    @Override public String getName() {
        return name;
    }
    @Override public Set<Permission> getOwnPermissions() {
        return own;
    }

    @Override public void add(StaffComponent c) {
        children.add(c);
        if (c instanceof StaffGroup g) g.setParent(this);
        if (c instanceof StaffMember m) m.setParent(this);
    }

    @Override
    public void remove(StaffComponent c) {
        children.remove(c);
    }

    @Override
    public List<StaffComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override public String toString() {
        return name;
    }
}

