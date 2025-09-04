package lk.dp.healthcare.healthcare.security.service;

import lk.dp.healthcare.healthcare.security.chain.AuthHandler;
import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

public class BasicAuthenticationService implements AuthenticationService {
    private final AuthHandler head;

    public BasicAuthenticationService(AuthHandler head) {

        this.head = head;
    }

    @Override
    public AuthResult authenticate(AuthRequest request) {

        return head.handle(request);
    }
}

