package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.e;
import com.bumptech.glide.util.n;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

public class t {

    /* renamed from: d  reason: collision with root package name */
    private static final String f19581d = "RequestTracker";

    /* renamed from: a  reason: collision with root package name */
    private final Set<e> f19582a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final Set<e> f19583b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private boolean f19584c;

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void a(e eVar) {
        this.f19582a.add(eVar);
    }

    public boolean b(@Nullable e eVar) {
        boolean z10 = true;
        if (eVar == null) {
            return true;
        }
        boolean remove = this.f19582a.remove(eVar);
        if (!this.f19583b.remove(eVar) && !remove) {
            z10 = false;
        }
        if (z10) {
            eVar.clear();
        }
        return z10;
    }

    public void c() {
        for (T b10 : n.k(this.f19582a)) {
            b(b10);
        }
        this.f19583b.clear();
    }

    public boolean d() {
        return this.f19584c;
    }

    public void e() {
        this.f19584c = true;
        for (T t10 : n.k(this.f19582a)) {
            if (t10.isRunning() || t10.h()) {
                t10.clear();
                this.f19583b.add(t10);
            }
        }
    }

    public void f() {
        this.f19584c = true;
        for (T t10 : n.k(this.f19582a)) {
            if (t10.isRunning()) {
                t10.pause();
                this.f19583b.add(t10);
            }
        }
    }

    public void g() {
        for (T t10 : n.k(this.f19582a)) {
            if (!t10.h() && !t10.f()) {
                t10.clear();
                if (!this.f19584c) {
                    t10.d();
                } else {
                    this.f19583b.add(t10);
                }
            }
        }
    }

    public void h() {
        this.f19584c = false;
        for (T t10 : n.k(this.f19582a)) {
            if (!t10.h() && !t10.isRunning()) {
                t10.d();
            }
        }
        this.f19583b.clear();
    }

    public void i(@NonNull e eVar) {
        this.f19582a.add(eVar);
        if (!this.f19584c) {
            eVar.d();
            return;
        }
        eVar.clear();
        if (Log.isLoggable(f19581d, 2)) {
            Log.v(f19581d, "Paused, delaying request");
        }
        this.f19583b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f19582a.size() + ", isPaused=" + this.f19584c + "}";
    }
}
