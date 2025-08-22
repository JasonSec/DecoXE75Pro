package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnServerResult;
import gm.l;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0006\u001a\n \u0002*\u0004\u0018\u00010\u00050\u00052(\u0010\u0004\u001a$\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVpnServerResult;", "kotlin.jvm.PlatformType", "", "serverList", "", "a", "(Ljava/util/List;)Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1})
final class MeshVPNClientRepository$getServerInfo$1 extends Lambda implements l<List<NordVpnServerResult>, Long> {

    /* renamed from: a  reason: collision with root package name */
    public static final MeshVPNClientRepository$getServerInfo$1 f69436a = new MeshVPNClientRepository$getServerInfo$1();

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(Integer.valueOf(((NordVpnServerResult) t10).getLoad()), Integer.valueOf(((NordVpnServerResult) t11).getLoad()));
        }
    }

    MeshVPNClientRepository$getServerInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final Long invoke(@NotNull List<NordVpnServerResult> list) {
        long j10;
        f0.p(list, "serverList");
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                y.n0(list, new a());
            }
            j10 = list.get(0).getId();
        } else {
            j10 = -1;
        }
        return Long.valueOf(j10);
    }
}
