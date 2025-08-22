package com.tplink.apps.data.security.homeshield.repository;

import androidx.lifecycle.f0;
import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.f;
import com.tplink.nbu.bean.homecare.MaliciousContentResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$2 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getMoreMaliciousContentInfo$2(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        f0<e> a22 = this.this$0.a2();
        MaliciousContentResult k12 = this.this$0.f29109k;
        a22.n(k12 != null ? f.b(k12) : null);
    }
}
