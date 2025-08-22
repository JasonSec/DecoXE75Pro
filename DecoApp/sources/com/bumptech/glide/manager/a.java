package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.n;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

class a implements l {

    /* renamed from: a  reason: collision with root package name */
    private final Set<m> f19543a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private boolean f19544b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f19545c;

    a() {
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f19545c = true;
        for (T onDestroy : n.k(this.f19543a)) {
            onDestroy.onDestroy();
        }
    }

    public void b(@NonNull m mVar) {
        this.f19543a.remove(mVar);
    }

    public void c(@NonNull m mVar) {
        this.f19543a.add(mVar);
        if (this.f19545c) {
            mVar.onDestroy();
        } else if (this.f19544b) {
            mVar.onStart();
        } else {
            mVar.onStop();
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f19544b = true;
        for (T onStart : n.k(this.f19543a)) {
            onStart.onStart();
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f19544b = false;
        for (T onStop : n.k(this.f19543a)) {
            onStop.onStop();
        }
    }
}
