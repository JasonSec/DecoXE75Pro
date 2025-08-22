package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.lib.networktoolsbox.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u0001\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u0010-B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b+\u00100J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J \u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002J\u001e\u0010\u0014\u001a\u00020\u00062\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0011j\b\u0012\u0004\u0012\u00020\b`\u0012J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014R&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0011j\b\u0012\u0004\u0012\u00020\b`\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001b\u0010#\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0014\u0010%\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u001b\u0010(\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u0014\u0010*\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001f¨\u00062"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/SpeedTestShowView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "d", "", "speed", "c", "Landroid/graphics/Canvas;", "canvas", "a", "x", "y", "b", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "speedList", "setSpeedList", "onDraw", "Ljava/util/ArrayList;", "F", "maxSpeed", "Landroid/graphics/Paint;", "Lkotlin/p;", "getCurvePaint", "()Landroid/graphics/Paint;", "curvePaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "curvePath", "e", "getShadowPaint", "shadowPaint", "f", "shadowPath", "g", "getPacketLossLinePaint", "packetLossLinePaint", "h", "packetLossLinePath", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestShowView extends View {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f55067i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    private static final float f55068j = 50.0f;

    /* renamed from: k  reason: collision with root package name */
    private static final int f55069k = 20;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Float> f55070a;

    /* renamed from: b  reason: collision with root package name */
    private float f55071b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f55072c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Path f55073d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f55074e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Path f55075f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f55076g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Path f55077h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/SpeedTestShowView$a;", "", "", "BASIC_NUM", "I", "", "PADDING", "F", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SpeedTestShowView(@NotNull Context context) {
        this(context, (AttributeSet) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SpeedTestShowView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f0.p(context, "context");
        f0.m(attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SpeedTestShowView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        this.f55070a = new ArrayList<>();
        this.f55072c = r.a(new SpeedTestShowView$curvePaint$2(this));
        this.f55073d = new Path();
        this.f55074e = r.a(new SpeedTestShowView$shadowPaint$2(this));
        this.f55075f = new Path();
        this.f55076g = r.a(SpeedTestShowView$packetLossLinePaint$2.f55078a);
        this.f55077h = new Path();
        d(context, attributeSet);
    }

    private final void a(Canvas canvas) {
        if (this.f55070a.size() > 1) {
            this.f55073d.reset();
            int i10 = 20;
            while (this.f55070a.size() > i10) {
                i10 *= 2;
            }
            float width = (((float) getWidth()) * 0.9f) / ((float) i10);
            int i11 = 0;
            float f10 = 0.0f;
            float f11 = 0.0f;
            while (i11 < this.f55070a.size()) {
                float f12 = width * ((float) i11);
                Float f13 = this.f55070a.get(i11);
                f0.o(f13, "speedList[i]");
                float c10 = c(f13.floatValue());
                if (i11 == 0) {
                    this.f55073d.moveTo(f12, c10);
                } else {
                    float f14 = (f10 + f12) / ((float) 2);
                    this.f55073d.cubicTo(f14, f11, f14, c10, f12, c10);
                }
                this.f55070a.size();
                i11++;
                f10 = f12;
                f11 = c10;
            }
            canvas.drawPath(this.f55073d, getCurvePaint());
            this.f55075f.reset();
            this.f55075f.set(this.f55073d);
            this.f55075f.lineTo(f10, (float) getHeight());
            this.f55075f.lineTo(0.0f, (float) getHeight());
            this.f55075f.close();
            canvas.drawPath(this.f55075f, getShadowPaint());
        }
    }

    private final void b(Canvas canvas, float f10, float f11) {
        Drawable drawable = getContext().getDrawable(c.h.tools_circle_point);
        if (drawable != null) {
            drawable.setBounds((int) (f10 - (((float) drawable.getIntrinsicWidth()) / 2.0f)), (int) (f11 - (((float) drawable.getIntrinsicHeight()) / 2.0f)), (int) (f10 + (((float) drawable.getIntrinsicWidth()) / 2.0f)), (int) (f11 + (((float) drawable.getIntrinsicHeight()) / 2.0f)));
            drawable.draw(canvas);
        }
    }

    private final float c(float f10) {
        return ((1.0f - (f10 / this.f55071b)) * (((float) getHeight()) - 100.0f)) + 50.0f;
    }

    private final void d(Context context, AttributeSet attributeSet) {
    }

    private final Paint getCurvePaint() {
        return (Paint) this.f55072c.getValue();
    }

    private final Paint getPacketLossLinePaint() {
        return (Paint) this.f55076g.getValue();
    }

    private final Paint getShadowPaint() {
        return (Paint) this.f55074e.getValue();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f55070a.size() != 0) {
            this.f55071b = 0.001f;
            Iterator<Float> it2 = this.f55070a.iterator();
            while (it2.hasNext()) {
                Float next = it2.next();
                float f10 = this.f55071b;
                f0.o(next, "t");
                this.f55071b = Math.max(f10, next.floatValue());
            }
            a(canvas);
        }
    }

    public final void setSpeedList(@NotNull ArrayList<Float> arrayList) {
        f0.p(arrayList, "speedList");
        this.f55070a = arrayList;
        invalidate();
    }
}
