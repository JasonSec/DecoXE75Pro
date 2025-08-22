package com.tplink.tpm5.component.network.dpiqos.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosInfoResult;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeInfo;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModeRemoveParams;
import com.tplink.tpm5.component.network.dpiqos.repository.bo.DpiQosModifyParams;
import io.reactivex.z;

public class a extends d {
    protected a(c cVar) {
        super(cVar);
    }

    public z<DpiQosInfoResult> e() {
        return postRequestForGet(r.f56236b8, null, DpiQosInfoResult.class).N1();
    }

    public io.reactivex.a f(DpiQosModeRemoveParams dpiQosModeRemoveParams) {
        return postRequestForSet(r.f56260d8, dpiQosModeRemoveParams, Boolean.class).t0();
    }

    public z<DpiQosModeInfo> g(DpiQosModifyParams dpiQosModifyParams) {
        return postRequestForSet(r.f56248c8, dpiQosModifyParams, DpiQosModeInfo.class).N1();
    }
}
