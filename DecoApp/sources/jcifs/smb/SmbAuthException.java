package jcifs.smb;

public class SmbAuthException extends SmbException {
    private static final long serialVersionUID = -4248623847084793254L;

    SmbAuthException(int i10) {
        super(i10, (Throwable) null);
    }

    SmbAuthException(String str) {
        super(str);
    }

    SmbAuthException(String str, Throwable th2) {
        super(str, th2);
    }
}
