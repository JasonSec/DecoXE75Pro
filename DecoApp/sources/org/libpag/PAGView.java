package org.libpag;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.EGLContext;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PAGView extends TextureView implements TextureView.SurfaceTextureListener, org.extra.tools.d {
    private static HandlerThread A;
    private static volatile int B;

    /* renamed from: y  reason: collision with root package name */
    private static final Object f103588y = new Object();

    /* renamed from: z  reason: collision with root package name */
    private static g f103589z;

    /* renamed from: a  reason: collision with root package name */
    private TextureView.SurfaceTextureListener f103590a;

    /* renamed from: b  reason: collision with root package name */
    private PAGPlayer f103591b;

    /* renamed from: c  reason: collision with root package name */
    private PAGSurface f103592c;

    /* renamed from: d  reason: collision with root package name */
    private PAGFile f103593d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f103594e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f103595f = false;

    /* renamed from: g  reason: collision with root package name */
    private volatile Boolean f103596g = null;

    /* renamed from: h  reason: collision with root package name */
    private String f103597h = "";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f103598i = false;

    /* renamed from: j  reason: collision with root package name */
    private EGLContext f103599j = null;

    /* renamed from: k  reason: collision with root package name */
    private SparseArray f103600k = new SparseArray();

    /* renamed from: l  reason: collision with root package name */
    private SparseArray f103601l = new SparseArray();

    /* renamed from: m  reason: collision with root package name */
    private boolean f103602m = false;

    /* renamed from: n  reason: collision with root package name */
    private volatile boolean f103603n = true;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final Object f103604o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private float f103605p = 1.0f;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public ArrayList f103606q = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public ArrayList f103607r = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public volatile long f103608s = 0;

    /* renamed from: t  reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f103609t = new a();

    /* renamed from: u  reason: collision with root package name */
    private final AnimatorListenerAdapter f103610u = new b();

    /* renamed from: v  reason: collision with root package name */
    private Runnable f103611v = new e();

    /* renamed from: w  reason: collision with root package name */
    private Runnable f103612w = new f();

    /* renamed from: x  reason: collision with root package name */
    private boolean f103613x = true;

    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewListener {
        void onAnimationCancel(PAGView pAGView);

        void onAnimationEnd(PAGView pAGView);

        void onAnimationRepeat(PAGView pAGView);

        void onAnimationStart(PAGView pAGView);

        void onAnimationUpdate(PAGView pAGView);
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            long unused = PAGView.this.f103608s = valueAnimator.getCurrentPlayTime();
            PAGView.a(PAGView.this);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationCancel(Animator animator) {
            ArrayList arrayList;
            super.onAnimationCancel(animator);
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f103606q);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGViewListener) it2.next()).onAnimationCancel(PAGView.this);
            }
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            int repeatCount = ((ValueAnimator) animator).getRepeatCount();
            if (repeatCount >= 0 && animator.getDuration() > 0 && (((double) PAGView.this.f103608s) * 1.0d) / ((double) animator.getDuration()) > ((double) repeatCount)) {
                PAGView.this.h();
            }
        }

        public void onAnimationRepeat(Animator animator) {
            ArrayList arrayList;
            super.onAnimationRepeat(animator);
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f103606q);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGViewListener) it2.next()).onAnimationRepeat(PAGView.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            ArrayList arrayList;
            super.onAnimationStart(animator);
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f103606q);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGViewListener) it2.next()).onAnimationStart(PAGView.this);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            boolean isOpaque = PAGView.this.isOpaque();
            PAGView.this.setOpaque(!isOpaque);
            PAGView.this.setOpaque(isOpaque);
        }
    }

    class d implements Runnable {
        d() {
        }

        public void run() {
            ArrayList arrayList;
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f103607r);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGFlushListener) it2.next()).onFlush();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        public void run() {
            if (PAGView.this.f103598i) {
                synchronized (PAGView.this.f103604o) {
                    PAGView.this.f103594e.setCurrentPlayTime(PAGView.this.f103608s);
                    PAGView.this.f103594e.start();
                }
                return;
            }
            Log.e("PAGView", "AnimatorStartRunnable: PAGView is not attached to window");
        }
    }

    class f implements Runnable {
        f() {
        }

        public void run() {
            synchronized (PAGView.this.f103604o) {
                PAGView pAGView = PAGView.this;
                long unused = pAGView.f103608s = pAGView.f103594e.getCurrentPlayTime();
                PAGView.this.f103594e.cancel();
            }
        }
    }

    static class g extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final Object f103620a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private List f103621b = new ArrayList();

        class a implements Runnable {
            a() {
            }

            public void run() {
                PAGView.b();
            }
        }

        g(Looper looper) {
            super(looper);
        }

        /* access modifiers changed from: package-private */
        public void a(PAGView pAGView) {
            synchronized (this.f103620a) {
                if (this.f103621b.isEmpty()) {
                    Message obtainMessage = obtainMessage();
                    obtainMessage.arg1 = 0;
                    sendMessage(obtainMessage);
                }
                this.f103621b.add(pAGView);
            }
        }

        public void handleMessage(Message message) {
            ArrayList arrayList;
            super.handleMessage(message);
            int i10 = message.arg1;
            if (i10 == 0) {
                synchronized (this.f103620a) {
                    arrayList = new ArrayList(this.f103621b);
                    this.f103621b.clear();
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object next : arrayList) {
                    if (next instanceof PAGView) {
                        PAGView pAGView = (PAGView) next;
                        if (!arrayList2.contains(pAGView)) {
                            pAGView.o();
                            arrayList2.add(pAGView);
                        }
                    }
                }
            } else if (i10 == 1) {
                Object obj = message.obj;
                if (obj instanceof SurfaceTexture) {
                    ((SurfaceTexture) obj).release();
                }
            } else if (i10 == 2) {
                new Handler(Looper.getMainLooper()).post(new a());
            }
        }
    }

    public PAGView(Context context) {
        super(context);
        k();
    }

    public PAGView(Context context, EGLContext eGLContext) {
        super(context);
        this.f103599j = eGLContext;
        k();
    }

    public PAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k();
    }

    public PAGView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        k();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0028, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized void a() {
        /*
            java.lang.Class<org.libpag.PAGView> r0 = org.libpag.PAGView.class
            monitor-enter(r0)
            int r1 = B     // Catch:{ all -> 0x0029 }
            int r1 = r1 + -1
            B = r1     // Catch:{ all -> 0x0029 }
            int r1 = B     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x000f
            monitor-exit(r0)
            return
        L_0x000f:
            org.libpag.PAGView$g r1 = f103589z     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0027
            android.os.HandlerThread r1 = A     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0018
            goto L_0x0027
        L_0x0018:
            boolean r1 = r1.isAlive()     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0020
            monitor-exit(r0)
            return
        L_0x0020:
            r1 = 2
            r2 = 0
            a((int) r1, (java.lang.Object) r2)     // Catch:{ all -> 0x0029 }
            monitor-exit(r0)
            return
        L_0x0027:
            monitor-exit(r0)
            return
        L_0x0029:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libpag.PAGView.a():void");
    }

    private static void a(int i10, Object obj) {
        g gVar = f103589z;
        if (gVar != null) {
            Message obtainMessage = gVar.obtainMessage();
            obtainMessage.arg1 = i10;
            if (obj != null) {
                obtainMessage.obj = obj;
            }
            f103589z.sendMessage(obtainMessage);
        }
    }

    /* access modifiers changed from: private */
    public static void a(PAGView pAGView) {
        if (pAGView.f103602m) {
            pAGView.o();
            return;
        }
        g gVar = f103589z;
        if (gVar != null) {
            gVar.a(pAGView);
        }
    }

    /* access modifiers changed from: private */
    public static void b() {
        HandlerThread handlerThread;
        if (B == 0 && f103589z != null && (handlerThread = A) != null && handlerThread.isAlive()) {
            f103589z.removeCallbacksAndMessages((Object) null);
            A.quitSafely();
            A = null;
            f103589z = null;
        }
    }

    private static synchronized void c() {
        synchronized (PAGView.class) {
            B++;
            if (A == null) {
                HandlerThread handlerThread = new HandlerThread("pag-renderer");
                A = handlerThread;
                try {
                    handlerThread.start();
                } catch (Error | Exception e10) {
                    e10.printStackTrace();
                    A = null;
                }
            }
            if (f103589z == null) {
                f103589z = new g(A.getLooper());
            }
        }
    }

    private void e() {
        if (g()) {
            synchronized (this.f103604o) {
                this.f103608s = this.f103594e.getCurrentPlayTime();
                this.f103594e.cancel();
            }
            return;
        }
        removeCallbacks(this.f103611v);
        post(this.f103612w);
    }

    private void f() {
        this.f103591b.prepare();
        if (!this.f103598i) {
            Log.w("PAGView", "doPlay: PAGView is not attached to window");
            return;
        }
        Log.i("PAGView", "doPlay");
        if (this.f103605p == 0.0f) {
            h();
            Log.e("PAGView", "doPlay: The scale of animator duration is turned off");
            return;
        }
        l();
    }

    private boolean g() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* access modifiers changed from: private */
    public void h() {
        ArrayList arrayList;
        this.f103595f = false;
        synchronized (this) {
            arrayList = new ArrayList(this.f103606q);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((PAGViewListener) it2.next()).onAnimationEnd(this);
        }
    }

    private void i() {
        if (this.f103596g == null) {
            this.f103596g = Boolean.valueOf(this.f103594e.isRunning());
        }
        if (this.f103594e.isRunning()) {
            e();
        }
    }

    private void j() {
        if (!this.f103595f || this.f103594e.isRunning() || (this.f103596g != null && !this.f103596g.booleanValue())) {
            this.f103596g = null;
            n();
            return;
        }
        this.f103596g = null;
        f();
    }

    private void k() {
        org.extra.tools.b.a().b(this);
        setOpaque(false);
        this.f103591b = new PAGPlayer();
        setSurfaceTextureListener(this);
        this.f103605p = getAnimationScale(getContext());
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f103594e = ofFloat;
        ofFloat.setRepeatCount(0);
        this.f103594e.setInterpolator(new LinearInterpolator());
    }

    private void l() {
        if (this.f103594e.getDuration() > 0) {
            if (g()) {
                synchronized (this.f103604o) {
                    this.f103594e.setCurrentPlayTime(this.f103608s);
                    this.f103594e.start();
                }
                return;
            }
            removeCallbacks(this.f103612w);
            post(this.f103611v);
        }
    }

    private void m() {
        long j10 = 0;
        if (this.f103594e.getDuration() > 0) {
            long duration = this.f103608s / this.f103594e.getDuration();
            if (this.f103594e.getAnimatedFraction() == 1.0f) {
                duration = Math.round((((double) this.f103608s) * 1.0d) / ((double) this.f103594e.getDuration())) - 1;
            }
            j10 = (long) ((this.f103591b.getProgress() + ((double) duration)) * ((double) this.f103591b.duration()));
        }
        this.f103608s = j10 / 1000;
    }

    private void n() {
        post(new c());
    }

    /* access modifiers changed from: private */
    public void o() {
        if (this.f103598i) {
            flush();
            n();
            if (!this.f103607r.isEmpty()) {
                post(new d());
            }
        }
    }

    public void addListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f103606q.add(pAGViewListener);
        }
    }

    public void addPAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f103607r.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.f103591b.cacheEnabled();
    }

    public float cacheScale() {
        return this.f103591b.cacheScale();
    }

    public long currentFrame() {
        return this.f103591b.currentFrame();
    }

    public long duration() {
        return this.f103591b.duration();
    }

    public boolean flush() {
        boolean z10;
        ArrayList arrayList;
        if (this.f103592c == null) {
            return this.f103591b.flush();
        }
        if (this.f103603n) {
            z10 = this.f103591b.flush();
            this.f103603n = false;
            synchronized (this.f103604o) {
                m();
                this.f103594e.setCurrentPlayTime(this.f103608s);
            }
        } else {
            synchronized (this.f103604o) {
                this.f103591b.setProgress((double) this.f103594e.getAnimatedFraction());
            }
            z10 = this.f103591b.flush();
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f103606q);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((PAGViewListener) it2.next()).onAnimationUpdate(this);
        }
        return z10;
    }

    public void freeCache() {
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public float getAnimationScale(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public PAGComposition getComposition() {
        return this.f103591b.getComposition();
    }

    public PAGLayer[] getLayersUnderPoint(float f10, float f11) {
        return this.f103591b.getLayersUnderPoint(f10, f11);
    }

    public String getPath() {
        return this.f103597h;
    }

    public double getProgress() {
        return this.f103591b.getProgress();
    }

    public boolean isPlaying() {
        ValueAnimator valueAnimator = this.f103594e;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public boolean isSync() {
        return this.f103602m;
    }

    public Bitmap makeSnapshot() {
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public Matrix matrix() {
        return this.f103591b.matrix();
    }

    public float maxFrameRate() {
        return this.f103591b.maxFrameRate();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        this.f103598i = true;
        super.onAttachedToWindow();
        synchronized (this.f103604o) {
            this.f103594e.addUpdateListener(this.f103609t);
            this.f103594e.addListener(this.f103610u);
        }
        synchronized (f103588y) {
            c();
        }
        j();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f103598i = false;
        super.onDetachedFromWindow();
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f103592c = null;
        }
        i();
        if (Build.VERSION.SDK_INT < 26) {
            synchronized (f103588y) {
                a();
            }
        }
        synchronized (this.f103604o) {
            this.f103594e.removeUpdateListener(this.f103609t);
            this.f103594e.removeListener(this.f103610u);
        }
    }

    public void onResume() {
        if (this.f103598i && getVisibility() == 0) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f103592c = null;
        }
        PAGSurface FromSurfaceTexture = PAGSurface.FromSurfaceTexture(surfaceTexture, this.f103599j);
        this.f103592c = FromSurfaceTexture;
        this.f103591b.setSurface(FromSurfaceTexture);
        PAGSurface pAGSurface2 = this.f103592c;
        if (pAGSurface2 != null) {
            pAGSurface2.clearAll();
            a(this);
            TextureView.SurfaceTextureListener surfaceTextureListener = this.f103590a;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i10, i11);
            }
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f103591b.setSurface((PAGSurface) null);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f103590a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
        boolean z10 = true;
        if (!(f103589z == null || surfaceTexture == null)) {
            a(1, (Object) surfaceTexture);
            z10 = false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            synchronized (f103588y) {
                a();
            }
        }
        return z10;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        PAGSurface pAGSurface = this.f103592c;
        if (pAGSurface != null) {
            pAGSurface.updateSize();
            this.f103592c.clearAll();
            a(this);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f103590a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f103590a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        if (this.f103613x != z10) {
            this.f103613x = z10;
            Log.i("PAGView", "onVisibilityAggregated isVisible=" + z10);
            if (z10) {
                j();
            } else {
                i();
            }
        }
    }

    public void play() {
        float animatedFraction;
        if (!this.f103595f) {
            this.f103595f = true;
            this.f103596g = null;
            synchronized (this.f103604o) {
                animatedFraction = this.f103594e.getAnimatedFraction();
            }
            if (((double) animatedFraction) == 1.0d) {
                setProgress(0.0d);
            }
            f();
        }
    }

    public void removeListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f103606q.remove(pAGViewListener);
        }
    }

    public void removePAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f103607r.remove(pAGFlushListener);
        }
    }

    public int scaleMode() {
        return this.f103591b.scaleMode();
    }

    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setCacheEnabled(boolean z10) {
        this.f103591b.setCacheEnabled(z10);
    }

    public void setCacheScale(float f10) {
        this.f103591b.setCacheScale(f10);
    }

    public void setComposition(PAGComposition pAGComposition) {
        this.f103597h = null;
        this.f103593d = null;
        this.f103591b.setComposition(pAGComposition);
        this.f103603n = true;
        long duration = this.f103591b.duration();
        synchronized (this.f103604o) {
            this.f103594e.setDuration(duration / 1000);
            this.f103594e.setCurrentPlayTime(0);
            this.f103608s = 0;
            if (pAGComposition == null) {
                this.f103595f = false;
            }
        }
    }

    public void setMatrix(Matrix matrix) {
        this.f103591b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f10) {
        this.f103591b.setMaxFrameRate(f10);
    }

    public boolean setPath(String str) {
        PAGFile Load = (str == null || !str.startsWith("assets://")) ? PAGFile.Load(str) : PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(Load);
        this.f103597h = str;
        return Load != null;
    }

    public void setProgress(double d10) {
        synchronized (this.f103604o) {
            this.f103591b.setProgress(d10);
            m();
            this.f103603n = true;
        }
        a(this);
    }

    public void setRepeatCount(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        synchronized (this.f103604o) {
            this.f103594e.setRepeatCount(i10 - 1);
        }
    }

    public void setScaleMode(int i10) {
        this.f103591b.setScaleMode(i10);
    }

    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.f103590a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z10) {
        this.f103602m = z10;
    }

    public void setVideoEnabled(boolean z10) {
        this.f103591b.setVideoEnabled(z10);
    }

    public void stop() {
        Log.i("PAGView", "stop");
        this.f103595f = false;
        this.f103596g = null;
        e();
    }

    public boolean videoEnabled() {
        return this.f103591b.videoEnabled();
    }
}
