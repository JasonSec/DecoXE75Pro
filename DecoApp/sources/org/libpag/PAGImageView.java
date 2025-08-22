package org.libpag;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Looper;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libpag.b;

public class PAGImageView extends View {
    private static final Object K = new Object();
    private volatile int A;
    private volatile int B;
    private volatile int C;
    private volatile int D;
    private float E = 1.0f;
    /* access modifiers changed from: private */
    public volatile boolean F = false;
    private volatile boolean G = false;
    private final Runnable H = new b();
    private final Runnable I = new c();
    private boolean J = true;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public ValueAnimator f103555a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f103556b = false;

    /* renamed from: c  reason: collision with root package name */
    private volatile Boolean f103557c = null;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f103558d = true;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Object f103559e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private float f103560f = 30.0f;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f103561g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    protected volatile b.a f103562h = new b.a();

    /* renamed from: i  reason: collision with root package name */
    private final Object f103563i = new Object();

    /* renamed from: j  reason: collision with root package name */
    private volatile Bitmap f103564j;

    /* renamed from: k  reason: collision with root package name */
    private Matrix f103565k;

    /* renamed from: l  reason: collision with root package name */
    private final ConcurrentHashMap f103566l = new ConcurrentHashMap();

    /* renamed from: m  reason: collision with root package name */
    private String f103567m;

    /* renamed from: n  reason: collision with root package name */
    private PAGComposition f103568n;

    /* renamed from: o  reason: collision with root package name */
    private int f103569o = 2;

    /* renamed from: p  reason: collision with root package name */
    private volatile Matrix f103570p;

    /* renamed from: q  reason: collision with root package name */
    private float f103571q = 1.0f;

    /* renamed from: r  reason: collision with root package name */
    private boolean f103572r = false;

    /* renamed from: s  reason: collision with root package name */
    private volatile boolean f103573s = false;

    /* renamed from: t  reason: collision with root package name */
    private int f103574t;

    /* renamed from: u  reason: collision with root package name */
    private int f103575u = 0;

    /* renamed from: v  reason: collision with root package name */
    int f103576v = -1;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public volatile long f103577w;

