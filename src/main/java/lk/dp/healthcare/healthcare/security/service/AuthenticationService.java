package lk.dp.healthcare.healthcare.security.service;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;

public interface AuthenticationService {
    AuthResult authenticate(AuthRequest request);
}

