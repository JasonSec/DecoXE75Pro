package androidx.camera.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.AnyThread;
import androidx.annotation.ColorRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.ViewPort;
import androidx.camera.core.d2;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.y1;
import androidx.camera.view.u;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
public final class PreviewView extends FrameLayout {

    /* renamed from: q  reason: collision with root package name */
    private static final String f5208q = "PreviewView";
    @ColorRes

    /* renamed from: r  reason: collision with root package name */
    static final int f5209r = 17170444;

    /* renamed from: s  reason: collision with root package name */
    private static final ImplementationMode f5210s = ImplementationMode.PERFORMANCE;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    ImplementationMode f5211a;
    @VisibleForTesting
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    s f5212b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final m f5213c;

    /* renamed from: d  reason: collision with root package name */
    boolean f5214d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final f0<StreamState> f5215e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    final AtomicReference<l> f5216f;

    /* renamed from: g  reason: collision with root package name */
    CameraController f5217g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    d f5218h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    Executor f5219i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    t f5220j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    private final ScaleGestureDetector f5221k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    b0 f5222l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private MotionEvent f5223m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private final c f5224n;

    /* renamed from: o  reason: collision with root package name */
    private final View.OnLayoutChangeListener f5225o;

    /* renamed from: p  reason: collision with root package name */
    final i2.d f5226p;

    @RequiresApi(21)
    public enum ImplementationMode {
        PERFORMANCE(0),
        COMPATIBLE(1);
        
        private final int mId;

        private ImplementationMode(int i10) {
            this.mId = i10;
        }

