package com.tplink.tpm5.component.more.comboport.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import io.reactivex.z;
import pg.b;

public class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<pg.a>> f61900a = new f0<>();

    protected a(c cVar) {
        super(cVar);
    }

    public z<pg.a> e() {
        return postRequestForGet((short) r.f56376n7, null, pg.a.class, this.f61900a).N1();
    }

    public LiveData<k<pg.a>> f() {
        return this.f61900a;
    }

    public z<b> g(og.a aVar) {
        return postRequestForSet(r.f56387o7, aVar, b.class).N1();
    }
}
