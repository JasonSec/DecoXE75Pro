package com.tplink.libtpinappmessaging.windowmanager;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 &2\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b$\u0010%J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0013\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0016\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\nR\"\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "Lcom/tplink/libtpinappmessaging/windowmanager/c;", "windowWrapper", "Lkotlin/d1;", "q", "", "o", "r", "k", "j", "", "windowName", "l", "m", "d", "s", "i", "h", "g", "n", "e", "dismiss", "f", "enable", "p", "Ljava/util/TreeMap;", "a", "Ljava/util/TreeMap;", "windows", "b", "Z", "<init>", "()V", "c", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class WindowTaskManager {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f55916c = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final p<WindowTaskManager> f55917d = r.c(LazyThreadSafetyMode.SYNCHRONIZED, WindowTaskManager$Companion$instance$2.f55920a);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TreeMap<String, c> f55918a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f55919b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$a;", "", "Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "instance$delegate", "Lkotlin/p;", "a", "()Lcom/tplink/libtpinappmessaging/windowmanager/WindowTaskManager;", "instance", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WindowTaskManager a() {
            return (WindowTaskManager) WindowTaskManager.f55917d.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$b", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Lkotlin/d1;", "onDismiss", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f55921a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WindowTaskManager f55922b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Activity f55923c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FragmentManager f55924d;

        b(c cVar, WindowTaskManager windowTaskManager, Activity activity, FragmentManager fragmentManager) {
            this.f55921a = cVar;
            this.f55922b = windowTaskManager;
            this.f55923c = activity;
            this.f55924d = fragmentManager;
        }

        public void onDismiss() {
            a c10 = this.f55921a.c();
            f0.m(c10);
            if (f0.g(c10.W(), this.f55921a.d())) {
                this.f55921a.m(false);
                TreeMap b10 = this.f55922b.f55918a;
                String d10 = this.f55921a.d();
                f0.m(d10);
                b10.remove(d10);
                if (this.f55921a.a()) {
                    this.f55922b.r(this.f55923c, this.f55924d);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$c", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Lkotlin/d1;", "onDismiss", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f55925a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WindowTaskManager f55926b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Activity f55927c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FragmentManager f55928d;

        c(c cVar, WindowTaskManager windowTaskManager, Activity activity, FragmentManager fragmentManager) {
            this.f55925a = cVar;
            this.f55926b = windowTaskManager;
            this.f55927c = activity;
            this.f55928d = fragmentManager;
        }

        public void onDismiss() {
            a c10 = this.f55925a.c();
            f0.m(c10);
            if (f0.g(c10.W(), this.f55925a.d())) {
                this.f55925a.m(false);
                TreeMap b10 = this.f55926b.f55918a;
                String d10 = this.f55925a.d();
                f0.m(d10);
                b10.remove(d10);
                if (this.f55925a.a()) {
                    this.f55926b.r(this.f55927c, this.f55928d);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/libtpinappmessaging/windowmanager/WindowTaskManager$d", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Lkotlin/d1;", "onDismiss", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f55929a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WindowTaskManager f55930b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Activity f55931c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FragmentManager f55932d;

        d(c cVar, WindowTaskManager windowTaskManager, Activity activity, FragmentManager fragmentManager) {
            this.f55929a = cVar;
            this.f55930b = windowTaskManager;
            this.f55931c = activity;
            this.f55932d = fragmentManager;
        }

        public void onDismiss() {
            a c10 = this.f55929a.c();
            f0.m(c10);
            if (f0.g(c10.W(), this.f55929a.d())) {
                this.f55929a.m(false);
                TreeMap b10 = this.f55930b.f55918a;
                String d10 = this.f55929a.d();
                f0.m(d10);
                b10.remove(d10);
                if (this.f55929a.a()) {
                    this.f55930b.r(this.f55931c, this.f55932d);
                }
            }
        }
    }

    private WindowTaskManager() {
        this.f55918a = new TreeMap<>();
        this.f55919b = true;
    }

    public /* synthetic */ WindowTaskManager(u uVar) {
        this();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0022, code lost:
        if (r5 != null) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.libtpinappmessaging.windowmanager.c j() {
        /*
            r7 = this;
            java.util.TreeMap<java.lang.String, com.tplink.libtpinappmessaging.windowmanager.c> r0 = r7.f55918a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = r2
        L_0x000e:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0035
            java.lang.Object r5 = r0.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getValue()
            com.tplink.libtpinappmessaging.windowmanager.c r5 = (com.tplink.libtpinappmessaging.windowmanager.c) r5
            if (r3 != 0) goto L_0x0025
            if (r5 == 0) goto L_0x0031
            goto L_0x002d
        L_0x0025:
            if (r5 == 0) goto L_0x0032
            int r6 = r5.b()
            if (r6 <= r1) goto L_0x0032
        L_0x002d:
            int r1 = r5.b()
        L_0x0031:
            r4 = r5
        L_0x0032:
            int r3 = r3 + 1
            goto L_0x000e
        L_0x0035:
            if (r4 == 0) goto L_0x0044
            java.util.TreeMap<java.lang.String, com.tplink.libtpinappmessaging.windowmanager.c> r0 = r7.f55918a
            java.lang.String r1 = r4.d()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.libtpinappmessaging.windowmanager.c r0 = (com.tplink.libtpinappmessaging.windowmanager.c) r0
            return r0
        L_0x0044:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.j():com.tplink.libtpinappmessaging.windowmanager.c");
    }

    private final c k() {
        c cVar;
        a c10;
        Iterator<Map.Entry<String, c>> it2 = this.f55918a.entrySet().iterator();
        do {
            a aVar = null;
            if (it2.hasNext()) {
                cVar = (c) it2.next().getValue();
                if (cVar != null) {
                    aVar = cVar.c();
                }
                if (aVar != null && cVar.g()) {
                    break;
                }
                f0.m(cVar);
                c10 = cVar.c();
                f0.m(c10);
            } else {
                return null;
            }
        } while (!c10.isShowing());
        return cVar;
    }

    private final c l(String str) {
        for (Map.Entry next : this.f55918a.entrySet()) {
            if (next.getValue() != null) {
                Object value = next.getValue();
                f0.m(value);
                if (f0.g(((c) value).d(), str)) {
                    return (c) next.getValue();
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean m(com.tplink.libtpinappmessaging.windowmanager.c r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.TreeMap<java.lang.String, com.tplink.libtpinappmessaging.windowmanager.c> r0 = r3.f55918a     // Catch:{ all -> 0x003d }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x003d }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x003d }
        L_0x000b:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x003d }
            r2 = 0
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x003d }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x000b
            java.lang.String r0 = r4.d()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0039
            java.lang.Object r0 = r1.getValue()     // Catch:{ all -> 0x003d }
            com.tplink.libtpinappmessaging.windowmanager.c r0 = (com.tplink.libtpinappmessaging.windowmanager.c) r0     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x002d
            java.lang.String r0 = r0.d()     // Catch:{ all -> 0x003d }
            goto L_0x002e
        L_0x002d:
            r0 = 0
        L_0x002e:
            java.lang.String r4 = r4.d()     // Catch:{ all -> 0x003d }
            boolean r4 = kotlin.jvm.internal.f0.g(r0, r4)     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x0039
            r2 = 1
        L_0x0039:
            monitor-exit(r3)
            return r2
        L_0x003b:
            monitor-exit(r3)
            return r2
        L_0x003d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.m(com.tplink.libtpinappmessaging.windowmanager.c):boolean");
    }

    private final boolean o(Activity activity) {
        return activity != null && !activity.isDestroyed() && !activity.isFinishing();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0063, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void q(android.app.Activity r3, androidx.fragment.app.FragmentManager r4, com.tplink.libtpinappmessaging.windowmanager.c r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f55919b     // Catch:{ all -> 0x0064 }
            if (r0 != 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            if (r5 == 0) goto L_0x000e
            com.tplink.libtpinappmessaging.windowmanager.a r0 = r5.c()     // Catch:{ all -> 0x0064 }
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 == 0) goto L_0x0062
            com.tplink.libtpinappmessaging.windowmanager.c r0 = r2.k()     // Catch:{ all -> 0x0064 }
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.g()     // Catch:{ all -> 0x0064 }
            if (r0 != 0) goto L_0x0062
        L_0x001d:
            int r0 = r5.b()     // Catch:{ all -> 0x0064 }
            com.tplink.libtpinappmessaging.windowmanager.c r1 = r2.j()     // Catch:{ all -> 0x0064 }
            if (r1 == 0) goto L_0x0062
            int r1 = r1.b()     // Catch:{ all -> 0x0064 }
            if (r0 < r1) goto L_0x0062
            boolean r0 = r5.f()     // Catch:{ all -> 0x0064 }
            if (r0 == 0) goto L_0x0062
            com.tplink.libtpinappmessaging.windowmanager.a r0 = r5.c()     // Catch:{ all -> 0x0064 }
            if (r0 == 0) goto L_0x0062
            boolean r0 = r2.o(r3)     // Catch:{ all -> 0x0064 }
            if (r0 == 0) goto L_0x0062
            boolean r0 = r5.g()     // Catch:{ all -> 0x0064 }
            if (r0 != 0) goto L_0x0062
            r0 = 1
            r5.m(r0)     // Catch:{ all -> 0x0064 }
            com.tplink.libtpinappmessaging.windowmanager.a r0 = r5.c()     // Catch:{ all -> 0x0064 }
            kotlin.jvm.internal.f0.m(r0)     // Catch:{ all -> 0x0064 }
            com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$c r1 = new com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$c     // Catch:{ all -> 0x0064 }
            r1.<init>(r5, r2, r3, r4)     // Catch:{ all -> 0x0064 }
            r0.h0(r1)     // Catch:{ all -> 0x0064 }
            com.tplink.libtpinappmessaging.windowmanager.a r5 = r5.c()     // Catch:{ all -> 0x0064 }
            kotlin.jvm.internal.f0.m(r5)     // Catch:{ all -> 0x0064 }
            r5.N(r3, r4)     // Catch:{ all -> 0x0064 }
        L_0x0062:
            monitor-exit(r2)
            return
        L_0x0064:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.q(android.app.Activity, androidx.fragment.app.FragmentManager, com.tplink.libtpinappmessaging.windowmanager.c):void");
    }

    /* access modifiers changed from: private */
    public final void r(Activity activity, FragmentManager fragmentManager) {
        c j10;
        if (this.f55919b && (j10 = j()) != null && !j10.g() && j10.f() && j10.c() != null) {
            j10.m(true);
            a c10 = j10.c();
            f0.m(c10);
            c10.h0(new d(j10, this, activity, fragmentManager));
            a c11 = j10.c();
            f0.m(c11);
            c11.N(activity, fragmentManager);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d(@org.jetbrains.annotations.Nullable com.tplink.libtpinappmessaging.windowmanager.c r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 == 0) goto L_0x001d
            boolean r0 = r2.m(r3)     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x000b
            monitor-exit(r2)
            return
        L_0x000b:
            java.lang.String r0 = r3.d()     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x001d
            java.util.TreeMap<java.lang.String, com.tplink.libtpinappmessaging.windowmanager.c> r1 = r2.f55918a     // Catch:{ all -> 0x001a }
            java.lang.Object r3 = r1.put(r0, r3)     // Catch:{ all -> 0x001a }
            com.tplink.libtpinappmessaging.windowmanager.c r3 = (com.tplink.libtpinappmessaging.windowmanager.c) r3     // Catch:{ all -> 0x001a }
            goto L_0x001d
        L_0x001a:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L_0x001d:
            monitor-exit(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.d(com.tplink.libtpinappmessaging.windowmanager.c):void");
    }

    public final synchronized void e() {
        for (Map.Entry next : this.f55918a.entrySet()) {
            if (next.getValue() != null) {
                Object value = next.getValue();
                f0.m(value);
                a c10 = ((c) value).c();
                if (c10 != null && c10.isShowing()) {
                    c10.v();
                }
            }
        }
        this.f55918a.clear();
    }

    public final synchronized void f(boolean z10) {
        if (z10) {
            for (Map.Entry next : this.f55918a.entrySet()) {
                if (next.getValue() != null) {
                    Object value = next.getValue();
                    f0.m(value);
                    a c10 = ((c) value).c();
                    if (c10 != null && c10.isShowing()) {
                        c10.v();
                    }
                }
            }
        }
        this.f55918a.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0046, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void g(@org.jetbrains.annotations.NotNull android.app.Activity r5, @org.jetbrains.annotations.NotNull androidx.fragment.app.FragmentManager r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.f0.p(r5, r0)     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = "manager"
            kotlin.jvm.internal.f0.p(r6, r0)     // Catch:{ all -> 0x0047 }
            boolean r0 = r4.f55919b     // Catch:{ all -> 0x0047 }
            if (r0 != 0) goto L_0x0011
            monitor-exit(r4)
            return
        L_0x0011:
            com.tplink.libtpinappmessaging.windowmanager.c r0 = r4.j()     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x0045
            boolean r1 = r0.g()     // Catch:{ all -> 0x0047 }
            if (r1 != 0) goto L_0x0045
            boolean r1 = r0.f()     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0045
            com.tplink.libtpinappmessaging.windowmanager.a r1 = r0.c()     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0045
            boolean r2 = r4.o(r5)     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0045
            r2 = 1
            r0.m(r2)     // Catch:{ all -> 0x0047 }
            com.tplink.libtpinappmessaging.windowmanager.a r2 = r0.c()     // Catch:{ all -> 0x0047 }
            kotlin.jvm.internal.f0.m(r2)     // Catch:{ all -> 0x0047 }
            com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$b r3 = new com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$b     // Catch:{ all -> 0x0047 }
            r3.<init>(r0, r4, r5, r6)     // Catch:{ all -> 0x0047 }
            r2.h0(r3)     // Catch:{ all -> 0x0047 }
            r1.N(r5, r6)     // Catch:{ all -> 0x0047 }
        L_0x0045:
            monitor-exit(r4)
            return
        L_0x0047:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.g(android.app.Activity, androidx.fragment.app.FragmentManager):void");
    }

    public final synchronized void h(@Nullable String str) {
        if (l(str) != null) {
            c cVar = (c) t0.k(this.f55918a).remove(str);
        }
    }

    public final synchronized void i(@Nullable String str) {
        c l10 = l(str);
        if (l10 != null) {
            l10.i(true);
        }
    }

    public final boolean n() {
        return k() != null;
    }

    public final void p(boolean z10) {
        this.f55919b = z10;
    }

    public final synchronized void s(@NotNull Activity activity, @NotNull FragmentManager fragmentManager, @Nullable c cVar) {
        f0.p(activity, "activity");
        f0.p(fragmentManager, "manager");
        if ((cVar != null ? cVar.c() : null) != null) {
            d(cVar);
            if (this.f55919b) {
                q(activity, fragmentManager, cVar);
            }
        }
    }
}
