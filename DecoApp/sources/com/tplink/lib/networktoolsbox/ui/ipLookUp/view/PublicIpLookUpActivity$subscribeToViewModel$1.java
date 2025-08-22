package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpActivity$subscribeToViewModel$1 extends Lambda implements l<String, d1> {
    final /* synthetic */ PublicIpLookUpActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpActivity$subscribeToViewModel$1(PublicIpLookUpActivity publicIpLookUpActivity) {
        super(1);
        this.this$0 = publicIpLookUpActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return d1.f92397a;
    }

    public final void invoke(String str) {
        f0.o(str, "it");
        List S4 = StringsKt__StringsKt.S4(str, new char[]{'.'}, false, 0, 6, (Object) null);
        PublicIpLookUpActivity.X2(this.this$0).f66594c.setText((CharSequence) S4.get(0));
        PublicIpLookUpActivity.X2(this.this$0).f66595d.setText((CharSequence) S4.get(1));
        PublicIpLookUpActivity.X2(this.this$0).f66596e.setText((CharSequence) S4.get(2));
        PublicIpLookUpActivity.X2(this.this$0).f66597f.setText((CharSequence) S4.get(3));
    }
}
