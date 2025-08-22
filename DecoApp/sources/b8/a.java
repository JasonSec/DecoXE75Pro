package b8;

import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0019\b\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b*\u0010+J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JL\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010$R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lb8/a;", "", "", "a", "b", "c", "", "d", "()Ljava/lang/Integer;", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "e", "isSwitchLoading", "enable", "isListLoading", "maxRules", "bindingCategoryList", "f", "(ZZZLjava/lang/Integer;Ljava/util/List;)Lb8/a;", "", "toString", "hashCode", "other", "equals", "Z", "l", "()Z", "q", "(Z)V", "i", "n", "k", "o", "Ljava/lang/Integer;", "j", "p", "(Ljava/lang/Integer;)V", "Ljava/util/List;", "h", "()Ljava/util/List;", "m", "(Ljava/util/List;)V", "<init>", "(ZZZLjava/lang/Integer;Ljava/util/List;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f22431a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f22432b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f22433c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f22434d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private List<IpMacBindingCategoryBean> f22435e;

    public a() {
        this(false, false, false, (Integer) null, (List) null, 31, (u) null);
    }

    public a(boolean z10, boolean z11, boolean z12, @Nullable Integer num, @Nullable List<IpMacBindingCategoryBean> list) {
        this.f22431a = z10;
        this.f22432b = z11;
        this.f22433c = z12;
        this.f22434d = num;
        this.f22435e = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(boolean r4, boolean r5, boolean r6, java.lang.Integer r7, java.util.List r8, int r9, kotlin.jvm.internal.u r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 1
            if (r10 == 0) goto L_0x0007
            r10 = r0
            goto L_0x0008
        L_0x0007:
            r10 = r4
        L_0x0008:
            r4 = r9 & 2
            if (r4 == 0) goto L_0x000d
            r5 = 0
        L_0x000d:
            r1 = r5
            r4 = r9 & 4
            if (r4 == 0) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r0 = r6
        L_0x0014:
            r4 = r9 & 8
            r5 = 0
            if (r4 == 0) goto L_0x001b
            r2 = r5
            goto L_0x001c
        L_0x001b:
            r2 = r7
        L_0x001c:
            r4 = r9 & 16
            if (r4 == 0) goto L_0x0022
            r9 = r5
            goto L_0x0023
        L_0x0022:
            r9 = r8
        L_0x0023:
            r4 = r3
            r5 = r10
            r6 = r1
            r7 = r0
            r8 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.a.<init>(boolean, boolean, boolean, java.lang.Integer, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a g(a aVar, boolean z10, boolean z11, boolean z12, Integer num, List<IpMacBindingCategoryBean> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f22431a;
        }
        if ((i10 & 2) != 0) {
            z11 = aVar.f22432b;
        }
        boolean z13 = z11;
        if ((i10 & 4) != 0) {
            z12 = aVar.f22433c;
        }
        boolean z14 = z12;
        if ((i10 & 8) != 0) {
            num = aVar.f22434d;
        }
        Integer num2 = num;
        if ((i10 & 16) != 0) {
            list = aVar.f22435e;
        }
        return aVar.f(z10, z13, z14, num2, list);
    }

    public final boolean a() {
        return this.f22431a;
    }

    public final boolean b() {
        return this.f22432b;
    }

    public final boolean c() {
        return this.f22433c;
    }

    @Nullable
    public final Integer d() {
        return this.f22434d;
    }

    @Nullable
    public final List<IpMacBindingCategoryBean> e() {
        return this.f22435e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f22431a == aVar.f22431a && this.f22432b == aVar.f22432b && this.f22433c == aVar.f22433c && f0.g(this.f22434d, aVar.f22434d) && f0.g(this.f22435e, aVar.f22435e);
    }

    @NotNull
    public final a f(boolean z10, boolean z11, boolean z12, @Nullable Integer num, @Nullable List<IpMacBindingCategoryBean> list) {
        return new a(z10, z11, z12, num, list);
    }

    @Nullable
    public final List<IpMacBindingCategoryBean> h() {
        return this.f22435e;
    }

    public int hashCode() {
        boolean z10 = this.f22431a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f22432b;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.f22433c;
        if (!z13) {
            z11 = z13;
        }
        int i12 = (i11 + (z11 ? 1 : 0)) * 31;
        Integer num = this.f22434d;
        int i13 = 0;
        int hashCode = (i12 + (num == null ? 0 : num.hashCode())) * 31;
        List<IpMacBindingCategoryBean> list = this.f22435e;
        if (list != null) {
            i13 = list.hashCode();
        }
        return hashCode + i13;
    }

    public final boolean i() {
        return this.f22432b;
    }

    @Nullable
    public final Integer j() {
        return this.f22434d;
    }

    public final boolean k() {
        return this.f22433c;
    }

    public final boolean l() {
        return this.f22431a;
    }

    public final void m(@Nullable List<IpMacBindingCategoryBean> list) {
        this.f22435e = list;
    }

    public final void n(boolean z10) {
        this.f22432b = z10;
    }

    public final void o(boolean z10) {
        this.f22433c = z10;
    }

    public final void p(@Nullable Integer num) {
        this.f22434d = num;
    }

    public final void q(boolean z10) {
        this.f22431a = z10;
    }

    @NotNull
    public String toString() {
        return "IpMacBindingDisplayBean(isSwitchLoading=" + this.f22431a + ", enable=" + this.f22432b + ", isListLoading=" + this.f22433c + ", maxRules=" + this.f22434d + ", bindingCategoryList=" + this.f22435e + ')';
    }
}
