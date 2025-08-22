package com.tplink.apps.feature.advanced.more.afc.view;

import android.view.MenuItem;
import com.tplink.apps.data.advanced.more.afc.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/advanced/more/afc/model/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/advanced/more/afc/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$subscribeToViewModel$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ AfcActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcActivity$subscribeToViewModel$1(AfcActivity afcActivity) {
        super(1);
        this.this$0 = afcActivity;
    }

    public final void a(b bVar) {
        if (bVar.g()) {
            AfcActivity afcActivity = this.this$0;
            f0.o(bVar, "it");
            afcActivity.g3(bVar);
        } else {
            this.this$0.e3(bVar.h());
        }
        this.this$0.Z2();
        MenuItem E2 = this.this$0.Y;
        if (E2 != null) {
            E2.setVisible(bVar.g() || bVar.h());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
