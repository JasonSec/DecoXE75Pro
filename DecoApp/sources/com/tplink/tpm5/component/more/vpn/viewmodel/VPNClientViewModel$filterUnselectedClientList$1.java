package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.bean.a;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/a;", "c1", "c2", "", "a", "(Lcom/tplink/tpm5/component/more/vpn/bean/a;Lcom/tplink/tpm5/component/more/vpn/bean/a;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class VPNClientViewModel$filterUnselectedClientList$1 extends Lambda implements p<a, a, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final VPNClientViewModel$filterUnselectedClientList$1 f70133a = new VPNClientViewModel$filterUnselectedClientList$1();

    VPNClientViewModel$filterUnselectedClientList$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final Integer invoke(@NotNull a aVar, @NotNull a aVar2) {
        f0.p(aVar, "c1");
        f0.p(aVar2, "c2");
        return Integer.valueOf(aVar.compareTo(aVar2));
    }
}
