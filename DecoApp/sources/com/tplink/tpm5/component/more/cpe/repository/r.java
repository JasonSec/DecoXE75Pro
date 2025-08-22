package com.tplink.tpm5.component.more.cpe.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.RadioFrequencyResult;
import io.reactivex.z;

public class r extends d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<RadioFrequencyResult>> f62036a = new f0<>();

    protected r(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: protected */
    public short e() {
        return com.tplink.libtpnetwork.mesh.global.r.f56506z5;
    }

    public LiveData<k<RadioFrequencyResult>> f() {
        return this.f62036a;
    }

    public z<RadioFrequencyResult> g() {
        return postRequestForGet(e(), null, RadioFrequencyResult.class, this.f62036a).N1();
    }
}
