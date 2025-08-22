package com.tplink.tpm5.component.more.hybridmesh.repository.bo;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.antenas.repository.d;

public class MeshHyAntennaRepository extends d {
    protected MeshHyAntennaRepository(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: protected */
    public short getOpExtAntennaSettingsGet() {
        return r.f56441t6;
    }

    /* access modifiers changed from: protected */
    public short getOpExtAntennaSettingsSet() {
        return r.f56452u6;
    }
}
