package androidx.camera.core.processing;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.camera.core.y1;
import com.google.auto.value.AutoValue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
@WorkerThread
public final class r {

    /* renamed from: n  reason: collision with root package name */
    private static final String f4821n = "OpenGlRenderer";

    /* renamed from: o  reason: collision with root package name */
    private static final String f4822o = "vTextureCoord";

    /* renamed from: p  reason: collision with root package name */
    private static final String f4823p = "sTexture";

    /* renamed from: q  reason: collision with root package name */
    private static final String f4824q;

    /* renamed from: r  reason: collision with root package name */
    private static final String f4825r;

    /* renamed from: s  reason: collision with root package name */
    private static final float[] f4826s;

    /* renamed from: t  reason: collision with root package name */
    private static final FloatBuffer f4827t;

    /* renamed from: u  reason: collision with root package name */
    private static final float[] f4828u;

    /* renamed from: v  reason: collision with root package name */
    private static final FloatBuffer f4829v;

    /* renamed from: w  reason: collision with root package name */
    private static final int f4830w = 4;

    /* renamed from: x  reason: collision with root package name */
    private static final int f4831x = 36197;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f4832a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final Map<Surface, a> f4833b = new HashMap();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Thread f4834c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private EGLDisplay f4835d = EGL14.EGL_NO_DISPLAY;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private EGLContext f4836e = EGL14.EGL_NO_CONTEXT;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private EGLConfig f4837f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private EGLSurface f4838g = EGL14.EGL_NO_SURFACE;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f4839h;

    /* renamed from: i  reason: collision with root package name */
    private int f4840i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f4841j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f4842k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f4843l = -1;

    /* renamed from: m  reason: collision with root package name */
    private int f4844m = -1;

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a d(@NonNull EGLSurface eGLSurface, int i10, int i11) {
            return new a(eGLSurface, i10, i11);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract EGLSurface a();

        /* access modifiers changed from: package-private */
        public abstract int b();

        /* access modifiers changed from: package-private */
        public abstract int c();
    }

