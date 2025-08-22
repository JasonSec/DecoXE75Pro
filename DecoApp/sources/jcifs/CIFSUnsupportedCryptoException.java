package jcifs;

public class CIFSUnsupportedCryptoException extends RuntimeCIFSException {
    private static final long serialVersionUID = -6350312430383107348L;

    public CIFSUnsupportedCryptoException() {
    }

    public CIFSUnsupportedCryptoException(String str) {
        super(str);
    }

    public CIFSUnsupportedCryptoException(String str, Throwable th2) {
        super(str, th2);
    }

    public CIFSUnsupportedCryptoException(Throwable th2) {
        super(th2);
    }
}
