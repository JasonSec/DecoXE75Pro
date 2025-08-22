package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.params.c;

public class h extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final String f101808c = "SHA-512/256";

    /* renamed from: d  reason: collision with root package name */
    public static final String f101809d = "SHA3-256";

    /* renamed from: b  reason: collision with root package name */
    private final String f101810b;

    protected h(boolean z10, String str) {
        super(z10);
        this.f101810b = str;
    }

    public String f() {
        return this.f101810b;
    }
}
