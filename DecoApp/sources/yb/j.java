package yb;

import android.util.AttributeSet;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0017"}, d2 = {"Lyb/j;", "", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "d", "resId", "f", "g", "b", "c", "a", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "mView", "I", "imageViewResId", "imageViewResIdHighContrast", "<init>", "(Landroid/widget/ImageView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f53366a;

    /* renamed from: b  reason: collision with root package name */
    private int f53367b;

    /* renamed from: c  reason: collision with root package name */
    private int f53368c;

    public j(@NotNull ImageView imageView) {
        f0.p(imageView, "mView");
        this.f53366a = imageView;
    }

    public static /* synthetic */ void e(j jVar, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        jVar.d(attributeSet, i10, i11);
    }

    public final int a() {
        int i10;
        if (g.f53357a.f() && (i10 = this.f53368c) > 0 && (this.f53366a instanceof e)) {
            return i10;
        }
        int i11 = this.f53367b;
        if (i11 > 0) {
            return i11;
        }
        return 0;
    }

    public final int b() {
        return this.f53367b;
    }

    public final int c() {
        return this.f53368c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0037, code lost:
        if ((r4 instanceof yb.d) != false) goto L_0x0040;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(@org.jetbrains.annotations.Nullable android.util.AttributeSet r3, int r4, int r5) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0043
            android.widget.ImageView r0 = r2.f53366a
            android.content.Context r0 = r0.getContext()
            int[] r1 = pb.b.q.TPViewHighColorContrastHelper
            android.content.res.TypedArray r3 = r0.obtainStyledAttributes(r3, r1, r4, r5)
            java.lang.String r4 = "mView.context.obtainStyl…defStyleRes\n            )"
            kotlin.jvm.internal.f0.o(r3, r4)
            int r4 = pb.b.q.TPViewHighColorContrastHelper_android_src
            r5 = 0
            int r4 = r3.getResourceId(r4, r5)
            r2.f53367b = r4
            int r4 = pb.b.q.TPViewHighColorContrastHelper_srcHighContrast
            int r4 = r3.getResourceId(r4, r5)
            r2.f53368c = r4
            r3.recycle()
            yb.g r3 = yb.g.f53357a
            boolean r3 = r3.f()
            if (r3 == 0) goto L_0x003a
            int r3 = r2.f53368c
            if (r3 <= 0) goto L_0x003a
            android.widget.ImageView r4 = r2.f53366a
            boolean r5 = r4 instanceof yb.d
            if (r5 == 0) goto L_0x003a
            goto L_0x0040
        L_0x003a:
            int r3 = r2.f53367b
            if (r3 <= 0) goto L_0x0043
            android.widget.ImageView r4 = r2.f53366a
        L_0x0040:
            r4.setImageResource(r3)
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yb.j.d(android.util.AttributeSet, int, int):void");
    }

    public final void f(int i10) {
        this.f53367b = i10;
    }

    public final void g(int i10) {
        this.f53368c = i10;
    }
}
