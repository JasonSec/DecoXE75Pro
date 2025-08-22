package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.nbu.bean.homecare.DurationResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/DurationResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/homecare/DurationResult;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$getProtectDuration$1 extends Lambda implements l<DurationResult, d1> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$getProtectDuration$1(TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(DurationResult durationResult) {
        this.this$0.I3().r0(durationResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DurationResult) obj);
        return d1.f92397a;
    }
}
