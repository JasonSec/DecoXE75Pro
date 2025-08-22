package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosFrequentlyAppAdapter$onBindViewHolder$1 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ DpiQosFrequentlyAppAdapter.ViewHolder $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosFrequentlyAppAdapter$onBindViewHolder$1(Context context, DpiQosFrequentlyAppAdapter.ViewHolder viewHolder) {
        super(0);
        this.$context = context;
        this.$holder = viewHolder;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[2];
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.$context.getString(c.k.common_remove));
        sb2.append(' ');
        Object text = this.$holder.S().f48445d.getText();
        if (text == null) {
            text = "";
        }
        sb2.append(text);
        strArr[0] = sb2.toString();
        String string = this.$context.getString(c.g.mp_qos_dpi_added);
        f0.o(string, "context.getString(R.string.mp_qos_dpi_added)");
        strArr[1] = string;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
