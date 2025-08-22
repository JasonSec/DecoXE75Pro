package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.m;
import com.bumptech.glide.request.transition.e;
import com.bumptech.glide.request.transition.g;
import com.bumptech.glide.request.transition.h;
import com.bumptech.glide.request.transition.i;
import com.bumptech.glide.request.transition.j;
import com.bumptech.glide.util.n;

public abstract class m<CHILD extends m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private g<? super TranscodeType> f19532a = e.c();

    private CHILD e() {
        return this;
    }

    /* renamed from: a */
    public final CHILD clone() {
        try {
            return (m) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    public final CHILD b() {
        return g(e.c());
    }

    /* access modifiers changed from: package-private */
    public final g<? super TranscodeType> d() {
        return this.f19532a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return n.d(this.f19532a, ((m) obj).f19532a);
        }
        return false;
    }

    @NonNull
    public final CHILD f(int i10) {
        return g(new h(i10));
    }

    @NonNull
    public final CHILD g(@NonNull g<? super TranscodeType> gVar) {
        this.f19532a = (g) com.bumptech.glide.util.m.d(gVar);
        return e();
    }

    @NonNull
    public final CHILD h(@NonNull j.a aVar) {
        return g(new i(aVar));
    }

    public int hashCode() {
        g<? super TranscodeType> gVar = this.f19532a;
        if (gVar != null) {
            return gVar.hashCode();
        }
        return 0;
    }
}
