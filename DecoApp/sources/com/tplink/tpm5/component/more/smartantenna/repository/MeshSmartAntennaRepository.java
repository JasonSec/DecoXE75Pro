package com.tplink.tpm5.component.more.smartantenna.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import gm.l;
import io.reactivex.z;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import ol.g;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0004J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/tplink/tpm5/component/more/smartantenna/repository/MeshSmartAntennaRepository;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "", "getModuleTag", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/smartantenna/repository/bo/CoverageTypeBean;", "j", "Lio/reactivex/z;", "k", "type", "Lio/reactivex/a;", "m", "a", "Lcom/tplink/tpm5/component/more/smartantenna/repository/bo/CoverageTypeBean;", "smartAntennaInfo", "Landroidx/lifecycle/f0;", "b", "Landroidx/lifecycle/f0;", "smartAntennaData", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshSmartAntennaRepository extends d {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f64911c = new a((u) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f64912d = "SmartAntenna";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f64913e = "smartAntennaInfo";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoverageTypeBean f64914a = new CoverageTypeBean("auto");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f0<k<CoverageTypeBean>> f64915b = new f0<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/smartantenna/repository/MeshSmartAntennaRepository$a;", "", "", "EXTRA_TAG_SMART_ANTENNA", "Ljava/lang/String;", "MODULE_TAG", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeshSmartAntennaRepository(@NotNull c cVar) {
        super(cVar);
        kotlin.jvm.internal.f0.p(cVar, "meshNetworkContext");
    }

    /* access modifiers changed from: private */
    public static final CoverageTypeBean l(MeshSmartAntennaRepository meshSmartAntennaRepository, CoverageTypeBean coverageTypeBean) {
        kotlin.jvm.internal.f0.p(meshSmartAntennaRepository, "this$0");
        kotlin.jvm.internal.f0.p(coverageTypeBean, "it");
        meshSmartAntennaRepository.f64914a.setCoverageType(coverageTypeBean.getCoverageType());
        return meshSmartAntennaRepository.f64914a;
    }

    /* access modifiers changed from: private */
    public static final CoverageTypeBean n(MeshSmartAntennaRepository meshSmartAntennaRepository, String str, Boolean bool) {
        kotlin.jvm.internal.f0.p(meshSmartAntennaRepository, "this$0");
        kotlin.jvm.internal.f0.p(str, "$type");
        kotlin.jvm.internal.f0.p(bool, "it");
        meshSmartAntennaRepository.f64914a.setCoverageType(str);
        return meshSmartAntennaRepository.f64914a;
    }

    /* access modifiers changed from: private */
    public static final CoverageTypeBean o(MeshSmartAntennaRepository meshSmartAntennaRepository, Throwable th2) {
        kotlin.jvm.internal.f0.p(meshSmartAntennaRepository, "this$0");
        kotlin.jvm.internal.f0.p(th2, "it");
        return meshSmartAntennaRepository.f64914a;
    }

    /* access modifiers changed from: private */
    public static final void p(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String getModuleTag() {
        return f64912d;
    }

    @NotNull
    public final LiveData<k<CoverageTypeBean>> j() {
        return this.f64915b;
    }

    @NotNull
    public final z<CoverageTypeBean> k() {
        z<R> N1 = postRequestForGet(r.f56331j7, null, CoverageTypeBean.class, new d(this), (g<Throwable>) null, f64913e, this.f64915b).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    @NotNull
    public final io.reactivex.a m(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "type");
        io.reactivex.a t02 = postRequestForSet(r.f56343k7, new CoverageTypeBean(str), Boolean.class, CoverageTypeBean.class, Boolean.TRUE, (Callable) null, new a(this, str), new b(this), f64913e, this.f64915b).U(new c(new MeshSmartAntennaRepository$setSmartAntenna$3(this, str))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun setSmartAntenna(@Cov…  }.ignoreElement()\n    }");
        return t02;
    }
}
