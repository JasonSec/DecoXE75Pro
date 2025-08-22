package com.tplink.tpm5.component.more.lan.repository;

import com.tplink.apps.data.lan.ip.dhcp.model.b;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import gm.l;
import io.reactivex.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import p5.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u001d\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188BX\u0002¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/tpm5/component/more/lan/repository/TopoDHCPServerRepository;", "Lp5/a;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "l", "dhcpBean", "", "B", "", "c", "Lcom/tplink/apps/data/lan/ip/dhcp/model/b;", "a", "u", "C", "m", "z", "q", "e", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "b", "Z", "mLeaseTimeSupport", "Lcom/tplink/tpm5/component/more/lan/repository/i;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "J", "()Lcom/tplink/tpm5/component/more/lan/repository/i;", "lanRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoDHCPServerRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f63577a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f63578b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f63579c = r.a(new TopoDHCPServerRepository$lanRepository$2(this));

    @Inject
    public TopoDHCPServerRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f63577a = cVar;
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.lan.ip.dhcp.model.a I(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.lan.ip.dhcp.model.a) lVar.invoke(obj);
    }

    private final i J() {
        return (i) this.f63579c.getValue();
    }

    /* access modifiers changed from: private */
    public static final b K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (b) lVar.invoke(obj);
    }

    @NotNull
    public z<Integer> B(@NotNull com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        f0.p(aVar, "dhcpBean");
        z<Integer> onErrorReturnItem = J().B(new DHCPServerBean(aVar.u(), aVar.y(), aVar.t(), aVar.p(), aVar.q(), aVar.w())).o(z.just(0)).onErrorReturnItem(-1);
        f0.o(onErrorReturnItem, "lanRepository.setDHCPSer…0)).onErrorReturnItem(-1)");
        return onErrorReturnItem;
    }

    public boolean C() {
        return false;
    }

    @NotNull
    public z<b> a() {
        z<R> map = J().o().map(new j(TopoDHCPServerRepository$lanIpGet$1.f63581a));
        f0.o(map, "lanRepository.lanIP.map …lanIPBean.mask)\n        }");
        return map;
    }

    public boolean c() {
        return false;
    }

    public boolean e() {
        return this.f63577a.P();
    }

    @NotNull
    public z<com.tplink.apps.data.lan.ip.dhcp.model.a> l() {
        z<R> map = J().n().doOnNext(new k(new TopoDHCPServerRepository$dhcpConfigGet$1(this))).map(new l(TopoDHCPServerRepository$dhcpConfigGet$2.f63580a));
        f0.o(map, "override fun dhcpConfigG…        )\n        }\n    }");
        return map;
    }

    public boolean m() {
        return false;
    }

    public int q() {
        return 1440;
    }

    public boolean u() {
        return false;
    }

    public boolean z() {
        return this.f63577a.a3();
    }
}
