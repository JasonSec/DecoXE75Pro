package jcifs.smb;

public abstract class r {

    /* renamed from: c  reason: collision with root package name */
    private static r f91987c;

    /* renamed from: a  reason: collision with root package name */
    private String f91988a;

    /* renamed from: b  reason: collision with root package name */
    private SmbAuthException f91989b;

    public static r a() {
        return f91987c;
    }

    public static NtlmPasswordAuthenticator e(String str, SmbAuthException smbAuthException) {
        return f(f91987c, str, smbAuthException);
    }

    public static NtlmPasswordAuthenticator f(r rVar, String str, SmbAuthException smbAuthException) {
        NtlmPasswordAuthenticator b10;
        if (rVar == null) {
            return null;
        }
        synchronized (rVar) {
            rVar.f91988a = str;
            rVar.f91989b = smbAuthException;
            b10 = rVar.b();
        }
        return b10;
    }

    public static synchronized void g(r rVar) {
        synchronized (r.class) {
            if (f91987c == null) {
                f91987c = rVar;
            }
        }
    }

    /* access modifiers changed from: protected */
    public NtlmPasswordAuthenticator b() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final SmbAuthException c() {
        return this.f91989b;
    }

    /* access modifiers changed from: protected */
    public final String d() {
        return this.f91988a;
    }
}
