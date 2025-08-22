package androidx.window.embedding;

import android.graphics.Rect;
import android.os.Build;
import android.view.WindowMetrics;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.window.core.ExperimentalWindowApi;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002\u0005\u001aB1\b\u0000\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Landroidx/window/embedding/SplitRule;", "Landroidx/window/embedding/m;", "Landroid/view/WindowMetrics;", "parentMetrics", "", "a", "", "other", "equals", "", "hashCode", "I", "d", "()I", "minWidth", "b", "c", "minSmallestWidth", "", "F", "e", "()F", "splitRatio", "layoutDirection", "<init>", "(IIFI)V", "LayoutDir", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public class SplitRule extends m {

    /* renamed from: a  reason: collision with root package name */
    private final int f15307a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15308b;

    /* renamed from: c  reason: collision with root package name */
    private final float f15309c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15310d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitRule$LayoutDir;", "", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface LayoutDir {
    }

    @RequiresApi(30)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Landroidx/window/embedding/SplitRule$a;", "", "Landroid/view/WindowMetrics;", "windowMetrics", "Landroid/graphics/Rect;", "a", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f15311a = new a();

        private a() {
        }

        @NotNull
        @DoNotInline
        public final Rect a(@NotNull WindowMetrics windowMetrics) {
            f0.p(windowMetrics, "windowMetrics");
            Rect a10 = windowMetrics.getBounds();
            f0.o(a10, "windowMetrics.bounds");
            return a10;
        }
    }

    public SplitRule() {
        this(0, 0, 0.0f, 0, 15, (u) null);
    }

    public SplitRule(int i10, int i11, float f10, int i12) {
        this.f15307a = i10;
        this.f15308b = i11;
        this.f15309c = f10;
        this.f15310d = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SplitRule(int i10, int i11, float f10, int i12, int i13, u uVar) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0.5f : f10, (i13 & 8) != 0 ? 3 : i12);
    }

    public final boolean a(@NotNull WindowMetrics windowMetrics) {
        f0.p(windowMetrics, "parentMetrics");
        if (Build.VERSION.SDK_INT <= 30) {
            return false;
        }
        Rect a10 = a.f15311a.a(windowMetrics);
        return (this.f15307a == 0 || a10.width() >= this.f15307a) && (this.f15308b == 0 || Math.min(a10.width(), a10.height()) >= this.f15308b);
    }

    public final int b() {
        return this.f15310d;
    }

    public final int c() {
        return this.f15308b;
    }

    public final int d() {
        return this.f15307a;
    }

    public final float e() {
        return this.f15309c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitRule)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) obj;
        if (this.f15307a != splitRule.f15307a || this.f15308b != splitRule.f15308b) {
            return false;
        }
        return ((this.f15309c > splitRule.f15309c ? 1 : (this.f15309c == splitRule.f15309c ? 0 : -1)) == 0) && this.f15310d == splitRule.f15310d;
    }

    public int hashCode() {
        return (((((this.f15307a * 31) + this.f15308b) * 31) + Float.hashCode(this.f15309c)) * 31) + this.f15310d;
    }
}
