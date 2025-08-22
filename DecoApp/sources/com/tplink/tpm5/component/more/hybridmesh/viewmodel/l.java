package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.cpe.repository.r;
import com.tplink.tpm5.component.more.cpe.viewmodel.l1;
import com.tplink.tpm5.component.more.hybridmesh.repository.i;

public class l extends l1 {
    public l(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> f() {
        return i.class;
    }
}
