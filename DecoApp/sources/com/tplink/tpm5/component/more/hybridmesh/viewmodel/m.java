package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.hybridmesh.repository.j;
import com.tplink.tpm5.component.more.sms.repository.w;
import com.tplink.tpm5.component.more.sms.viewmodel.q;

public class m extends q {

    /* renamed from: j  reason: collision with root package name */
    private final g f63157j = ((g) t.a(this.f60585c, g.class));

    public m(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: protected */
    public Class<? extends w> u() {
        return j.class;
    }

    /* access modifiers changed from: protected */
    public boolean v() {
        return this.f63157j.a0();
    }
}
