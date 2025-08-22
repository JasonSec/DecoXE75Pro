package com.tplink.apps.feature.smart.iot.client.widget;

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
import androidx.core.view.ViewCompat;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 T2\u00020\u0001:\u0003)\u000b\u0003B1\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\b\b\u0002\u0010P\u001a\u00020\u0010\u0012\b\b\u0002\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bR\u0010SJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J(\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0018\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0014J\u0010\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\u0010\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u000e\u0010\"\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#J\u0010\u0010'\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u00100\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010/R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u00102R\u0018\u00104\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0018\u00106\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u00105R\u0018\u00108\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u00107R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010>\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010@\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010:R\u0014\u0010B\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010:R\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010H¨\u0006U"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView;", "Landroid/view/View;", "Lkotlin/d1;", "c", "Landroid/graphics/PointF;", "pointer", "", "x", "y", "", "rejectOutside", "b", "h", "hue", "sat", "g", "", "color", "i", "e", "f", "width", "height", "Landroid/graphics/Bitmap;", "d", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "setColor", "Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$b;", "listener", "setOnColorListener", "Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$c;", "setOnTouchCancelListener", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "bitmapPaint", "borderPaint", "pointerPaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "pointerPath", "borderPath", "Landroid/graphics/PointF;", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$b;", "onColorListener", "Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$c;", "onTouchCancelListener", "j", "I", "w", "k", "l", "minSize", "m", "borderWidth", "n", "spaceWidth", "", "o", "[F", "hsv", "p", "Z", "mFromUser", "q", "mIsCheckChanged", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "r", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public final class TPCircleColorView extends View {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f40079r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final float f40080s = 3.0f;

    /* renamed from: t  reason: collision with root package name */
    public static final float f40081t = 6.0f;

    /* renamed from: u  reason: collision with root package name */
    public static final float f40082u = 3.0f;

    /* renamed from: v  reason: collision with root package name */
    public static final float f40083v = 16.0f;

    /* renamed from: w  reason: collision with root package name */
    private static final int f40084w = 200;

    /* renamed from: x  reason: collision with root package name */
    private static final double f40085x = 180.0d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Paint f40086a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Paint f40087b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f40088c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Path f40089d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Path f40090e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final PointF f40091f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f40092g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private b f40093h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private c f40094i;

    /* renamed from: j  reason: collision with root package name */
    private int f40095j;

    /* renamed from: k  reason: collision with root package name */
    private int f40096k;

    /* renamed from: l  reason: collision with root package name */
    private final int f40097l;

    /* renamed from: m  reason: collision with root package name */
    private final int f40098m;

    /* renamed from: n  reason: collision with root package name */
    private final int f40099n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final float[] f40100o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f40101p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f40102q;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$a;", "", "Landroid/content/Context;", "context", "", "dpValue", "", "a", "BORDER_WIDTH_DIP", "F", "LINE_WIDTH_DIP", "MIN_SIZE_DIP", "I", "", "OFFSET_ANGLE", "D", "POINTER_RADIUS_DIP", "SPACE_WIDTH_DIP", "<init>", "()V", "iot-client_release"}, k = 1, mv = {1, 7, 1})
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

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$b;", "", "", "color", "", "fromUser", "Lkotlin/d1;", "a", "iot-client_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i10, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/TPCircleColorView$c;", "", "", "touch", "Lkotlin/d1;", "a", "iot-client_release"}, k = 1, mv = {1, 7, 1})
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
        this.f40091f = new PointF();
        this.f40100o = new float[]{0.0f, 0.0f, 1.0f};
        a aVar = f40079r;
        this.f40097l = aVar.a(context, 200.0f);
        this.f40099n = aVar.a(context, 6.0f);
        int a10 = aVar.a(context, 3.0f);
        this.f40098m = a10;
        Paint paint = new Paint();
        this.f40086a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f40087b = paint2;
        paint2.setColor(-1);
        paint2.setStrokeWidth((float) a10);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f40088c = paint3;
        paint3.setColor(-1);
        paint3.setStrokeWidth((float) aVar.a(context, 3.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        Path path = new Path();
        this.f40089d = path;
        path.addCircle(0.0f, 0.0f, (float) aVar.a(context, 16.0f), Path.Direction.CW);
        this.f40090e = new Path();
        c();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPCircleColorView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final boolean b(PointF pointF, float f10, float f11, boolean z10) {
        float min = Math.min(f10, (float) this.f40095j);
        float min2 = Math.min(f11, (float) this.f40096k);
        float f12 = (((float) this.f40095j) / 2.0f) - min;
        float f13 = (((float) this.f40096k) / 2.0f) - min2;
        float sqrt = (float) Math.sqrt((double) ((f12 * f12) + (f13 * f13)));
        int i10 = this.f40095j;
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

    private final void c() {
        ViewCompat.R1(this, 1);
        g.g(this).r(new TPCircleColorView$initAccessibility$1(this));
    }

    private final Bitmap d(int i10, int i11) {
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
        this.f40086a.setShader(new ComposeShader(new SweepGradient(f10, f11, iArr, (float[]) null), new RadialGradient(f10, f11, f10, -1, 16777215, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER));
        new Canvas(createBitmap).drawCircle(f10, f11, f10, this.f40086a);
        return createBitmap;
    }

    private final float e(float f10, float f11) {
        double d10 = (double) (((float) this.f40095j) / 2.0f);
        double d11 = -((d10 - ((double) f11)) / d10);
        return (float) (((((double) 360) * Math.atan2(d11, (d10 - ((double) f10)) / d10)) / 6.283185307179586d) + f40085x);
    }

    private final float f(float f10, float f11) {
        double d10 = (double) (((float) this.f40095j) / 2.0f);
        double d11 = (d10 - ((double) f10)) / d10;
        double d12 = (d10 - ((double) f11)) / d10;
        return (float) Math.sqrt((d11 * d11) + (d12 * d12));
    }

    private final void g(float f10, float f11) {
        double d10 = (double) (((float) this.f40095j) / 2.0f);
        double d11 = ((double) f11) * d10;
        double d12 = ((f40085x - ((double) f10)) / ((double) 360)) * 3.141592653589793d * ((double) 2);
        this.f40091f.set((float) (d10 - (Math.cos(d12) * d11)), (float) (d10 - (d11 * Math.sin(d12))));
    }

    private final void h() {
        float[] fArr = this.f40100o;
        PointF pointF = this.f40091f;
        fArr[0] = e(pointF.x, pointF.y);
        float[] fArr2 = this.f40100o;
        PointF pointF2 = this.f40091f;
        fArr2[1] = f(pointF2.x, pointF2.y);
        float[] fArr3 = this.f40100o;
        fArr3[2] = 1.0f;
        i(Color.HSVToColor(fArr3));
    }

    private final void i(int i10) {
        this.f40087b.setColor(i10);
        b bVar = this.f40093h;
        if (bVar != null) {
            f0.m(bVar);
            bVar.a(i10 & 16777215, this.f40101p);
        }
        this.f40102q = true;
        this.f40101p = false;
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.f40092g;
        f0.m(bitmap);
        int i10 = this.f40098m;
        int i11 = this.f40099n;
        canvas.drawBitmap(bitmap, (float) (i10 + i11), (float) (i10 + i11), (Paint) null);
        canvas.drawPath(this.f40090e, this.f40087b);
        canvas.save();
        canvas.clipPath(this.f40090e);
        PointF pointF = this.f40091f;
        canvas.translate(pointF.x, pointF.y);
        canvas.drawPath(this.f40089d, this.f40088c);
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
        int max = Math.max(size, this.f40097l);
        setMeasuredDimension(max, max);
        this.f40095j = max;
        this.f40096k = max;
        this.f40090e.reset();
        Path path = this.f40090e;
        int i12 = this.f40095j;
        path.addCircle(((float) i12) / 2.0f, ((float) this.f40096k) / 2.0f, (((float) i12) / 2.0f) - ((float) this.f40098m), Path.Direction.CW);
        if (this.f40092g == null) {
            int i13 = this.f40095j;
            int i14 = this.f40098m;
            int i15 = this.f40099n;
            this.f40092g = d(i13 - ((i14 + i15) * 2), i13 - ((i14 + i15) * 2));
        }
        float[] fArr = this.f40100o;
        g(fArr[0], fArr[1]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if (r0 != 3) goto L_0x006f;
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
            if (r0 == 0) goto L_0x0076
            if (r0 == r2) goto L_0x003c
            r3 = 2
            if (r0 == r3) goto L_0x0016
            r3 = 3
            if (r0 == r3) goto L_0x003c
            goto L_0x006f
        L_0x0016:
            r4.f40101p = r2
            r4.f40102q = r1
            android.graphics.PointF r0 = r4.f40091f
            float r3 = r5.getX()
            float r5 = r5.getY()
            r4.b(r0, r3, r5, r1)
            r4.h()
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView$c r5 = r4.f40094i
            if (r5 == 0) goto L_0x003b
            kotlin.jvm.internal.f0.m(r5)
            r5.a(r1)
        L_0x003b:
            return r2
        L_0x003c:
            com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView$c r0 = r4.f40094i
            if (r0 == 0) goto L_0x006f
            kotlin.jvm.internal.f0.m(r0)
            r0.a(r2)
            android.content.Context r0 = r4.getContext()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.f0.o(r0, r2)
            boolean r0 = com.tplink.design.util.accessibility.g.q(r0)
            if (r0 == 0) goto L_0x006f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.graphics.Paint r2 = r4.f40087b
            int r2 = r2.getColor()
            r0.append(r2)
            r2 = 32
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4.announceForAccessibility(r0)
        L_0x006f:
            r4.f40102q = r1
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L_0x0076:
            r4.f40101p = r2
            r4.f40102q = r1
            android.graphics.PointF r0 = r4.f40091f
            float r3 = r5.getX()
            float r5 = r5.getY()
            boolean r5 = r4.b(r0, r3, r5, r2)
            if (r5 == 0) goto L_0x0094
            r4.h()
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L_0x0094:
            com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView$c r0 = r4.f40094i
            if (r0 == 0) goto L_0x009e
            kotlin.jvm.internal.f0.m(r0)
            r0.a(r1)
        L_0x009e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.iot.client.widget.TPCircleColorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setColor(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        Color.colorToHSV(i10 | -16777216, this.f40100o);
        float[] fArr = this.f40100o;
        fArr[2] = 1.0f;
        g(fArr[0], fArr[1]);
        i(Color.HSVToColor(this.f40100o));
        if (!this.f40102q) {
            this.f40101p = false;
        }
    }

    public final void setOnColorListener(@Nullable b bVar) {
        this.f40093h = bVar;
    }

    public final void setOnTouchCancelListener(@Nullable c cVar) {
        this.f40094i = cVar;
    }
}
