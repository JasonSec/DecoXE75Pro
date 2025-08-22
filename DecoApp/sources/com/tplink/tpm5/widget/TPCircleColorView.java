package com.tplink.tpm5.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 T2\u00020\u0001:\u0003\t\u0017\u0012B1\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\b\b\u0002\u0010P\u001a\u00020\u000f\u0012\b\b\u0002\u0010Q\u001a\u00020\u000f¢\u0006\u0004\bR\u0010SJ(\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0014J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u000e\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"J\u0010\u0010&\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0014\u0010+\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0018\u00102\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010>\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010@\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010:R\u0014\u0010B\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010:R\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010H¨\u0006U"}, d2 = {"Lcom/tplink/tpm5/widget/TPCircleColorView;", "Landroid/view/View;", "Landroid/graphics/PointF;", "pointer", "", "x", "y", "", "rejectOutside", "a", "Lkotlin/d1;", "f", "hue", "sat", "e", "", "color", "g", "c", "d", "width", "height", "Landroid/graphics/Bitmap;", "b", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "setColor", "Lcom/tplink/tpm5/widget/TPCircleColorView$b;", "listener", "setOnColorListener", "Lcom/tplink/tpm5/widget/TPCircleColorView$c;", "setOnTouchCancelListener", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "bitmapPaint", "borderPaint", "pointerPaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "pointerPath", "borderPath", "Landroid/graphics/PointF;", "Landroid/graphics/Bitmap;", "bitmap", "h", "Lcom/tplink/tpm5/widget/TPCircleColorView$b;", "onColorListener", "i", "Lcom/tplink/tpm5/widget/TPCircleColorView$c;", "onTouchCancelListener", "j", "I", "w", "k", "l", "minSize", "m", "borderWidth", "n", "spaceWidth", "", "o", "[F", "hsv", "p", "Z", "mFromUser", "q", "mIsCheckChanged", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "r", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TPCircleColorView extends View {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f79712r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final float f79713s = 3.0f;

    /* renamed from: t  reason: collision with root package name */
    public static final float f79714t = 6.0f;

    /* renamed from: u  reason: collision with root package name */
    public static final float f79715u = 3.0f;

    /* renamed from: v  reason: collision with root package name */
    public static final float f79716v = 16.0f;

    /* renamed from: w  reason: collision with root package name */
    private static final int f79717w = 200;

    /* renamed from: x  reason: collision with root package name */
    private static final double f79718x = 180.0d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Paint f79719a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Paint f79720b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f79721c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Path f79722d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Path f79723e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final PointF f79724f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f79725g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private b f79726h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private c f79727i;

    /* renamed from: j  reason: collision with root package name */
    private int f79728j;

    /* renamed from: k  reason: collision with root package name */
    private int f79729k;

    /* renamed from: l  reason: collision with root package name */
    private final int f79730l;

    /* renamed from: m  reason: collision with root package name */
    private final int f79731m;

    /* renamed from: n  reason: collision with root package name */
    private final int f79732n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final float[] f79733o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f79734p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f79735q;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/widget/TPCircleColorView$a;", "", "Landroid/content/Context;", "context", "", "dpValue", "", "a", "BORDER_WIDTH_DIP", "F", "LINE_WIDTH_DIP", "MIN_SIZE_DIP", "I", "", "OFFSET_ANGLE", "D", "POINTER_RADIUS_DIP", "SPACE_WIDTH_DIP", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final int a(@NotNull Context context, float f10) {
            f0.p(context, "context");
            return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/widget/TPCircleColorView$b;", "", "", "color", "", "fromUser", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i10, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/widget/TPCircleColorView$c;", "", "", "touch", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a(boolean z10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCircleColorView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCircleColorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCircleColorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCircleColorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.f79724f = new PointF();
        this.f79733o = new float[]{0.0f, 0.0f, 1.0f};
        a aVar = f79712r;
        this.f79730l = aVar.a(context, 200.0f);
        this.f79732n = aVar.a(context, 6.0f);
        int a10 = aVar.a(context, 3.0f);
        this.f79731m = a10;
        Paint paint = new Paint();
        this.f79719a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f79720b = paint2;
        paint2.setColor(-1);
        paint2.setStrokeWidth((float) a10);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f79721c = paint3;
        paint3.setColor(-1);
        paint3.setStrokeWidth((float) aVar.a(context, 3.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        Path path = new Path();
        this.f79722d = path;
        path.addCircle(0.0f, 0.0f, (float) aVar.a(context, 16.0f), Path.Direction.CW);
        this.f79723e = new Path();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPCircleColorView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final boolean a(PointF pointF, float f10, float f11, boolean z10) {
        float min = Math.min(f10, (float) this.f79728j);
        float min2 = Math.min(f11, (float) this.f79729k);
        float f12 = (((float) this.f79728j) / 2.0f) - min;
        float f13 = (((float) this.f79729k) / 2.0f) - min2;
        float sqrt = (float) Math.sqrt((double) ((f12 * f12) + (f13 * f13)));
        int i10 = this.f79728j;
        boolean z11 = sqrt > ((float) i10) / 2.0f;
        if (!z11 || !z10) {
            if (z11) {
                min = (((float) i10) / 2.0f) - ((f12 * (((float) i10) / 2.0f)) / sqrt);
                min2 = (((float) i10) / 2.0f) - ((f13 * (((float) i10) / 2.0f)) / sqrt);
            }
            pointF.set(min, min2);
        }
        return !z11;
    }

    private final Bitmap b(int i10, int i11) {
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        f0.o(createBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        int[] iArr = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        for (int i12 = 0; i12 < 13; i12++) {
            fArr[0] = ((float) 360) - ((float) ((i12 * 30) % 360));
            iArr[i12] = Color.HSVToColor(fArr);
        }
        iArr[12] = iArr[0];
        float f10 = ((float) i10) / 2.0f;
        float f11 = ((float) i11) / 2.0f;
        this.f79719a.setShader(new ComposeShader(new SweepGradient(f10, f11, iArr, (float[]) null), new RadialGradient(f10, f11, f10, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        new Canvas(createBitmap).drawCircle(f10, f11, f10, this.f79719a);
        return createBitmap;
    }

    private final float c(float f10, float f11) {
        double d10 = (double) (((float) this.f79728j) / 2.0f);
        double d11 = -((d10 - ((double) f11)) / d10);
        return (float) (((((double) 360) * Math.atan2(d11, (d10 - ((double) f10)) / d10)) / 6.283185307179586d) + f79718x);
    }

    private final float d(float f10, float f11) {
        double d10 = (double) (((float) this.f79728j) / 2.0f);
        double d11 = (d10 - ((double) f10)) / d10;
        double d12 = (d10 - ((double) f11)) / d10;
        return (float) Math.sqrt((d11 * d11) + (d12 * d12));
    }

    private final void e(float f10, float f11) {
        double d10 = (double) (((float) this.f79728j) / 2.0f);
        double d11 = ((double) f11) * d10;
        double d12 = ((f79718x - ((double) f10)) / ((double) 360)) * 3.141592653589793d * ((double) 2);
        this.f79724f.set((float) (d10 - (Math.cos(d12) * d11)), (float) (d10 - (d11 * Math.sin(d12))));
    }

    private final void f() {
        float[] fArr = this.f79733o;
        PointF pointF = this.f79724f;
        fArr[0] = c(pointF.x, pointF.y);
        float[] fArr2 = this.f79733o;
        PointF pointF2 = this.f79724f;
        fArr2[1] = d(pointF2.x, pointF2.y);
        float[] fArr3 = this.f79733o;
        fArr3[2] = 1.0f;
        g(Color.HSVToColor(fArr3));
    }

    private final void g(int i10) {
        this.f79720b.setColor(i10);
        b bVar = this.f79726h;
        if (bVar != null) {
            f0.m(bVar);
            bVar.a(i10 & 16777215, this.f79734p);
        }
        this.f79735q = true;
        this.f79734p = false;
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.f79725g;
        f0.m(bitmap);
        int i10 = this.f79731m;
        int i11 = this.f79732n;
        canvas.drawBitmap(bitmap, (float) (i10 + i11), (float) (i10 + i11), (Paint) null);
        canvas.drawPath(this.f79723e, this.f79720b);
        canvas.save();
        canvas.clipPath(this.f79723e);
        PointF pointF = this.f79724f;
        canvas.translate(pointF.x, pointF.y);
        canvas.drawPath(this.f79722d, this.f79721c);
        canvas.restore();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == 0) {
            size = size2;
        } else if (mode2 != 0) {
            size = Math.min(size, size2);
        }
        int max = Math.max(size, this.f79730l);
        setMeasuredDimension(max, max);
        this.f79728j = max;
        this.f79729k = max;
        this.f79723e.reset();
        Path path = this.f79723e;
        int i12 = this.f79728j;
        path.addCircle(((float) i12) / 2.0f, ((float) this.f79729k) / 2.0f, (((float) i12) / 2.0f) - ((float) this.f79731m), Path.Direction.CW);
        if (this.f79725g == null) {
            int i13 = this.f79728j;
            int i14 = this.f79731m;
            int i15 = this.f79732n;
            this.f79725g = b(i13 - ((i14 + i15) * 2), i13 - ((i14 + i15) * 2));
        }
        float[] fArr = this.f79733o;
        e(fArr[0], fArr[1]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if (r0 != 3) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.f0.p(r5, r0)
            int r0 = r5.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x004d
            if (r0 == r2) goto L_0x003c
            r3 = 2
            if (r0 == r3) goto L_0x0016
            r3 = 3
            if (r0 == r3) goto L_0x003c
            goto L_0x0046
        L_0x0016:
            r4.f79734p = r2
            r4.f79735q = r1
            android.graphics.PointF r0 = r4.f79724f
            float r3 = r5.getX()
            float r5 = r5.getY()
            r4.a(r0, r3, r5, r1)
            r4.f()
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            com.tplink.tpm5.widget.TPCircleColorView$c r5 = r4.f79727i
            if (r5 == 0) goto L_0x003b
            kotlin.jvm.internal.f0.m(r5)
            r5.a(r1)
        L_0x003b:
            return r2
        L_0x003c:
            com.tplink.tpm5.widget.TPCircleColorView$c r0 = r4.f79727i
            if (r0 == 0) goto L_0x0046
            kotlin.jvm.internal.f0.m(r0)
            r0.a(r2)
        L_0x0046:
            r4.f79735q = r1
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L_0x004d:
            r4.f79734p = r2
            r4.f79735q = r1
            android.graphics.PointF r0 = r4.f79724f
            float r3 = r5.getX()
            float r5 = r5.getY()
            boolean r5 = r4.a(r0, r3, r5, r2)
            if (r5 == 0) goto L_0x006b
            r4.f()
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L_0x006b:
            com.tplink.tpm5.widget.TPCircleColorView$c r0 = r4.f79727i
            if (r0 == 0) goto L_0x0075
            kotlin.jvm.internal.f0.m(r0)
            r0.a(r1)
        L_0x0075:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.widget.TPCircleColorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setColor(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        Color.colorToHSV(i10 | -16777216, this.f79733o);
        float[] fArr = this.f79733o;
        fArr[2] = 1.0f;
        e(fArr[0], fArr[1]);
        g(Color.HSVToColor(this.f79733o));
        if (!this.f79735q) {
            this.f79734p = false;
        }
    }

    public final void setOnColorListener(@Nullable b bVar) {
        this.f79726h = bVar;
    }

    public final void setOnTouchCancelListener(@Nullable c cVar) {
        this.f79727i = cVar;
    }
}
