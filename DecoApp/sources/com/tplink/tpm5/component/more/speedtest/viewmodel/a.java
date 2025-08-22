package com.tplink.tpm5.component.more.speedtest.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.o;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class a extends h {

    /* renamed from: e  reason: collision with root package name */
    private final o f65367e = ((o) t.a(this.f60585c, o.class));

    /* renamed from: f  reason: collision with root package name */
    private final List<ki.a> f65368f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final f0<List<ki.a>> f65369g = new f0<>();

    public a(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public void c() {
        this.f65367e.u();
        this.f65368f.clear();
        this.f65369g.n(this.f65368f);
    }

    public void d() {
        this.f65368f.clear();
        for (SpeedTestBean next : this.f65367e.y()) {
            this.f65368f.add(new ki.a(next.getDownloadSpeed(), next.getUploadSpeed(), 1000 * next.getLastSpeedTestTime(), next.getPingTime(), next.getPingJitter()));
        }
        this.f65369g.n(this.f65368f);
    }

    public List<ki.a> e() {
        return this.f65368f;
    }

    public LiveData<List<ki.a>> f() {
        return this.f65369g;
    }

    public List<n<Long, n<Long, Long>>> g(List<ki.a> list) {
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            ki.a aVar = list.get(size);
            arrayList.add(new n(Long.valueOf(aVar.f()), new n(Long.valueOf(aVar.g()), Long.valueOf(aVar.a()))));
        }
        return arrayList;
    }

    public boolean h() {
        return this.f60585c.s2();
    }

    public boolean i() {
        return this.f60585c.V7();
    }

    public void j() {
        SpeedTestBean x10 = this.f65367e.x();
        if (x10 != null) {
            this.f65368f.add(0, new ki.a(x10.getDownloadSpeed(), x10.getUploadSpeed(), 1000 * x10.getLastSpeedTestTime(), x10.getPingTime(), x10.getPingJitter()));
            this.f65369g.n(this.f65368f);
        }
    }
}
