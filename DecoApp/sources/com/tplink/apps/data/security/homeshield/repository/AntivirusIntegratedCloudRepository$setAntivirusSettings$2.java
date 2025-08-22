package com.tplink.apps.data.security.homeshield.repository;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "success", "Lkotlin/d1;", "a", "(Z)V"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$setAntivirusSettings$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ boolean $intrusionPrevention;
    final /* synthetic */ boolean $iotPrevention;
    final /* synthetic */ boolean $webProtection;
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$setAntivirusSettings$2(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository, boolean z10, boolean z11, boolean z12) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
        this.$webProtection = z10;
        this.$intrusionPrevention = z11;
        this.$iotPrevention = z12;
    }

    public final void a(boolean z10) {
        if (z10) {
            AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository = this.this$0;
            antivirusIntegratedCloudRepository.G1(this.$webProtection, this.$intrusionPrevention, this.$iotPrevention, antivirusIntegratedCloudRepository.O1());
            this.this$0.J1().n(this.this$0.O1());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}
