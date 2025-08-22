package com.tplink.apps.data.internet.wan.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b(\b\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b1\u00102J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\f\u0010\rJ`\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR$\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\r\"\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/e;", "", "", "a", "", "", "b", "c", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "d", "e", "", "f", "()Ljava/lang/Integer;", "enable", "supportIPv4DialType", "supportIPv6DialType", "wanInfo", "supportDhcpOption60", "vendorIdCountMax", "g", "(ZLjava/util/List;Ljava/util/List;Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;ZLjava/lang/Integer;)Lcom/tplink/apps/data/internet/wan/model/e;", "toString", "hashCode", "other", "equals", "Z", "i", "()Z", "o", "(Z)V", "Ljava/util/List;", "k", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "l", "r", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "n", "()Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "t", "(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;)V", "j", "p", "Ljava/lang/Integer;", "m", "s", "(Ljava/lang/Integer;)V", "<init>", "(ZLjava/util/List;Ljava/util/List;Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;ZLjava/lang/Integer;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private boolean f28332a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<String> f28333b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<String> f28334c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private InternetMultiWanProfile f28335d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f28336e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Integer f28337f;

    public e() {
        this(false, (List) null, (List) null, (InternetMultiWanProfile) null, false, (Integer) null, 63, (u) null);
    }

    public e(boolean z10, @Nullable List<String> list, @Nullable List<String> list2, @Nullable InternetMultiWanProfile internetMultiWanProfile, boolean z11, @Nullable Integer num) {
        this.f28332a = z10;
        this.f28333b = list;
        this.f28334c = list2;
        this.f28335d = internetMultiWanProfile;
        this.f28336e = z11;
        this.f28337f = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ e(boolean r6, java.util.List r7, java.util.List r8, com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r9, boolean r10, java.lang.Integer r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            r1 = 0
            if (r6 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r7
        L_0x0010:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0016
            r3 = r1
            goto L_0x0017
        L_0x0016:
            r3 = r8
        L_0x0017:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001d
            r4 = r1
            goto L_0x001e
        L_0x001d:
            r4 = r9
        L_0x001e:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r0 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r1
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r2
            r9 = r3
            r10 = r4
            r11 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.e.<init>(boolean, java.util.List, java.util.List, com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile, boolean, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ e h(e eVar, boolean z10, List<String> list, List<String> list2, InternetMultiWanProfile internetMultiWanProfile, boolean z11, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eVar.f28332a;
        }
        if ((i10 & 2) != 0) {
            list = eVar.f28333b;
        }
        List<String> list3 = list;
        if ((i10 & 4) != 0) {
            list2 = eVar.f28334c;
        }
        List<String> list4 = list2;
        if ((i10 & 8) != 0) {
            internetMultiWanProfile = eVar.f28335d;
        }
        InternetMultiWanProfile internetMultiWanProfile2 = internetMultiWanProfile;
        if ((i10 & 16) != 0) {
            z11 = eVar.f28336e;
        }
        boolean z12 = z11;
        if ((i10 & 32) != 0) {
            num = eVar.f28337f;
        }
        return eVar.g(z10, list3, list4, internetMultiWanProfile2, z12, num);
    }

    public final boolean a() {
        return this.f28332a;
    }

    @Nullable
    public final List<String> b() {
        return this.f28333b;
    }

    @Nullable
    public final List<String> c() {
        return this.f28334c;
    }

    @Nullable
    public final InternetMultiWanProfile d() {
        return this.f28335d;
    }

    public final boolean e() {
        return this.f28336e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28332a == eVar.f28332a && f0.g(this.f28333b, eVar.f28333b) && f0.g(this.f28334c, eVar.f28334c) && f0.g(this.f28335d, eVar.f28335d) && this.f28336e == eVar.f28336e && f0.g(this.f28337f, eVar.f28337f);
    }

    @Nullable
    public final Integer f() {
        return this.f28337f;
    }

    @NotNull
    public final e g(boolean z10, @Nullable List<String> list, @Nullable List<String> list2, @Nullable InternetMultiWanProfile internetMultiWanProfile, boolean z11, @Nullable Integer num) {
        return new e(z10, list, list2, internetMultiWanProfile, z11, num);
    }

    public int hashCode() {
        boolean z10 = this.f28332a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        List<String> list = this.f28333b;
        int i11 = 0;
        int hashCode = (i10 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.f28334c;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        InternetMultiWanProfile internetMultiWanProfile = this.f28335d;
        int hashCode3 = (hashCode2 + (internetMultiWanProfile == null ? 0 : internetMultiWanProfile.hashCode())) * 31;
        boolean z12 = this.f28336e;
        if (!z12) {
            z11 = z12;
        }
        int i12 = (hashCode3 + (z11 ? 1 : 0)) * 31;
        Integer num = this.f28337f;
        if (num != null) {
            i11 = num.hashCode();
        }
        return i12 + i11;
    }

    public final boolean i() {
        return this.f28332a;
    }

    public final boolean j() {
        return this.f28336e;
    }

    @Nullable
    public final List<String> k() {
        return this.f28333b;
    }

    @Nullable
    public final List<String> l() {
        return this.f28334c;
    }

    @Nullable
    public final Integer m() {
        return this.f28337f;
    }

    @Nullable
    public final InternetMultiWanProfile n() {
        return this.f28335d;
    }

    public final void o(boolean z10) {
        this.f28332a = z10;
    }

    public final void p(boolean z10) {
        this.f28336e = z10;
    }

    public final void q(@Nullable List<String> list) {
        this.f28333b = list;
    }

    public final void r(@Nullable List<String> list) {
        this.f28334c = list;
    }

    public final void s(@Nullable Integer num) {
        this.f28337f = num;
    }

    public final void t(@Nullable InternetMultiWanProfile internetMultiWanProfile) {
        this.f28335d = internetMultiWanProfile;
    }

    @NotNull
    public String toString() {
        return "InternetMultiWanInfo(enable=" + this.f28332a + ", supportIPv4DialType=" + this.f28333b + ", supportIPv6DialType=" + this.f28334c + ", wanInfo=" + this.f28335d + ", supportDhcpOption60=" + this.f28336e + ", vendorIdCountMax=" + this.f28337f + ')';
    }
}
