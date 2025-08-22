package com.tplink.apps.network.manager.model;

import com.tplink.cloud.context.TCAccountBean;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000b¢\u0006\u0004\b'\u0010(J\u0006\u0010\u0003\u001a\u00020\u0002J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000bHÆ\u0003JK\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000bHÆ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R!\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/tplink/apps/network/manager/model/a;", "", "", "k", "Lcom/tplink/cloud/context/TCAccountBean;", "a", "b", "", "c", "Lba/a;", "d", "Lkotlin/Function0;", "e", "accountInfo", "accountKey", "providerLogin", "mfaMetadata", "cloudPushToken", "f", "toString", "", "hashCode", "other", "equals", "Lcom/tplink/cloud/context/TCAccountBean;", "h", "()Lcom/tplink/cloud/context/TCAccountBean;", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Z", "m", "()Z", "Lba/a;", "l", "()Lba/a;", "Lgm/a;", "j", "()Lgm/a;", "<init>", "(Lcom/tplink/cloud/context/TCAccountBean;Ljava/lang/String;ZLba/a;Lgm/a;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final TCAccountBean f44398a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f44399b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f44400c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final ba.a f44401d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final gm.a<String> f44402e;

    @JvmOverloads
    public a() {
        this((TCAccountBean) null, (String) null, false, (ba.a) null, (gm.a) null, 31, (u) null);
    }

    @JvmOverloads
    public a(@Nullable TCAccountBean tCAccountBean) {
        this(tCAccountBean, (String) null, false, (ba.a) null, (gm.a) null, 30, (u) null);
    }

    @JvmOverloads
    public a(@Nullable TCAccountBean tCAccountBean, @Nullable String str) {
        this(tCAccountBean, str, false, (ba.a) null, (gm.a) null, 28, (u) null);
    }

    @JvmOverloads
    public a(@Nullable TCAccountBean tCAccountBean, @Nullable String str, boolean z10) {
        this(tCAccountBean, str, z10, (ba.a) null, (gm.a) null, 24, (u) null);
    }

    @JvmOverloads
    public a(@Nullable TCAccountBean tCAccountBean, @Nullable String str, boolean z10, @Nullable ba.a aVar) {
        this(tCAccountBean, str, z10, aVar, (gm.a) null, 16, (u) null);
    }

    @JvmOverloads
    public a(@Nullable TCAccountBean tCAccountBean, @Nullable String str, boolean z10, @Nullable ba.a aVar, @Nullable gm.a<String> aVar2) {
        this.f44398a = tCAccountBean;
        this.f44399b = str;
        this.f44400c = z10;
        this.f44401d = aVar;
        this.f44402e = aVar2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(com.tplink.cloud.context.TCAccountBean r5, java.lang.String r6, boolean r7, ba.a r8, gm.a r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0014
            r7 = 0
        L_0x0014:
            r2 = r7
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001b
            r3 = r0
            goto L_0x001c
        L_0x001b:
            r3 = r8
        L_0x001c:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0022
            r10 = r0
            goto L_0x0023
        L_0x0022:
            r10 = r9
        L_0x0023:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.a.<init>(com.tplink.cloud.context.TCAccountBean, java.lang.String, boolean, ba.a, gm.a, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a g(a aVar, TCAccountBean tCAccountBean, String str, boolean z10, ba.a aVar2, gm.a<String> aVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tCAccountBean = aVar.f44398a;
        }
        if ((i10 & 2) != 0) {
            str = aVar.f44399b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            z10 = aVar.f44400c;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            aVar2 = aVar.f44401d;
        }
        ba.a aVar4 = aVar2;
        if ((i10 & 16) != 0) {
            aVar3 = aVar.f44402e;
        }
        return aVar.f(tCAccountBean, str2, z11, aVar4, aVar3);
    }

    @Nullable
    public final TCAccountBean a() {
        return this.f44398a;
    }

    @Nullable
    public final String b() {
        return this.f44399b;
    }

    public final boolean c() {
        return this.f44400c;
    }

    @Nullable
    public final ba.a d() {
        return this.f44401d;
    }

    @Nullable
    public final gm.a<String> e() {
        return this.f44402e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f44398a, aVar.f44398a) && f0.g(this.f44399b, aVar.f44399b) && this.f44400c == aVar.f44400c && f0.g(this.f44401d, aVar.f44401d) && f0.g(this.f44402e, aVar.f44402e);
    }

    @NotNull
    public final a f(@Nullable TCAccountBean tCAccountBean, @Nullable String str, boolean z10, @Nullable ba.a aVar, @Nullable gm.a<String> aVar2) {
        return new a(tCAccountBean, str, z10, aVar, aVar2);
    }

    @Nullable
    public final TCAccountBean h() {
        return this.f44398a;
    }

    public int hashCode() {
        TCAccountBean tCAccountBean = this.f44398a;
        int i10 = 0;
        int hashCode = (tCAccountBean == null ? 0 : tCAccountBean.hashCode()) * 31;
        String str = this.f44399b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f44400c;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode2 + (z10 ? 1 : 0)) * 31;
        ba.a aVar = this.f44401d;
        int hashCode3 = (i11 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        gm.a<String> aVar2 = this.f44402e;
        if (aVar2 != null) {
            i10 = aVar2.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f44399b;
    }

    @Nullable
    public final gm.a<String> j() {
        return this.f44402e;
    }

    @NotNull
    public final String k() {
        String str = this.f44399b;
        if (str != null) {
            return str;
        }
        TCAccountBean tCAccountBean = this.f44398a;
        String r10 = xd.a.r(tCAccountBean != null ? tCAccountBean.getCloudUserName() : null);
        f0.o(r10, "getMD5String(accountInfo?.cloudUserName)");
        return r10;
    }

    @Nullable
    public final ba.a l() {
        return this.f44401d;
    }

    public final boolean m() {
        return this.f44400c;
    }

    @NotNull
    public String toString() {
        return "AccountExtras(accountInfo=" + this.f44398a + ", accountKey=" + this.f44399b + ", providerLogin=" + this.f44400c + ", mfaMetadata=" + this.f44401d + ", cloudPushToken=" + this.f44402e + ')';
    }
}
