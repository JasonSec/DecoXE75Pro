package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.feature.qos.dpi.adapter.ClientAccelerateAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ClientAccelerateAdapter$onBindViewHolder$2 extends Lambda implements a<String> {
    final /* synthetic */ Ref.ObjectRef<String> $adaValue;
    final /* synthetic */ ClientSampleModel $bean;
    final /* synthetic */ Context $context;
    final /* synthetic */ RecyclerView.a0 $viewHolder;
    final /* synthetic */ ClientAccelerateAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientAccelerateAdapter$onBindViewHolder$2(RecyclerView.a0 a0Var, Context context, ClientAccelerateAdapter clientAccelerateAdapter, ClientSampleModel clientSampleModel, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$viewHolder = a0Var;
        this.$context = context;
        this.this$0 = clientAccelerateAdapter;
        this.$bean = clientSampleModel;
        this.$adaValue = objectRef;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        if (((ClientAccelerateAdapter.ViewHolder) this.$viewHolder).S().f48613e.getVisibility() == 0) {
            String string = this.$context.getString(c.g.client_duration_remain);
            f0.o(string, "context.getString(R.string.client_duration_remain)");
            ClientAccelerateAdapter clientAccelerateAdapter = this.this$0;
            Context context = this.$context;
            f0.o(context, "context");
            str = g.t(new String[]{string, clientAccelerateAdapter.r(context, this.$bean.b0())}, Boolean.TRUE);
        } else {
            str = "";
        }
        String string2 = this.$context.getString(c.g.mp_qos_dpi_mac_address, new Object[]{u.k2(((ClientAccelerateAdapter.ViewHolder) this.$viewHolder).S().f48612d.getText().toString(), "-", "", false, 4, (Object) null)});
        f0.o(string2, "context.getString(R.stri…String().replace(\"-\",\"\"))");
        return g.u(new String[]{((ClientAccelerateAdapter.ViewHolder) this.$viewHolder).S().f48618j.getText().toString(), string2, (String) this.$adaValue.element, str}, (Boolean) null, 2, (Object) null);
    }
}
