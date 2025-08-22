package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.d;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.y1;
import androidx.camera.view.PreviewView;
import androidx.core.util.r;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

@RequiresApi(21)
final class m {

    /* renamed from: g  reason: collision with root package name */
    private static final String f5304g = "PreviewTransform";

    /* renamed from: h  reason: collision with root package name */
    private static final PreviewView.ScaleType f5305h = PreviewView.ScaleType.FILL_CENTER;

    /* renamed from: a  reason: collision with root package name */
    private Size f5306a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f5307b;

    /* renamed from: c  reason: collision with root package name */
    private int f5308c;

    /* renamed from: d  reason: collision with root package name */
    private int f5309d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f5310e;

    /* renamed from: f  reason: collision with root package name */
    private PreviewView.ScaleType f5311f = f5305h;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5312a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.view.PreviewView$ScaleType[] r0 = androidx.camera.view.PreviewView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5312a = r0
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5312a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FILL_CENTER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5312a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5312a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FILL_END     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5312a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f5312a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FILL_START     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.m.a.<clinit>():void");
        }
    }

    m() {
    }

    private static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    private Size e() {
        return u.g(this.f5308c) ? new Size(this.f5307b.height(), this.f5307b.width()) : new Size(this.f5307b.width(), this.f5307b.height());
    }

    private RectF j(Size size, int i10) {
        r.n(k());
        Matrix h10 = h(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, (float) this.f5306a.getWidth(), (float) this.f5306a.getHeight());
        h10.mapRect(rectF);
        return rectF;
    }

    private boolean k() {
        return (this.f5307b == null || this.f5306a == null || this.f5309d == -1) ? false : true;
    }

    private static void n(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.ScaleType scaleType) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f5312a[scaleType.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                y1.c(f5304g, "Unexpected crop rect: " + scaleType);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (scaleType == PreviewView.ScaleType.FIT_CENTER || scaleType == PreviewView.ScaleType.FIT_START || scaleType == PreviewView.ScaleType.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            return;
        }
        matrix.setRectToRect(rectF2, rectF, scaleToFit);
        matrix.invert(matrix);
    }

    /* access modifiers changed from: package-private */
    public Bitmap a(@NonNull Bitmap bitmap, Size size, int i10) {
        if (!k()) {
            return bitmap;
        }
        Matrix i11 = i();
        RectF j10 = j(size, i10);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(i11);
        matrix.postScale(j10.width() / ((float) this.f5306a.getWidth()), j10.height() / ((float) this.f5306a.getHeight()));
        matrix.postTranslate(j10.left, j10.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return createBitmap;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Matrix c(Size size, int i10) {
        if (!k()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, (float) this.f5306a.getWidth(), (float) this.f5306a.getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    /* access modifiers changed from: package-private */
    public RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
        Size e10 = e();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) e10.getWidth(), (float) e10.getHeight());
        Matrix matrix = new Matrix();
        n(matrix, rectF2, rectF, this.f5311f);
        matrix.mapRect(rectF2);
        return i10 == 1 ? b(rectF2, ((float) size.getWidth()) / 2.0f) : rectF2;
    }

    /* access modifiers changed from: package-private */
    public PreviewView.ScaleType f() {
        return this.f5311f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Rect g() {
        return this.f5307b;
    }

    /* access modifiers changed from: package-private */
    public Matrix h(Size size, int i10) {
        r.n(k());
        Matrix d10 = u.d(new RectF(this.f5307b), l(size) ? new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight()) : d(size, i10), this.f5308c);
        if (this.f5310e) {
            if (u.g(this.f5308c)) {
                d10.preScale(1.0f, -1.0f, (float) this.f5307b.centerX(), (float) this.f5307b.centerY());
            } else {
                d10.preScale(-1.0f, 1.0f, (float) this.f5307b.centerX(), (float) this.f5307b.centerY());
            }
        }
        return d10;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Matrix i() {
        r.n(k());
        RectF rectF = new RectF(0.0f, 0.0f, (float) this.f5306a.getWidth(), (float) this.f5306a.getHeight());
        return u.d(rectF, rectF, -d.c(this.f5309d));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean l(Size size) {
        return u.h(size, true, e(), false);
    }

    /* access modifiers changed from: package-private */
    public void m(int i10, int i11) {
        this.f5308c = i10;
        this.f5309d = i11;
    }

    /* access modifiers changed from: package-private */
    public void o(PreviewView.ScaleType scaleType) {
        this.f5311f = scaleType;
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull SurfaceRequest.e eVar, Size size, boolean z10) {
        y1.a(f5304g, "Transformation info set: " + eVar + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + z10);
        this.f5307b = eVar.a();
        this.f5308c = eVar.b();
        this.f5309d = eVar.c();
        this.f5306a = size;
        this.f5310e = z10;
    }

    /* access modifiers changed from: package-private */
    public void q(Size size, int i10, @NonNull View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            y1.p(f5304g, "Transform not applied due to PreviewView size: " + size);
        } else if (k()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(i());
            } else {
                Display display = view.getDisplay();
                if (!(display == null || display.getRotation() == this.f5309d)) {
                    y1.c(f5304g, "Non-display rotation not supported with SurfaceView / PERFORMANCE mode.");
                }
            }
            RectF j10 = j(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(j10.width() / ((float) this.f5306a.getWidth()));
            view.setScaleY(j10.height() / ((float) this.f5306a.getHeight()));
            view.setTranslationX(j10.left - ((float) view.getLeft()));
            view.setTranslationY(j10.top - ((float) view.getTop()));
        }
    }
}
