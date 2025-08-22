package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import androidx.lifecycle.d0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import gm.a;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d0;", "", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "c", "()Landroidx/lifecycle/d0;"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$ownerListData$2 extends Lambda implements a<d0<List<? extends OwnerBean>>> {
    final /* synthetic */ TopoAtHomeRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAtHomeRepository$ownerListData$2(TopoAtHomeRepository topoAtHomeRepository) {
        super(0);
        this.this$0 = topoAtHomeRepository;
    }

    /* access modifiers changed from: private */
    public static final void d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    /* renamed from: c */
    public final d0<List<OwnerBean>> invoke() {
        d0<List<OwnerBean>> d0Var = new d0<>();
        TopoAtHomeRepository topoAtHomeRepository = this.this$0;
        d0Var.r(topoAtHomeRepository.A4().Y0(), new t1(new TopoAtHomeRepository$ownerListData$2$1$1(d0Var, topoAtHomeRepository)));
        d0Var.r(topoAtHomeRepository.u4().e(), new u1(new TopoAtHomeRepository$ownerListData$2$1$2(topoAtHomeRepository)));
        return d0Var;
    }
}
