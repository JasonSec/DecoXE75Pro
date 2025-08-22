package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import yf.a;
import yf.b;
import yf.e;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u000622\u0010\u0005\u001a.\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002 \u0004*\u0016\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/Map;)V"}, k = 3, mv = {1, 7, 1})
final class TssAccountRepository$getIotTssV1Result$1 extends Lambda implements l<Map<String, List<TssDeviceBean>>, d1> {
    final /* synthetic */ TssAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssAccountRepository$getIotTssV1Result$1(TssAccountRepository tssAccountRepository) {
        super(1);
        this.this$0 = tssAccountRepository;
    }

    public final void a(Map<String, List<TssDeviceBean>> map) {
        if (this.this$0.T2()) {
            ArrayList arrayList = new ArrayList();
            this.this$0.D2(arrayList, map.get("Tapo"));
            if (!arrayList.isEmpty()) {
                b.m().n(new a(e.D, arrayList), e.f68377f0);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Map) obj);
        return d1.f92397a;
    }
}
