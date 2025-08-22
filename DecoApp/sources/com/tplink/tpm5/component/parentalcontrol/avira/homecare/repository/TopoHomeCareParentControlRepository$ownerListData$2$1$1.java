package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import androidx.lifecycle.d0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;", "kotlin.jvm.PlatformType", "", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$ownerListData$2$1$1 extends Lambda implements l<List<HomeCareOwnerBean>, d1> {
    final /* synthetic */ d0<List<HomeCareOwnerBean>> $this_apply;
    final /* synthetic */ TopoHomeCareParentControlRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoHomeCareParentControlRepository$ownerListData$2$1$1(d0<List<HomeCareOwnerBean>> d0Var, TopoHomeCareParentControlRepository topoHomeCareParentControlRepository) {
        super(1);
        this.$this_apply = d0Var;
        this.this$0 = topoHomeCareParentControlRepository;
    }

    public final void a(List<HomeCareOwnerBean> list) {
        Collection collection = list;
        this.$this_apply.n(new ArrayList(collection));
        this.this$0.a4(new ArrayList(collection));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
