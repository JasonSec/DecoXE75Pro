package com.tplink.apps.design.widget;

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
import androidx.core.view.ViewCompat;
import com.tplink.apps.design.c;
import com.tplink.design.util.accessibility.c;
import com.tplink.design.util.accessibility.g;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001!B1\b\u0007\u0012\u0006\u0010L\u001a\u00020K\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010M\u001a\u00020\n\u0012\b\b\u0002\u0010N\u001a\u00020\n¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0006\u0010\u0016\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001aR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010,\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0016\u0010-\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010+R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010+R\u0016\u00104\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010+R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u0016\u0010:\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00103R\u0016\u0010<\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0016\u0010>\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010F\u001a\u0004\u0018\u00010B8BX\u0002¢\u0006\f\n\u0004\bC\u0010$\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006R"}, d2 = {"Lcom/tplink/apps/design/widget/OcrScanView;", "Landroid/view/View;", "Lkotlin/d1;", "d", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "frame", "c", "b", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "Landroid/view/MotionEvent;", "event", "", "dispatchHoverEvent", "getScanRect", "Landroid/util/AttributeSet;", "attrs", "e", "", "height", "width", "setInnerSize", "marginTop", "setInnerMarginTop", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "paint", "Lkotlin/p;", "getInnerPaint", "()Landroid/graphics/Paint;", "innerPaint", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "resultBitmap", "I", "maskColor", "scanLineTop", "f", "scanVelocity", "g", "innerCornerColor", "h", "F", "innerCornerRadius", "i", "innerCornerLength", "j", "innerCornerWidth", "k", "innerMarginTop", "l", "innerWidth", "m", "innerHeight", "n", "Landroid/graphics/Rect;", "innerRect", "Landroid/graphics/drawable/Drawable;", "o", "getScanDrawable", "()Landroid/graphics/drawable/Drawable;", "scanDrawable", "Lcom/tplink/design/util/accessibility/c;", "p", "Lcom/tplink/design/util/accessibility/c;", "mAccessibilityHelper", "Landroid/content/Context;", "context", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "q", "design_release"}, k = 1, mv = {1, 7, 1})
public final class OcrScanView extends View {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f29680q = new a((u) null);

    /* renamed from: r  reason: collision with root package name */
    private static final long f29681r = 10;

    /* renamed from: s  reason: collision with root package name */
    private static final int f29682s = 255;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Paint f29683a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f29684b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f29685c;

    /* renamed from: d  reason: collision with root package name */
    private final int f29686d;

    /* renamed from: e  reason: collision with root package name */
    private int f29687e;

    /* renamed from: f  reason: collision with root package name */
    private int f29688f;

    /* renamed from: g  reason: collision with root package name */
    private int f29689g;

    /* renamed from: h  reason: collision with root package name */
    private float f29690h;

    /* renamed from: i  reason: collision with root package name */
    private int f29691i;

    /* renamed from: j  reason: collision with root package name */
    private int f29692j;

    /* renamed from: k  reason: collision with root package name */
    private float f29693k;

    /* renamed from: l  reason: collision with root package name */
    private float f29694l;

