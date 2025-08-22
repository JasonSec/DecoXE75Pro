package androidx.window.core;

import android.graphics.Rect;
import io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010!J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0011\u0010\u0017\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\""}, d2 = {"Landroidx/window/core/b;", "", "Landroid/graphics/Rect;", "i", "", "toString", "other", "", "equals", "", "hashCode", "a", "I", "c", "()I", "left", "b", "e", "top", "d", "right", "bottom", "f", "width", "height", "g", "()Z", "isEmpty", "h", "isZero", "<init>", "(IIII)V", "rect", "(Landroid/graphics/Rect;)V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f15290a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15291b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15292c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15293d;

    public b(int i10, int i11, int i12, int i13) {
        this.f15290a = i10;
        this.f15291b = i11;
        this.f15292c = i12;
        this.f15293d = i13;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public b(@NotNull Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        f0.p(rect, "rect");
    }

    public final int a() {
        return this.f15293d;
    }

    public final int b() {
        return this.f15293d - this.f15291b;
    }

    public final int c() {
        return this.f15290a;
    }

    public final int d() {
        return this.f15292c;
    }

    public final int e() {
        return this.f15291b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f0.g(b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj != null) {
            b bVar = (b) obj;
            return this.f15290a == bVar.f15290a && this.f15291b == bVar.f15291b && this.f15292c == bVar.f15292c && this.f15293d == bVar.f15293d;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
    }

    public final int f() {
        return this.f15292c - this.f15290a;
    }

    public final boolean g() {
        return b() == 0 || f() == 0;
    }

    public final boolean h() {
        return b() == 0 && f() == 0;
    }

    public int hashCode() {
        return (((((this.f15290a * 31) + this.f15291b) * 31) + this.f15292c) * 31) + this.f15293d;
    }

    @NotNull
    public final Rect i() {
        return new Rect(this.f15290a, this.f15291b, this.f15292c, this.f15293d);
    }

    @NotNull
    public String toString() {
        return b.class.getSimpleName() + " { [" + this.f15290a + StringUtil.COMMA + this.f15291b + StringUtil.COMMA + this.f15292c + StringUtil.COMMA + this.f15293d + "] }";
    }
}
