package com.tplink.apps.design.chart;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.m;
import com.tplink.apps.extensions.talkback.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import m2.f;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0002J,\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\r2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/tplink/apps/design/chart/i;", "Lcom/tplink/apps/extensions/talkback/c;", "", "offset", "Lkotlin/d1;", "J0", "", "Lkotlin/Pair;", "Landroid/graphics/PointF;", "sameIndexPairIndex", "G0", "Lm2/f;", "lineDataSet", "", "E0", "H0", "D0", "Lcom/github/mikephil/charting/charts/LineChart;", "v", "Lcom/github/mikephil/charting/charts/LineChart;", "mLineChart", "Lcom/tplink/apps/design/chart/i$b;", "w", "Lcom/tplink/apps/design/chart/i$b;", "contentDescriptionAction", "Landroid/graphics/Rect;", "x", "Ljava/util/List;", "textRectList", "<init>", "(Lcom/github/mikephil/charting/charts/LineChart;Lcom/tplink/apps/design/chart/i$b;)V", "y", "a", "b", "design_release"}, k = 1, mv = {1, 7, 1})
public final class i extends c {
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final a f29548y = new a((u) null);

    /* renamed from: z  reason: collision with root package name */
    private static final int f29549z = 10;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final LineChart f29550v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final b f29551w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final List<Rect> f29552x = new ArrayList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/design/chart/i$a;", "", "", "FOCUS_PADDING", "I", "<init>", "()V", "design_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/design/chart/i$b;", "", "", "index", "", "a", "design_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        @NotNull
        String a(int i10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(@NotNull LineChart lineChart, @NotNull b bVar) {
        super(lineChart);
        f0.p(lineChart, "mLineChart");
        f0.p(bVar, "contentDescriptionAction");
        this.f29550v = lineChart;
        this.f29551w = bVar;
        lineChart.setOnHoverListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final boolean C0(i iVar, View view, MotionEvent motionEvent) {
        f0.p(iVar, "this$0");
        Object systemService = iVar.f29550v.getContext().getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && iVar.R(motionEvent);
    }

    private final List<Pair<PointF, PointF>> E0(f fVar, int i10) {
        ArrayList arrayList = new ArrayList();
        int f12 = fVar.f1();
        com.github.mikephil.charting.utils.i a10 = this.f29550v.a(fVar.U());
        f0.o(a10, "mLineChart.getTransforme…aSet.getAxisDependency())");
        int i11 = f12 + i10;
        for (int i12 = i10; i12 < i11; i12++) {
            Entry w10 = fVar.w(i12 - i10);
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            if (w10.d() < 0.0f) {
                float f10 = (float) i12;
                fArr[0] = f10;
                fArr[1] = 0.0f;
                fArr2[0] = f10;
                fArr2[1] = w10.d();
            } else {
                float f11 = (float) i12;
                fArr[0] = f11;
                fArr[1] = w10.d();
                fArr2[0] = f11;
                fArr2[1] = 0.0f;
            }
            a10.o(fArr);
            a10.o(fArr2);
            arrayList.add(new Pair(new PointF(fArr[0], fArr[1]), new PointF(fArr2[0], fArr2[1])));
        }
        return arrayList;
    }

    static /* synthetic */ List F0(i iVar, f fVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return iVar.E0(fVar, i10);
    }

    private final Pair<PointF, PointF> G0(List<Pair<PointF, PointF>> list) {
        float f10 = Float.MAX_VALUE;
        float f11 = Float.MIN_VALUE;
        float f12 = Float.MIN_VALUE;
        float f13 = Float.MAX_VALUE;
        for (Pair next : list) {
            float A = u.A(f10, ((PointF) next.getFirst()).x);
            float t10 = u.t(f11, ((PointF) next.getFirst()).x);
            float A2 = u.A(f13, ((PointF) next.getFirst()).y);
            float t11 = u.t(f12, ((PointF) next.getFirst()).y);
            f10 = u.A(A, ((PointF) next.getSecond()).x);
            f11 = u.t(t10, ((PointF) next.getSecond()).x);
            f13 = u.A(A2, ((PointF) next.getSecond()).y);
            f12 = u.t(t11, ((PointF) next.getSecond()).y);
        }
        return new Pair<>(new PointF(f10, f13), new PointF(f11, f12));
    }

    public static /* synthetic */ void I0(i iVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        iVar.H0(i10);
    }

    private final void J0(int i10) {
        this.f29552x.clear();
        m lineData = this.f29550v.getLineData();
        if (lineData != null) {
            List<f> q10 = lineData.q();
            ArrayList<List> arrayList = new ArrayList<>();
            int i11 = Integer.MAX_VALUE;
            for (f fVar : q10) {
                f0.o(fVar, "lineDataSet");
                List<Pair<PointF, PointF>> E0 = E0(fVar, i10);
                i11 = u.B(i11, E0.size());
                arrayList.add(E0);
            }
            for (int i12 = 0; i12 < i11; i12++) {
                ArrayList arrayList2 = new ArrayList();
                for (List list : arrayList) {
                    arrayList2.add(list.get(i12));
                }
                Pair<PointF, PointF> G0 = G0(arrayList2);
                this.f29552x.add(new Rect(((int) G0.getFirst().x) - 10, ((int) G0.getFirst().y) - 10, ((int) G0.getSecond().x) + 10, ((int) G0.getSecond().y) + 10));
            }
        }
    }

    static /* synthetic */ void K0(i iVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        iVar.J0(i10);
    }

    @NotNull
    public List<Integer> D0() {
        return CollectionsKt__CollectionsKt.M(16, 1);
    }

    public final void H0(int i10) {
        J0(i10);
        ArrayList arrayList = new ArrayList();
        float lowestVisibleX = this.f29550v.getLowestVisibleX();
        float highestVisibleX = this.f29550v.getHighestVisibleX();
        f fVar = (f) this.f29550v.getLineData().q().get(0);
        int size = this.f29552x.size();
        for (int i11 = 0; i11 < size; i11++) {
            float o10 = fVar.w(i11).o();
            if (o10 >= lowestVisibleX && o10 <= highestVisibleX) {
                com.tplink.apps.extensions.talkback.f fVar2 = new com.tplink.apps.extensions.talkback.f(i11, this.f29552x.get(i11), this.f29551w.a(i11));
                fVar2.r(D0());
                arrayList.add(fVar2);
            }
        }
        A0(arrayList);
    }
}
