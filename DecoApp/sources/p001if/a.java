package p001if;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lif/a;", "", "", "a", "b", "", "c", "highContrastFeature", "dynamicFontSizeFeature", "dynamicFontCustomSizeValue", "d", "", "toString", "", "hashCode", "other", "equals", "Z", "h", "()Z", "k", "(Z)V", "g", "j", "F", "f", "()F", "i", "(F)V", "<init>", "(ZZF)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
/* renamed from: if.a  reason: invalid package */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f67030a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f67031b;

    /* renamed from: c  reason: collision with root package name */
    private float f67032c;

    public a() {
        this(false, false, 0.0f, 7, (u) null);
    }

    public a(boolean z10, boolean z11, float f10) {
        this.f67030a = z10;
        this.f67031b = z11;
        this.f67032c = f10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z10, boolean z11, float f10, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? 1.0f : f10);
    }

    public static /* synthetic */ a e(a aVar, boolean z10, boolean z11, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f67030a;
        }
        if ((i10 & 2) != 0) {
            z11 = aVar.f67031b;
        }
        if ((i10 & 4) != 0) {
            f10 = aVar.f67032c;
        }
        return aVar.d(z10, z11, f10);
    }

    public final boolean a() {
        return this.f67030a;
    }

    public final boolean b() {
        return this.f67031b;
    }

    public final float c() {
        return this.f67032c;
    }

    @NotNull
    public final a d(boolean z10, boolean z11, float f10) {
        return new a(z10, z11, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f67030a == aVar.f67030a && this.f67031b == aVar.f67031b && Float.compare(this.f67032c, aVar.f67032c) == 0;
    }

    public final float f() {
        return this.f67032c;
    }

    public final boolean g() {
        return this.f67031b;
    }

    public final boolean h() {
        return this.f67030a;
    }

    public int hashCode() {
        boolean z10 = this.f67030a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f67031b;
        if (!z12) {
            z11 = z12;
        }
        return ((i10 + (z11 ? 1 : 0)) * 31) + Float.hashCode(this.f67032c);
    }

    public final void i(float f10) {
        this.f67032c = f10;
    }

    public final void j(boolean z10) {
        this.f67031b = z10;
    }

    public final void k(boolean z10) {
        this.f67030a = z10;
    }

    @NotNull
    public String toString() {
        return "AccessibilityInfoBean(highContrastFeature=" + this.f67030a + ", dynamicFontSizeFeature=" + this.f67031b + ", dynamicFontCustomSizeValue=" + this.f67032c + ')';
    }
}