    /* renamed from: x  reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f103578x = new d(this);
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final ArrayList f103579y = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    private final AnimatorListenerAdapter f103580z = new a();

    public interface PAGImageViewListener {
        void onAnimationCancel(PAGImageView pAGImageView);

        void onAnimationEnd(PAGImageView pAGImageView);

        void onAnimationRepeat(PAGImageView pAGImageView);

        void onAnimationStart(PAGImageView pAGImageView);

        void onAnimationUpdate(PAGImageView pAGImageView);
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
            ArrayList arrayList;
            super.onAnimationCancel(animator);
            synchronized (PAGImageView.this) {
                arrayList = new ArrayList(PAGImageView.this.f103579y);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGImageViewListener) it2.next()).onAnimationCancel(PAGImageView.this);
            }
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            int repeatCount = ((ValueAnimator) animator).getRepeatCount();
            if (repeatCount >= 0 && animator.getDuration() > 0 && (((double) PAGImageView.this.f103577w) * 1.0d) / ((double) animator.getDuration()) > ((double) repeatCount)) {
                PAGImageView.this.j();
            }
        }

        public void onAnimationRepeat(Animator animator) {
            ArrayList arrayList;
            super.onAnimationRepeat(animator);
            synchronized (PAGImageView.this) {
                arrayList = new ArrayList(PAGImageView.this.f103579y);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGImageViewListener) it2.next()).onAnimationRepeat(PAGImageView.this);
            }
        }

        public void onAnimationStart(Animator animator) {
            ArrayList arrayList;
            super.onAnimationStart(animator);
            synchronized (PAGImageView.this) {
                arrayList = new ArrayList(PAGImageView.this.f103579y);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGImageViewListener) it2.next()).onAnimationStart(PAGImageView.this);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            if (PAGImageView.this.F) {
                synchronized (PAGImageView.this.f103559e) {
                    PAGImageView.this.f103555a.setCurrentPlayTime(PAGImageView.this.f103577w);
                    PAGImageView.this.f103555a.start();
                }
                return;
            }
            Log.e("PAGImageView", "AnimatorStartRunnable: PAGView is not attached to window");
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            synchronized (PAGImageView.this.f103559e) {
                PAGImageView pAGImageView = PAGImageView.this;
                long unused = pAGImageView.f103577w = pAGImageView.f103555a.getCurrentPlayTime();
                PAGImageView.this.f103555a.cancel();
            }
        }
    }

    static {
        org.extra.tools.a.e("pag");
    }

    public PAGImageView(Context context) {
        super(context);
        f();
    }

    public PAGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    public PAGImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f();
    }

    private static native int ContentVersion(PAGComposition pAGComposition);

    @Deprecated
    public static long MaxDiskCache() {
        return PAGDiskCache.MaxDiskSize();
    }

    @Deprecated
    public static void SetMaxDiskCache(long j10) {
        PAGDiskCache.SetMaxDiskSize(j10);
    }

    private float a(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    private PAGComposition a(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("assets://") ? PAGFile.Load(getContext().getAssets(), str.substring(9)) : PAGFile.Load(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.f103577w = valueAnimator.getCurrentPlayTime();
        b.a(this);
    }

    private void a(String str, PAGComposition pAGComposition, float f10) {
        this.f103561g.set(true);
        this.f103562h.e();
        this.f103560f = f10;
        this.f103570p = null;
        n();
        this.f103567m = str;
        this.f103568n = pAGComposition;
        this.f103574t = 0;
        this.f103558d = true;
        synchronized (this.f103559e) {
            ValueAnimator valueAnimator = this.f103555a;
            PAGComposition pAGComposition2 = this.f103568n;
            valueAnimator.setDuration(pAGComposition2 == null ? 0 : pAGComposition2.duration() / 100);
            this.f103555a.setCurrentPlayTime(0);
            this.f103577w = 0;
            if (this.f103568n == null) {
                this.f103556b = false;
            }
        }
    }

    private boolean a() {
        if (this.f103562h.b() && this.f103562h.a()) {
            this.f103575u = this.f103562h.c();
        }
        return this.f103566l.size() == this.f103575u;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0092, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(int r6) {
        /*
            r5 = this;
            org.libpag.b$a r0 = r5.f103562h
            boolean r0 = r0.b()
            r1 = 0
            if (r0 == 0) goto L_0x0096
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f103561g
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0013
            goto L_0x0096
        L_0x0013:
            r5.c()
            r5.o()
            java.util.concurrent.ConcurrentHashMap r0 = r5.f103566l
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.get(r2)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r2 = 1
            if (r0 == 0) goto L_0x002b
            r5.f103564j = r0
            return r2
        L_0x002b:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f103561g
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0034
            return r1
        L_0x0034:
            org.libpag.b$a r0 = r5.f103562h
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x003d
            return r1
        L_0x003d:
            boolean r0 = r5.G
            if (r0 != 0) goto L_0x004a
            org.libpag.b$a r0 = r5.f103562h
            boolean r0 = r0.a(r6)
            if (r0 != 0) goto L_0x004a
            return r2
        L_0x004a:
            android.graphics.Bitmap r0 = r5.f103564j
            if (r0 == 0) goto L_0x0052
            boolean r0 = r5.f103572r
            if (r0 == 0) goto L_0x0060
        L_0x0052:
            org.libpag.b$a r0 = r5.f103562h
            int r0 = r0.f103626a
            org.libpag.b$a r3 = r5.f103562h
            int r3 = r3.f103627b
            android.graphics.Bitmap r0 = org.libpag.a.a(r0, r3)
            r5.f103564j = r0
        L_0x0060:
            java.lang.Object r0 = r5.f103563i
            monitor-enter(r0)
            android.graphics.Bitmap r3 = r5.f103564j     // Catch:{ all -> 0x0093 }
            if (r3 != 0) goto L_0x0069
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            return r1
        L_0x0069:
            org.libpag.b$a r3 = r5.f103562h     // Catch:{ all -> 0x0093 }
            android.graphics.Bitmap r4 = r5.f103564j     // Catch:{ all -> 0x0093 }
            boolean r3 = r3.a(r4, r6)     // Catch:{ all -> 0x0093 }
            if (r3 != 0) goto L_0x0075
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            return r1
        L_0x0075:
            android.graphics.Bitmap r1 = r5.f103564j     // Catch:{ all -> 0x0093 }
            if (r1 == 0) goto L_0x007e
            android.graphics.Bitmap r1 = r5.f103564j     // Catch:{ all -> 0x0093 }
            r1.prepareToDraw()     // Catch:{ all -> 0x0093 }
        L_0x007e:
            boolean r1 = r5.f103572r     // Catch:{ all -> 0x0093 }
            if (r1 == 0) goto L_0x0091
            android.graphics.Bitmap r1 = r5.f103564j     // Catch:{ all -> 0x0093 }
            if (r1 == 0) goto L_0x0091
            java.util.concurrent.ConcurrentHashMap r1 = r5.f103566l     // Catch:{ all -> 0x0093 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0093 }
            android.graphics.Bitmap r3 = r5.f103564j     // Catch:{ all -> 0x0093 }
            r1.put(r6, r3)     // Catch:{ all -> 0x0093 }
        L_0x0091:
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            return r2
        L_0x0093:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            throw r6
        L_0x0096:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libpag.PAGImageView.a(int):boolean");
    }

    private void b() {
        if (h()) {
            synchronized (this.f103559e) {
                this.f103577w = this.f103555a.getCurrentPlayTime();
                this.f103555a.cancel();
            }
            return;
        }
        removeCallbacks(this.H);
        post(this.I);
    }

    private void c() {
        PAGComposition pAGComposition;
        boolean z10 = true;
        boolean z11 = false;
        if (this.f103573s) {
            this.f103573s = false;
            z11 = true;
        }
        if (this.f103567m == null && (pAGComposition = this.f103568n) != null) {
            int ContentVersion = ContentVersion(pAGComposition);
            int i10 = this.f103576v;
            if (i10 < 0 || i10 == ContentVersion) {
                z10 = z11;
            }
            this.f103576v = ContentVersion;
            z11 = z10;
        }
        if (z11) {
            this.f103566l.clear();
            if (!this.f103562h.a()) {
                PAGComposition pAGComposition2 = this.f103568n;
                if (pAGComposition2 == null) {
                    pAGComposition2 = a(this.f103567m);
                }
                this.f103562h.a(pAGComposition2, this.A, this.B, this.f103560f);
            }
        }
    }

    private void d() {
        if (!this.F) {
            Log.e("PAGImageView", "doPlay: View is not attached to window");
        } else if (this.E == 0.0f) {
            j();
            Log.e("PAGImageView", "doPlay: The scale of animator duration is turned off");
        } else {
            Log.i("PAGImageView", "doPlay");
            q();
        }
    }

    private boolean e() {
        return this.A > 0 && this.B > 0;
    }

    private void f() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f103555a = ofFloat;
        ofFloat.setRepeatCount(0);
        this.f103555a.setInterpolator(new LinearInterpolator());
        this.E = a(getContext());
    }

    private boolean h() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private void i() {
        ArrayList arrayList;
        if (!this.f103579y.isEmpty() && this.f103555a.isRunning()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f103579y);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PAGImageViewListener) it2.next()).onAnimationUpdate(this);
            }
        }
    }

    /* access modifiers changed from: private */
    public void j() {
        ArrayList arrayList;
        this.f103556b = false;
        synchronized (this) {
            arrayList = new ArrayList(this.f103579y);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((PAGImageViewListener) it2.next()).onAnimationEnd(this);
        }
    }

