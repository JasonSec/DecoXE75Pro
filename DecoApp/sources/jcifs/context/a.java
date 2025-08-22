package jcifs.context;

import jcifs.CIFSException;
import jcifs.smb.NtlmPasswordAuthenticator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;
import tl.h;

public abstract class a extends Thread implements d {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f90660b = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: a  reason: collision with root package name */
    private boolean f90661a;

    public a() {
        Runtime.getRuntime().addShutdownHook(this);
    }

    public d a() {
        return f(new NtlmPasswordAuthenticator());
    }

    public boolean c() {
        return p() != null && !p().isAnonymous();
    }

    public boolean close() throws CIFSException {
        if (this.f90661a) {
            return false;
        }
        Runtime.getRuntime().removeShutdownHook(this);
        return false;
    }

    public h d() {
        return p();
    }

    public d f(h hVar) {
        return new c(this, hVar);
    }

    public boolean h(String str, Throwable th2) {
        return false;
    }

    public d k() {
        return f(p());
    }

    public d o() {
        return f(new NtlmPasswordAuthenticator((String) null, "GUEST", ""));
    }

    /* access modifiers changed from: protected */
    public abstract h p();

    public void run() {
        try {
            this.f90661a = true;
            close();
        } catch (CIFSException e10) {
            f90660b.warn("Failed to close context on shutdown", (Throwable) e10);
        }
    }
}
