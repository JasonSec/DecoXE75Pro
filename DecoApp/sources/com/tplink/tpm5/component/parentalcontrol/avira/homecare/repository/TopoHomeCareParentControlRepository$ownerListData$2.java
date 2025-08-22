package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import androidx.lifecycle.d0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import gm.a;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d0;", "", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;", "b", "()Landroidx/lifecycle/d0;"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$ownerListData$2 extends Lambda implements a<d0<List<? extends HomeCareOwnerBean>>> {
    final /* synthetic */ TopoHomeCareParentControlRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoHomeCareParentControlRepository$ownerListData$2(TopoHomeCareParentControlRepository topoHomeCareParentControlRepository) {
        super(0);
        this.this$0 = topoHomeCareParentControlRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    /* renamed from: b */
    public final d0<List<HomeCareOwnerBean>> invoke() {
        d0<List<HomeCareOwnerBean>> d0Var = new d0<>();
        TopoHomeCareParentControlRepository topoHomeCareParentControlRepository = this.this$0;
        d0Var.r(topoHomeCareParentControlRepository.f4().F0(), new b1(new TopoHomeCareParentControlRepository$ownerListData$2$1$1(d0Var, topoHomeCareParentControlRepository)));
        return d0Var;
    }
}
