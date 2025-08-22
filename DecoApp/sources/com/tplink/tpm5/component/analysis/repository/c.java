package com.tplink.tpm5.component.analysis.repository;

import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.analysis.repository.bo.params.DataAnalysisSetParams;
import com.tplink.tpm5.component.analysis.repository.bo.result.DataAnalysisListResult;
import com.tplink.tpm5.component.analysis.repository.bo.result.DataAnalysisResult;
import com.tplink.tpm5.component.analysis.repository.bo.result.DeviceResourceAnalysisListResult;
import com.tplink.tpm5.component.analysis.repository.bo.result.DeviceResourceAnalysisResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;

public class c extends d {
    protected c(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(cVar);
    }

    public a e(boolean z10) {
        return postRequestForSet(r.f56308h8, new DataAnalysisSetParams(Boolean.valueOf(z10)), Boolean.class).t0();
    }

    public z<DataAnalysisSetParams> f() {
        return postRequestForGet(r.f56320i8, null, DataAnalysisSetParams.class).N1();
    }

    public z<List<DeviceResourceAnalysisResult>> g() {
        return postRequestForGet(r.B5, null, DeviceResourceAnalysisListResult.class).x0(new b()).N1();
    }

    public boolean h() {
        return this.mAppDataStoreDAO.u();
    }

    public z<List<DataAnalysisResult>> i() {
        return postRequestForGet(r.H2, null, DataAnalysisListResult.class).x0(new a()).N1();
    }

    public void j(boolean z10) {
        this.mAppDataStoreDAO.X0(z10);
    }
}
