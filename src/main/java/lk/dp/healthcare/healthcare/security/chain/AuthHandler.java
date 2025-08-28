package lk.dp.healthcare.healthcare.security.chain;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

public interface AuthHandler {
    void setNext(AuthHandler next);
    AuthResult handle(AuthRequest request);
}
