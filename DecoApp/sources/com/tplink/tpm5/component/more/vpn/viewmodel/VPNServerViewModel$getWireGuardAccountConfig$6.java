package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.base.lib.b;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class VPNServerViewModel$getWireGuardAccountConfig$6 extends FunctionReferenceImpl implements l<WireGuardAccountConfigResult, d1> {
    VPNServerViewModel$getWireGuardAccountConfig$6(Object obj) {
        super(1, obj, b.class, "postValue", "postValue(Ljava/lang/Object;)V", 0);
    }

    public final void i(@Nullable WireGuardAccountConfigResult wireGuardAccountConfigResult) {
        ((b) this.receiver).n(wireGuardAccountConfigResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((WireGuardAccountConfigResult) obj);
        return d1.f92397a;
    }
}
