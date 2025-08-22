package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.utils.TlvUtils;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.DeviceTssLocalParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceTssListResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceTssLocalResult;
import gm.l;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002J\u0014\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¨\u0006\u0010"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/MeshTssRepository;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "Lio/reactivex/z;", "", "Lcom/tplink/tpm5/component/quicksetup/repository/bo/DeviceTssBean;", "f", "Lcom/tplink/tpm5/component/quicksetup/repository/bo/result/DeviceTssLocalResult;", "h", "Lcom/tplink/apps/data/tss/model/TssResponse;", "tssResponse", "Lio/reactivex/a;", "i", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshTssRepository extends d {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeshTssRepository(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "meshNetworkContext");
    }

    /* access modifiers changed from: private */
    public static final List g(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    @NotNull
    public final z<List<DeviceTssBean>> f() {
        z<R> N1 = postRequestForGet(r.T7, null, DeviceTssListResult.class).x0(new a(MeshTssRepository$getDecoTssResult$1.f79388a)).N1();
        f0.o(N1, "postRequestForGet(\n     …\n        }.toObservable()");
        return N1;
    }

    @NotNull
    public final z<DeviceTssLocalResult> h() {
        z<R> N1 = postRequestForGet(r.U9, null, DeviceTssLocalResult.class).N1();
        f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    @NotNull
    public final a i(@NotNull List<TssResponse> list) {
        f0.p(list, "tssResponse");
        a t02 = postRequestForSet(r.V9, new DeviceTssLocalParams(TlvUtils.f29430a.b(list)), DeviceTssLocalResult.class).t0();
        f0.o(t02, "postRequestForSet(\n     …        ).ignoreElement()");
        return t02;
    }
}
