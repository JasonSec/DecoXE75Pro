package s5;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0007HÆ\u0003JE\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u001b\u0010\u001cR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b\"\u0010!\"\u0004\b#\u0010$¨\u0006'"}, d2 = {"Ls5/a;", "", "", "a", "b", "c", "d", "", "e", "f", "ip", "mac", "name", "clientType", "isOnline", "isLocalHost", "g", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "k", "l", "q", "(Ljava/lang/String;)V", "i", "o", "Z", "n", "()Z", "m", "p", "(Z)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f34779a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34780b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f34781c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f34782d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f34783e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f34784f;

    public a() {
        this((String) null, (String) null, (String) null, (String) null, false, false, 63, (u) null);
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z10, boolean z11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "name");
        f0.p(str4, "clientType");
        this.f34779a = str;
        this.f34780b = str2;
        this.f34781c = str3;
        this.f34782d = str4;
        this.f34783e = z10;
        this.f34784f = z11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, int r11, kotlin.jvm.internal.u r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            java.lang.String r0 = ""
            if (r12 == 0) goto L_0x0008
            r12 = r0
            goto L_0x0009
        L_0x0008:
            r12 = r5
        L_0x0009:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000f
            r1 = r0
            goto L_0x0010
        L_0x000f:
            r1 = r6
        L_0x0010:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r7
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001c
            java.lang.String r8 = "Other"
        L_0x001c:
            r2 = r8
            r5 = r11 & 16
            r6 = 0
            if (r5 == 0) goto L_0x0024
            r3 = r6
            goto L_0x0025
        L_0x0024:
            r3 = r9
        L_0x0025:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002b
            r11 = r6
            goto L_0x002c
        L_0x002b:
            r11 = r10
        L_0x002c:
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r0
            r9 = r2
            r10 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s5.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a h(a aVar, String str, String str2, String str3, String str4, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f34779a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f34780b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = aVar.f34781c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = aVar.f34782d;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            z10 = aVar.f34783e;
        }
        boolean z12 = z10;
        if ((i10 & 32) != 0) {
            z11 = aVar.f34784f;
        }
        return aVar.g(str, str5, str6, str7, z12, z11);
    }

    @NotNull
    public final String a() {
        return this.f34779a;
    }

    @NotNull
    public final String b() {
        return this.f34780b;
    }

    @NotNull
    public final String c() {
        return this.f34781c;
    }

    @NotNull
    public final String d() {
        return this.f34782d;
    }

    public final boolean e() {
        return this.f34783e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f34779a, aVar.f34779a) && f0.g(this.f34780b, aVar.f34780b) && f0.g(this.f34781c, aVar.f34781c) && f0.g(this.f34782d, aVar.f34782d) && this.f34783e == aVar.f34783e && this.f34784f == aVar.f34784f;
    }

    public final boolean f() {
        return this.f34784f;
    }

    @NotNull
    public final a g(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z10, boolean z11) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "name");
        f0.p(str4, "clientType");
        return new a(str, str2, str3, str4, z10, z11);
    }

    public int hashCode() {
        int hashCode = ((((((this.f34779a.hashCode() * 31) + this.f34780b.hashCode()) * 31) + this.f34781c.hashCode()) * 31) + this.f34782d.hashCode()) * 31;
        boolean z10 = this.f34783e;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f34784f;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public final String i() {
        return this.f34782d;
    }

    @NotNull
    public final String j() {
        return this.f34779a;
    }

    @NotNull
    public final String k() {
        return this.f34780b;
    }

    @NotNull
    public final String l() {
        return this.f34781c;
    }

    public final boolean m() {
        return this.f34784f;
    }

    public final boolean n() {
        return this.f34783e;
    }

    public final void o(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f34782d = str;
    }

    public final void p(boolean z10) {
        this.f34784f = z10;
    }

    public final void q(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f34781c = str;
    }

    @NotNull
    public String toString() {
        return "Client(ip=" + this.f34779a + ", mac=" + this.f34780b + ", name=" + this.f34781c + ", clientType=" + this.f34782d + ", isOnline=" + this.f34783e + ", isLocalHost=" + this.f34784f + ')';
    }
}
