package com.tplink.lib.networktoolsbox.ui.speedTest.view;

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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u0001:\u0001\bB\u0011\b\u0016\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+B\u001b\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b*\u0010.B!\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020\u0016¢\u0006\u0004\b*\u00100J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J \u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u001e\u0010\u000f\u001a\u00020\u00072\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rJ\u0006\u0010\u0010\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014R&\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u0014\u0010'\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010!¨\u00062"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestShowView;", "Landroid/view/View;", "", "speed", "c", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "a", "x", "y", "b", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "speedList", "setSpeedList", "d", "onDraw", "Ljava/util/ArrayList;", "F", "maxSpeed", "minSpeed", "", "I", "verticalPadding", "Landroid/graphics/Paint;", "e", "Lkotlin/p;", "getCurvePaint", "()Landroid/graphics/Paint;", "curvePaint", "Landroid/graphics/Path;", "f", "Landroid/graphics/Path;", "curvePath", "g", "getShadowPaint", "shadowPaint", "h", "shadowPath", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestShowView extends View {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f54673i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    private static final int f54674j = 20;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Float> f54675a;

    /* renamed from: b  reason: collision with root package name */
    private float f54676b;

    /* renamed from: c  reason: collision with root package name */
    private float f54677c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54678d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f54679e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Path f54680f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54681g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Path f54682h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestShowView$a;", "", "", "BASIC_NUM", "I", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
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
        this.f54675a = new ArrayList<>();
        Context context2 = getContext();
        f0.o(context2, "context");
        this.f54678d = kc.a.b(context2, 15);
        this.f54679e = r.a(new SpeedTestShowView$curvePaint$2(this));
        this.f54680f = new Path();
        this.f54681g = r.a(new SpeedTestShowView$shadowPaint$2(this));
        this.f54682h = new Path();
    }

    private final void a(Canvas canvas) {
        if (this.f54675a.size() > 1) {
            this.f54680f.reset();
            int i10 = 20;
            while (this.f54675a.size() > i10) {
                i10 *= 2;
            }
            float width = (((float) getWidth()) * 0.9f) / ((float) i10);
            int i11 = 0;
            float f10 = 0.0f;
            float f11 = 0.0f;
            while (i11 < this.f54675a.size()) {
                float f12 = width * ((float) i11);
                Float f13 = this.f54675a.get(i11);
                f0.o(f13, "speedList[i]");
                float c10 = c(f13.floatValue());
                if (i11 == 0) {
                    this.f54680f.moveTo(f12, c10);
                } else {
                    float f14 = (f10 + f12) / ((float) 2);
                    this.f54680f.cubicTo(f14, f11, f14, c10, f12, c10);
                }
                if (i11 == this.f54675a.size() - 1) {
                    b(canvas, f12, c10);
                }
                i11++;
                f10 = f12;
                f11 = c10;
            }
            canvas.drawPath(this.f54680f, getCurvePaint());
            this.f54682h.reset();
            this.f54682h.set(this.f54680f);
            this.f54682h.lineTo(f10, (float) getHeight());
            this.f54682h.lineTo(0.0f, (float) getHeight());
            this.f54682h.close();
            canvas.drawPath(this.f54682h, getShadowPaint());
        }
    }

    private final void b(Canvas canvas, float f10, float f11) {
        Drawable b10 = e.a.b(getContext(), c.h.tools_circle_point);
        if (b10 != null) {
            b10.setBounds((int) (f10 - (((float) b10.getIntrinsicWidth()) / 2.0f)), (int) (f11 - (((float) b10.getIntrinsicHeight()) / 2.0f)), (int) (f10 + (((float) b10.getIntrinsicWidth()) / 2.0f)), (int) (f11 + (((float) b10.getIntrinsicHeight()) / 2.0f)));
            b10.draw(canvas);
        }
    }

    private final float c(float f10) {
        int height = getHeight();
        int i10 = this.f54678d;
        int i11 = height - (i10 * 2);
        float f11 = this.f54676b;
        float f12 = this.f54677c;
        return ((float) i10) + (((float) i11) * (((float) 1) - ((f11 > f12 ? 1 : (f11 == f12 ? 0 : -1)) == 0 ? 0.0f : (f10 - f12) / (f11 - f12))));
    }

    private final Paint getCurvePaint() {
        return (Paint) this.f54679e.getValue();
    }

    private final Paint getShadowPaint() {
        return (Paint) this.f54681g.getValue();
    }

    public final void d() {
        this.f54675a.clear();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f54675a.isEmpty()) {
            Float f10 = this.f54675a.get(0);
            f0.o(f10, "speedList[0]");
            this.f54676b = f10.floatValue();
            Float f11 = this.f54675a.get(0);
            f0.o(f11, "speedList[0]");
            this.f54677c = f11.floatValue();
            Iterator<Float> it2 = this.f54675a.iterator();
            while (it2.hasNext()) {
                Float next = it2.next();
                float f12 = this.f54676b;
                f0.o(next, "t");
                this.f54676b = Math.max(f12, next.floatValue());
                this.f54677c = Math.min(this.f54677c, next.floatValue());
            }
            a(canvas);
        }
    }

    public final void setSpeedList(@NotNull ArrayList<Float> arrayList) {
        f0.p(arrayList, "speedList");
        this.f54675a = arrayList;
        postInvalidate();
    }
}
