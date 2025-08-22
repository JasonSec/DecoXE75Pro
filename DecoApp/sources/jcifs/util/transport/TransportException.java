package jcifs.util.transport;

import jcifs.CIFSException;

public class TransportException extends CIFSException {
    private static final long serialVersionUID = 3743631204022885618L;

    public TransportException() {
    }

    public TransportException(String str) {
        super(str);
    }

    public TransportException(String str, Throwable th2) {
        super(str, th2);
    }

    public TransportException(Throwable th2) {
        super(th2);
    }

    @Deprecated
    public Throwable getRootCause() {
        return getCause();
    }
}
