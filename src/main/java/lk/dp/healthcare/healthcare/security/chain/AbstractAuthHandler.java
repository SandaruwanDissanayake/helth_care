package lk.dp.healthcare.healthcare.security.chain;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

public abstract class AbstractAuthHandler implements AuthHandler {
    protected AuthHandler next;
    @Override public void setNext(AuthHandler next) {

        this.next = next;
    }
    protected AuthResult callNext(AuthRequest req) {
        return (next == null) ? AuthResult.success(req.getUsername(), null) : next.handle(req);
    }
}

