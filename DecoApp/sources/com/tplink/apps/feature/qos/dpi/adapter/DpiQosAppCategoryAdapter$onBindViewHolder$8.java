package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosAppCategoryAdapter$onBindViewHolder$8 extends Lambda implements a<String> {
    final /* synthetic */ CategoryAndAppBean $bean;
    final /* synthetic */ e $holder;
    final /* synthetic */ int $selectedAppCount;
    final /* synthetic */ DpiQosAppCategoryAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosAppCategoryAdapter$onBindViewHolder$8(e eVar, DpiQosAppCategoryAdapter dpiQosAppCategoryAdapter, int i10, CategoryAndAppBean categoryAndAppBean) {
        super(0);
        this.$holder = eVar;
        this.this$0 = dpiQosAppCategoryAdapter;
        this.$selectedAppCount = i10;
        this.$bean = categoryAndAppBean;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        DpiQosAppCategoryAdapter dpiQosAppCategoryAdapter = this.this$0;
        Context context = this.$holder.T().getContext();
        f0.o(context, "holder.lineItem.context");
        return g.u(new String[]{this.$holder.T().getTitle().getText().toString(), dpiQosAppCategoryAdapter.j(context, this.$selectedAppCount, this.$bean.getAppList().size())}, (Boolean) null, 2, (Object) null);
    }
}
