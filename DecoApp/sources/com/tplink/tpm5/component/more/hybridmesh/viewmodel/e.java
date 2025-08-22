package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.antenas.repository.d;
import com.tplink.tpm5.component.more.antenas.viewmodel.f;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.MeshHyAntennaRepository;

public class e extends f {
    public e(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: protected */
    public Class<? extends d> l() {
        return MeshHyAntennaRepository.class;
    }
}
