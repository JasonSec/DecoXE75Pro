package com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import com.tplink.design.util.accessibility.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 U2\u00020\u0001:\u0001#B1\b\u0007\u0012\u0006\u0010P\u001a\u00020O\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010Q\u001a\u00020\n\u0012\b\b\u0002\u0010R\u001a\u00020\n¢\u0006\u0004\bS\u0010TJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0006\u0010\u0016\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001aJ\u0010\u0010!\u001a\u00020\u00022\b\b\u0001\u0010 \u001a\u00020\nR\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010.\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010-R\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010-R\u0016\u00106\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010-R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010-R\u0016\u0010<\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010>\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010@\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0016\u0010C\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010H\u001a\u0004\u0018\u00010D8BX\u0002¢\u0006\f\n\u0004\bE\u0010&\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010-R\u0014\u0010N\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006V"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrScanView;", "Landroid/view/View;", "Lkotlin/d1;", "d", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "frame", "c", "b", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Landroid/view/MotionEvent;", "event", "", "dispatchHoverEvent", "getScanRect", "Landroid/util/AttributeSet;", "attrs", "e", "", "height", "width", "setInnerSize", "marginTop", "setInnerMarginTop", "resId", "setViewFinderHint", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "paint", "Lkotlin/p;", "getInnerPaint", "()Landroid/graphics/Paint;", "innerPaint", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "resultBitmap", "I", "maskColor", "scanLineTop", "f", "scanVelocity", "g", "innerCornerColor", "h", "F", "innerCornerRadius", "i", "innerCornerLength", "j", "innerCornerWidth", "k", "innerMarginTop", "l", "innerWidth", "m", "innerHeight", "n", "Landroid/graphics/Rect;", "innerRect", "Landroid/graphics/drawable/Drawable;", "o", "getScanDrawable", "()Landroid/graphics/drawable/Drawable;", "scanDrawable", "p", "viewFinderHint", "Lcom/tplink/design/util/accessibility/c;", "q", "Lcom/tplink/design/util/accessibility/c;", "accessibilityHelper", "Landroid/content/Context;", "context", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "r", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class OcrScanView extends View {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f76546r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final long f76547s = 10;

    /* renamed from: t  reason: collision with root package name */
    private static final int f76548t = 255;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private static final String f76549u = "#7F000000";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private static final String f76550v = "#45DDDD";

    /* renamed from: w  reason: collision with root package name */
    private static final int f76551w = 5;

    /* renamed from: x  reason: collision with root package name */
    private static final int f76552x = 5;

    /* renamed from: y  reason: collision with root package name */
    private static final float f76553y = 15.0f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Paint f76554a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f76555b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f76556c;

    /* renamed from: d  reason: collision with root package name */
    private final int f76557d;

    /* renamed from: e  reason: collision with root package name */
    private int f76558e;

    /* renamed from: f  reason: collision with root package name */
    private int f76559f;

    /* renamed from: g  reason: collision with root package name */
    private int f76560g;

    /* renamed from: h  reason: collision with root package name */
    private float f76561h;

    /* renamed from: i  reason: collision with root package name */
    private int f76562i;

    /* renamed from: j  reason: collision with root package name */
    private int f76563j;

    /* renamed from: k  reason: collision with root package name */
    private float f76564k;

    /* renamed from: l  reason: collision with root package name */
    private float f76565l;

    /* renamed from: m  reason: collision with root package name */
    private float f76566m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private Rect f76567n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f76568o;

    /* renamed from: p  reason: collision with root package name */
    private int f76569p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final c f76570q;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/quicksetup/view/ap/entrance/ocr/OcrScanView$a;", "", "", "ANIMATION_DELAY", "J", "", "INNER_CORNER_COLOR", "Ljava/lang/String;", "MASK_COLOR", "", "OPAQUE", "I", "RECT_PADDING", "", "SCAN_LENGTH_HEIGHT", "F", "SCAN_VELOCITY", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OcrScanView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.f76554a = new Paint(1);
        this.f76555b = r.a(new OcrScanView$innerPaint$2(this));
        this.f76557d = Color.parseColor(f76549u);
        this.f76564k = -1.0f;
        this.f76565l = -1.0f;
        this.f76566m = -1.0f;
        this.f76567n = new Rect();
        this.f76568o = r.a(new OcrScanView$scanDrawable$2(this));
        e(attributeSet);
        setDrawingCacheEnabled(false);
        c cVar = new c(this);
        this.f76570q = cVar;
        ViewCompat.B1(this, cVar);
        ViewCompat.R1(this, 1);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OcrScanView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void b(Canvas canvas, Rect rect) {
        String str;
        float f10 = this.f76561h;
        canvas.drawRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f10, f10, getInnerPaint());
        Rect rect2 = new Rect(rect.left - 5, rect.top - 5, rect.right + 5, rect.bottom + 5);
        if (this.f76569p > 0) {
            String string = getContext().getString(R.string.ada_viewfinder);
            f0.o(string, "context.getString(R.string.ada_viewfinder)");
            String string2 = getContext().getString(this.f76569p);
            f0.o(string2, "context.getString(viewFinderHint)");
            str = g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        } else {
            str = getContext().getString(R.string.ada_viewfinder);
            f0.o(str, "{\n            context.ge…ada_viewfinder)\n        }");
        }
        this.f76570q.x0(0, rect2, str, ImageView.class.getName());
        int i10 = this.f76563j;
        int i11 = this.f76562i;
        if (i10 > 0 || i11 > 0) {
            this.f76554a.setColor(this.f76560g);
            int i12 = rect.left;
            int i13 = rect.top;
            canvas.drawRect((float) i12, (float) i13, (float) (i12 + i10), (float) (i13 + i11), this.f76554a);
            int i14 = rect.left;
            int i15 = rect.top;
            canvas.drawRect((float) i14, (float) i15, (float) (i14 + i11), (float) (i15 + i10), this.f76554a);
            int i16 = rect.right;
            int i17 = rect.top;
            Canvas canvas2 = canvas;
            canvas2.drawRect((float) (i16 - i10), (float) i17, (float) i16, (float) (i17 + i11), this.f76554a);
            int i18 = rect.right;
            int i19 = rect.top;
            canvas2.drawRect((float) (i18 - i11), (float) i19, (float) i18, (float) (i19 + i10), this.f76554a);
            int i20 = rect.left;
            int i21 = rect.bottom;
            canvas.drawRect((float) i20, (float) (i21 - i11), (float) (i20 + i10), (float) i21, this.f76554a);
            int i22 = rect.left;
            int i23 = rect.bottom;
            canvas.drawRect((float) i22, (float) (i23 - i10), (float) (i22 + i11), (float) i23, this.f76554a);
            int i24 = rect.right;
            int i25 = rect.bottom;
            Canvas canvas3 = canvas;
            canvas3.drawRect((float) (i24 - i10), (float) (i25 - i11), (float) i24, (float) i25, this.f76554a);
            int i26 = rect.right;
            int i27 = rect.bottom;
            canvas.drawRect((float) (i26 - i11), (float) (i27 - i10), (float) i26, (float) i27, this.f76554a);
        }
    }

    private final void c(Canvas canvas, Rect rect) {
        if (this.f76558e == 0) {
            this.f76558e = rect.top;
        }
        int b10 = com.tplink.libtputility.platform.a.b(getContext(), f76553y);
        int i10 = this.f76558e;
        this.f76558e = i10 >= rect.bottom - b10 ? rect.top : i10 + this.f76559f;
        int i11 = rect.left;
        int i12 = this.f76558e;
        Rect rect2 = new Rect(i11, i12, rect.right, b10 + i12);
        Drawable scanDrawable = getScanDrawable();
        if (scanDrawable != null) {
            scanDrawable.setBounds(rect2);
        }
        Drawable scanDrawable2 = getScanDrawable();
        if (scanDrawable2 != null) {
            scanDrawable2.draw(canvas);
        }
    }

    private final void d() {
        float f10 = (float) 2;
        int g10 = (int) ((((float) com.tplink.libtputility.platform.a.g(getContext())) - this.f76565l) / f10);
        float f11 = this.f76564k;
        if (f11 <= -1.0f) {
            f11 = (((float) com.tplink.libtputility.platform.a.f(getContext())) - this.f76566m) / f10;
        }
        int i10 = (int) f11;
        Rect rect = this.f76567n;
        rect.left = g10;
        rect.top = i10;
        rect.right = (int) (((float) g10) + this.f76565l);
        rect.bottom = (int) (((float) i10) + this.f76566m);
    }

    private final Paint getInnerPaint() {
        return (Paint) this.f76555b.getValue();
    }

    private final Drawable getScanDrawable() {
        return (Drawable) this.f76568o.getValue();
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(@Nullable MotionEvent motionEvent) {
        Context context = getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            c cVar = this.f76570q;
            f0.m(motionEvent);
            if (cVar.R(motionEvent)) {
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(@Nullable AttributeSet attributeSet) {
        Context context = getContext();
        f0.o(context, "context");
        int[] iArr = d.t.OcrScanView;
        f0.o(iArr, "OcrScanView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        f0.o(obtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        this.f76564k = obtainStyledAttributes.getDimension(5, -1.0f);
        this.f76565l = obtainStyledAttributes.getDimension(9, (float) (com.tplink.libtputility.platform.a.g(getContext()) / 2));
        this.f76566m = obtainStyledAttributes.getDimension(4, (float) (com.tplink.libtputility.platform.a.g(getContext()) / 2));
        this.f76560g = obtainStyledAttributes.getColor(0, Color.parseColor(f76550v));
        this.f76561h = obtainStyledAttributes.getDimension(2, 0.0f);
        this.f76562i = (int) obtainStyledAttributes.getDimension(1, 0.0f);
        this.f76563j = (int) obtainStyledAttributes.getDimension(3, 0.0f);
        this.f76559f = obtainStyledAttributes.getInt(8, 5);
        obtainStyledAttributes.recycle();
    }

    @NotNull
    public final Rect getScanRect() {
        return this.f76567n;
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@Nullable Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        Rect rect = this.f76567n;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), (Paint) null);
        this.f76570q.B0();
        this.f76554a.setColor(this.f76557d);
        this.f76554a.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.f76554a);
        if (this.f76556c != null) {
            this.f76554a.setAlpha(255);
            Bitmap bitmap = this.f76556c;
            f0.m(bitmap);
            canvas.drawBitmap(bitmap, (float) rect.left, (float) rect.top, this.f76554a);
        } else {
            b(canvas, rect);
            c(canvas, rect);
            postInvalidateDelayed(f76547s, rect.left, rect.top, rect.right, rect.bottom);
        }
        canvas.restoreToCount(saveLayer);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f76567n.width() <= 0 || this.f76567n.height() <= 0) {
            d();
        }
    }

    public final void setInnerMarginTop(float f10) {
        this.f76564k = f10;
        d();
    }

    public final void setInnerSize(float f10, float f11) {
        this.f76566m = f10;
        this.f76565l = f11;
        d();
    }

    public final void setViewFinderHint(@StringRes int i10) {
        this.f76569p = i10;
    }
}
