package lk.dp.healthcare.healthcare.security.service;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

public abstract class AuthServiceDecorator implements AuthenticationService {
    protected final AuthenticationService wrapped;
    public AuthServiceDecorator(AuthenticationService wrapped) {
        this.wrapped = wrapped;
    }
}

