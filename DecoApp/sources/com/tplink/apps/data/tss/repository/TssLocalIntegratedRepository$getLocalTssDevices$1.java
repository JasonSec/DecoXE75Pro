package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssReport;
import com.tplink.apps.data.tss.utils.TlvUtils;
import gm.l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a.\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0000 \u0005*\u0016\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0000\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "it", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TssLocalIntegratedRepository$getLocalTssDevices$1 extends Lambda implements l<List<String>, Map<String, List<TssDeviceBean>>> {
    final /* synthetic */ TssLocalIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssLocalIntegratedRepository$getLocalTssDevices$1(TssLocalIntegratedRepository tssLocalIntegratedRepository) {
        super(1);
        this.this$0 = tssLocalIntegratedRepository;
    }

    /* renamed from: a */
    public final Map<String, List<TssDeviceBean>> invoke(@NotNull List<String> list) {
        f0.p(list, "it");
        HashMap hashMap = new HashMap();
        List<TssReport> e10 = TlvUtils.f29430a.e(list);
        if (!e10.isEmpty()) {
            this.this$0.I(e10, hashMap);
        }
        return hashMap;
    }
}
