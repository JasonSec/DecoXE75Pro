package com.tplink.apps.feature.smart.iot.client.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0002),B'\b\u0007\u0012\u0006\u0010S\u001a\u00020R\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u0012\b\b\u0002\u0010V\u001a\u00020\u0002¢\u0006\u0004\bW\u0010XJ2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0014J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017J\u0016\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002J\u0014\u0010!\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002J\u0006\u0010#\u001a\u00020\u0002J\u0006\u0010$\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0016\u00105\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u00106R\u0016\u0010\u000f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010-R\u0014\u0010:\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0016\u0010<\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u00106R\u0014\u0010=\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u0010>\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u0014\u0010?\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010@\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u0014\u0010B\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010-R\u0014\u0010D\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010-R\u0014\u0010F\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u00104R\u0016\u0010H\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010-R\u0018\u0010K\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010N¨\u0006Z"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/ColorTemperatureView;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "h", "Lkotlin/d1;", "i", "j", "", "deltaPercent", "m", "l", "colorTemp", "k", "g", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "min", "max", "setColorTempRange", "", "colors", "n", "setColorTemp", "getColorTemp", "f", "Lcom/tplink/apps/feature/smart/iot/client/widget/ColorTemperatureView$b;", "listener", "setOnColorTemperatureListener", "", "a", "Ljava/util/List;", "mColorList", "b", "I", "mMinColorTemp", "c", "mMaxColorTemp", "d", "mColorTempRange", "e", "F", "mLastTouchY", "Z", "mIsSliding", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mSelectRect", "mContainerRect", "mFromUser", "mMaxWidth", "mMinHeight", "mMaxHeight", "borderRadius", "o", "selectBorderRadius", "p", "mSelectHeight", "q", "mSelectStrokeWidth", "r", "mStepValue", "s", "Lcom/tplink/apps/feature/smart/iot/client/widget/ColorTemperatureView$b;", "mListener", "Landroid/graphics/Paint;", "t", "Landroid/graphics/Paint;", "mContainerPaint", "u", "mSelectPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "v", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public final class ColorTemperatureView extends View {
    private static final int A = 100;
    private static final int B = 5;
    private static final int C = 500;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final a f40051v = new a((u) null);

    /* renamed from: w  reason: collision with root package name */
    public static final int f40052w = 2500;

    /* renamed from: x  reason: collision with root package name */
    public static final int f40053x = 6500;

    /* renamed from: y  reason: collision with root package name */
    public static final int f40054y = 4000;

    /* renamed from: z  reason: collision with root package name */
    public static final int f40055z = 24;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f40056a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f40057b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f40058c;

    /* renamed from: d  reason: collision with root package name */
    private int f40059d;

    /* renamed from: e  reason: collision with root package name */
    private float f40060e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40061f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f40062g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final RectF f40063h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final RectF f40064i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f40065j;

    /* renamed from: k  reason: collision with root package name */
    private final int f40066k;

    /* renamed from: l  reason: collision with root package name */
    private final int f40067l;

    /* renamed from: m  reason: collision with root package name */
    private final int f40068m;

    /* renamed from: n  reason: collision with root package name */
    private final int f40069n;

    /* renamed from: o  reason: collision with root package name */
    private final int f40070o;

    /* renamed from: p  reason: collision with root package name */
    private final int f40071p;

    /* renamed from: q  reason: collision with root package name */
    private final float f40072q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f40073r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private b f40074s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final Paint f40075t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final Paint f40076u;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/ColorTemperatureView$a;", "", "", "ACCESSIBILITY_STEP_DEFAULT_VALUE", "I", "ACCESSIBILITY_STEP_VALUE1", "ACCESSIBILITY_STEP_VALUE10", "DEFAULT_DELTA_RANGE", "DEFAULT_MAX_COLOR_TEMP", "DEFAULT_MIN_COLOR_TEMP", "DEFAULT_SELECT_HEIGHT", "<init>", "()V", "iot-client_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0006H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/ColorTemperatureView$b;", "", "", "colorTemp", "", "fromUser", "Lkotlin/d1;", "b", "a", "iot-client_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void b(int i10, boolean z10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorTemperatureView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorTemperatureView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorTemperatureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        List<Integer> Q = CollectionsKt__CollectionsKt.Q(-7829368);
        this.f40056a = Q;
        this.f40057b = 2500;
        this.f40058c = 6500;
        this.f40059d = 4000;
        this.f40062g = 2500;
        this.f40063h = new RectF();
        this.f40064i = new RectF();
        this.f40066k = com.tplink.libtputility.platform.a.b(context, 150.0f);
        this.f40067l = com.tplink.libtputility.platform.a.b(context, 240.0f);
        this.f40068m = com.tplink.libtputility.platform.a.b(context, 360.0f);
        this.f40069n = com.tplink.libtputility.platform.a.b(context, 10.0f);
        this.f40070o = com.tplink.libtputility.platform.a.b(context, 5.0f);
        this.f40071p = com.tplink.libtputility.platform.a.b(context, 24.0f);
        float b10 = (float) com.tplink.libtputility.platform.a.b(context, 4.0f);
        this.f40072q = b10;
        this.f40073r = 100;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f40075t = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(b10);
        paint2.setColor(-1);
        this.f40076u = paint2;
        Q.clear();
        Q.add(-82305);
        Q.add(-328966);
        Q.add(-3154434);
        i();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ColorTemperatureView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final float g(int i10) {
        return (float) (((((double) ((i10 - this.f40057b) * j())) * 1.0d) / ((double) this.f40059d)) + ((double) this.f40071p) + ((double) ((int) this.f40072q)));
    }

    private final int h(int i10, int i11, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i10 : size : pVar.invoke(Integer.valueOf(i10), Integer.valueOf(size)).intValue();
    }

    private final void i() {
        ViewCompat.R1(this, 1);
        d j10 = g.g(this).r(new ColorTemperatureView$initAccessibility$1(this)).c(new ColorTemperatureView$initAccessibility$2(this)).j(new ColorTemperatureView$initAccessibility$3(this));
        int i10 = c.g.mp_iot_brightness_slide_step_action1;
        String string = getContext().getString(i10);
        f0.o(string, "context.getString(R.stri…tness_slide_step_action1)");
        d q10 = j10.q(i10, string, new ColorTemperatureView$initAccessibility$4(this));
        int i11 = c.g.mp_iot_brightness_slide_step_action2;
        String string2 = getContext().getString(i11);
        f0.o(string2, "context.getString(R.stri…tness_slide_step_action2)");
        d q11 = q10.q(i11, string2, new ColorTemperatureView$initAccessibility$5(this));
        int i12 = c.g.mp_iot_brightness_slide_step_action3;
        String string3 = getContext().getString(i12);
        f0.o(string3, "context.getString(R.stri…tness_slide_step_action3)");
        q11.q(i12, string3, new ColorTemperatureView$initAccessibility$6(this));
    }

    private final int j() {
        return (getHeight() - ((int) this.f40072q)) - this.f40071p;
    }

    private final int k(int i10) {
        int i11 = this.f40057b;
        return i10 < i11 ? i11 : u.B(i10, this.f40058c);
    }

    private final void l() {
        Paint paint;
        int i10;
        if (this.f40056a.size() == 1) {
            this.f40075t.setShader((Shader) null);
            paint = this.f40075t;
            i10 = (this.f40056a.get(0).intValue() & 16777215) | -1291845632;
        } else if (this.f40056a.size() > 1) {
            this.f40075t.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) getHeight(), CollectionsKt___CollectionsKt.P5(this.f40056a), (float[]) null, Shader.TileMode.CLAMP));
            return;
        } else {
            this.f40075t.setShader((Shader) null);
            paint = this.f40075t;
            i10 = -1;
        }
        paint.setColor(i10);
    }

    private final void m(float f10) {
        int min = (int) (((float) this.f40057b) + (((float) this.f40059d) * Math.min(Math.max(0.0f, ((float) ((((double) (this.f40062g - this.f40057b)) * 1.0d) / ((double) this.f40059d))) + f10), 1.0f)));
        this.f40062g = min;
        int k10 = k(min);
        this.f40062g = k10;
        int i10 = (k10 / 5) * 5;
        this.f40062g = i10;
        b bVar = this.f40074s;
        if (bVar != null) {
            bVar.b(i10, this.f40065j);
        }
        invalidate();
    }

    public final void f() {
        setEnabled(false);
    }

    public final int getColorTemp() {
        return this.f40062g;
    }

    public final void n(@NotNull List<Integer> list) {
        f0.p(list, "colors");
        this.f40056a.clear();
        this.f40056a.addAll(list);
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        l();
        this.f40064i.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        RectF rectF = this.f40064i;
        int i10 = this.f40069n;
        canvas.drawRoundRect(rectF, (float) i10, (float) i10, this.f40075t);
        float g10 = g(this.f40062g);
        RectF rectF2 = this.f40063h;
        float f10 = this.f40072q;
        float f11 = (float) 2;
        float f12 = this.f40072q;
        rectF2.set((f10 / f11) + 0.0f, (g10 - ((float) this.f40071p)) - (f10 / f11), ((float) getWidth()) - (f12 / f11), g10 - (f12 / f11));
        RectF rectF3 = this.f40063h;
        int i11 = this.f40070o;
        canvas.drawRoundRect(rectF3, (float) i11, (float) i11, this.f40076u);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(h(this.f40066k, i10, ColorTemperatureView$onMeasure$widthSize$1.f40078a), Math.min(h(this.f40067l, i11, ColorTemperatureView$onMeasure$heightSize$1.f40077a), this.f40068m));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        if (r6 != null) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006a, code lost:
        if (r6 != null) goto L_0x0026;
     */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.f0.p(r6, r0)
            boolean r0 = r5.isEnabled()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            int r0 = r6.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x006d
            r3 = 0
            if (r0 == r2) goto L_0x003f
            r4 = 2
            if (r0 == r4) goto L_0x002a
            r6 = 3
            if (r0 == r6) goto L_0x001e
            goto L_0x007e
        L_0x001e:
            r5.f40061f = r1
            r5.f40060e = r3
            com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView$b r6 = r5.f40074s
            if (r6 == 0) goto L_0x007e
        L_0x0026:
            r6.a()
            goto L_0x007e
        L_0x002a:
            r5.f40065j = r2
            r5.f40061f = r2
            float r0 = r6.getY()
            float r1 = r5.f40060e
            float r0 = r0 - r1
            int r1 = r5.j()
            float r1 = (float) r1
            float r0 = r0 / r1
            r5.m(r0)
            goto L_0x0078
        L_0x003f:
            r5.f40061f = r1
            r5.f40060e = r3
            android.content.Context r6 = r5.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.o(r6, r0)
            boolean r6 = com.tplink.design.util.accessibility.g.q(r6)
            if (r6 == 0) goto L_0x0068
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r0 = r5.f40062g
            r6.append(r0)
            java.lang.String r0 = " K"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.announceForAccessibility(r6)
        L_0x0068:
            com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView$b r6 = r5.f40074s
            if (r6 == 0) goto L_0x007e
            goto L_0x0026
        L_0x006d:
            r5.f40065j = r2
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r5.f40061f = r2
        L_0x0078:
            float r6 = r6.getY()
            r5.f40060e = r6
        L_0x007e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setColorTemp(int i10) {
        if (!this.f40061f) {
            this.f40062g = k(i10);
            setEnabled(true);
            this.f40065j = false;
            b bVar = this.f40074s;
            if (bVar != null) {
                bVar.b(i10, false);
            }
            invalidate();
        }
    }

    public final void setColorTempRange(int i10, int i11) {
        if (i10 <= i11) {
            this.f40057b = i10;
            this.f40058c = i11;
            this.f40059d = i11 - i10;
            if (i10 == i11) {
                this.f40059d = 1;
            }
            this.f40062g = k(this.f40062g);
            invalidate();
        }
    }

    public final void setOnColorTemperatureListener(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f40074s = bVar;
    }
}
