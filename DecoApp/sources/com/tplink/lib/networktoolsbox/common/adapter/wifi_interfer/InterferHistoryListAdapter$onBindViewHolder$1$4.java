package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import com.tplink.base.util.c0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class InterferHistoryListAdapter$onBindViewHolder$1$4 extends Lambda implements a<String> {
    final /* synthetic */ TPTwoLineItemView $it;
    final /* synthetic */ ApTestResult $result;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InterferHistoryListAdapter$onBindViewHolder$1$4(TPTwoLineItemView tPTwoLineItemView, ApTestResult apTestResult) {
        super(0);
        this.$it = tPTwoLineItemView;
        this.$result = apTestResult;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String g10 = c0.g(this.$result.getTime());
        f0.o(g10, "longToCompleteTimeUtil(result.time)");
        String string = this.$it.getContext().getString(c.r.tools_wifi_interfer_ada_interference, new Object[]{this.$it.getTag().getText().toString()});
        f0.o(string, "it.context.getString(R.s…, it.tag.text.toString())");
        return g.u(new String[]{this.$it.getTitle().getText().toString(), g10, string}, (Boolean) null, 2, (Object) null);
    }
}
