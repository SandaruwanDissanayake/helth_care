package lk.dp.healthcare.healthcare.security.service;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;
import lk.dp.healthcare.healthcare.util.PasswordUtils;

public class EncryptionDecorator extends AuthServiceDecorator {
    public EncryptionDecorator(AuthenticationService wrapped) { super(wrapped); }

    @Override
    public AuthResult authenticate(AuthRequest request) {
        // hash plaintext using PasswordUtils (SHA-256 / BCrypt recommended)
        String hashed = PasswordUtils.hash(request.getPassword());
        AuthRequest hashedReq = request.withPassword(hashed);
        return wrapped.authenticate(hashedReq);
    }
}

