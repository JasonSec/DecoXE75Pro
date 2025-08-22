package jcifs.pac;

import jcifs.CIFSException;

public class PACDecodingException extends CIFSException {
    private static final long serialVersionUID = 1;

    public PACDecodingException() {
        this((String) null, (Throwable) null);
    }

    public PACDecodingException(String str) {
        this(str, (Throwable) null);
    }

    public PACDecodingException(String str, Throwable th2) {
        super(str, th2);
    }

    public PACDecodingException(Throwable th2) {
        this((String) null, th2);
    }
}
