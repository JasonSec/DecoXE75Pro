package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/TopoFamilyTimeRepository;", "Lcom/tplink/apps/data/parentalcontrols/athome/repository/a;", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "k", "Lio/reactivex/z;", "f", "Lcom/tplink/apps/data/parentalcontrols/athome/model/FamilyTime;", "l", "familyTime", "Lio/reactivex/a;", "n", "", "m", "Lcom/tplink/libtpnetwork/mesh/context/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "kotlin.jvm.PlatformType", "b", "Lkotlin/p;", "d", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "familyCareRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoFamilyTimeRepository implements com.tplink.apps.data.parentalcontrols.athome.repository.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f75351a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f75352b = r.a(new TopoFamilyTimeRepository$familyCareRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        public final List<? extends com.tplink.apps.data.parentalcontrols.athome.model.a> apply(List<OwnerBean> list) {
            List list2 = list;
            f0.o(list2, "it");
            Iterable<OwnerBean> iterable = list2;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (OwnerBean j10 : iterable) {
                com.tplink.apps.data.parentalcontrols.athome.model.a j11 = v1.j(j10);
                f0.m(j11);
                arrayList.add(j11);
            }
            return arrayList;
        }
    }

    @Inject
    public TopoFamilyTimeRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f75351a = cVar;
    }

    private final u0 d() {
        return (u0) this.f75352b.getValue();
    }

    /* access modifiers changed from: private */
    public static final FamilyTime e(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (FamilyTime) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List g(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    @NotNull
    public z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> f() {
        z<R> map = d().Z0().map(new x1(TopoFamilyTimeRepository$getOwnerProfileList$1.f75354a));
        f0.o(map, "familyCareRepository.own…em.asOwnerProfile()!! } }");
        return map;
    }

    @NotNull
    public LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> k() {
        LiveData<List<OwnerBean>> Y0 = d().Y0();
        f0.o(Y0, "familyCareRepository.ownerListData");
        LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> b10 = r0.b(Y0, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public z<FamilyTime> l() {
        z<R> map = d().I0().map(new y1(TopoFamilyTimeRepository$getFamilyTime$1.f75353a));
        f0.o(map, "familyCareRepository.fam…map { it.asFamilyTime() }");
        return map;
    }

    public boolean m() {
        if (this.f75351a.e4() || this.f75351a.d4()) {
            return false;
        }
        int J0 = d().J0();
        return (AviraFeatureLimitResult.isFeatureSupport(J0) && AviraFeatureLimitResult.isFeatureFreeVisible(J0) && !AviraFeatureLimitResult.isFeatureFree(J0)) || this.f75351a.M6();
    }

    @NotNull
    public io.reactivex.a n(@NotNull FamilyTime familyTime) {
        f0.p(familyTime, "familyTime");
        io.reactivex.a P2 = d().P2(z1.b(familyTime));
        f0.o(P2, "familyCareRepository.set…yTime.asFamilyTimeBean())");
        return P2;
    }
}
