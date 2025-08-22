package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.params.c;

public class r extends c {

    /* renamed from: c  reason: collision with root package name */
    public static final String f102053c = "SHA-256";

    /* renamed from: d  reason: collision with root package name */
    public static final String f102054d = "SHA-512";

    /* renamed from: e  reason: collision with root package name */
    public static final String f102055e = "SHAKE128";

    /* renamed from: f  reason: collision with root package name */
    public static final String f102056f = "SHAKE256";

    /* renamed from: b  reason: collision with root package name */
    private final String f102057b;

    public r(boolean z10, String str) {
        super(z10);
        this.f102057b = str;
    }

    public String f() {
        return this.f102057b;
    }
}
