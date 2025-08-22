package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSyncConfigParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSyncConfigResult;
import ol.o;

public final /* synthetic */ class r implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f78641a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f78642b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ QsSyncConfigParams f78643c;

    public /* synthetic */ r(v vVar, long j10, QsSyncConfigParams qsSyncConfigParams) {
        this.f78641a = vVar;
        this.f78642b = j10;
        this.f78643c = qsSyncConfigParams;
    }

    public final Object apply(Object obj) {
        return this.f78641a.o0(this.f78642b, this.f78643c, (QsSyncConfigResult) obj);
    }
}
