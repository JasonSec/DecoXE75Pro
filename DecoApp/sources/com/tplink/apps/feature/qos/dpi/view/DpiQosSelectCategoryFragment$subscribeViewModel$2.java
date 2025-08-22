package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosSelectCategoryFragment$subscribeViewModel$2 extends Lambda implements l<Map<String, ? extends CategoryAndAppBean>, d1> {
    final /* synthetic */ DpiQosSelectCategoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSelectCategoryFragment$subscribeViewModel$2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment) {
        super(1);
        this.this$0 = dpiQosSelectCategoryFragment;
    }

    public final void a(Map<String, CategoryAndAppBean> map) {
        List<String> list;
        List<String> list2;
        DpiQosAppViewModel M1 = this.this$0.Z1();
        c w10 = this.this$0.c2().w();
        String str = "";
        List<String> list3 = null;
        if (w10 == null || (list = w10.v()) == null) {
            DpiQosAppViewModel M12 = this.this$0.Z1();
            c w11 = this.this$0.c2().w();
            String x10 = w11 != null ? w11.x() : null;
            if (x10 == null) {
                x10 = str;
            }
            c k10 = M12.k(x10);
            list = k10 != null ? k10.v() : null;
            if (list == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
        }
        c w12 = this.this$0.c2().w();
        if (w12 == null || (list2 = w12.u()) == null) {
            DpiQosAppViewModel M13 = this.this$0.Z1();
            c w13 = this.this$0.c2().w();
            String x11 = w13 != null ? w13.x() : null;
            if (x11 != null) {
                str = x11;
            }
            c k11 = M13.k(str);
            if (k11 != null) {
                list3 = k11.u();
            }
            list2 = list3 == null ? CollectionsKt__CollectionsKt.F() : list3;
        }
        List<CategoryAndAppBean> C = M1.C(list, list2, CollectionsKt___CollectionsKt.l5(new ArrayList(map.values())));
        this.this$0.a2().s(C, this.this$0.Z1().Q(), this.this$0.Z1().P());
        this.this$0.o2();
        this.this$0.U1();
        this.this$0.e2();
        this.this$0.m2(C.isEmpty());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
