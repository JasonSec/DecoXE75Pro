package l7;

import com.tplink.apps.feature.advanced.more.led.bean.LEDIControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b&\u0010'J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d\"\u0004\b\u001f\u0010 R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Ll7/a;", "", "Lcom/tplink/apps/feature/advanced/more/led/bean/LEDIControlType;", "a", "", "b", "", "c", "d", "", "e", "type", "actionMode", "title", "value", "isExpanded", "f", "toString", "hashCode", "other", "equals", "Lcom/tplink/apps/feature/advanced/more/led/bean/LEDIControlType;", "j", "()Lcom/tplink/apps/feature/advanced/more/led/bean/LEDIControlType;", "I", "h", "()I", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "k", "n", "(Ljava/lang/String;)V", "Z", "l", "()Z", "m", "(Z)V", "<init>", "(Lcom/tplink/apps/feature/advanced/more/led/bean/LEDIControlType;ILjava/lang/String;Ljava/lang/String;Z)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LEDIControlType f33805a;

    /* renamed from: b  reason: collision with root package name */
    private final int f33806b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f33807c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f33808d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f33809e;

    public a(@NotNull LEDIControlType lEDIControlType, int i10, @NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(lEDIControlType, "type");
        f0.p(str, "title");
        f0.p(str2, "value");
        this.f33805a = lEDIControlType;
        this.f33806b = i10;
        this.f33807c = str;
        this.f33808d = str2;
        this.f33809e = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(LEDIControlType lEDIControlType, int i10, String str, String str2, boolean z10, int i11, u uVar) {
        this(lEDIControlType, i10, str, str2, (i11 & 16) != 0 ? false : z10);
    }

    public static /* synthetic */ a g(a aVar, LEDIControlType lEDIControlType, int i10, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lEDIControlType = aVar.f33805a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f33806b;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            str = aVar.f33807c;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            str2 = aVar.f33808d;
        }
        String str4 = str2;
        if ((i11 & 16) != 0) {
            z10 = aVar.f33809e;
        }
        return aVar.f(lEDIControlType, i12, str3, str4, z10);
    }

    @NotNull
    public final LEDIControlType a() {
        return this.f33805a;
    }

    public final int b() {
        return this.f33806b;
    }

    @NotNull
    public final String c() {
        return this.f33807c;
    }

    @NotNull
    public final String d() {
        return this.f33808d;
    }

    public final boolean e() {
        return this.f33809e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33805a == aVar.f33805a && this.f33806b == aVar.f33806b && f0.g(this.f33807c, aVar.f33807c) && f0.g(this.f33808d, aVar.f33808d) && this.f33809e == aVar.f33809e;
    }

    @NotNull
    public final a f(@NotNull LEDIControlType lEDIControlType, int i10, @NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(lEDIControlType, "type");
        f0.p(str, "title");
        f0.p(str2, "value");
        return new a(lEDIControlType, i10, str, str2, z10);
    }

    public final int h() {
        return this.f33806b;
    }

    public int hashCode() {
        int hashCode = ((((((this.f33805a.hashCode() * 31) + Integer.hashCode(this.f33806b)) * 31) + this.f33807c.hashCode()) * 31) + this.f33808d.hashCode()) * 31;
        boolean z10 = this.f33809e;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public final String i() {
        return this.f33807c;
    }

    @NotNull
    public final LEDIControlType j() {
        return this.f33805a;
    }

    @NotNull
    public final String k() {
        return this.f33808d;
    }

    public final boolean l() {
        return this.f33809e;
    }

    public final void m(boolean z10) {
        this.f33809e = z10;
    }

    public final void n(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f33808d = str;
    }

    @NotNull
    public String toString() {
        return "LEDControlItem(type=" + this.f33805a + ", actionMode=" + this.f33806b + ", title=" + this.f33807c + ", value=" + this.f33808d + ", isExpanded=" + this.f33809e + ')';
    }
}
