package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosAppCategoryAdapter$onBindViewHolder$7 extends Lambda implements a<String> {
    final /* synthetic */ e $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosAppCategoryAdapter$onBindViewHolder$7(e eVar) {
        super(0);
        this.$holder = eVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.T().getContext().getString(c.g.mp_qos_dpi_no_app_selected);
        f0.o(string, "holder.lineItem.context.…_qos_dpi_no_app_selected)");
        return g.u(new String[]{this.$holder.T().getTitle().getText().toString(), string}, (Boolean) null, 2, (Object) null);
    }
}
