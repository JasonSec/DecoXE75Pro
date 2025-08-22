package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.cpe.viewmodel.z0;
import com.tplink.tpm5.component.more.hybridmesh.repository.b;

public class g extends z0 {
    public g(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> t() {
        return b.class;
    }
}
