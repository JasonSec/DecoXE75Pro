package com.tplink.apps.feature.voip.view;

import com.tplink.apps.data.internet.wan.model.e;
import gm.l;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/e;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/internet/wan/model/e;)V"}, k = 3, mv = {1, 7, 1})
final class VoIPConnectionInfoActivity$subscribeViewModel$1 extends Lambda implements l<e, d1> {
    final /* synthetic */ VoIPConnectionInfoActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VoIPConnectionInfoActivity$subscribeViewModel$1(VoIPConnectionInfoActivity voIPConnectionInfoActivity) {
        super(1);
        this.this$0 = voIPConnectionInfoActivity;
    }

    public final void a(e eVar) {
        VoIPConnectionInfoActivity voIPConnectionInfoActivity = this.this$0;
        List<String> list = null;
        Collection k10 = eVar != null ? eVar.k() : null;
        boolean z10 = false;
        boolean z11 = !(k10 == null || k10.isEmpty());
        if (eVar != null) {
            list = eVar.l();
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            z10 = true;
        }
        voIPConnectionInfoActivity.t2(z11, !z10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((e) obj);
        return d1.f92397a;
    }
}