    private void k() {
        if (this.f103557c == null) {
            this.f103557c = Boolean.valueOf(this.f103555a.isRunning());
        }
        if (this.f103555a.isRunning()) {
            b();
        }
    }

    private void l() {
        int i10 = this.f103569o;
        if (i10 != 0) {
            this.f103570p = b.a(i10, this.f103562h.f103626a, this.f103562h.f103627b, this.A, this.B);
        }
    }

    private void m() {
        if (!this.f103562h.b() && this.f103575u == 0 && this.A > 0) {
            g();
        }
        if (this.f103562h.b() && this.f103562h.a()) {
            this.f103575u = this.f103562h.c();
        }
    }

    private void n() {
        synchronized (this.f103563i) {
            this.f103564j = null;
        }
    }

    private void o() {
        if (a()) {
            this.f103562h.d();
        }
    }

    private void p() {
        if (this.A == 0 || this.B == 0 || !this.f103556b || this.f103555a.isRunning() || (this.f103557c != null && !this.f103557c.booleanValue())) {
            this.f103557c = null;
            return;
        }
        this.f103557c = null;
        d();
    }

    private void q() {
        if (this.f103555a.getDuration() > 0) {
            if (h()) {
                synchronized (this.f103559e) {
                    this.f103555a.setCurrentPlayTime(this.f103577w);
                    this.f103555a.start();
                }
                return;
            }
            removeCallbacks(this.I);
            post(this.H);
        }
    }