        static ImplementationMode fromId(int i10) {
            for (ImplementationMode implementationMode : values()) {
                if (implementationMode.mId == i10) {
                    return implementationMode;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    @RequiresApi(21)
    public enum ScaleType {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);
        
        private final int mId;

        private ScaleType(int i10) {
            this.mId = i10;
        }

        static ScaleType fromId(int i10) {
            for (ScaleType scaleType : values()) {
                if (scaleType.mId == i10) {
                    return scaleType;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    public enum StreamState {
        IDLE,
        STREAMING
    }

    class a implements i2.d {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(SurfaceRequest surfaceRequest) {
            PreviewView.this.f5226p.a(surfaceRequest);
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ void f(androidx.camera.core.impl.CameraInternal r4, androidx.camera.core.SurfaceRequest r5, androidx.camera.core.SurfaceRequest.e r6) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Preview transformation info updated. "
                r0.append(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "PreviewView"
                androidx.camera.core.y1.a(r1, r0)
                androidx.camera.core.impl.b0 r4 = r4.m()
                java.lang.Integer r4 = r4.d()
                r0 = 0
                r2 = 1
                if (r4 != 0) goto L_0x0029
                java.lang.String r4 = "The lens facing is null, probably an external."
                androidx.camera.core.y1.p(r1, r4)
            L_0x0027:
                r4 = r2
                goto L_0x0031
            L_0x0029:
                int r4 = r4.intValue()
                if (r4 != 0) goto L_0x0030
                goto L_0x0027
            L_0x0030:
                r4 = r0
            L_0x0031:
                androidx.camera.view.PreviewView r1 = androidx.camera.view.PreviewView.this
                androidx.camera.view.m r1 = r1.f5213c
                android.util.Size r5 = r5.n()
                r1.p(r6, r5, r4)
                int r4 = r6.c()
                r5 = -1
                if (r4 == r5) goto L_0x0051
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                androidx.camera.view.s r5 = r4.f5212b
                if (r5 == 0) goto L_0x004e
                boolean r5 = r5 instanceof androidx.camera.view.a0
                if (r5 == 0) goto L_0x004e
                goto L_0x0051
            L_0x004e:
                r4.f5214d = r0
                goto L_0x0055
            L_0x0051:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.f5214d = r2
            L_0x0055:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.i()
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.e()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.a.f(androidx.camera.core.impl.CameraInternal, androidx.camera.core.SurfaceRequest, androidx.camera.core.SurfaceRequest$e):void");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(l lVar, CameraInternal cameraInternal) {
            if (o.a(PreviewView.this.f5216f, lVar, (Object) null)) {
                lVar.l(StreamState.IDLE);
            }
            lVar.f();
            cameraInternal.f().c(lVar);
        }

        @AnyThread
        public void a(@NonNull SurfaceRequest surfaceRequest) {
            s sVar;
            Executor executor;
            if (!t.d()) {
                ContextCompat.getMainExecutor(PreviewView.this.getContext()).execute(new p(this, surfaceRequest));
                return;
            }
            y1.a(PreviewView.f5208q, "Surface requested by Preview.");
            CameraInternal k10 = surfaceRequest.k();
            PreviewView.this.f5222l = k10.m();
            surfaceRequest.y(ContextCompat.getMainExecutor(PreviewView.this.getContext()), new q(this, k10, surfaceRequest));
            PreviewView previewView = PreviewView.this;
            if (PreviewView.f(surfaceRequest, previewView.f5211a)) {
                PreviewView previewView2 = PreviewView.this;
                sVar = new i0(previewView2, previewView2.f5213c);
            } else {
                PreviewView previewView3 = PreviewView.this;
                sVar = new a0(previewView3, previewView3.f5213c);
            }
            previewView.f5212b = sVar;
            b0 m10 = k10.m();
            PreviewView previewView4 = PreviewView.this;
            l lVar = new l(m10, previewView4.f5215e, previewView4.f5212b);
            PreviewView.this.f5216f.set(lVar);
            k10.f().b(ContextCompat.getMainExecutor(PreviewView.this.getContext()), lVar);
            PreviewView.this.f5212b.h(surfaceRequest, new r(this, lVar, k10));
            PreviewView previewView5 = PreviewView.this;
            d dVar = previewView5.f5218h;
            if (dVar != null && (executor = previewView5.f5219i) != null) {
                previewView5.f5212b.j(executor, dVar);
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5228a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f5229b;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0059 */
        static {
            /*
                androidx.camera.view.PreviewView$ImplementationMode[] r0 = androidx.camera.view.PreviewView.ImplementationMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5229b = r0
                r1 = 1
                androidx.camera.view.PreviewView$ImplementationMode r2 = androidx.camera.view.PreviewView.ImplementationMode.COMPATIBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f5229b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.view.PreviewView$ImplementationMode r3 = androidx.camera.view.PreviewView.ImplementationMode.PERFORMANCE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                androidx.camera.view.PreviewView$ScaleType[] r2 = androidx.camera.view.PreviewView.ScaleType.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f5228a = r2
                androidx.camera.view.PreviewView$ScaleType r3 = androidx.camera.view.PreviewView.ScaleType.FILL_END     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f5228a     // Catch:{ NoSuchFieldError -> 0x0038 }
                androidx.camera.view.PreviewView$ScaleType r2 = androidx.camera.view.PreviewView.ScaleType.FILL_CENTER     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f5228a     // Catch:{ NoSuchFieldError -> 0x0043 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FILL_START     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f5228a     // Catch:{ NoSuchFieldError -> 0x004e }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f5228a     // Catch:{ NoSuchFieldError -> 0x0059 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f5228a     // Catch:{ NoSuchFieldError -> 0x0064 }
                androidx.camera.view.PreviewView$ScaleType r1 = androidx.camera.view.PreviewView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.b.<clinit>():void");
        }
    }

    class c implements DisplayManager.DisplayListener {
        c() {
        }

        public void onDisplayAdded(int i10) {
        }

        public void onDisplayChanged(int i10) {
            Display display = PreviewView.this.getDisplay();
            if (display != null && display.getDisplayId() == i10) {
                PreviewView.this.i();
                PreviewView.this.e();
            }
        }

        public void onDisplayRemoved(int i10) {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface d {
        void a(long j10);
    }

    class e extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        e() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            CameraController cameraController = PreviewView.this.f5217g;
            if (cameraController == null) {
                return true;
            }
            cameraController.R(scaleGestureDetector.getScaleFactor());
            return true;
        }
    }

    @UiThread
    public PreviewView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    @UiThread
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @UiThread
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    /* JADX INFO: finally extract failed */
    @UiThread
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        ImplementationMode implementationMode = f5210s;
        this.f5211a = implementationMode;
        m mVar = new m();
        this.f5213c = mVar;
        this.f5214d = true;
        this.f5215e = new f0<>(StreamState.IDLE);
        this.f5216f = new AtomicReference<>();
        this.f5220j = new t(mVar);
        this.f5224n = new c();
        this.f5225o = new n(this);
        this.f5226p = new a();
        t.b();
        Resources.Theme theme = context.getTheme();
        int[] iArr = u.c.PreviewView;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        ViewCompat.z1(this, context, iArr, attributeSet, obtainStyledAttributes, i10, i11);
        try {
            setScaleType(ScaleType.fromId(obtainStyledAttributes.getInteger(u.c.PreviewView_scaleType, mVar.f().getId())));
            setImplementationMode(ImplementationMode.fromId(obtainStyledAttributes.getInteger(u.c.PreviewView_implementationMode, implementationMode.getId())));
            obtainStyledAttributes.recycle();
            this.f5221k = new ScaleGestureDetector(context, new e());
            if (getBackground() == null) {
                setBackgroundColor(ContextCompat.getColor(getContext(), f5209r));
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @MainThread
    private void b(boolean z10) {
        t.b();
        Display display = getDisplay();
        ViewPort viewPort = getViewPort();
        if (this.f5217g != null && viewPort != null && isAttachedToWindow() && display != null) {
            try {
                this.f5217g.e(getSurfaceProvider(), viewPort, display);
            } catch (IllegalStateException e10) {
                if (z10) {
                    y1.d(f5208q, e10.toString(), e10);
                    return;
                }
                throw e10;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if ((i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) ? false : true) {
            e();
            b(true);
        }
    }

    static boolean f(@NonNull SurfaceRequest surfaceRequest, @NonNull ImplementationMode implementationMode) {
        int i10;
        boolean equals = surfaceRequest.k().m().r().equals(CameraInfo.f3603c);
        boolean z10 = (androidx.camera.view.internal.compat.quirk.a.a(androidx.camera.view.internal.compat.quirk.d.class) == null && androidx.camera.view.internal.compat.quirk.a.a(androidx.camera.view.internal.compat.quirk.c.class) == null) ? false : true;
        if (surfaceRequest.o() || Build.VERSION.SDK_INT <= 24 || equals || z10 || (i10 = b.f5229b[implementationMode.ordinal()]) == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + implementationMode);
    }

    private void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.f5224n, new Handler(Looper.getMainLooper()));
        }
    }

    @Nullable
    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    private int getViewPortScaleType() {
        switch (b.f5228a[getScaleType().ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 1;
            case 3:
                return 0;
            case 4:
            case 5:
            case 6:
                return 3;
            default:
                throw new IllegalStateException("Unexpected scale type: " + getScaleType());
        }
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.f5224n);
        }
    }

    @UiThread
    @SuppressLint({"WrongConstant"})
    @Nullable
    public ViewPort c(int i10) {
        t.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new ViewPort.a(new Rational(getWidth(), getHeight()), i10).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    /* access modifiers changed from: package-private */
    @MainThread
    @OptIn(markerClass = {TransformExperimental.class})
    public void e() {
        t.b();
        s sVar = this.f5212b;
        if (sVar != null) {
            sVar.i();
        }
        this.f5220j.e(new Size(getWidth(), getHeight()), getLayoutDirection());
        CameraController cameraController = this.f5217g;
        if (cameraController != null) {
            cameraController.C0(getOutputTransform());
        }
    }

    @UiThread
    @Nullable
    public Bitmap getBitmap() {
        t.b();
        s sVar = this.f5212b;
        if (sVar == null) {
            return null;
        }
        return sVar.a();
    }

    @UiThread
    @Nullable
    public CameraController getController() {
        t.b();
        return this.f5217g;
    }

    @UiThread
    @NonNull
    public ImplementationMode getImplementationMode() {
        t.b();
        return this.f5211a;
    }

    @UiThread
    @NonNull
    public d2 getMeteringPointFactory() {
        t.b();
        return this.f5220j;
    }

    @TransformExperimental
    @Nullable
    public androidx.camera.view.transform.d getOutputTransform() {
        Matrix matrix;
        t.b();
        try {
            matrix = this.f5213c.h(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrix = null;
        }
        Rect g10 = this.f5213c.g();
        if (matrix == null || g10 == null) {
            y1.a(f5208q, "Transform info is not ready");
            return null;
        }
        matrix.preConcat(androidx.camera.core.impl.utils.u.b(g10));
        if (this.f5212b instanceof i0) {
            matrix.postConcat(getMatrix());
        } else {
            y1.p(f5208q, "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new androidx.camera.view.transform.d(matrix, new Size(g10.width(), g10.height()));
    }

    @NonNull
    public LiveData<StreamState> getPreviewStreamState() {
        return this.f5215e;
    }

    @UiThread
    @NonNull
    public ScaleType getScaleType() {
        t.b();
        return this.f5213c.f();
    }

    @UiThread
    @NonNull
    public i2.d getSurfaceProvider() {
        t.b();
        return this.f5226p;
    }

    @UiThread
    @Nullable
    public ViewPort getViewPort() {
        t.b();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    /* access modifiers changed from: package-private */
    public void i() {
        Display display;
        b0 b0Var;
        if (this.f5214d && (display = getDisplay()) != null && (b0Var = this.f5222l) != null) {
            this.f5213c.m(b0Var.s(display.getRotation()), display.getRotation());
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
        g();
        addOnLayoutChangeListener(this.f5225o);
        s sVar = this.f5212b;
        if (sVar != null) {
            sVar.e();
        }
        b(true);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f5225o);
        s sVar = this.f5212b;
        if (sVar != null) {
            sVar.f();
        }
        CameraController cameraController = this.f5217g;
        if (cameraController != null) {
            cameraController.g();
        }
        h();
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.f5217g == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z10 = motionEvent.getPointerCount() == 1;
        boolean z11 = motionEvent.getAction() == 1;
        boolean z12 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z10 || !z11 || !z12) {
            return this.f5221k.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.f5223m = motionEvent;
        performClick();
        return true;
    }

    public boolean performClick() {
        if (this.f5217g != null) {
            MotionEvent motionEvent = this.f5223m;
            float x10 = motionEvent != null ? motionEvent.getX() : ((float) getWidth()) / 2.0f;
            MotionEvent motionEvent2 = this.f5223m;
            this.f5217g.S(this.f5220j, x10, motionEvent2 != null ? motionEvent2.getY() : ((float) getHeight()) / 2.0f);
        }
        this.f5223m = null;
        return super.performClick();
    }

    @UiThread
    public void setController(@Nullable CameraController cameraController) {
        t.b();
        CameraController cameraController2 = this.f5217g;
        if (!(cameraController2 == null || cameraController2 == cameraController)) {
            cameraController2.g();
        }
        this.f5217g = cameraController;
        b(false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setFrameUpdateListener(@NonNull Executor executor, @NonNull d dVar) {
        if (this.f5211a != ImplementationMode.PERFORMANCE) {
            this.f5218h = dVar;
            this.f5219i = executor;
            s sVar = this.f5212b;
            if (sVar != null) {
                sVar.j(executor, dVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("PERFORMANCE mode doesn't support frame update listener");
    }

    @UiThread
    public void setImplementationMode(@NonNull ImplementationMode implementationMode) {
        t.b();
        this.f5211a = implementationMode;
        if (implementationMode == ImplementationMode.PERFORMANCE && this.f5218h != null) {
            throw new IllegalArgumentException("PERFORMANCE mode doesn't support frame update listener");
        }
    }

    @UiThread
    public void setScaleType(@NonNull ScaleType scaleType) {
        t.b();
        this.f5213c.o(scaleType);
        e();
        b(false);
    }
}
