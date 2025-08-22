package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.trusted.b;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.List;

class b implements ServiceConnection {

    /* renamed from: g  reason: collision with root package name */
    private static final int f2725g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static final int f2726h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f2727i = 2;

    /* renamed from: j  reason: collision with root package name */
    private static final int f2728j = 3;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f2729a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f2730b;

    /* renamed from: c  reason: collision with root package name */
    private int f2731c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private y f2732d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private List<CallbackToFutureAdapter.a<y>> f2733e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Exception f2734f;

    static class a {
        a() {
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public y a(ComponentName componentName, IBinder iBinder) {
            return new y(b.C0007b.a(iBinder), componentName);
        }
    }

    @MainThread
    b(@NonNull Runnable runnable) {
        this(runnable, new a());
    }

    @MainThread
    b(@NonNull Runnable runnable, @NonNull a aVar) {
        this.f2731c = 0;
        this.f2733e = new ArrayList();
        this.f2729a = runnable;
        this.f2730b = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d(CallbackToFutureAdapter.a aVar) throws Exception {
        int i10 = this.f2731c;
        if (i10 == 0) {
            this.f2733e.add(aVar);
        } else if (i10 == 1) {
            y yVar = this.f2732d;
            if (yVar != null) {
                aVar.c(yVar);
            } else {
                throw new IllegalStateException("ConnectionHolder state is incorrect.");
            }
        } else if (i10 == 2) {
            throw new IllegalStateException("Service has been disconnected.");
        } else if (i10 != 3) {
            throw new IllegalStateException("Connection state is invalid");
        } else {
            throw this.f2734f;
        }
        return "ConnectionHolder, state = " + this.f2731c;
    }

    @MainThread
    public void b(@NonNull Exception exc) {
        for (CallbackToFutureAdapter.a<y> f10 : this.f2733e) {
            f10.f(exc);
        }
        this.f2733e.clear();
        this.f2729a.run();
        this.f2731c = 3;
        this.f2734f = exc;
    }

    @MainThread
    @NonNull
    public e3.a<y> c() {
        return CallbackToFutureAdapter.a(new a(this));
    }

    @MainThread
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f2732d = this.f2730b.a(componentName, iBinder);
        for (CallbackToFutureAdapter.a<y> c10 : this.f2733e) {
            c10.c(this.f2732d);
        }
        this.f2733e.clear();
        this.f2731c = 1;
    }

    @MainThread
    public void onServiceDisconnected(ComponentName componentName) {
        this.f2732d = null;
        this.f2729a.run();
        this.f2731c = 2;
    }
}