    /* renamed from: m  reason: collision with root package name */
    private float f29695m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private Rect f29696n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f29697o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final c f29698p;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/design/widget/OcrScanView$a;", "", "", "ANIMATION_DELAY", "J", "", "OPAQUE", "I", "<init>", "()V", "design_release"}, k = 1, mv = {1, 7, 1})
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
        this.f29683a = new Paint(1);
        this.f29684b = r.a(new OcrScanView$innerPaint$2(this));
        this.f29686d = Color.parseColor("#7F000000");
        this.f29693k = -1.0f;
        this.f29694l = -1.0f;
        this.f29695m = -1.0f;
        this.f29696n = new Rect();
        this.f29697o = r.a(new OcrScanView$scanDrawable$2(this));
        e(attributeSet);
        setDrawingCacheEnabled(false);
        c cVar = new c(this);
        this.f29698p = cVar;
        ViewCompat.B1(this, cVar);
        ViewCompat.R1(this, 1);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OcrScanView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void b(Canvas canvas, Rect rect) {
        float f10 = this.f29690h;
        canvas.drawRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f10, f10, getInnerPaint());
        Rect rect2 = new Rect(rect.left - 5, rect.top - 5, rect.right + 5, rect.bottom + 5);
        c cVar = this.f29698p;
        s0 s0Var = s0.f92571a;
        String format = String.format("%s, %s", Arrays.copyOf(new Object[]{getContext().getString(c.k.orc_scan_accessibility_scanrect_label), getContext().getString(c.k.orc_scan_accessibility_scanrect_hint)}, 2));
        f0.o(format, "format(format, *args)");
        cVar.x0(0, rect2, format, ImageView.class.getName());
        int i10 = this.f29692j;
        int i11 = this.f29691i;
        if (i10 > 0 || i11 > 0) {
            this.f29683a.setColor(this.f29689g);
            int i12 = rect.left;
            int i13 = rect.top;
            canvas.drawRect((float) i12, (float) i13, (float) (i12 + i10), (float) (i13 + i11), this.f29683a);
            int i14 = rect.left;
            int i15 = rect.top;
            canvas.drawRect((float) i14, (float) i15, (float) (i14 + i11), (float) (i15 + i10), this.f29683a);
            int i16 = rect.right;
            int i17 = rect.top;
            Canvas canvas2 = canvas;
            canvas2.drawRect((float) (i16 - i10), (float) i17, (float) i16, (float) (i17 + i11), this.f29683a);
            int i18 = rect.right;
            int i19 = rect.top;
            canvas2.drawRect((float) (i18 - i11), (float) i19, (float) i18, (float) (i19 + i10), this.f29683a);
            int i20 = rect.left;
            int i21 = rect.bottom;
            canvas.drawRect((float) i20, (float) (i21 - i11), (float) (i20 + i10), (float) i21, this.f29683a);
            int i22 = rect.left;
            int i23 = rect.bottom;
            canvas.drawRect((float) i22, (float) (i23 - i10), (float) (i22 + i11), (float) i23, this.f29683a);
            int i24 = rect.right;
            int i25 = rect.bottom;
            Canvas canvas3 = canvas;
            canvas3.drawRect((float) (i24 - i10), (float) (i25 - i11), (float) i24, (float) i25, this.f29683a);
            int i26 = rect.right;
            int i27 = rect.bottom;
            canvas.drawRect((float) (i26 - i11), (float) (i27 - i10), (float) i26, (float) i27, this.f29683a);
        }
    }

    private final void c(Canvas canvas, Rect rect) {
        if (this.f29687e == 0) {
            this.f29687e = rect.top;
        }
        int b10 = com.tplink.libtputility.platform.a.b(getContext(), 15.0f);
        int i10 = this.f29687e;
        this.f29687e = i10 >= rect.bottom - b10 ? rect.top : i10 + this.f29688f;
        int i11 = rect.left;
        int i12 = this.f29687e;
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
        int g10 = (int) ((((float) com.tplink.libtputility.platform.a.g(getContext())) - this.f29694l) / f10);
        float f11 = this.f29693k;
        if (f11 <= -1.0f) {
            f11 = (((float) com.tplink.libtputility.platform.a.f(getContext())) - this.f29695m) / f10;
        }
        int i10 = (int) f11;
        Rect rect = this.f29696n;
        rect.left = g10;
        rect.top = i10;
        rect.right = (int) (((float) g10) + this.f29694l);
        rect.bottom = (int) (((float) i10) + this.f29695m);
    }

    private final Paint getInnerPaint() {
        return (Paint) this.f29684b.getValue();
    }

    private final Drawable getScanDrawable() {
        return (Drawable) this.f29697o.getValue();
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(@Nullable MotionEvent motionEvent) {
        Context context = getContext();
        f0.o(context, "context");
        if (g.q(context)) {
            com.tplink.design.util.accessibility.c cVar = this.f29698p;
            f0.m(motionEvent);
            if (cVar.R(motionEvent)) {
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(@Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c.m.OcrScanView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr… R.styleable.OcrScanView)");
        this.f29693k = obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_margin_top, -1.0f);
        this.f29694l = obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_width, (float) (com.tplink.libtputility.platform.a.g(getContext()) / 2));
        this.f29695m = obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_height, (float) (com.tplink.libtputility.platform.a.g(getContext()) / 2));
        this.f29689g = obtainStyledAttributes.getColor(c.m.OcrScanView_inner_corner_color, Color.parseColor("#45DDDD"));
        this.f29690h = obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_corner_radius, 0.0f);
        this.f29691i = (int) obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_corner_length, 0.0f);
        this.f29692j = (int) obtainStyledAttributes.getDimension(c.m.OcrScanView_inner_corner_width, 0.0f);
        this.f29688f = obtainStyledAttributes.getInt(c.m.OcrScanView_inner_scan_speed, 5);
        obtainStyledAttributes.recycle();
    }

    @NotNull
    public final Rect getScanRect() {
        return this.f29696n;
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@Nullable Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        Rect rect = this.f29696n;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), (Paint) null);
        this.f29698p.B0();
        this.f29683a.setColor(this.f29686d);
        this.f29683a.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.f29683a);
        if (this.f29685c != null) {
            this.f29683a.setAlpha(255);
            Bitmap bitmap = this.f29685c;
            f0.m(bitmap);
            canvas.drawBitmap(bitmap, (float) rect.left, (float) rect.top, this.f29683a);
        } else {
            b(canvas, rect);
            c(canvas, rect);
            postInvalidateDelayed(f29681r, rect.left, rect.top, rect.right, rect.bottom);
        }
        canvas.restoreToCount(saveLayer);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f29696n.width() <= 0 || this.f29696n.height() <= 0) {
            d();
        }
    }

    public final void setInnerMarginTop(float f10) {
        this.f29693k = f10;
        d();
    }

    public final void setInnerSize(float f10, float f11) {
        this.f29695m = f10;
        this.f29694l = f11;
        d();
    }
}
