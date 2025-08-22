package jcifs.spnego;

import jcifs.CIFSException;

public class SpnegoException extends CIFSException {
    private static final long serialVersionUID = -4591854684249021395L;

    public SpnegoException() {
    }

    public SpnegoException(String str) {
        super(str);
    }

    public SpnegoException(String str, Throwable th2) {
        super(str, th2);
    }

    public SpnegoException(Throwable th2) {
        super(th2);
    }
}
