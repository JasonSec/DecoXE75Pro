package com.tplink.apps.feature.ecomode.advanced.view.smart;

import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052>\u0010\u0004\u001a:\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001 \u0003*\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Pair;", "", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 7, 1})
final class EcoSmartSettingsFragment$subscribeToViewModel$1 extends Lambda implements l<Pair<? extends List<EcoModeDeviceItem>, ? extends List<EcoModeDeviceItem>>, d1> {
    final /* synthetic */ EcoSmartSettingsFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoSmartSettingsFragment$subscribeToViewModel$1(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
        super(1);
        this.this$0 = ecoSmartSettingsFragment;
    }

    public final void a(Pair<? extends List<EcoModeDeviceItem>, ? extends List<EcoModeDeviceItem>> pair) {
        EcoSmartSettingsFragment ecoSmartSettingsFragment = this.this$0;
        f0.o(pair, "it");
        ecoSmartSettingsFragment.N1(pair);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return d1.f92397a;
    }
}
