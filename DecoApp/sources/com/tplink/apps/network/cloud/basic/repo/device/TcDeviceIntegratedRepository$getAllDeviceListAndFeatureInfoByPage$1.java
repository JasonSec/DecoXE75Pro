package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\n\u001ar\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007 \t*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u00060\u0006 \t*8\u00122\b\u0001\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007 \t*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00052\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Pair;", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "", "firstPageDeviceData", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "kotlin.jvm.PlatformType", "d", "(Lkotlin/Pair;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1 extends Lambda implements l<Pair<? extends List<TCGenericDevice>, ? extends Integer>, e0<? extends k<Map<String, ? extends TCGenericDevice>>>> {
    final /* synthetic */ DeviceListPageParams $params;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, DeviceListPageParams deviceListPageParams) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$params = deviceListPageParams;
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k g(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k h(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* renamed from: d */
    public final e0<? extends k<Map<String, TCGenericDevice>>> invoke(@NotNull Pair<? extends List<TCGenericDevice>, Integer> pair) {
        f0.p(pair, "firstPageDeviceData");
        this.this$0.f43753h = pair.getSecond().intValue();
        int size = ((List) pair.getFirst()).size();
        int h32 = this.this$0.f43753h;
        if (h32 <= size) {
            this.this$0.g4().clear();
            this.this$0.g4().addAll((Collection) pair.getFirst());
            k.a aVar = k.f29754e;
            Iterable iterable = (Iterable) pair.getFirst();
            LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(iterable, 10)), 16));
            for (Object next : iterable) {
                linkedHashMap.put(((TCGenericDevice) next).getDeviceIdMd5(), next);
            }
            return z.just(aVar.g(linkedHashMap));
        }
        z doOnNext = this.this$0.N3(this.$params, size, h32).doOnNext(new c0(new TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1$allDeviceObservable$1(this.this$0, pair)));
        if (this.this$0.f43753h > TcDeviceIntegratedRepository.f43743i.e()) {
            z map = doOnNext.map(new d0(AnonymousClass2.f43756a));
            k.a aVar2 = k.f29754e;
            Iterable iterable2 = (Iterable) pair.getFirst();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(u.u(t0.j(v.Z(iterable2, 10)), 16));
            for (Object next2 : iterable2) {
                linkedHashMap2.put(((TCGenericDevice) next2).getDeviceIdMd5(), next2);
            }
            return map.startWith(aVar2.e(linkedHashMap2));
        }
        final TcDeviceIntegratedRepository tcDeviceIntegratedRepository = this.this$0;
        return doOnNext.map(new e0(new l<List<TCGenericDevice>, k<Map<String, ? extends TCGenericDevice>>>() {
            /* renamed from: a */
            public final k<Map<String, TCGenericDevice>> invoke(@NotNull List<TCGenericDevice> list) {
                f0.p(list, "it");
                k.a aVar = k.f29754e;
                Iterable g42 = tcDeviceIntegratedRepository.g4();
                LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(g42, 10)), 16));
                for (Object next : g42) {
                    linkedHashMap.put(((TCGenericDevice) next).getDeviceIdMd5(), next);
                }
                return aVar.g(linkedHashMap);
            }
        }));
    }
}
