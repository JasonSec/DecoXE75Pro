package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.window.core.SpecificationComputer;
import androidx.window.core.Version;
import androidx.window.layout.i;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 '2\u00020\u0001:\u0005\t\f(\u0010)B\u001d\b\u0007\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#B\u0011\b\u0016\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b\"\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0017R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001e0\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006*"}, d2 = {"Landroidx/window/layout/SidecarCompat;", "Landroidx/window/layout/i;", "Landroid/app/Activity;", "activity", "Lkotlin/d1;", "k", "l", "Landroidx/window/layout/i$a;", "extensionCallback", "a", "Landroidx/window/layout/u;", "i", "b", "Landroid/os/IBinder;", "windowToken", "j", "c", "", "d", "Landroidx/window/sidecar/SidecarInterface;", "Landroidx/window/sidecar/SidecarInterface;", "h", "()Landroidx/window/sidecar/SidecarInterface;", "sidecar", "Landroidx/window/layout/SidecarAdapter;", "Landroidx/window/layout/SidecarAdapter;", "sidecarAdapter", "", "Ljava/util/Map;", "windowListenerRegisteredContexts", "Landroid/content/ComponentCallbacks;", "componentCallbackMap", "e", "Landroidx/window/layout/i$a;", "<init>", "(Landroidx/window/sidecar/SidecarInterface;Landroidx/window/layout/SidecarAdapter;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "f", "DistinctSidecarElementCallback", "TranslatingCallback", "window_release"}, k = 1, mv = {1, 6, 0})
public final class SidecarCompat implements i {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f15379f = new a((u) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f15380g = "SidecarCompat";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final SidecarInterface f15381a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final SidecarAdapter f15382b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Map<IBinder, Activity> f15383c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<Activity, ComponentCallbacks> f15384d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public i.a f15385e;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/window/layout/SidecarCompat$DistinctSidecarElementCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lkotlin/d1;", "onDeviceStateChanged", "Landroid/os/IBinder;", "token", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "Landroidx/window/layout/SidecarAdapter;", "a", "Landroidx/window/layout/SidecarAdapter;", "sidecarAdapter", "b", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "callbackInterface", "Ljava/util/concurrent/locks/ReentrantLock;", "c", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "d", "Landroidx/window/sidecar/SidecarDeviceState;", "lastDeviceState", "Ljava/util/WeakHashMap;", "e", "Ljava/util/WeakHashMap;", "mActivityWindowLayoutInfo", "<init>", "(Landroidx/window/layout/SidecarAdapter;Landroidx/window/sidecar/SidecarInterface$SidecarCallback;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    private static final class DistinctSidecarElementCallback implements SidecarInterface.SidecarCallback {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final SidecarAdapter f15386a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final SidecarInterface.SidecarCallback f15387b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final ReentrantLock f15388c = new ReentrantLock();
        @Nullable
        @GuardedBy("lock")

        /* renamed from: d  reason: collision with root package name */
        private SidecarDeviceState f15389d;
        @NotNull
        @GuardedBy("mLock")

        /* renamed from: e  reason: collision with root package name */
        private final WeakHashMap<IBinder, SidecarWindowLayoutInfo> f15390e = new WeakHashMap<>();

        public DistinctSidecarElementCallback(@NotNull SidecarAdapter sidecarAdapter, @NotNull SidecarInterface.SidecarCallback sidecarCallback) {
            f0.p(sidecarAdapter, "sidecarAdapter");
            f0.p(sidecarCallback, "callbackInterface");
            this.f15386a = sidecarAdapter;
            this.f15387b = sidecarCallback;
        }

        public void onDeviceStateChanged(@NotNull SidecarDeviceState sidecarDeviceState) {
            f0.p(sidecarDeviceState, "newDeviceState");
            ReentrantLock reentrantLock = this.f15388c;
            reentrantLock.lock();
            try {
                if (!this.f15386a.a(this.f15389d, sidecarDeviceState)) {
                    this.f15389d = sidecarDeviceState;
                    this.f15387b.onDeviceStateChanged(sidecarDeviceState);
                    d1 d1Var = d1.f92397a;
                    reentrantLock.unlock();
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public void onWindowLayoutChanged(@NotNull IBinder iBinder, @NotNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            f0.p(iBinder, "token");
            f0.p(sidecarWindowLayoutInfo, "newLayout");
            synchronized (this.f15388c) {
                if (!this.f15386a.d(this.f15390e.get(iBinder), sidecarWindowLayoutInfo)) {
                    SidecarWindowLayoutInfo put = this.f15390e.put(iBinder, sidecarWindowLayoutInfo);
                    this.f15387b.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¨\u0006\r"}, d2 = {"Landroidx/window/layout/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "Lkotlin/d1;", "onDeviceStateChanged", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "<init>", "(Landroidx/window/layout/SidecarCompat;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SidecarCompat f15391a;

        public TranslatingCallback(SidecarCompat sidecarCompat) {
            f0.p(sidecarCompat, "this$0");
            this.f15391a = sidecarCompat;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDeviceStateChanged(@NotNull SidecarDeviceState sidecarDeviceState) {
            SidecarInterface h10;
            f0.p(sidecarDeviceState, "newDeviceState");
            SidecarCompat sidecarCompat = this.f15391a;
            for (Activity activity : this.f15391a.f15383c.values()) {
                IBinder a10 = SidecarCompat.f15379f.a(activity);
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
                if (!(a10 == null || (h10 = sidecarCompat.h()) == null)) {
                    sidecarWindowLayoutInfo = h10.getWindowLayoutInfo(a10);
                }
                i.a e10 = sidecarCompat.f15385e;
                if (e10 != null) {
                    e10.a(activity, sidecarCompat.f15382b.e(sidecarWindowLayoutInfo, sidecarDeviceState));
                }
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(@NotNull IBinder iBinder, @NotNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
            f0.p(iBinder, "windowToken");
            f0.p(sidecarWindowLayoutInfo, "newLayout");
            Activity activity = (Activity) this.f15391a.f15383c.get(iBinder);
            if (activity == null) {
                Log.w(SidecarCompat.f15380g, "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                return;
            }
            SidecarAdapter f10 = this.f15391a.f15382b;
            SidecarInterface h10 = this.f15391a.h();
            SidecarDeviceState deviceState = h10 == null ? null : h10.getDeviceState();
            if (deviceState == null) {
                deviceState = new SidecarDeviceState();
            }
            u e10 = f10.e(sidecarWindowLayoutInfo, deviceState);
            i.a e11 = this.f15391a.f15385e;
            if (e11 != null) {
                e11.a(activity, e10);
            }
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/window/layout/SidecarCompat$a;", "", "Landroid/content/Context;", "context", "Landroidx/window/sidecar/SidecarInterface;", "b", "(Landroid/content/Context;)Landroidx/window/sidecar/SidecarInterface;", "Landroid/app/Activity;", "activity", "Landroid/os/IBinder;", "a", "(Landroid/app/Activity;)Landroid/os/IBinder;", "Landroidx/window/core/Version;", "c", "()Landroidx/window/core/Version;", "sidecarVersion", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @Nullable
        public final IBinder a(@Nullable Activity activity) {
            Window window;
            WindowManager.LayoutParams attributes;
            if (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
                return null;
            }
            return attributes.token;
        }

        @Nullable
        public final SidecarInterface b(@NotNull Context context) {
            f0.p(context, "context");
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        @Nullable
        public final Version c() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (!TextUtils.isEmpty(apiVersion)) {
                    return Version.f15278f.e(apiVersion);
                }
                return null;
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/window/layout/SidecarCompat$b;", "Landroidx/window/layout/i$a;", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/u;", "newLayout", "Lkotlin/d1;", "a", "Landroidx/window/layout/i$a;", "callbackInterface", "Ljava/util/concurrent/locks/ReentrantLock;", "b", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/WeakHashMap;", "c", "Ljava/util/WeakHashMap;", "activityWindowLayoutInfo", "<init>", "(Landroidx/window/layout/i$a;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    private static final class b implements i.a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final i.a f15392a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final ReentrantLock f15393b = new ReentrantLock();
        @NotNull
        @GuardedBy("mLock")

        /* renamed from: c  reason: collision with root package name */
        private final WeakHashMap<Activity, u> f15394c = new WeakHashMap<>();

        public b(@NotNull i.a aVar) {
            f0.p(aVar, "callbackInterface");
            this.f15392a = aVar;
        }

        public void a(@NotNull Activity activity, @NotNull u uVar) {
            f0.p(activity, "activity");
            f0.p(uVar, "newLayout");
            ReentrantLock reentrantLock = this.f15393b;
            reentrantLock.lock();
            try {
                if (!f0.g(uVar, this.f15394c.get(activity))) {
                    u put = this.f15394c.put(activity, uVar);
                    reentrantLock.unlock();
                    this.f15392a.a(activity, uVar);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Landroidx/window/layout/SidecarCompat$c;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "Lkotlin/d1;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Landroidx/window/layout/SidecarCompat;", "a", "Landroidx/window/layout/SidecarCompat;", "sidecarCompat", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ref/WeakReference;", "activityWeakReference", "activity", "<init>", "(Landroidx/window/layout/SidecarCompat;Landroid/app/Activity;)V", "window_release"}, k = 1, mv = {1, 6, 0})
    private static final class c implements View.OnAttachStateChangeListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final SidecarCompat f15395a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference<Activity> f15396b;

        public c(@NotNull SidecarCompat sidecarCompat, @NotNull Activity activity) {
            f0.p(sidecarCompat, "sidecarCompat");
            f0.p(activity, "activity");
            this.f15395a = sidecarCompat;
            this.f15396b = new WeakReference<>(activity);
        }

        public void onViewAttachedToWindow(@NotNull View view) {
            f0.p(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = this.f15396b.get();
            IBinder a10 = SidecarCompat.f15379f.a(activity);
            if (activity != null && a10 != null) {
                this.f15395a.j(a10, activity);
            }
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            f0.p(view, "view");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"androidx/window/layout/SidecarCompat$d", "Landroid/content/ComponentCallbacks;", "Landroid/content/res/Configuration;", "newConfig", "Lkotlin/d1;", "onConfigurationChanged", "onLowMemory", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements ComponentCallbacks {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SidecarCompat f15397a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f15398b;

        d(SidecarCompat sidecarCompat, Activity activity) {
            this.f15397a = sidecarCompat;
            this.f15398b = activity;
        }

        public void onConfigurationChanged(@NotNull Configuration configuration) {
            f0.p(configuration, "newConfig");
            i.a e10 = this.f15397a.f15385e;
            if (e10 != null) {
                Activity activity = this.f15398b;
                e10.a(activity, this.f15397a.i(activity));
            }
        }

        public void onLowMemory() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SidecarCompat(@NotNull Context context) {
        this(f15379f.b(context), new SidecarAdapter((SpecificationComputer.VerificationMode) null, 1, (u) null));
        f0.p(context, "context");
    }

    @VisibleForTesting
    public SidecarCompat(@VisibleForTesting @Nullable SidecarInterface sidecarInterface, @NotNull SidecarAdapter sidecarAdapter) {
        f0.p(sidecarAdapter, "sidecarAdapter");
        this.f15381a = sidecarInterface;
        this.f15382b = sidecarAdapter;
        this.f15383c = new LinkedHashMap();
        this.f15384d = new LinkedHashMap();
    }

    private final void k(Activity activity) {
        if (this.f15384d.get(activity) == null) {
            d dVar = new d(this, activity);
            this.f15384d.put(activity, dVar);
            activity.registerComponentCallbacks(dVar);
        }
    }

    private final void l(Activity activity) {
        activity.unregisterComponentCallbacks(this.f15384d.get(activity));
        this.f15384d.remove(activity);
    }

    public void a(@NotNull i.a aVar) {
        f0.p(aVar, "extensionCallback");
        this.f15385e = new b(aVar);
        SidecarInterface sidecarInterface = this.f15381a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctSidecarElementCallback(this.f15382b, new TranslatingCallback(this)));
        }
    }

    public void b(@NotNull Activity activity) {
        f0.p(activity, "activity");
        IBinder a10 = f15379f.a(activity);
        if (a10 != null) {
            j(a10, activity);
            return;
        }
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new c(this, activity));
    }

    public void c(@NotNull Activity activity) {
        SidecarInterface sidecarInterface;
        f0.p(activity, "activity");
        IBinder a10 = f15379f.a(activity);
        if (a10 != null) {
            SidecarInterface sidecarInterface2 = this.f15381a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.onWindowLayoutChangeListenerRemoved(a10);
            }
            l(activity);
            boolean z10 = this.f15383c.size() == 1;
            this.f15383c.remove(a10);
            if (z10 && (sidecarInterface = this.f15381a) != null) {
                sidecarInterface.onDeviceStateListenersChanged(true);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v5 */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:60|61|62|63|71|72|73|74|75|(4:77|(2:80|81)|79|98)(2:82|83)) */
    /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r0v3, types: [int] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:74:0x010d */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0020 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0057 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0059 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0065 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x007e A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0080 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008c A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a5 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a6 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b2 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x013c A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x014e A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0166 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0172 A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x017e A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x018a A[Catch:{ NoSuchFieldError -> 0x00bb, all -> 0x0196 }] */
    @android.annotation.SuppressLint({"BanUncheckedReflection"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d() {
        /*
            r8 = this;
            r0 = 0
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0009
        L_0x0007:
            r1 = r3
            goto L_0x001c
        L_0x0009:
            java.lang.Class r1 = r1.getClass()     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0010
            goto L_0x0007
        L_0x0010:
            java.lang.String r4 = "setSidecarCallback"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            java.lang.Class<androidx.window.sidecar.SidecarInterface$SidecarCallback> r6 = androidx.window.sidecar.SidecarInterface.SidecarCallback.class
            r5[r0] = r6     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch:{ all -> 0x0196 }
        L_0x001c:
            if (r1 != 0) goto L_0x0020
            r1 = r3
            goto L_0x0024
        L_0x0020:
            java.lang.Class r1 = r1.getReturnType()     // Catch:{ all -> 0x0196 }
        L_0x0024:
            java.lang.Class r4 = java.lang.Void.TYPE     // Catch:{ all -> 0x0196 }
            boolean r4 = kotlin.jvm.internal.f0.g(r1, r4)     // Catch:{ all -> 0x0196 }
            if (r4 == 0) goto L_0x018a
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            r1.getDeviceState()     // Catch:{ all -> 0x0196 }
        L_0x0034:
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0039
            goto L_0x003c
        L_0x0039:
            r1.onDeviceStateListenersChanged(r2)     // Catch:{ all -> 0x0196 }
        L_0x003c:
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            java.lang.Class<android.os.IBinder> r4 = android.os.IBinder.class
            if (r1 != 0) goto L_0x0044
        L_0x0042:
            r1 = r3
            goto L_0x0055
        L_0x0044:
            java.lang.Class r1 = r1.getClass()     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x004b
            goto L_0x0042
        L_0x004b:
            java.lang.String r5 = "getWindowLayoutInfo"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            r6[r0] = r4     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
        L_0x0055:
            if (r1 != 0) goto L_0x0059
            r1 = r3
            goto L_0x005d
        L_0x0059:
            java.lang.Class r1 = r1.getReturnType()     // Catch:{ all -> 0x0196 }
        L_0x005d:
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r5 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            boolean r5 = kotlin.jvm.internal.f0.g(r1, r5)     // Catch:{ all -> 0x0196 }
            if (r5 == 0) goto L_0x017e
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x006b
        L_0x0069:
            r1 = r3
            goto L_0x007c
        L_0x006b:
            java.lang.Class r1 = r1.getClass()     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0072
            goto L_0x0069
        L_0x0072:
            java.lang.String r5 = "onWindowLayoutChangeListenerAdded"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            r6[r0] = r4     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
        L_0x007c:
            if (r1 != 0) goto L_0x0080
            r1 = r3
            goto L_0x0084
        L_0x0080:
            java.lang.Class r1 = r1.getReturnType()     // Catch:{ all -> 0x0196 }
        L_0x0084:
            java.lang.Class r5 = java.lang.Void.TYPE     // Catch:{ all -> 0x0196 }
            boolean r5 = kotlin.jvm.internal.f0.g(r1, r5)     // Catch:{ all -> 0x0196 }
            if (r5 == 0) goto L_0x0172
            androidx.window.sidecar.SidecarInterface r1 = r8.f15381a     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0092
        L_0x0090:
            r1 = r3
            goto L_0x00a3
        L_0x0092:
            java.lang.Class r1 = r1.getClass()     // Catch:{ all -> 0x0196 }
            if (r1 != 0) goto L_0x0099
            goto L_0x0090
        L_0x0099:
            java.lang.String r5 = "onWindowLayoutChangeListenerRemoved"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            r6[r0] = r4     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
        L_0x00a3:
            if (r1 != 0) goto L_0x00a6
            goto L_0x00aa
        L_0x00a6:
            java.lang.Class r3 = r1.getReturnType()     // Catch:{ all -> 0x0196 }
        L_0x00aa:
            java.lang.Class r1 = java.lang.Void.TYPE     // Catch:{ all -> 0x0196 }
            boolean r1 = kotlin.jvm.internal.f0.g(r3, r1)     // Catch:{ all -> 0x0196 }
            if (r1 == 0) goto L_0x0166
            androidx.window.sidecar.SidecarDeviceState r1 = new androidx.window.sidecar.SidecarDeviceState     // Catch:{ all -> 0x0196 }
            r1.<init>()     // Catch:{ all -> 0x0196 }
            r3 = 3
            r1.posture = r3     // Catch:{ NoSuchFieldError -> 0x00bb }
            goto L_0x00ee
        L_0x00bb:
            java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r4 = androidx.window.sidecar.SidecarDeviceState.class
            java.lang.String r5 = "setPosture"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0196 }
            r6[r0] = r7     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x0196 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0196 }
            r5[r0] = r6     // Catch:{ all -> 0x0196 }
            r4.invoke(r1, r5)     // Catch:{ all -> 0x0196 }
            java.lang.Class<androidx.window.sidecar.SidecarDeviceState> r4 = androidx.window.sidecar.SidecarDeviceState.class
            java.lang.String r5 = "getPosture"
            java.lang.Class[] r6 = new java.lang.Class[r0]     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch:{ all -> 0x0196 }
            java.lang.Object r1 = r4.invoke(r1, r5)     // Catch:{ all -> 0x0196 }
            if (r1 == 0) goto L_0x015e
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0196 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0196 }
            if (r1 != r3) goto L_0x0156
        L_0x00ee:
            androidx.window.sidecar.SidecarDisplayFeature r1 = new androidx.window.sidecar.SidecarDisplayFeature     // Catch:{ all -> 0x0196 }
            r1.<init>()     // Catch:{ all -> 0x0196 }
            android.graphics.Rect r3 = r1.getRect()     // Catch:{ all -> 0x0196 }
            java.lang.String r4 = "displayFeature.rect"
            kotlin.jvm.internal.f0.o(r3, r4)     // Catch:{ all -> 0x0196 }
            r1.setRect(r3)     // Catch:{ all -> 0x0196 }
            r1.getType()     // Catch:{ all -> 0x0196 }
            r1.setType(r2)     // Catch:{ all -> 0x0196 }
            androidx.window.sidecar.SidecarWindowLayoutInfo r3 = new androidx.window.sidecar.SidecarWindowLayoutInfo     // Catch:{ all -> 0x0196 }
            r3.<init>()     // Catch:{ all -> 0x0196 }
            java.util.List r0 = r3.displayFeatures     // Catch:{ NoSuchFieldError -> 0x010d }
            goto L_0x0144
        L_0x010d:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x0196 }
            r4.<init>()     // Catch:{ all -> 0x0196 }
            r4.add(r1)     // Catch:{ all -> 0x0196 }
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r1 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            java.lang.String r5 = "setDisplayFeatures"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch:{ all -> 0x0196 }
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r6[r0] = r7     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x0196 }
            r5[r0] = r4     // Catch:{ all -> 0x0196 }
            r1.invoke(r3, r5)     // Catch:{ all -> 0x0196 }
            java.lang.Class<androidx.window.sidecar.SidecarWindowLayoutInfo> r1 = androidx.window.sidecar.SidecarWindowLayoutInfo.class
            java.lang.String r5 = "getDisplayFeatures"
            java.lang.Class[] r6 = new java.lang.Class[r0]     // Catch:{ all -> 0x0196 }
            java.lang.reflect.Method r1 = r1.getMethod(r5, r6)     // Catch:{ all -> 0x0196 }
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch:{ all -> 0x0196 }
            java.lang.Object r1 = r1.invoke(r3, r5)     // Catch:{ all -> 0x0196 }
            if (r1 == 0) goto L_0x014e
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0196 }
            boolean r1 = kotlin.jvm.internal.f0.g(r4, r1)     // Catch:{ all -> 0x0196 }
            if (r1 == 0) goto L_0x0146
        L_0x0144:
            r0 = r2
            goto L_0x0196
        L_0x0146:
            java.lang.Exception r1 = new java.lang.Exception     // Catch:{ all -> 0x0196 }
            java.lang.String r2 = "Invalid display feature getter/setter"
            r1.<init>(r2)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x014e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ all -> 0x0196 }
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>"
            r1.<init>(r2)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x0156:
            java.lang.Exception r1 = new java.lang.Exception     // Catch:{ all -> 0x0196 }
            java.lang.String r2 = "Invalid device posture getter/setter"
            r1.<init>(r2)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x015e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch:{ all -> 0x0196 }
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Int"
            r1.<init>(r2)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x0166:
            java.lang.NoSuchMethodException r1 = new java.lang.NoSuchMethodException     // Catch:{ all -> 0x0196 }
            java.lang.String r2 = "Illegal return type for 'onWindowLayoutChangeListenerRemoved': "
            java.lang.String r2 = kotlin.jvm.internal.f0.C(r2, r3)     // Catch:{ all -> 0x0196 }
            r1.<init>(r2)     // Catch:{ all -> 0x0196 }
            throw r1     // Catch:{ all -> 0x0196 }
        L_0x0172:
            java.lang.NoSuchMethodException r2 = new java.lang.NoSuchMethodException     // Catch:{ all -> 0x0196 }
            java.lang.String r3 = "Illegal return type for 'onWindowLayoutChangeListenerAdded': "
            java.lang.String r1 = kotlin.jvm.internal.f0.C(r3, r1)     // Catch:{ all -> 0x0196 }
            r2.<init>(r1)     // Catch:{ all -> 0x0196 }
            throw r2     // Catch:{ all -> 0x0196 }
        L_0x017e:
            java.lang.NoSuchMethodException r2 = new java.lang.NoSuchMethodException     // Catch:{ all -> 0x0196 }
            java.lang.String r3 = "Illegal return type for 'getWindowLayoutInfo': "
            java.lang.String r1 = kotlin.jvm.internal.f0.C(r3, r1)     // Catch:{ all -> 0x0196 }
            r2.<init>(r1)     // Catch:{ all -> 0x0196 }
            throw r2     // Catch:{ all -> 0x0196 }
        L_0x018a:
            java.lang.NoSuchMethodException r2 = new java.lang.NoSuchMethodException     // Catch:{ all -> 0x0196 }
            java.lang.String r3 = "Illegal return type for 'setSidecarCallback': "
            java.lang.String r1 = kotlin.jvm.internal.f0.C(r3, r1)     // Catch:{ all -> 0x0196 }
            r2.<init>(r1)     // Catch:{ all -> 0x0196 }
            throw r2     // Catch:{ all -> 0x0196 }
        L_0x0196:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.SidecarCompat.d():boolean");
    }

    @Nullable
    public final SidecarInterface h() {
        return this.f15381a;
    }

    @NotNull
    @VisibleForTesting
    public final u i(@NotNull Activity activity) {
        f0.p(activity, "activity");
        IBinder a10 = f15379f.a(activity);
        if (a10 == null) {
            return new u(CollectionsKt__CollectionsKt.F());
        }
        SidecarInterface sidecarInterface = this.f15381a;
        SidecarDeviceState sidecarDeviceState = null;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface == null ? null : sidecarInterface.getWindowLayoutInfo(a10);
        SidecarAdapter sidecarAdapter = this.f15382b;
        SidecarInterface sidecarInterface2 = this.f15381a;
        if (sidecarInterface2 != null) {
            sidecarDeviceState = sidecarInterface2.getDeviceState();
        }
        if (sidecarDeviceState == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return sidecarAdapter.e(windowLayoutInfo, sidecarDeviceState);
    }

    public final void j(@NotNull IBinder iBinder, @NotNull Activity activity) {
        SidecarInterface sidecarInterface;
        f0.p(iBinder, "windowToken");
        f0.p(activity, "activity");
        this.f15383c.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f15381a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (this.f15383c.size() == 1 && (sidecarInterface = this.f15381a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        i.a aVar = this.f15385e;
        if (aVar != null) {
            aVar.a(activity, i(activity));
        }
        k(activity);
    }
}
