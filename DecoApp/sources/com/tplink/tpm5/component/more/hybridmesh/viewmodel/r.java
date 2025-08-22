package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.sms.viewmodel.m1;

public class r extends m1 {

    /* renamed from: e  reason: collision with root package name */
    private final g f63158e = ((g) t.a(this.f60585c, g.class));

    public r(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public boolean c() {
        return this.f63158e.a0();
    }
}
