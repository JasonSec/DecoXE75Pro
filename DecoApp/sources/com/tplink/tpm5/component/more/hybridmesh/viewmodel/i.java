package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.more.workingmode.viewmodel.z;

public class i extends z {
    public i(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: protected */
    public Class<? extends j> m() {
        return g.class;
    }
}
