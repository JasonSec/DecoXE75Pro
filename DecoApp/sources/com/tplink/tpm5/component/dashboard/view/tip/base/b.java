package com.tplink.tpm5.component.dashboard.view.tip.base;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, c> f60901a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f60902b;

    /* renamed from: c  reason: collision with root package name */
    private c f60903c;

    /* renamed from: d  reason: collision with root package name */
    private String f60904d;

    private String d(ConcurrentHashMap<String, c> concurrentHashMap) {
        String str = null;
        c cVar = null;
        for (Map.Entry next : concurrentHashMap.entrySet()) {
            if (!(next.getKey() == null || next.getValue() == null)) {
                if (cVar == null) {
                    str = (String) next.getKey();
                    cVar = (c) next.getValue();
                } else {
                    c cVar2 = (c) next.getValue();
                    if (cVar.b() < cVar2.b()) {
                        str = (String) next.getKey();
                        cVar = cVar2;
                    }
                }
            }
        }
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (!this.f60902b) {
            i();
        }
    }

    private void i() {
        String d10;
        c cVar;
        synchronized (this.f60901a) {
            if (!(this.f60901a.size() <= 0 || (d10 = d(this.f60901a)) == null || (cVar = this.f60901a.get(d10)) == null)) {
                this.f60904d = d10;
                this.f60903c = cVar;
                this.f60902b = true;
                cVar.a();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void b(c cVar) {
        if (cVar != null && !TextUtils.isEmpty(cVar.getFlag())) {
            synchronized (this.f60901a) {
                this.f60901a.remove(cVar.getFlag());
            }
            if (xd.b.a(this.f60904d, cVar.getFlag())) {
                cVar.clear();
            }
        }
    }

    public void c() {
        this.f60902b = false;
        this.f60903c = null;
        synchronized (this.f60901a) {
            for (c clear : this.f60901a.values()) {
                clear.clear();
            }
            this.f60901a.clear();
        }
    }

    public boolean e() {
        return this.f60902b;
    }

    public void g() {
        this.f60902b = false;
        String str = this.f60904d;
        if (str != null) {
            this.f60901a.remove(str);
        }
        c cVar = this.f60903c;
        if (cVar != null) {
            cVar.clear();
            this.f60903c = null;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new a(this), 1000);
    }

    public void h() {
        this.f60902b = false;
        String str = this.f60904d;
        if (str != null) {
            this.f60901a.remove(str);
        }
        c cVar = this.f60903c;
        if (cVar != null) {
            cVar.clear();
            this.f60903c = null;
        }
    }

    /* access modifiers changed from: protected */
    public void j(c cVar) {
        if (cVar != null && !TextUtils.isEmpty(cVar.getFlag())) {
            synchronized (this.f60901a) {
                this.f60901a.put(cVar.getFlag(), cVar);
            }
            if (!this.f60902b) {
                i();
            } else if (cVar.getFlag().equals(this.f60904d)) {
                this.f60903c = cVar;
                cVar.a();
            }
        }
    }
}
