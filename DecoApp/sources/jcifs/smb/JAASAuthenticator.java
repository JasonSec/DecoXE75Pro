package jcifs.smb;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.security.auth.Subject;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.UnsupportedCallbackException;
import javax.security.auth.login.Configuration;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;
import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JAASAuthenticator extends Kerb5Authenticator implements CallbackHandler, o0 {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) JAASAuthenticator.class);
    private static final long serialVersionUID = -1648420815038372844L;
    private Subject cachedSubject;
    private Configuration configuration;
    private String serviceName;

    public JAASAuthenticator() {
        this("jcifs");
    }

    public JAASAuthenticator(String str) {
        super((Subject) null);
        this.serviceName = str;
    }

    public JAASAuthenticator(String str, String str2, String str3) {
        this((Map<String, ?>) new HashMap(), str, str2, str3);
    }

    public JAASAuthenticator(String str, String str2, String str3, String str4) {
        super((Subject) null, str2, str3, str4);
        this.serviceName = str;
    }

    public JAASAuthenticator(Map<String, ?> map, String str, String str2, String str3) {
        super((Subject) null, str, str2, str3);
        this.serviceName = "static";
        this.configuration = new StaticJAASConfiguration(map);
    }

    protected static void cloneInternal(JAASAuthenticator jAASAuthenticator, JAASAuthenticator jAASAuthenticator2) {
        Kerb5Authenticator.cloneInternal(jAASAuthenticator, jAASAuthenticator2);
        jAASAuthenticator.serviceName = jAASAuthenticator2.serviceName;
        jAASAuthenticator.configuration = jAASAuthenticator2.configuration;
        jAASAuthenticator.cachedSubject = jAASAuthenticator2.cachedSubject;
    }

    public Kerb5Authenticator clone() {
        JAASAuthenticator jAASAuthenticator = new JAASAuthenticator();
        cloneInternal(jAASAuthenticator, this);
        return jAASAuthenticator;
    }

    public synchronized Subject getSubject() {
        Subject subject = this.cachedSubject;
        if (subject != null) {
            return subject;
        }
        try {
            Logger logger = log;
            logger.debug("Logging on");
            Subject subject2 = super.getSubject();
            LoginContext loginContext = this.configuration != null ? new LoginContext(this.serviceName, subject2, this, this.configuration) : subject2 != null ? new LoginContext(this.serviceName, subject2, this) : new LoginContext(this.serviceName, this);
            loginContext.login();
            Subject subject3 = loginContext.getSubject();
            if (logger.isDebugEnabled()) {
                logger.debug("Got subject: " + subject3.getPrincipals());
            }
            if (logger.isTraceEnabled()) {
                logger.trace("Got subject " + subject3);
            }
            this.cachedSubject = subject3;
            return subject3;
        } catch (LoginException e10) {
            log.error("Failed to create login context", (Throwable) e10);
            this.cachedSubject = new Subject();
            return null;
        }
    }

    public void handle(Callback[] callbackArr) throws IOException, UnsupportedCallbackException {
        for (NameCallback nameCallback : callbackArr) {
            Logger logger = log;
            if (logger.isDebugEnabled()) {
                logger.debug("Got callback " + nameCallback.getClass().getName());
            }
            if (nameCallback instanceof NameCallback) {
                NameCallback nameCallback2 = nameCallback;
                String specifiedUserDomain = getSpecifiedUserDomain();
                if (!(getUsername() == null || specifiedUserDomain == null)) {
                    nameCallback2.setName(getUsername() + "@" + specifiedUserDomain);
                }
            } else if (nameCallback instanceof PasswordCallback) {
                PasswordCallback passwordCallback = (PasswordCallback) nameCallback;
                if (getPassword() != null) {
                    passwordCallback.setPassword(getPassword().toCharArray());
                }
            }
        }
    }

    public boolean isAnonymous() {
        return false;
    }

    public boolean isGuest() {
        return false;
    }

    public void refresh() throws CIFSException {
        log.debug("Refreshing JAAS credentials");
        this.cachedSubject = null;
    }

    public b renew() {
        log.debug("Renewing credentials");
        this.cachedSubject = null;
        getSubject();
        return this;
    }
}
