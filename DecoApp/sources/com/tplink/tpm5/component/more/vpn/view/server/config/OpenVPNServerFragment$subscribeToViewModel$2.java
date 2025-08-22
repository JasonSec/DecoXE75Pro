package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.app.Dialog;
import android.content.Context;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import gm.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class OpenVPNServerFragment$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ OpenVPNServerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    OpenVPNServerFragment$subscribeToViewModel$2(OpenVPNServerFragment openVPNServerFragment) {
        super(1);
        this.this$0 = openVPNServerFragment;
    }

    public final void a(@Nullable Boolean bool) {
        List<VPNServerBean> serverList;
        Object obj;
        if (bool == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.common_waiting), (CharSequence) null, (Integer) null, 8, (Object) null);
        } else if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.h2(Boolean.FALSE);
            VPNServerInfoBean f10 = this.this$0.C3().Y0().f();
            if (f10 != null && (serverList = f10.getServerList()) != null) {
                Iterator it2 = serverList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (f0.g(((VPNServerBean) obj).getType(), "openvpn")) {
                        break;
                    }
                }
                VPNServerBean vPNServerBean = (VPNServerBean) obj;
                if (vPNServerBean != null) {
                    this.this$0.V3(vPNServerBean);
                }
            }
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.f46261a.d();
            Dialog dialog = this.this$0.getDialog();
            String string = this.this$0.getString(R.string.common_save_failed);
            TPTopBar A4 = this.this$0.W0();
            nk.b.B(dialog, string, A4 != null ? A4.getMeasuredHeight() : 0);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
