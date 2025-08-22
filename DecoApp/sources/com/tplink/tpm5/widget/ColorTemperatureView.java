package com.tplink.tpm5.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 W2\u00020\u0001:\u0002#\u0010B'\b\u0007\u0012\u0006\u0010Q\u001a\u00020P\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010R\u0012\b\b\u0002\u0010T\u001a\u00020\u0002¢\u0006\u0004\bU\u0010VJ2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0014J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0017J\u0016\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002J\u0014\u0010 \u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eJ\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\"\u001a\u00020\u0002J\u0006\u0010#\u001a\u00020\u000bJ\u000e\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010(R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010*R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0016\u00101\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u00100R\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u00104\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b \u00103R\u0014\u00106\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u0010:\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010*R\u0014\u0010<\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010*R\u0014\u0010>\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010*R\u0014\u0010@\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010*R\u0014\u0010B\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010*R\u0014\u0010D\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010*R\u0014\u0010F\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010.R\u0018\u0010I\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010L¨\u0006X"}, d2 = {"Lcom/tplink/tpm5/widget/ColorTemperatureView;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "c", "d", "", "deltaPercent", "Lkotlin/d1;", "g", "f", "colorTemp", "e", "b", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "min", "max", "setColorTempRange", "", "colors", "h", "setColorTemp", "getColorTemp", "a", "Lcom/tplink/tpm5/widget/ColorTemperatureView$b;", "listener", "setOnColorTemperatureListener", "", "Ljava/util/List;", "mColorList", "I", "mMinColorTemp", "mMaxColorTemp", "mColorTempRange", "F", "mLastTouchY", "Z", "mIsSliding", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mSelectRect", "i", "mContainerRect", "j", "mFromUser", "k", "mMaxWidth", "l", "mMinHeight", "m", "mMaxHeight", "n", "borderRadius", "o", "selectBorderRadius", "p", "mSelectHeight", "q", "mSelectStrokeWidth", "r", "Lcom/tplink/tpm5/widget/ColorTemperatureView$b;", "mListener", "Landroid/graphics/Paint;", "s", "Landroid/graphics/Paint;", "mContainerPaint", "t", "mSelectPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "u", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorTemperatureView extends View {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f79607u = new a((u) null);

    /* renamed from: v  reason: collision with root package name */
    public static final int f79608v = 2500;

    /* renamed from: w  reason: collision with root package name */
    public static final int f79609w = 6500;

    /* renamed from: x  reason: collision with root package name */
    public static final int f79610x = 4000;

    /* renamed from: y  reason: collision with root package name */
    public static final int f79611y = 24;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f79612a;

    /* renamed from: b  reason: collision with root package name */
    private int f79613b;

    /* renamed from: c  reason: collision with root package name */
    private int f79614c;

    /* renamed from: d  reason: collision with root package name */
    private int f79615d;

    /* renamed from: e  reason: collision with root package name */
    private float f79616e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f79617f;

    /* renamed from: g  reason: collision with root package name */
    private int f79618g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final RectF f79619h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final RectF f79620i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f79621j;

    /* renamed from: k  reason: collision with root package name */
    private final int f79622k;

    /* renamed from: l  reason: collision with root package name */
    private final int f79623l;

    /* renamed from: m  reason: collision with root package name */
    private final int f79624m;

    /* renamed from: n  reason: collision with root package name */
    private final int f79625n;

    /* renamed from: o  reason: collision with root package name */
    private final int f79626o;

    /* renamed from: p  reason: collision with root package name */
    private final int f79627p;

    /* renamed from: q  reason: collision with root package name */
    private final float f79628q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private b f79629r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final Paint f79630s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final Paint f79631t;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/widget/ColorTemperatureView$a;", "", "", "DEFAULT_DELTA_RANGE", "I", "DEFAULT_MAX_COLOR_TEMP", "DEFAULT_MIN_COLOR_TEMP", "DEFAULT_SELECT_HEIGHT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/widget/ColorTemperatureView$b;", "", "", "colorTemp", "", "fromUser", "Lkotlin/d1;", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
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
        this.f79612a = Q;
        this.f79613b = 2500;
        this.f79614c = 6500;
        this.f79615d = 4000;
        this.f79618g = 2500;
        this.f79619h = new RectF();
        this.f79620i = new RectF();
        this.f79622k = com.tplink.libtputility.platform.a.b(context, 150.0f);
        this.f79623l = com.tplink.libtputility.platform.a.b(context, 240.0f);
        this.f79624m = com.tplink.libtputility.platform.a.b(context, 360.0f);
        this.f79625n = com.tplink.libtputility.platform.a.b(context, 10.0f);
        this.f79626o = com.tplink.libtputility.platform.a.b(context, 5.0f);
        this.f79627p = com.tplink.libtputility.platform.a.b(context, 24.0f);
        float b10 = (float) com.tplink.libtputility.platform.a.b(context, 4.0f);
        this.f79628q = b10;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f79630s = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(b10);
        paint2.setColor(-1);
        this.f79631t = paint2;
        Q.clear();
        Q.add(-82305);
        Q.add(-328966);
        Q.add(-3154434);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ColorTemperatureView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final float b(int i10) {
        return (float) (((((double) ((i10 - this.f79613b) * d())) * 1.0d) / ((double) this.f79615d)) + ((double) this.f79627p) + ((double) ((int) this.f79628q)));
    }

    private final int c(int i10, int i11, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i10 : size : pVar.invoke(Integer.valueOf(i10), Integer.valueOf(size)).intValue();
    }

    private final int d() {
        return (getHeight() - ((int) this.f79628q)) - this.f79627p;
    }

    private final int e(int i10) {
        int i11 = this.f79613b;
        return i10 < i11 ? i11 : u.B(i10, this.f79614c);
    }

    private final void f() {
        Paint paint;
        int i10;
        if (this.f79612a.size() == 1) {
            this.f79630s.setShader((Shader) null);
            paint = this.f79630s;
            i10 = (this.f79612a.get(0).intValue() & 16777215) | -1291845632;
        } else if (this.f79612a.size() > 1) {
            this.f79630s.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) getHeight(), CollectionsKt___CollectionsKt.P5(this.f79612a), (float[]) null, Shader.TileMode.CLAMP));
            return;
        } else {
            this.f79630s.setShader((Shader) null);
            paint = this.f79630s;
            i10 = -1;
        }
        paint.setColor(i10);
    }

    private final void g(float f10) {
        int min = (int) (((float) this.f79613b) + (((float) this.f79615d) * Math.min(Math.max(0.0f, ((float) ((((double) (this.f79618g - this.f79613b)) * 1.0d) / ((double) this.f79615d))) + f10), 1.0f)));
        this.f79618g = min;
        int e10 = e(min);
        this.f79618g = e10;
        int i10 = (e10 / 5) * 5;
        this.f79618g = i10;
        b bVar = this.f79629r;
        if (bVar != null) {
            bVar.b(i10, this.f79621j);
        }
        invalidate();
    }

    public final void a() {
        setEnabled(false);
    }

    public final int getColorTemp() {
        return this.f79618g;
    }

    public final void h(@NotNull List<Integer> list) {
        f0.p(list, "colors");
        this.f79612a.clear();
        this.f79612a.addAll(list);
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        f();
        this.f79620i.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        RectF rectF = this.f79620i;
        int i10 = this.f79625n;
        canvas.drawRoundRect(rectF, (float) i10, (float) i10, this.f79630s);
        float b10 = b(this.f79618g);
        RectF rectF2 = this.f79619h;
        float f10 = this.f79628q;
        float f11 = (float) 2;
        float f12 = this.f79628q;
        rectF2.set((f10 / f11) + 0.0f, (b10 - ((float) this.f79627p)) - (f10 / f11), ((float) getWidth()) - (f12 / f11), b10 - (f12 / f11));
        RectF rectF3 = this.f79619h;
        int i11 = this.f79626o;
        canvas.drawRoundRect(rectF3, (float) i11, (float) i11, this.f79631t);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(c(this.f79622k, i10, ColorTemperatureView$onMeasure$widthSize$1.f79633a), Math.min(c(this.f79623l, i11, ColorTemperatureView$onMeasure$heightSize$1.f79632a), this.f79624m));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f79617f = false;
                this.f79616e = 0.0f;
                if (com.tplink.tpm5.util.talkback.b.a(getContext())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f79618g);
                    sb2.append('K');
                    announceForAccessibility(sb2.toString());
                }
            } else if (actionMasked == 2) {
                this.f79621j = true;
                this.f79617f = true;
                g((motionEvent.getY() - this.f79616e) / ((float) d()));
            } else if (actionMasked == 3) {
                this.f79617f = false;
                this.f79616e = 0.0f;
            }
            return true;
        }
        this.f79621j = true;
        getParent().requestDisallowInterceptTouchEvent(true);
        this.f79617f = true;
        this.f79616e = motionEvent.getY();
        return true;
    }

    public final void setColorTemp(int i10) {
        if (!this.f79617f) {
            this.f79618g = e(i10);
            setEnabled(true);
            this.f79621j = false;
            b bVar = this.f79629r;
            if (bVar != null) {
                bVar.b(i10, false);
            }
            invalidate();
        }
    }

    public final void setColorTempRange(int i10, int i11) {
        if (i10 <= i11) {
            this.f79613b = i10;
            this.f79614c = i11;
            this.f79615d = i11 - i10;
            if (i10 == i11) {
                this.f79615d = 1;
            }
            this.f79618g = e(this.f79618g);
            invalidate();
        }
    }

    public final void setOnColorTemperatureListener(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f79629r = bVar;
    }
}
