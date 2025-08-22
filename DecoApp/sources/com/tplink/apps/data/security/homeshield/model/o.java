package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u0003\u001a\u00020\u0002J,\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\tHÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/o;", "", "", "h", "includeClientSecurity", "", "", "networkSecurityTypes", "wirelessSecurityTypes", "", "g", "Lcom/tplink/apps/data/security/homeshield/model/g;", "a", "Lcom/tplink/apps/data/security/homeshield/model/c;", "b", "networkSecurityInfo", "clientSecurityInfo", "c", "toString", "hashCode", "other", "equals", "Lcom/tplink/apps/data/security/homeshield/model/g;", "f", "()Lcom/tplink/apps/data/security/homeshield/model/g;", "Lcom/tplink/apps/data/security/homeshield/model/c;", "e", "()Lcom/tplink/apps/data/security/homeshield/model/c;", "<init>", "(Lcom/tplink/apps/data/security/homeshield/model/g;Lcom/tplink/apps/data/security/homeshield/model/c;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class o {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final g f29092a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f29093b;

    @JvmOverloads
    public o() {
        this((g) null, (c) null, 3, (u) null);
    }

    @JvmOverloads
    public o(@Nullable g gVar) {
        this(gVar, (c) null, 2, (u) null);
    }

    @JvmOverloads
    public o(@Nullable g gVar, @Nullable c cVar) {
        this.f29092a = gVar;
        this.f29093b = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(g gVar, c cVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : gVar, (i10 & 2) != 0 ? null : cVar);
    }

    public static /* synthetic */ o d(o oVar, g gVar, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = oVar.f29092a;
        }
        if ((i10 & 2) != 0) {
            cVar = oVar.f29093b;
        }
        return oVar.c(gVar, cVar);
    }

    @Nullable
    public final g a() {
        return this.f29092a;
    }

    @Nullable
    public final c b() {
        return this.f29093b;
    }

    @NotNull
    public final o c(@Nullable g gVar, @Nullable c cVar) {
        return new o(gVar, cVar);
    }

    @Nullable
    public final c e() {
        return this.f29093b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return f0.g(this.f29092a, oVar.f29092a) && f0.g(this.f29093b, oVar.f29093b);
    }

    @Nullable
    public final g f() {
        return this.f29092a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0019, code lost:
        r3 = r2.f29093b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int g(boolean r3, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r4, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r5) {
        /*
            r2 = this;
            java.lang.String r0 = "wirelessSecurityTypes"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.apps.data.security.homeshield.model.g r0 = r2.f29092a
            r1 = 0
            if (r0 == 0) goto L_0x0017
            int r4 = r0.m(r4)
            int r4 = r4 + r1
            com.tplink.apps.data.security.homeshield.model.g r0 = r2.f29092a
            int r5 = r0.r(r5)
            int r1 = r4 + r5
        L_0x0017:
            if (r3 == 0) goto L_0x0022
            com.tplink.apps.data.security.homeshield.model.c r3 = r2.f29093b
            if (r3 == 0) goto L_0x0022
            int r3 = r3.f()
            int r1 = r1 + r3
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.o.g(boolean, java.util.List, java.util.List):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f29093b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h() {
        /*
            r1 = this;
            com.tplink.apps.data.security.homeshield.model.g r0 = r1.f29092a
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.w()
            if (r0 != 0) goto L_0x0014
        L_0x000a:
            com.tplink.apps.data.security.homeshield.model.c r0 = r1.f29093b
            if (r0 == 0) goto L_0x0016
            boolean r0 = r0.k()
            if (r0 == 0) goto L_0x0016
        L_0x0014:
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.security.homeshield.model.o.h():boolean");
    }

    public int hashCode() {
        g gVar = this.f29092a;
        int i10 = 0;
        int hashCode = (gVar == null ? 0 : gVar.hashCode()) * 31;
        c cVar = this.f29093b;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "SecurityScanInfo(networkSecurityInfo=" + this.f29092a + ", clientSecurityInfo=" + this.f29093b + ')';
    }
}
