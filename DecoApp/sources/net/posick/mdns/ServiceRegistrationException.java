package net.posick.mdns;

import java.io.IOException;

public class ServiceRegistrationException extends IOException {
    private static final long serialVersionUID = 201603191238L;
    private Reason reason;

    public enum Reason {
        NO_INSTANCE_NAME,
        NO_TARGET,
        SERVICE_NAME_ALREADY_EXISTS,
        UNKNOWN
    }

    public ServiceRegistrationException(Reason reason2) {
        this.reason = reason2;
    }

    public ServiceRegistrationException(Reason reason2, String str) {
        super(str);
        this.reason = reason2;
    }

    public ServiceRegistrationException(Reason reason2, String str, Throwable th2) {
        super(str, th2);
        this.reason = reason2;
    }

    public ServiceRegistrationException(Reason reason2, Throwable th2) {
        super(th2);
        this.reason = reason2;
    }

    public Reason getReason() {
        return this.reason;
    }

    public void setReason(Reason reason2) {
        this.reason = reason2;
    }

    public String toString() {
        String name = getClass().getName();
        String localizedMessage = getLocalizedMessage();
        if (localizedMessage != null) {
            return name + ": [Reason: " + this.reason + "] " + localizedMessage;
        }
        return name + ": [Reason: " + this.reason + "]";
    }
}
