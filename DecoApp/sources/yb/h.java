package yb;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0016"}, d2 = {"Lyb/h;", "", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "c", "resid", "e", "f", "b", "a", "Landroid/view/View;", "Landroid/view/View;", "mView", "I", "backgroundResId", "backgroundResIdHighContrast", "<init>", "(Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final View f53360a;

    /* renamed from: b  reason: collision with root package name */
    private int f53361b;

    /* renamed from: c  reason: collision with root package name */
    private int f53362c;

    public h(@NotNull View view) {
        f0.p(view, "mView");
        this.f53360a = view;
    }

    public static /* synthetic */ void d(h hVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        hVar.c(attributeSet, i10, i11);
    }

    public final int a() {
        int i10;
        if (g.f53357a.f() && (i10 = this.f53362c) > 0 && (this.f53360a instanceof d)) {
            return i10;
        }
        int i11 = this.f53361b;
        if (i11 > 0) {
            return i11;
        }
        return 0;
    }

    public final int b() {
        return this.f53362c;
    }

    public final void c(@Nullable AttributeSet attributeSet, int i10, int i11) {
        int i12;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = this.f53360a.getContext().obtainStyledAttributes(attributeSet, b.q.TPViewHighColorContrastHelper, i10, i11);
            f0.o(obtainStyledAttributes, "mView.context.obtainStyl…defStyleRes\n            )");
            this.f53361b = obtainStyledAttributes.getResourceId(b.q.TPViewHighColorContrastHelper_android_background, 0);
            this.f53362c = obtainStyledAttributes.getResourceId(b.q.TPViewHighColorContrastHelper_backgroundHighContrast, 0);
            obtainStyledAttributes.recycle();
            if (g.f53357a.f() && (i12 = this.f53362c) > 0) {
                View view = this.f53360a;
                if (view instanceof d) {
                    ((d) view).setBackgroundResourceHighContrast(i12);
                    return;
                }
            }
            int i13 = this.f53361b;
            if (i13 > 0) {
                this.f53360a.setBackgroundResource(i13);
            }
        }
    }

    public final void e(int i10) {
        this.f53361b = i10;
    }

    public final void f(int i10) {
        this.f53362c = i10;
    }
}
