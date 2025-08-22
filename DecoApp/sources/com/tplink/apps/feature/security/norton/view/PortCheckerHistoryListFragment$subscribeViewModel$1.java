package com.tplink.apps.feature.security.norton.view;

import android.view.MenuItem;
import com.tplink.apps.data.security.norton.model.g;
import com.tplink.apps.data.security.norton.model.h;
import com.tplink.apps.feature.security.norton.adapter.t;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/h;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/security/norton/model/h;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerHistoryListFragment$subscribeViewModel$1 extends Lambda implements l<h, d1> {
    final /* synthetic */ PortCheckerHistoryListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryListFragment$subscribeViewModel$1(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        super(1);
        this.this$0 = portCheckerHistoryListFragment;
    }

    public final void a(@Nullable h hVar) {
        ArrayList<g> d10;
        t x12;
        ArrayList<g> arrayList = null;
        ArrayList<g> d11 = hVar != null ? hVar.d() : null;
        boolean z10 = false;
        if (!(d11 == null || d11.isEmpty())) {
            if (!(hVar == null || (d10 = hVar.d()) == null || (x12 = this.this$0.f39816q) == null)) {
                x12.i(d10);
            }
            PortCheckerHistoryListFragment.z1(this.this$0).f51663b.setVisibility(8);
            PortCheckerHistoryListFragment.z1(this.this$0).f51664c.setVisibility(8);
            PortCheckerHistoryListFragment.z1(this.this$0).f51666e.setVisibility(0);
        } else {
            PortCheckerHistoryListFragment.z1(this.this$0).f51663b.setVisibility(8);
            PortCheckerHistoryListFragment.z1(this.this$0).f51664c.setVisibility(0);
            PortCheckerHistoryListFragment.z1(this.this$0).f51666e.setVisibility(8);
        }
        MenuItem y12 = this.this$0.f39815p;
        if (y12 != null) {
            if (hVar != null) {
                arrayList = hVar.d();
            }
            if (arrayList == null || arrayList.isEmpty()) {
                z10 = true;
            }
            y12.setEnabled(!z10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((h) obj);
        return d1.f92397a;
    }
}
