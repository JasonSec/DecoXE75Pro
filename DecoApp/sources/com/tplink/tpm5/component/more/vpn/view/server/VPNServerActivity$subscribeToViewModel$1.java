package com.tplink.tpm5.component.more.vpn.view.server;

import android.widget.TextView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/ddns/repopsitory/bo/DDNSSettingBean;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class VPNServerActivity$subscribeToViewModel$1 extends Lambda implements l<k<DDNSSettingBean>, d1> {
    final /* synthetic */ VPNServerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerActivity$subscribeToViewModel$1(VPNServerActivity vPNServerActivity) {
        super(1);
        this.this$0 = vPNServerActivity;
    }

    public final void a(@Nullable k<DDNSSettingBean> kVar) {
        TextView textView;
        int i10;
        if (this.this$0.h3()) {
            textView = VPNServerActivity.y2(this.this$0).f82599h;
            i10 = 8;
        } else {
            textView = VPNServerActivity.y2(this.this$0).f82599h;
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