    static {
        Locale locale = Locale.US;
        f4824q = String.format(locale, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", new Object[]{f4822o, f4822o});
        f4825r = String.format(locale, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nvoid main() {\n    gl_FragColor = texture2D(%s, %s);\n}\n", new Object[]{f4822o, f4823p, f4823p, f4822o});
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f4826s = fArr;
        f4827t = g(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f4828u = fArr2;
        f4829v = g(fArr2);
    }

    private static void a(@NonNull String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError != 12288) {
            throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
        }
    }

    private static void b(@NonNull String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
        }
    }

    private void c() {
        androidx.core.util.r.o(this.f4834c == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    private void d(boolean z10) {
        androidx.core.util.r.o(z10 == this.f4832a.get(), z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    private static void e(int i10, @NonNull String str) {
        if (i10 < 0) {
            throw new IllegalStateException("Unable to locate '" + str + "' in program");
        }
    }

    private void f() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.f4835d = eglGetDisplay;
        if (!Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(this.f4835d, iArr, 0, iArr, 1)) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig(this.f4835d, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12610, 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    EGLContext eglCreateContext = EGL14.eglCreateContext(this.f4835d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    a("eglCreateContext");
                    this.f4837f = eGLConfig;
                    this.f4836e = eglCreateContext;
                    int[] iArr2 = new int[1];
                    EGL14.eglQueryContext(this.f4835d, eglCreateContext, 12440, iArr2, 0);
                    Log.d(f4821n, "EGLContext created, client version " + iArr2[0]);
                    return;
                }
                throw new IllegalStateException("Unable to find a suitable EGLConfig");
            }
            this.f4835d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        throw new IllegalStateException("Unable to get EGL14 display");
    }

    @NonNull
    public static FloatBuffer g(@NonNull float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    @NonNull
    private static EGLSurface h(@NonNull EGLDisplay eGLDisplay, @NonNull EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            return eglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(@androidx.annotation.NonNull androidx.camera.core.processing.a0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "glAttachShader"
            r1 = -1
            java.lang.String r2 = f4824q     // Catch:{ IllegalStateException -> 0x0065, IllegalArgumentException -> 0x0063 }
            r3 = 35633(0x8b31, float:4.9932E-41)
            int r2 = r(r3, r2)     // Catch:{ IllegalStateException -> 0x0065, IllegalArgumentException -> 0x0063 }
            int r8 = r7.p(r8)     // Catch:{ IllegalStateException -> 0x005f, IllegalArgumentException -> 0x005d }
            int r3 = android.opengl.GLES20.glCreateProgram()     // Catch:{ IllegalStateException -> 0x005a, IllegalArgumentException -> 0x0058 }
            java.lang.String r4 = "glCreateProgram"
            b(r4)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glAttachShader(r3, r2)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            b(r0)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glAttachShader(r3, r8)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            b(r0)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            android.opengl.GLES20.glLinkProgram(r3)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r0 = 1
            int[] r4 = new int[r0]     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r5 = 35714(0x8b82, float:5.0046E-41)
            r6 = 0
            android.opengl.GLES20.glGetProgramiv(r3, r5, r4, r6)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4 = r4[r6]     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            if (r4 != r0) goto L_0x0039
            r7.f4841j = r3     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            return
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4.<init>()     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r5 = "Could not link program: "
            r4.append(r5)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r5 = android.opengl.GLES20.glGetProgramInfoLog(r3)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r4.append(r5)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            java.lang.String r4 = r4.toString()     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            r0.<init>(r4)     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
            throw r0     // Catch:{ IllegalStateException -> 0x0056, IllegalArgumentException -> 0x0054 }
        L_0x0054:
            r0 = move-exception
            goto L_0x0069
        L_0x0056:
            r0 = move-exception
            goto L_0x0069
        L_0x0058:
            r0 = move-exception
            goto L_0x005b
        L_0x005a:
            r0 = move-exception
        L_0x005b:
            r3 = r1
            goto L_0x0069
        L_0x005d:
            r0 = move-exception
            goto L_0x0060
        L_0x005f:
            r0 = move-exception
        L_0x0060:
            r8 = r1
            r3 = r8
            goto L_0x0069
        L_0x0063:
            r0 = move-exception
            goto L_0x0066
        L_0x0065:
            r0 = move-exception
        L_0x0066:
            r8 = r1
            r2 = r8
            r3 = r2
        L_0x0069:
            if (r2 == r1) goto L_0x006e
            android.opengl.GLES20.glDeleteShader(r2)
        L_0x006e:
            if (r8 == r1) goto L_0x0073
            android.opengl.GLES20.glDeleteShader(r8)
        L_0x0073:
            if (r3 == r1) goto L_0x0078
            android.opengl.GLES20.glDeleteProgram(r3)
        L_0x0078:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.r.i(androidx.camera.core.processing.a0):void");
    }

    private void j() {
        EGLDisplay eGLDisplay = this.f4835d;
        EGLConfig eGLConfig = this.f4837f;
        Objects.requireNonNull(eGLConfig);
        this.f4838g = h(eGLDisplay, eGLConfig, 1, 1);
    }

    private void k() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(f4831x, i10);
        b("glBindTexture " + i10);
        GLES20.glTexParameterf(f4831x, 10241, 9728.0f);
        GLES20.glTexParameterf(f4831x, mj.a.f87194c, 9729.0f);
        GLES20.glTexParameteri(f4831x, 10242, 33071);
        GLES20.glTexParameteri(f4831x, 10243, 33071);
        b("glTexParameter");
        this.f4840i = i10;
    }

    @NonNull
    private static EGLSurface l(@NonNull EGLDisplay eGLDisplay, @NonNull EGLConfig eGLConfig, @NonNull Surface surface) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        a("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    @NonNull
    private Size m(@NonNull EGLSurface eGLSurface) {
        return new Size(t(this.f4835d, eGLSurface, 12375), t(this.f4835d, eGLSurface, 12374));
    }

    private int p(@NonNull a0 a0Var) {
        if (a0Var == a0.f4735a) {
            return r(35632, f4825r);
        }
        try {
            String a10 = a0Var.a(f4823p, f4822o);
            if (a10 != null && a10.contains(f4822o) && a10.contains(f4823p)) {
                return r(35632, a10);
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable to compile fragment shader", th2);
        }
    }

    private void q() {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f4841j, "aPosition");
        this.f4843l = glGetAttribLocation;
        e(glGetAttribLocation, "aPosition");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.f4841j, "aTextureCoord");
        this.f4844m = glGetAttribLocation2;
        e(glGetAttribLocation2, "aTextureCoord");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.f4841j, "uTexMatrix");
        this.f4842k = glGetUniformLocation;
        e(glGetUniformLocation, "uTexMatrix");
    }

    private static int r(int i10, @NonNull String str) {
        int glCreateShader = GLES20.glCreateShader(i10);
        b("glCreateShader type=" + i10);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        y1.p(f4821n, "Could not compile shader: " + str);
        GLES20.glDeleteShader(glCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + GLES20.glGetShaderInfoLog(glCreateShader));
    }

    private void s(@NonNull EGLSurface eGLSurface) {
        androidx.core.util.r.l(this.f4835d);
        androidx.core.util.r.l(this.f4836e);
        if (!EGL14.eglMakeCurrent(this.f4835d, eGLSurface, eGLSurface, this.f4836e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    private static int t(@NonNull EGLDisplay eGLDisplay, @NonNull EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }

    private void v() {
        int i10 = this.f4841j;
        if (i10 != -1) {
            GLES20.glDeleteProgram(i10);
            this.f4841j = -1;
        }
        for (a a10 : this.f4833b.values()) {
            EGL14.eglDestroySurface(this.f4835d, a10.a());
        }
        this.f4833b.clear();
        if (!Objects.equals(this.f4838g, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(this.f4835d, this.f4838g);
            this.f4838g = EGL14.EGL_NO_SURFACE;
        }
        if (!Objects.equals(this.f4835d, EGL14.EGL_NO_DISPLAY)) {
            if (!Objects.equals(this.f4836e, EGL14.EGL_NO_CONTEXT)) {
                EGLDisplay eGLDisplay = this.f4835d;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f4836e);
                EGL14.eglDestroyContext(this.f4835d, this.f4836e);
                this.f4836e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglTerminate(this.f4835d);
            this.f4835d = EGL14.EGL_NO_DISPLAY;
        }
        this.f4837f = null;
        this.f4841j = -1;
        this.f4842k = -1;
        this.f4843l = -1;
        this.f4844m = -1;
        this.f4840i = -1;
        this.f4839h = null;
        this.f4834c = null;
    }

    public int n() {
        d(true);
        c();
        return this.f4840i;
    }

    public void o(@NonNull a0 a0Var) {
        d(false);
        try {
            f();
            j();
            s(this.f4838g);
            i(a0Var);
            q();
            k();
            this.f4834c = Thread.currentThread();
            this.f4832a.set(true);
        } catch (IllegalArgumentException | IllegalStateException e10) {
            v();
            throw e10;
        }
    }

    public void u() {
        if (this.f4832a.getAndSet(false)) {
            c();
            v();
        }
    }

    public void w(long j10, @NonNull float[] fArr) {
        d(true);
        c();
        if (this.f4839h != null) {
            GLES20.glUseProgram(this.f4841j);
            b("glUseProgram");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(f4831x, this.f4840i);
            GLES20.glUniformMatrix4fv(this.f4842k, 1, false, fArr, 0);
            b("glUniformMatrix4fv");
            GLES20.glEnableVertexAttribArray(this.f4843l);
            b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f4843l, 2, 5126, false, 0, f4827t);
            b("glVertexAttribPointer");
            GLES20.glEnableVertexAttribArray(this.f4844m);
            b("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f4844m, 2, 5126, false, 0, f4829v);
            b("glVertexAttribPointer");
            GLES20.glDrawArrays(5, 0, 4);
            b("glDrawArrays");
            GLES20.glDisableVertexAttribArray(this.f4843l);
            GLES20.glDisableVertexAttribArray(this.f4844m);
            GLES20.glUseProgram(0);
            GLES20.glBindTexture(f4831x, 0);
            EGLExt.eglPresentationTimeANDROID(this.f4835d, this.f4839h.a(), j10);
            if (!EGL14.eglSwapBuffers(this.f4835d, this.f4839h.a())) {
                y1.p(f4821n, "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            }
        }
    }

    public void x(@NonNull Surface surface) {
        d(true);
        c();
        if (!this.f4833b.containsKey(surface)) {
            EGLDisplay eGLDisplay = this.f4835d;
            EGLConfig eGLConfig = this.f4837f;
            Objects.requireNonNull(eGLConfig);
            EGLSurface l10 = l(eGLDisplay, eGLConfig, surface);
            Size m10 = m(l10);
            this.f4833b.put(surface, a.d(l10, m10.getWidth(), m10.getHeight()));
        }
        a aVar = this.f4833b.get(surface);
        Objects.requireNonNull(aVar);
        this.f4839h = aVar;
        s(aVar.a());
        GLES20.glViewport(0, 0, this.f4839h.c(), this.f4839h.b());
        GLES20.glScissor(0, 0, this.f4839h.c(), this.f4839h.b());
    }
}