    private void r() {
        long j10 = 0;
        if (this.f103555a.getDuration() > 0) {
            long duration = this.f103577w / this.f103555a.getDuration();
            if (this.f103555a.getAnimatedFraction() == 1.0f) {
                duration = Math.round((((double) this.f103577w) * 1.0d) / ((double) this.f103555a.getDuration())) - 1;
            }
            j10 = (long) ((b.a(this.f103574t, this.f103575u) + ((double) duration)) * ((double) this.f103555a.getDuration()));
        }
        this.f103577w = j10;
    }

    public void addListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f103579y.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.f103572r;
    }

    public int currentFrame() {
        return this.f103574t;
    }

    public Bitmap currentImage() {
        return this.f103564j;
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        super.finalize();
    }

    public boolean flush() {
        int a10;
        if (!this.f103562h.b()) {
            g();
            if (!this.f103562h.b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.f103562h.a()) {
            this.f103575u = this.f103562h.c();
        }
        if (this.f103558d) {
            this.f103558d = false;
            if (!a(this.f103574t)) {
                this.G = false;
                return false;
            }
            synchronized (this.f103559e) {
                r();
                this.f103555a.setCurrentPlayTime(this.f103577w);
            }
        } else {
            synchronized (this.f103559e) {
                a10 = b.a((double) this.f103555a.getAnimatedFraction(), this.f103575u);
            }
            if (a10 == this.f103574t && !this.G) {
                return false;
            }
            this.f103574t = a10;
            if (!a(a10)) {
                this.G = false;
                return false;
            }
        }
        this.G = false;
        postInvalidate();
        i();
        return true;
    }

    /* access modifiers changed from: protected */
    public void g() {
        synchronized (this.f103562h) {
            if (!this.f103562h.b()) {
                if (this.f103568n == null) {
                    this.f103568n = a(this.f103567m);
                }
                if (this.f103562h.a(this.f103568n, this.A, this.B, this.f103560f)) {
                    if (this.f103567m != null) {
                        this.f103568n = null;
                    }
                    synchronized (this.f103559e) {
                        this.f103555a.setDuration(this.f103562h.f103628c / 1000);
                    }
                }
                if (!this.f103562h.b()) {
                    return;
                }
            }
            l();
            this.f103561g.set(false);
        }
    }

    public PAGComposition getComposition() {
        if (this.f103567m != null) {
            return null;
        }
        return this.f103568n;
    }

    public String getPath() {
        return this.f103567m;
    }

    public boolean isPlaying() {
        ValueAnimator valueAnimator = this.f103555a;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }

    public Matrix matrix() {
        return this.f103570p;
    }

    public int numFrames() {
        m();
        return this.f103575u;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        this.F = true;
        super.onAttachedToWindow();
        this.G = true;
        synchronized (this.f103559e) {
            this.f103555a.addUpdateListener(this.f103578x);
            this.f103555a.addListener(this.f103580z);
        }
        synchronized (K) {
            b.c();
        }
        p();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.F = false;
        super.onDetachedFromWindow();
        b.a(1, (Object) this);
        k();
        synchronized (this.f103559e) {
            this.f103555a.removeUpdateListener(this.f103578x);
            this.f103555a.removeListener(this.f103580z);
        }
        b.a(2, (Object) this);
        b.b(2, this);
        synchronized (K) {
            b.a();
        }
        if (this.f103557c == null || this.f103557c.booleanValue()) {
            n();
        }
        this.f103566l.clear();
        this.f103576v = -1;
        this.f103573s = false;
        this.f103561g.set(false);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (!this.f103561g.get() && this.f103564j != null && !this.f103564j.isRecycled()) {
            super.onDraw(canvas);
            canvas.save();
            Matrix matrix = this.f103565k;
            if (matrix != null) {
                canvas.concat(matrix);
            }
            if (this.f103570p != null) {
                canvas.concat(this.f103570p);
            }
            try {
                canvas.drawBitmap(this.f103564j, 0.0f, 0.0f, (Paint) null);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            canvas.restore();
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f103561g.set(true);
        this.f103562h.e();
        this.C = i10;
        this.D = i11;
        this.A = (int) (this.f103571q * ((float) i10));
        this.B = (int) (this.f103571q * ((float) i11));
        n();
        this.G = true;
        p();
    }

    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        if (this.J != z10) {
            this.J = z10;
            Log.i("PAGImageView", "onVisibilityAggregated isVisible=" + z10);
            if (z10) {
                p();
            } else {
                k();
            }
        }
    }

    public void pause() {
        this.f103556b = false;
        this.f103557c = null;
        b();
    }

    public void play() {
        if (!this.f103556b) {
            this.f103556b = true;
            this.f103557c = null;
            if (((double) this.f103555a.getAnimatedFraction()) == 1.0d) {
                setCurrentFrame(0);
            }
            d();
        }
    }

    public void removeListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f103579y.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.f103571q;
    }

    /* access modifiers changed from: protected */
    public boolean s() {
        if (!this.F) {
            return true;
        }
        return flush();
    }

    public int scaleMode() {
        return this.f103569o;
    }

    public void setCacheAllFramesInMemory(boolean z10) {
        this.f103573s = z10 != this.f103572r;
        this.f103572r = z10;
    }

    public void setComposition(PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setComposition(PAGComposition pAGComposition, float f10) {
        if (pAGComposition != this.f103568n || this.f103560f != f10 || !this.f103562h.b()) {
            a((String) null, pAGComposition, f10);
        }
    }

    public void setCurrentFrame(int i10) {
        m();
        if (this.f103575u != 0 && this.f103562h.b() && i10 >= 0 && i10 < this.f103575u) {
            synchronized (this.f103559e) {
                this.f103574t = i10;
                r();
                this.f103558d = true;
            }
        }
    }

    public void setMatrix(Matrix matrix) {
        this.f103570p = matrix;
        this.f103569o = 0;
        if (e()) {
            postInvalidate();
        }
    }

    public boolean setPath(String str) {
        return setPath(str, 30.0f);
    }

    public boolean setPath(String str, float f10) {
        PAGComposition a10 = a(str);
        a(str, a10, f10);
        return a10 != null;
    }

    public void setRenderScale(float f10) {
        if (this.f103571q != f10) {
            if (f10 < 0.0f || f10 > 1.0f) {
                f10 = 1.0f;
            }
            this.f103571q = f10;
            this.A = (int) (((float) this.C) * f10);
            this.B = (int) (((float) this.D) * f10);
            l();
            if (f10 < 1.0f) {
                Matrix matrix = new Matrix();
                this.f103565k = matrix;
                float f11 = 1.0f / f10;
                matrix.setScale(f11, f11);
            }
        }
    }

    public void setRepeatCount(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        synchronized (this.f103559e) {
            this.f103555a.setRepeatCount(i10 - 1);
        }
    }

    public void setScaleMode(int i10) {
        if (i10 != this.f103569o) {
            this.f103569o = i10;
            if (e()) {
                l();
                postInvalidate();
                return;
            }
            this.f103570p = null;
        }
    }
}
