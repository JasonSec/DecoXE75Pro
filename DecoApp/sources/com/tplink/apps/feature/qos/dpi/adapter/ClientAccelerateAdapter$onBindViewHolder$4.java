package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.qos.dpi.adapter.ClientAccelerateAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ClientAccelerateAdapter$onBindViewHolder$4 extends Lambda implements a<d1> {
    final /* synthetic */ ClientSampleModel $bean;
    final /* synthetic */ ClientAccelerateAdapter.ViewHolder $holder;
    final /* synthetic */ RecyclerView.a0 $viewHolder;
    final /* synthetic */ ClientAccelerateAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientAccelerateAdapter$onBindViewHolder$4(ClientAccelerateAdapter clientAccelerateAdapter, ClientSampleModel clientSampleModel, ClientAccelerateAdapter.ViewHolder viewHolder, RecyclerView.a0 a0Var) {
        super(0);
        this.this$0 = clientAccelerateAdapter;
        this.$bean = clientSampleModel;
        this.$holder = viewHolder;
        this.$viewHolder = a0Var;
    }

    public final void invoke() {
        this.this$0.f38267c.remove(this.$bean);
        this.this$0.f38266b.add(this.$bean);
        this.this$0.notifyItemRemoved(this.$holder.j());
        View.OnClickListener f10 = this.this$0.f38269e;
        if (f10 != null) {
            f10.onClick(((ClientAccelerateAdapter.ViewHolder) this.$viewHolder).S().f48610b);
        }
    }
}
