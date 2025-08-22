package org.bouncycastle.est.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import org.bouncycastle.est.q;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.d;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private d f98144a;

    /* renamed from: b  reason: collision with root package name */
    private final String f98145b;

    /* renamed from: c  reason: collision with root package name */
    private final String f98146c;

    /* renamed from: d  reason: collision with root package name */
    private final char[] f98147d;

    /* renamed from: e  reason: collision with root package name */
    private SecureRandom f98148e;

    public e(String str, String str2, char[] cArr) {
        this.f98144a = new d();
        this.f98148e = new SecureRandom();
        this.f98145b = str;
        this.f98146c = str2;
        this.f98147d = cArr;
    }

    public e(String str, char[] cArr) {
        this((String) null, str, cArr);
    }

    public q a() throws OperatorCreationException {
        return new q(this.f98145b, this.f98146c, this.f98147d, this.f98148e, this.f98144a.b());
    }

    public e b(SecureRandom secureRandom) {
        this.f98148e = secureRandom;
        return this;
    }

    public e c(String str) {
        this.f98144a.d(str);
        return this;
    }

    public e d(Provider provider) {
        this.f98144a.e(provider);
        return this;
    }
}
