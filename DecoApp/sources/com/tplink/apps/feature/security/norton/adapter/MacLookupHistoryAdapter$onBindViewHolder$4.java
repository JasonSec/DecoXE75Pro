package com.tplink.apps.feature.security.norton.adapter;

import android.view.View;
import com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MacLookupHistoryAdapter$onBindViewHolder$4 extends Lambda implements a<d1> {
    final /* synthetic */ p8.a $item;
    final /* synthetic */ MacLookupHistoryAdapter.e $viewHolder;
    final /* synthetic */ MacLookupHistoryAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryAdapter$onBindViewHolder$4(MacLookupHistoryAdapter macLookupHistoryAdapter, MacLookupHistoryAdapter.e eVar, p8.a aVar) {
        super(0);
        this.this$0 = macLookupHistoryAdapter;
        this.$viewHolder = eVar;
        this.$item = aVar;
    }

    public final void invoke() {
        MacLookupHistoryAdapter.c l10 = this.this$0.f39618d;
        if (l10 != null) {
            View view = this.$viewHolder.f13134a;
            f0.o(view, "viewHolder.itemView");
            l10.b(view, this.$item.g());
        }
    }
}
