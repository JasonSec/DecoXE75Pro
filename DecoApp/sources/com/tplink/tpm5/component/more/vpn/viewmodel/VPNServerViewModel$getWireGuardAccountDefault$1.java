package com.tplink.tpm5.component.more.vpn.viewmodel;

import androidx.lifecycle.f0;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VPNServerViewModel$getWireGuardAccountDefault$1 extends FunctionReferenceImpl implements l<AccountBean, d1> {
    VPNServerViewModel$getWireGuardAccountDefault$1(Object obj) {
        super(1, obj, f0.class, "postValue", "postValue(Ljava/lang/Object;)V", 0);
    }

    public final void i(@Nullable AccountBean accountBean) {
        ((f0) this.receiver).n(accountBean);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((AccountBean) obj);
        return d1.f92397a;
    }
}
