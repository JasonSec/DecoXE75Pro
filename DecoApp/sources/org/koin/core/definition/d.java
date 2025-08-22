package org.koin.core.definition;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lorg/koin/core/definition/d;", "", "", "a", "b", "isCreatedAtStart", "override", "c", "", "toString", "", "hashCode", "other", "equals", "Z", "f", "()Z", "g", "(Z)V", "e", "h", "<init>", "(ZZ)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f103514a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f103515b;

    public d() {
        this(false, false, 3, (u) null);
    }

    public d(boolean z10, boolean z11) {
        this.f103514a = z10;
        this.f103515b = z11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(boolean z10, boolean z11, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    @NotNull
    public static /* synthetic */ d d(d dVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = dVar.f103514a;
        }
        if ((i10 & 2) != 0) {
            z11 = dVar.f103515b;
        }
        return dVar.c(z10, z11);
    }

    public final boolean a() {
        return this.f103514a;
    }

    public final boolean b() {
        return this.f103515b;
    }

    @NotNull
    public final d c(boolean z10, boolean z11) {
        return new d(z10, z11);
    }

    public final boolean e() {
        return this.f103515b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f103514a == dVar.f103514a) {
                    if (this.f103515b == dVar.f103515b) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.f103514a;
    }

    public final void g(boolean z10) {
        this.f103514a = z10;
    }

    public final void h(boolean z10) {
        this.f103515b = z10;
    }

    public int hashCode() {
        boolean z10 = this.f103514a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f103515b;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "Options(isCreatedAtStart=" + this.f103514a + ", override=" + this.f103515b + ")";
    }
}
