package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.c;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosActivity$subscribeViewModel$2 extends Lambda implements l<Map<String, ? extends CategoryAndAppBean>, d1> {
    final /* synthetic */ DpiQosActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosActivity$subscribeViewModel$2(DpiQosActivity dpiQosActivity) {
        super(1);
        this.this$0 = dpiQosActivity;
    }

    public final void a(Map<String, CategoryAndAppBean> map) {
        if (this.this$0.X == c.C0337c.fragment_blank) {
            this.this$0.r2();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
