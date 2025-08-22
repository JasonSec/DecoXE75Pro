package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB#\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager;", "Lcom/google/android/flexbox/FlexboxLayoutManager;", "", "Lcom/google/android/flexbox/b;", "getFlexLinesInternal", "Landroidx/recyclerview/widget/RecyclerView$x;", "state", "Lkotlin/d1;", "onLayoutCompleted", "", "maxLines", "d0", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "callback", "c0", "E", "I", "mMaxLines", "F", "mFlexLinesCount", "G", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "mFlexLinesCallback", "Landroid/content/Context;", "context", "flexDirection", "flexWrap", "<init>", "(Landroid/content/Context;II)V", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class LinesFlexBoxLayoutManager extends FlexboxLayoutManager {
    private int E;
    private int F;
    @Nullable
    private a G;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10, int i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LinesFlexBoxLayoutManager(@NotNull Context context, int i10, int i11) {
        super(context, i10, i11);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinesFlexBoxLayoutManager(Context context, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 1 : i11);
    }

    public final void c0(@Nullable a aVar) {
        this.G = aVar;
    }

    public final void d0(int i10) {
        this.E = i10;
    }

    @NotNull
    public List<b> getFlexLinesInternal() {
        List<b> flexLinesInternal = super.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        int i10 = this.E;
        boolean z10 = false;
        if (1 <= i10 && i10 < size) {
            z10 = true;
        }
        if (z10) {
            this.F = size;
            flexLinesInternal.subList(i10, size).clear();
        }
        f0.o(flexLinesInternal, "flexLines");
        return flexLinesInternal;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayoutCompleted(@org.jetbrains.annotations.Nullable androidx.recyclerview.widget.RecyclerView.x r6) {
        /*
            r5 = this;
            super.onLayoutCompleted(r6)
            java.util.List r6 = r5.getFlexLinesInternal()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ 1
            if (r6 == 0) goto L_0x005d
            java.util.List r6 = r5.getFlexLinesInternal()
            r0 = 0
            java.lang.Object r6 = r6.get(r0)
            com.google.android.flexbox.b r6 = (com.google.android.flexbox.b) r6
            int r6 = r6.c()
            android.view.View r1 = r5.getChildAt(r0)
            if (r1 == 0) goto L_0x002b
            int r2 = r1.getWidth()
            goto L_0x002c
        L_0x002b:
            r2 = r0
        L_0x002c:
            if (r1 == 0) goto L_0x003d
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x003d
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r3 = androidx.core.view.i0.c(r3)
            goto L_0x003e
        L_0x003d:
            r3 = r0
        L_0x003e:
            if (r1 == 0) goto L_0x004e
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r4 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r4 == 0) goto L_0x004e
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r0 = androidx.core.view.i0.b(r1)
        L_0x004e:
            int r3 = r3 + r0
            com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager$a r0 = r5.G
            if (r0 == 0) goto L_0x005d
            int r1 = r5.F
            int r2 = r2 * r6
            int r6 = r6 + -1
            int r3 = r3 * r6
            int r2 = r2 + r3
            r0.a(r1, r2)
        L_0x005d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager.onLayoutCompleted(androidx.recyclerview.widget.RecyclerView$x):void");
    }
}
