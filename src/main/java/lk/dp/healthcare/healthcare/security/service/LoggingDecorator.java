package lk.dp.healthcare.healthcare.security.service;

import lk.dp.healthcare.healthcare.security.auth.AuthRequest;
import lk.dp.healthcare.healthcare.security.auth.AuthResult;
import java.time.LocalDateTime;

public class LoggingDecorator extends AuthServiceDecorator {
    public LoggingDecorator(AuthenticationService wrapped) { super(wrapped); }

    @Override
    public AuthResult authenticate(AuthRequest request) {
        System.out.println(LocalDateTime.now() + " - AUTH ATTEMPT user=" + request.getUsername());
        AuthResult res = wrapped.authenticate(request);
        System.out.println(LocalDateTime.now() + " - AUTH RESULT user=" + request.getUsername() + " => " + (res.isSuccess() ? "SUCCESS" : "FAIL: " + res.getMessage()));
        return res;
    }
}

