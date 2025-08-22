package com.tplink.tpm5.component.more.dslwan.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.dslwan.repository.bo.DslWanBean;
import com.tplink.tpm5.component.more.dslwan.repository.bo.params.DslWanParams;
import io.reactivex.z;

public class a extends d {
    protected a(c cVar) {
        super(cVar);
    }

    public z<DslWanBean> e() {
        return postRequestForGet(r.X3, null, DslWanBean.class).X0(new DslWanBean()).N1();
    }

    public io.reactivex.a f(DslWanParams dslWanParams) {
        return postRequestForSet(r.W3, dslWanParams, Boolean.class).t0();
    }
}
