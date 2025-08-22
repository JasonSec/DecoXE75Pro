package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.h;

class m<T> extends h<T> {

    /* renamed from: o  reason: collision with root package name */
    private final boolean f12970o;

    /* renamed from: p  reason: collision with root package name */
    private final Object f12971p;

    /* renamed from: q  reason: collision with root package name */
    private final c<?, T> f12972q;

    m(@NonNull h<T> hVar) {
        super(hVar.f12902e.Z(), hVar.f12898a, hVar.f12899b, (h.c) null, hVar.f12901d);
        this.f12972q = hVar.G();
        this.f12970o = hVar.L();
        this.f12903f = hVar.f12903f;
        this.f12971p = hVar.H();
    }

    @NonNull
    public c<?, T> G() {
        return this.f12972q;
    }

    @Nullable
    public Object H() {
        return this.f12971p;
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return this.f12970o;
    }

    public boolean Q() {
        return true;
    }

    public boolean S() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public void V(int i10) {
    }

    /* access modifiers changed from: package-private */
    public void w(@NonNull h<T> hVar, @NonNull h.e eVar) {
    }
}
