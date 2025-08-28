package lk.dp.healthcare.healthcare.model.staff;

import lk.dp.healthcare.healthcare.security.Permission;
import java.util.List;
import java.util.Set;

public interface StaffComponent {
    String getName();

    // permissions assigned directly to this node (group or member)
    Set<Permission> getOwnPermissions();

    // composite ops (default = unsupported for leaves)
    default void add(StaffComponent c) {
        throw new UnsupportedOperationException();
    }
    default void remove(StaffComponent c) {
        throw new UnsupportedOperationException();
    }
    default List<StaffComponent> getChildren() {
        return List.of();
    }
}
