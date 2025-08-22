package org.bouncycastle.est.jcajce;

import java.util.Set;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.est.f;
import org.bouncycastle.est.g;

class d implements g {

    /* renamed from: a  reason: collision with root package name */
    private final i f98137a;

    /* renamed from: b  reason: collision with root package name */
    private final k f98138b;

    /* renamed from: c  reason: collision with root package name */
    private final int f98139c;

    /* renamed from: d  reason: collision with root package name */
    private final a f98140d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f98141e;

    /* renamed from: f  reason: collision with root package name */
    private final Long f98142f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f98143g;

    public d(i iVar, k kVar, int i10, a aVar, Set<String> set, Long l10, boolean z10) {
        this.f98137a = iVar;
        this.f98138b = kVar;
        this.f98139c = i10;
        this.f98140d = aVar;
        this.f98141e = set;
        this.f98142f = l10;
        this.f98143g = z10;
    }

    public boolean a() {
        return this.f98138b.a();
    }

    public f b() throws ESTException {
        try {
            return new b(new c(this.f98138b.b(), this.f98137a, this.f98139c, this.f98140d, this.f98141e, this.f98142f, this.f98143g));
        } catch (Exception e10) {
            throw new ESTException(e10.getMessage(), e10.getCause());
        }
    }
}
