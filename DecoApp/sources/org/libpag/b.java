package org.libpag;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static C0729b f103623a;

    /* renamed from: b  reason: collision with root package name */
    private static HandlerThread f103624b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile int f103625c;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f103626a;

        /* renamed from: b  reason: collision with root package name */
        int f103627b;

        /* renamed from: c  reason: collision with root package name */
        long f103628c;

        /* renamed from: d  reason: collision with root package name */
        private PAGDecoder f103629d;

        a() {
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean a() {
            return this.f103629d != null;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean a(int i10) {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f103629d;
            return pAGDecoder != null && pAGDecoder.checkFrameChanged(i10);
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean a(Bitmap bitmap, int i10) {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f103629d;
            return (pAGDecoder == null || bitmap == null || !pAGDecoder.copyFrameTo(bitmap, i10)) ? false : true;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0044, code lost:
            return false;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized boolean a(org.libpag.PAGComposition r3, int r4, int r5, float r6) {
            /*
                r2 = this;
                monitor-enter(r2)
                if (r3 == 0) goto L_0x0043
                if (r4 <= 0) goto L_0x0043
                if (r5 <= 0) goto L_0x0043
                r0 = 0
                int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r0 > 0) goto L_0x000d
                goto L_0x0043
            L_0x000d:
                float r4 = (float) r4
                r0 = 1065353216(0x3f800000, float:1.0)
                float r4 = r4 * r0
                int r1 = r3.width()     // Catch:{ all -> 0x0040 }
                float r1 = (float) r1     // Catch:{ all -> 0x0040 }
                float r4 = r4 / r1
                float r5 = (float) r5     // Catch:{ all -> 0x0040 }
                float r5 = r5 * r0
                int r0 = r3.height()     // Catch:{ all -> 0x0040 }
                float r0 = (float) r0     // Catch:{ all -> 0x0040 }
                float r5 = r5 / r0
                float r4 = java.lang.Math.max(r4, r5)     // Catch:{ all -> 0x0040 }
                org.libpag.PAGDecoder r4 = org.libpag.PAGDecoder.Make(r3, r6, r4)     // Catch:{ all -> 0x0040 }
                r2.f103629d = r4     // Catch:{ all -> 0x0040 }
                int r4 = r4.width()     // Catch:{ all -> 0x0040 }
                r2.f103626a = r4     // Catch:{ all -> 0x0040 }
                org.libpag.PAGDecoder r4 = r2.f103629d     // Catch:{ all -> 0x0040 }
                int r4 = r4.height()     // Catch:{ all -> 0x0040 }
                r2.f103627b = r4     // Catch:{ all -> 0x0040 }
                long r3 = r3.duration()     // Catch:{ all -> 0x0040 }
                r2.f103628c = r3     // Catch:{ all -> 0x0040 }
                monitor-exit(r2)
                r3 = 1
                return r3
            L_0x0040:
                r3 = move-exception
                monitor-exit(r2)
                throw r3
            L_0x0043:
                monitor-exit(r2)
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.b.a.a(org.libpag.PAGComposition, int, int, float):boolean");
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean b() {
            return this.f103626a > 0 && this.f103627b > 0;
        }

        /* access modifiers changed from: package-private */
        public synchronized int c() {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f103629d;
            return pAGDecoder == null ? 0 : pAGDecoder.numFrames();
        }

        /* access modifiers changed from: package-private */
        public synchronized void d() {
            PAGDecoder pAGDecoder = this.f103629d;
            if (pAGDecoder != null) {
                pAGDecoder.release();
                this.f103629d = null;
            }
        }

        /* access modifiers changed from: package-private */
        public synchronized void e() {
            d();
            this.f103626a = 0;
            this.f103627b = 0;
            this.f103628c = 0;
        }
    }

    /* renamed from: org.libpag.b$b  reason: collision with other inner class name */
    static class C0729b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final Object f103630a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private List f103631b = new ArrayList();

        /* renamed from: org.libpag.b$b$a */
        class a implements Runnable {
            a() {
            }

            public void run() {
                b.b();
            }
        }

        C0729b(Looper looper) {
            super(looper);
        }

        /* access modifiers changed from: package-private */
        public void a(PAGImageView pAGImageView) {
            synchronized (this.f103630a) {
                if (this.f103631b.isEmpty()) {
                    Message obtainMessage = obtainMessage();
                    obtainMessage.arg1 = 1;
                    sendMessage(obtainMessage);
                }
                this.f103631b.add(pAGImageView);
            }
        }

        public void handleMessage(Message message) {
            ArrayList arrayList;
            PAGImageView pAGImageView;
            super.handleMessage(message);
            int i10 = message.arg1;
            if (i10 == 0) {
                new Handler(Looper.getMainLooper()).post(new a());
            } else if (i10 == 1) {
                synchronized (this.f103630a) {
                    arrayList = new ArrayList(this.f103631b);
                    this.f103631b.clear();
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object next : arrayList) {
                    if (next instanceof PAGImageView) {
                        PAGImageView pAGImageView2 = (PAGImageView) next;
                        if (!arrayList2.contains(pAGImageView2)) {
                            pAGImageView2.s();
                            arrayList2.add(pAGImageView2);
                        }
                    }
                }
            } else if (i10 == 2 && (pAGImageView = (PAGImageView) message.obj) != null) {
                pAGImageView.f103562h.e();
            }
        }
    }

    private static double a(double d10, double d11) {
        return d10 - (((double) ((int) Math.floor(d10 / d11))) * d11);
    }

    protected static double a(int i10, int i11) {
        if (i11 <= 1 || i10 < 0) {
            return 0.0d;
        }
        if (i10 >= i11 - 1) {
            return 1.0d;
        }
        return ((((double) i10) * 1.0d) + 0.1d) / ((double) i11);
    }

    protected static int a(double d10, int i10) {
        if (i10 <= 1) {
            return 0;
        }
        double a10 = a(d10, 1.0d);
        if (a10 <= 0.0d && d10 != 0.0d) {
            a10 += 1.0d;
        }
        int floor = (int) Math.floor(a10 * ((double) i10));
        return floor == i10 ? i10 - 1 : floor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        if (r2 < r1) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (r2 > r1) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0042, code lost:
        r0.postTranslate((r9 - (r7 * r6)) * 0.5f, 0.0f);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static android.graphics.Matrix a(int r6, int r7, int r8, int r9, int r10) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r6 == 0) goto L_0x004c
            if (r7 <= 0) goto L_0x004c
            if (r8 <= 0) goto L_0x004c
            if (r9 <= 0) goto L_0x004c
            if (r10 > 0) goto L_0x0010
            goto L_0x004c
        L_0x0010:
            float r9 = (float) r9
            r1 = 1065353216(0x3f800000, float:1.0)
            float r2 = r9 * r1
            float r7 = (float) r7
            float r2 = r2 / r7
            float r10 = (float) r10
            float r1 = r1 * r10
            float r8 = (float) r8
            float r1 = r1 / r8
            r3 = 1
            if (r6 == r3) goto L_0x0049
            r3 = 3
            r4 = 0
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r6 == r3) goto L_0x0030
            float r6 = java.lang.Math.min(r2, r1)
            r0.setScale(r6, r6)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x0042
            goto L_0x003b
        L_0x0030:
            float r6 = java.lang.Math.max(r2, r1)
            r0.setScale(r6, r6)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0042
        L_0x003b:
            float r8 = r8 * r6
            float r10 = r10 - r8
            float r10 = r10 * r5
            r0.postTranslate(r4, r10)
            goto L_0x004c
        L_0x0042:
            float r7 = r7 * r6
            float r9 = r9 - r7
            float r9 = r9 * r5
            r0.postTranslate(r9, r4)
            goto L_0x004c
        L_0x0049:
            r0.setScale(r2, r1)
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libpag.b.a(int, int, int, int, int):android.graphics.Matrix");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0028, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static synchronized void a() {
        /*
            java.lang.Class<org.libpag.b> r0 = org.libpag.b.class
            monitor-enter(r0)
            int r1 = f103625c     // Catch:{ all -> 0x0029 }
            int r1 = r1 + -1
            f103625c = r1     // Catch:{ all -> 0x0029 }
            int r1 = f103625c     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x000f
            monitor-exit(r0)
            return
        L_0x000f:
            org.libpag.b$b r1 = f103623a     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0027
            android.os.HandlerThread r1 = f103624b     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0018
            goto L_0x0027
        L_0x0018:
            boolean r1 = r1.isAlive()     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0020
            monitor-exit(r0)
            return
        L_0x0020:
            r1 = 0
            r2 = 0
            b(r1, r2)     // Catch:{ all -> 0x0029 }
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
        throw new UnsupportedOperationException("Method not decompiled: org.libpag.b.a():void");
    }

    protected static void a(int i10, Object obj) {
        C0729b bVar = f103623a;
        if (bVar != null) {
            bVar.removeMessages(i10, obj);
        }
    }

    protected static void a(PAGImageView pAGImageView) {
        C0729b bVar = f103623a;
        if (bVar != null) {
            bVar.a(pAGImageView);
        }
    }

    /* access modifiers changed from: private */
    public static void b() {
        HandlerThread handlerThread;
        if (f103625c == 0 && f103623a != null && (handlerThread = f103624b) != null && handlerThread.isAlive()) {
            f103623a.removeCallbacksAndMessages((Object) null);
            f103624b.quitSafely();
            f103624b = null;
            f103623a = null;
        }
    }

    protected static void b(int i10, Object obj) {
        C0729b bVar = f103623a;
        if (bVar != null) {
            Message obtainMessage = bVar.obtainMessage();
            obtainMessage.arg1 = i10;
            if (obj != null) {
                obtainMessage.obj = obj;
            }
            f103623a.sendMessage(obtainMessage);
        }
    }

    protected static synchronized void c() {
        synchronized (b.class) {
            f103625c++;
            if (f103624b == null) {
                HandlerThread handlerThread = new HandlerThread("pagImageView-renderer");
                f103624b = handlerThread;
                handlerThread.start();
            }
            if (f103623a == null) {
                f103623a = new C0729b(f103624b.getLooper());
            }
        }
    }
}
