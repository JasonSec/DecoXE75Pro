package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.lib.networktoolsbox.c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u0001:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@B\u001b\b\u0016\u0012\u0006\u0010>\u001a\u00020=\u0012\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\b?\u0010CB!\b\u0016\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020\u0003¢\u0006\u0004\b?\u0010EJ\u0018\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J0\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u001e\u0010\u0016\u001a\u00020\r2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u0004J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R&\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0002j\b\u0012\u0004\u0012\u00020\b`\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u001b\u0010(\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b'\u0010\"R\u001b\u0010+\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010%R\u001b\u00100\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"R\u0014\u00102\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010%R\u001b\u00105\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b4\u0010\"R\u0014\u00107\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010%R\u001b\u0010:\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b8\u0010 \u001a\u0004\b9\u0010\"R\u0014\u0010<\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010%¨\u0006G"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestShowView;", "Landroid/view/View;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getAxisNumberArray", "Landroid/graphics/Canvas;", "canvas", "", "startX", "startY", "endX", "endY", "Lkotlin/d1;", "b", "c", "rtt", "e", "x", "y", "f", "rttList", "setRTTList", "onDraw", "a", "Ljava/util/ArrayList;", "rttArray", "F", "virtualHeight", "diffX", "Landroid/graphics/Paint;", "d", "Lkotlin/p;", "getDashLinePaint", "()Landroid/graphics/Paint;", "dashLinePaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "dashPath", "getTextPaint", "textPaint", "g", "getCurvePaint", "curvePaint", "h", "curvePath", "i", "getShadowPaint", "shadowPaint", "j", "shadowPath", "k", "getTrendLinePaint", "trendLinePaint", "l", "trendLinePath", "m", "getPacketLossLinePaint", "packetLossLinePaint", "n", "packetLossLinePath", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "o", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestShowView extends View {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f54510o = new a((u) null);

    /* renamed from: p  reason: collision with root package name */
    private static final float f54511p = 1.0f;

    /* renamed from: q  reason: collision with root package name */
    private static final int f54512q = 10;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Float> f54513a;

    /* renamed from: b  reason: collision with root package name */
    private float f54514b;

    /* renamed from: c  reason: collision with root package name */
    private float f54515c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f54516d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Path f54517e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f54518f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54519g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Path f54520h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f54521i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Path f54522j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f54523k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Path f54524l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final p f54525m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Path f54526n;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestShowView$a;", "", "", "MAX_ITEM_COUNT", "I", "", "MAX_WIDTH_PERCENT", "F", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PingTestShowView(@NotNull Context context) {
        this(context, (AttributeSet) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PingTestShowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f0.p(context, "context");
        f0.m(attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingTestShowView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        this.f54513a = new ArrayList<>();
        this.f54516d = r.a(new PingTestShowView$dashLinePaint$2(this));
        this.f54517e = new Path();
        this.f54518f = r.a(new PingTestShowView$textPaint$2(this));
        this.f54519g = r.a(new PingTestShowView$curvePaint$2(this));
        this.f54520h = new Path();
        this.f54521i = r.a(new PingTestShowView$shadowPaint$2(this));
        this.f54522j = new Path();
        this.f54523k = r.a(PingTestShowView$trendLinePaint$2.f54528a);
        this.f54524l = new Path();
        this.f54525m = r.a(PingTestShowView$packetLossLinePaint$2.f54527a);
        this.f54526n = new Path();
    }

    private final void b(Canvas canvas, float f10, float f11, float f12, float f13) {
        this.f54517e.reset();
        this.f54517e.moveTo(f10, f11);
        this.f54517e.lineTo(f12, f13);
        canvas.drawPath(this.f54517e, getDashLinePaint());
    }

    private final void c(Canvas canvas) {
        float f10;
        float f11;
        Canvas canvas2 = canvas;
        if (this.f54513a.size() > 1) {
            this.f54520h.reset();
            float f12 = (float) 10;
            float width = (((float) getWidth()) * 1.0f) / f12;
            int i10 = 0;
            float f13 = 0.0f;
            float f14 = 0.0f;
            while (i10 < this.f54513a.size()) {
                float f15 = width * ((float) i10);
                Float f16 = this.f54513a.get(i10);
                f0.o(f16, "rttArray[i]");
                float e10 = e(f16.floatValue());
                if ((this.f54513a.get(i10).floatValue() == 0.0f) && i10 > 0) {
                    this.f54526n.reset();
                    this.f54526n.moveTo(f15, e10);
                    this.f54526n.lineTo(f15, ((float) getHeight()) * 0.1f);
                    canvas2.drawPath(this.f54526n, getPacketLossLinePaint());
                    f(canvas2, f15, ((float) getHeight()) * 0.1f);
                }
                if (i10 == 0) {
                    this.f54520h.moveTo(f15, e10);
                    f11 = e10;
                    f10 = f15;
                } else {
                    float f17 = (f13 + f15) / ((float) 2);
                    f11 = e10;
                    f10 = f15;
                    this.f54520h.cubicTo(f17, f14, f17, e10, f15, f11);
                }
                i10++;
                f14 = f11;
                f13 = f10;
            }
            canvas.save();
            float f18 = width / f12;
            ArrayList<Float> arrayList = this.f54513a;
            Float f19 = arrayList.get(arrayList.size() - 1);
            f0.o(f19, "rttArray[rttArray.size - 1]");
            if (f19.floatValue() > 0.0f) {
                float f20 = this.f54515c;
                if (f20 < width) {
                    this.f54515c = f20 + f18;
                }
            } else {
                this.f54515c = width;
            }
            float size = (((float) (this.f54513a.size() - 2)) * width) + this.f54515c;
            canvas2.clipRect(0.0f, 0.0f, size, (float) getHeight());
            canvas2.drawPath(this.f54520h, getCurvePaint());
            this.f54522j.reset();
            this.f54522j.set(this.f54520h);
            this.f54522j.lineTo(f13, (float) getHeight());
            this.f54522j.lineTo(0.0f, (float) getHeight());
            this.f54522j.close();
            canvas2.drawPath(this.f54522j, getShadowPaint());
            canvas.restore();
            if (this.f54515c >= width) {
                this.f54524l.reset();
                this.f54524l.moveTo(f13, f14);
                this.f54524l.lineTo((float) getWidth(), f14);
            } else {
                ArrayList<Float> arrayList2 = this.f54513a;
                Float f21 = arrayList2.get(arrayList2.size() - 2);
                f0.o(f21, "rttArray[rttArray.size - 2]");
                float e11 = e(f21.floatValue());
                float f22 = e11 + (((f14 - e11) * this.f54515c) / width);
                this.f54524l.reset();
                this.f54524l.moveTo(size, f22);
                this.f54524l.lineTo((float) getWidth(), f22);
            }
            canvas2.drawPath(this.f54524l, getTrendLinePaint());
            if (this.f54515c < width) {
                postDelayed(new n(this), 100);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void d(PingTestShowView pingTestShowView) {
        f0.p(pingTestShowView, "this$0");
        pingTestShowView.postInvalidate();
    }

    private final float e(float f10) {
        return ((float) getHeight()) * (((float) 1) - Math.min(f10 / this.f54514b, 1.0f));
    }

    private final void f(Canvas canvas, float f10, float f11) {
        Drawable b10 = e.a.b(getContext(), c.h.tools_ic_packet_loss);
        if (b10 != null) {
            b10.setBounds((int) (f10 - (((float) b10.getIntrinsicWidth()) / 2.0f)), (int) (f11 - (((float) b10.getIntrinsicHeight()) / 2.0f)), (int) (f10 + (((float) b10.getIntrinsicWidth()) / 2.0f)), (int) (f11 + (((float) b10.getIntrinsicHeight()) / 2.0f)));
            b10.draw(canvas);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0068, code lost:
        if (r6 >= r2) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.ArrayList<java.lang.Integer> getAxisNumberArray() {
        /*
            r8 = this;
            java.util.ArrayList<java.lang.Float> r0 = r8.f54513a
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r2 = "rttArray[0]"
            kotlin.jvm.internal.f0.o(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.util.ArrayList<java.lang.Float> r2 = r8.f54513a
            java.util.Iterator r2 = r2.iterator()
        L_0x0018:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0032
            java.lang.Object r3 = r2.next()
            java.lang.Float r3 = (java.lang.Float) r3
            java.lang.String r4 = "t"
            kotlin.jvm.internal.f0.o(r3, r4)
            float r3 = r3.floatValue()
            float r0 = java.lang.Math.max(r0, r3)
            goto L_0x0018
        L_0x0032:
            r2 = 5
            float r2 = (float) r2
            float r2 = r0 / r2
            int r2 = (int) r2
            r3 = 4
            float r4 = (float) r3
            float r0 = r0 / r4
            double r4 = (double) r0
            double r4 = java.lang.Math.ceil(r4)
            int r0 = (int) r4
            int r4 = r2 + r0
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            r5 = 1
            if (r4 >= r5) goto L_0x0051
            r4 = r5
            goto L_0x006b
        L_0x0051:
            r6 = 10
            if (r4 >= r6) goto L_0x0059
            if (r0 < r6) goto L_0x0059
        L_0x0057:
            r4 = r6
            goto L_0x006b
        L_0x0059:
            if (r4 <= r6) goto L_0x006b
            int r6 = r4 % 10
            if (r6 == 0) goto L_0x006b
            int r7 = r4 + 10
            int r7 = r7 - r6
            int r6 = r4 - r6
            if (r7 > r0) goto L_0x0068
            r4 = r7
            goto L_0x006b
        L_0x0068:
            if (r6 < r2) goto L_0x006b
            goto L_0x0057
        L_0x006b:
            float r0 = (float) r4
            r2 = 1084227584(0x40a00000, float:5.0)
            float r0 = r0 * r2
            r8.f54514b = r0
            java.lang.Integer[] r0 = new java.lang.Integer[r3]
            int r2 = r4 * 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r1] = r2
            int r1 = r4 * 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r5] = r1
            int r1 = r4 * 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2
            r0[r2] = r1
            int r4 = r4 * r5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2 = 3
            r0[r2] = r1
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt__CollectionsKt.s(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.pingTest.view.PingTestShowView.getAxisNumberArray():java.util.ArrayList");
    }

    private final Paint getCurvePaint() {
        return (Paint) this.f54519g.getValue();
    }

    private final Paint getDashLinePaint() {
        return (Paint) this.f54516d.getValue();
    }

    private final Paint getPacketLossLinePaint() {
        return (Paint) this.f54525m.getValue();
    }

    private final Paint getShadowPaint() {
        return (Paint) this.f54521i.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.f54518f.getValue();
    }

    private final Paint getTrendLinePaint() {
        return (Paint) this.f54523k.getValue();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f54513a.size() != 0) {
            float width = (float) getWidth();
            float height = ((float) getHeight()) / 5.0f;
            ArrayList<Integer> axisNumberArray = getAxisNumberArray();
            Paint.FontMetrics fontMetrics = getTextPaint().getFontMetrics();
            for (int i10 = 1; i10 < 5; i10++) {
                float f10 = height * ((float) i10);
                float f11 = f10 - ((fontMetrics.top + fontMetrics.bottom) / ((float) 2));
                b(canvas, 0.0f, f10, 30.0f, f10);
                b(canvas, 110.0f, f10, width, f10);
                canvas.drawText(String.valueOf(axisNumberArray.get(i10 - 1).intValue()), 40.0f, f11, getTextPaint());
            }
            c(canvas);
        }
    }

    public final void setRTTList(@NotNull ArrayList<Float> arrayList) {
        f0.p(arrayList, "rttList");
        this.f54513a = arrayList;
        this.f54515c = 0.0f;
        postInvalidate();
    }
}
