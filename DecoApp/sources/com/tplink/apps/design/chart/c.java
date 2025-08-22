package com.tplink.apps.design.chart;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.tplink.apps.extensions.talkback.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0010\b\u0016\u0018\u0000 '2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0006\u0010\r\u001a\u00020\u0002R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006*"}, d2 = {"Lcom/tplink/apps/design/chart/c;", "Lcom/tplink/apps/extensions/talkback/c;", "Lkotlin/d1;", "I0", "", "Landroid/graphics/Rect;", "rectList", "newRect", "F0", "G0", "", "", "D0", "H0", "Lcom/tplink/apps/design/chart/BarChart;", "v", "Lcom/tplink/apps/design/chart/BarChart;", "mBarChart", "Lcom/tplink/apps/design/chart/a;", "w", "Lcom/tplink/apps/design/chart/a;", "renderer", "Lcom/tplink/apps/design/chart/c$b;", "x", "Lcom/tplink/apps/design/chart/c$b;", "contentDescriptionAction", "", "y", "[F", "E0", "()[F", "J0", "([F)V", "mCacheBuffer", "z", "Ljava/util/List;", "textRectList", "<init>", "(Lcom/tplink/apps/design/chart/BarChart;Lcom/tplink/apps/design/chart/a;Lcom/tplink/apps/design/chart/c$b;)V", "A", "a", "b", "design_release"}, k = 1, mv = {1, 7, 1})
public class c extends com.tplink.apps.extensions.talkback.c {
    @NotNull
    public static final a A = new a((u) null);
    private static final int B = 10;
    private static final int C = 4;
    private static final int D = 1;
    private static final int E = 2;
    private static final int F = 3;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final BarChart f29495v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final a f29496w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final b f29497x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private float[] f29498y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final List<Rect> f29499z = new ArrayList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/design/chart/c$a;", "", "", "BAR_BOTTOM_POSITION", "I", "BAR_RECT_SIZE", "BAR_RIGHT_POSITION", "BAR_TOP_POSITION", "FOCUS_PADDING", "<init>", "()V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/design/chart/c$b;", "", "", "index", "", "a", "design_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        @NotNull
        String a(int i10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull BarChart barChart, @NotNull a aVar, @NotNull b bVar) {
        super(barChart);
        f0.p(barChart, "mBarChart");
        f0.p(aVar, "renderer");
        f0.p(bVar, "contentDescriptionAction");
        this.f29495v = barChart;
        this.f29496w = aVar;
        this.f29497x = bVar;
        barChart.setOnHoverListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final boolean C0(c cVar, View view, MotionEvent motionEvent) {
        f0.p(cVar, "this$0");
        Object systemService = cVar.f29495v.getContext().getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && cVar.R(motionEvent);
    }

    private final Rect F0(List<Rect> list, Rect rect) {
        for (Rect next : list) {
            if (next.left == rect.left && next.right == rect.right) {
                return next;
            }
        }
        return null;
    }

    private final void I0() {
        float[] fArr;
        this.f29499z.clear();
        com.github.mikephil.charting.buffer.b[] q10 = this.f29496w.q();
        if (!(q10.length == 0) && (fArr = q10[0].f20383b) != null) {
            float[] fArr2 = new float[fArr.length];
            int length = fArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                fArr2[i11] = fArr[i10];
                i10++;
                i11++;
            }
            this.f29498y = fArr2;
            int length2 = fArr.length / 4;
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i12 * 4;
                Rect rect = new Rect((int) fArr[i13], (int) fArr[i13 + 1], (int) fArr[i13 + 2], (int) fArr[i13 + 3]);
                Rect F0 = F0(this.f29499z, rect);
                if (F0 == null) {
                    this.f29499z.add(rect);
                } else {
                    int B2 = u.B(rect.top, F0.top);
                    int u10 = u.u(rect.bottom, F0.bottom);
                    this.f29499z.remove(F0);
                    this.f29499z.add(new Rect(rect.left, B2, rect.right, u10));
                }
            }
            for (Rect next : this.f29499z) {
                next.left -= 10;
                next.top -= 10;
                next.right += 10;
                next.bottom += 10;
            }
        }
    }

    @NotNull
    public List<Integer> D0() {
        return CollectionsKt__CollectionsKt.M(16, 1);
    }

    @Nullable
    public final float[] E0() {
        return this.f29498y;
    }

    public final void G0() {
        I0();
        ArrayList arrayList = new ArrayList();
        int size = this.f29499z.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = new f(i10, this.f29499z.get(i10), this.f29497x.a(i10));
            fVar.r(D0());
            arrayList.add(fVar);
        }
        A0(arrayList);
    }

    public final void H0() {
        float[] fArr;
        com.github.mikephil.charting.buffer.b[] q10 = this.f29496w.q();
        boolean z10 = true;
        if (!(q10.length == 0) && (fArr = q10[0].f20383b) != null) {
            float[] fArr2 = this.f29498y;
            if (fArr2 == null || fArr2.length != fArr.length) {
                G0();
                return;
            }
            int length = fArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                }
                int i12 = i11 + 1;
                if (!(fArr2[i11] == fArr[i10])) {
                    break;
                }
                i10++;
                i11 = i12;
            }
            if (z10) {
                G0();
            }
        }
    }

    public final void J0(@Nullable float[] fArr) {
        this.f29498y = fArr;
    }
}
