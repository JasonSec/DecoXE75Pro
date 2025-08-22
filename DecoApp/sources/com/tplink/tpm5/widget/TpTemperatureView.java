package com.tplink.tpm5.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tplink.tpm5.R;
import gm.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0001\u001aB'\b\u0007\u0012\u0006\u0010?\u001a\u00020>\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\b\b\u0002\u0010B\u001a\u00020\u0002¢\u0006\u0004\bC\u0010DJ2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u0006\u0010\u0013\u001a\u00020\bJ\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010%\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0014\u0010&\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010(\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0014\u0010*\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u0014\u0010.\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u0010:\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u00103R\u0018\u0010<\u001a\u00020\u0016*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010;R\u0018\u0010=\u001a\u00020\u0016*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010;¨\u0006F"}, d2 = {"Lcom/tplink/tpm5/widget/TpTemperatureView;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "b", "Lkotlin/d1;", "d", "e", "g", "f", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "setTemperatureOffline", "", "temperatureStr", "", "temperature", "setTemperature", "", "a", "Ljava/util/List;", "mColorList", "F", "mDefaultSize", "c", "Ljava/lang/String;", "temperatureTitle", "", "Z", "isOffline", "mOutRingRadius", "mInCircleRadius", "h", "mTemperatureTitleMarin", "i", "mTemperatureMarin", "Landroid/graphics/Rect;", "j", "Landroid/graphics/Rect;", "mTemperatureTitleRect", "k", "mTemperatureRect", "Landroid/graphics/Paint;", "l", "Landroid/graphics/Paint;", "mOutRingPaint", "m", "mInCirclePaint", "n", "mTemperatureTitlePaint", "o", "mTemperaturePaint", "(I)F", "dp", "sp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TpTemperatureView extends View {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f79779p = new a((u) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f79780q = -7085067;

    /* renamed from: r  reason: collision with root package name */
    public static final int f79781r = -4663041;

    /* renamed from: s  reason: collision with root package name */
    public static final int f79782s = -276783;

    /* renamed from: t  reason: collision with root package name */
    public static final int f79783t = -14196;

    /* renamed from: u  reason: collision with root package name */
    public static final int f79784u = -7279888;

    /* renamed from: v  reason: collision with root package name */
    public static final int f79785v = -1773415;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f79786a;

    /* renamed from: b  reason: collision with root package name */
    private final float f79787b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f79788c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f79789d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f79790e;

    /* renamed from: f  reason: collision with root package name */
    private final float f79791f;

    /* renamed from: g  reason: collision with root package name */
    private final float f79792g;

    /* renamed from: h  reason: collision with root package name */
    private final float f79793h;

    /* renamed from: i  reason: collision with root package name */
    private final float f79794i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Rect f79795j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Rect f79796k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Paint f79797l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Paint f79798m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Paint f79799n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Paint f79800o;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/widget/TpTemperatureView$a;", "", "", "COLOR_TEMP_COLD_END", "I", "COLOR_TEMP_COLD_START", "COLOR_TEMP_COMFORTABLE_END", "COLOR_TEMP_COMFORTABLE_START", "COLOR_TEMP_HOT_END", "COLOR_TEMP_HOT_START", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TpTemperatureView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TpTemperatureView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TpTemperatureView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f79786a = CollectionsKt__CollectionsKt.Q(-7279888, -1773415);
        this.f79787b = a(230);
        this.f79788c = "";
        String string = context.getString(R.string.m6_iot_space_detail_display_temp);
        f0.o(string, "context.getString(R.stri…pace_detail_display_temp)");
        this.f79789d = string;
        this.f79791f = a(105);
        this.f79792g = a(95);
        this.f79793h = a(47);
        this.f79794i = a(14);
        this.f79795j = new Rect();
        this.f79796k = new Rect();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-2134783274);
        paint.setStrokeWidth(a(20));
        this.f79797l = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        this.f79798m = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(-14867159);
        paint3.setTextSize(c(14));
        paint3.setTextAlign(Paint.Align.CENTER);
        this.f79799n = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(-14867159);
        paint4.setTextSize(c(48));
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setFakeBoldText(true);
        this.f79800o = paint4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TpTemperatureView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final float a(int i10) {
        return TypedValue.applyDimension(1, (float) i10, getContext().getResources().getDisplayMetrics());
    }

    private final int b(int i10, int i11, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i10 : size : pVar.invoke(Integer.valueOf(i10), Integer.valueOf(size)).intValue();
    }

    private final float c(int i10) {
        return TypedValue.applyDimension(2, (float) i10, getContext().getResources().getDisplayMetrics());
    }

    private final void d() {
        if (this.f79790e) {
            this.f79797l.setShader((Shader) null);
            this.f79797l.setColor(-2134783274);
            return;
        }
        this.f79797l.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, (float) getHeight(), CollectionsKt___CollectionsKt.P5(this.f79786a), (float[]) null, Shader.TileMode.CLAMP));
    }

    private final void e() {
        this.f79786a.clear();
        this.f79786a.add(-7085067);
        this.f79786a.add(-4663041);
    }

    private final void f() {
        this.f79786a.clear();
        this.f79786a.add(-7279888);
        this.f79786a.add(-1773415);
    }

    private final void g() {
        this.f79786a.clear();
        this.f79786a.add(-276783);
        this.f79786a.add(-14196);
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        d();
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), this.f79791f, this.f79797l);
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), this.f79792g, this.f79798m);
        Paint paint = this.f79799n;
        String str = this.f79789d;
        paint.getTextBounds(str, 0, str.length(), this.f79795j);
        Rect rect = this.f79795j;
        canvas.drawText(this.f79789d, (float) (getWidth() / 2), (((float) (getWidth() / 2)) - ((float) ((rect.top + rect.bottom) / 2))) - this.f79793h, this.f79799n);
        Paint paint2 = this.f79800o;
        String str2 = this.f79788c;
        paint2.getTextBounds(str2, 0, str2.length(), this.f79796k);
        Rect rect2 = this.f79796k;
        canvas.drawText(this.f79788c, (float) (getWidth() / 2), (((float) (getWidth() / 2)) - ((float) ((rect2.top + rect2.bottom) / 2))) + this.f79794i, this.f79800o);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(b((int) this.f79787b, i10, TpTemperatureView$onMeasure$widthSize$1.f79802a), Math.min(b((int) this.f79787b, i11, TpTemperatureView$onMeasure$heightSize$1.f79801a), (int) this.f79787b));
    }

    public final void setTemperature(@NotNull String str, float f10) {
        f0.p(str, "temperatureStr");
        this.f79790e = false;
        this.f79788c = str;
        if (0.0f < f10 && f10 < 20.0f) {
            e();
        } else if (20.0f < f10 && f10 < 35.0f) {
            f();
        } else if (35.0f < f10 && f10 < 100.0f) {
            g();
        }
        invalidate();
    }

    public final void setTemperatureOffline() {
        this.f79790e = true;
        String string = getContext().getString(R.string.common_no_info);
        f0.o(string, "context.getString(R.string.common_no_info)");
        this.f79788c = string;
        invalidate();
    }
}
