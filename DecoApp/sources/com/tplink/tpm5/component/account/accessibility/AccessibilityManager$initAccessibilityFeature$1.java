package com.tplink.tpm5.component.account.accessibility;

import android.app.Application;
import com.tplink.tpm5.component.account.iac.g;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import p001if.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lif/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lif/a;)V"}, k = 3, mv = {1, 7, 1})
final class AccessibilityManager$initAccessibilityFeature$1 extends Lambda implements l<a, d1> {
    final /* synthetic */ Application $application;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccessibilityManager$initAccessibilityFeature$1(Application application) {
        super(1);
        this.$application = application;
    }

    public final void a(a aVar) {
        i7.a.f33205a.o(this.$application, aVar.f(), aVar.g());
        com.tplink.apps.feature.account.accessibility.utils.colorcontrast.a.f29835a.c(this.$application, aVar.h());
        g.B(aVar.f());
        g.u(aVar.h());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
