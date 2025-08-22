package com.tplink.apps.feature.telephony.scaffold.view;

import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import s6.b;
import t9.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002 \u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "Ls6/b;", "kotlin.jvm.PlatformType", "tipMap", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class TelephonyActivity$subscribeToViewModel$2 extends Lambda implements l<Map<TelephonyFeatureCategory, ? extends b>, d1> {
    final /* synthetic */ TelephonyActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TelephonyActivity$subscribeToViewModel$2(TelephonyActivity telephonyActivity) {
        super(1);
        this.this$0 = telephonyActivity;
    }

    public final void a(Map<TelephonyFeatureCategory, b> map) {
        a n22 = this.this$0.p2();
        f0.o(map, "tipMap");
        n22.j(map);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
