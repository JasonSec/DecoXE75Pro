package com.tplink.tpm5.component.more.dmz.repository;

import androidx.lifecycle.LiveData;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.dmz.repository.bo.DMZSetting;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import w5.b;
import x5.a;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b/\u00100J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0003H\u0002J\f\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002J\f\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\rH\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\rH\u0016J\u0014\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016R\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR#\u0010&\u001a\n \"*\u0004\u0018\u00010!0!8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R#\u0010*\u001a\n \"*\u0004\u0018\u00010'0'8BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010#\u001a\u0004\b(\u0010)R#\u0010.\u001a\n \"*\u0004\u0018\u00010+0+8BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/tpm5/component/more/dmz/repository/TopoDmzSettingRepository;", "Lx5/a;", "Lcom/tplink/tpm5/component/more/dmz/repository/bo/DMZSetting;", "Lw5/b;", "B", "A", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "Lw5/a;", "z", "Lcom/tplink/tpm5/component/more/lan/repository/bo/results/LanIPResult;", "Lw5/c;", "C", "e", "Lio/reactivex/z;", "h", "info", "Lio/reactivex/a;", "i", "l", "", "b", "Landroidx/lifecycle/LiveData;", "c", "", "a", "m", "d", "f", "j", "p", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/dmz/repository/e;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "F", "()Lcom/tplink/tpm5/component/more/dmz/repository/e;", "dmzRepository", "Lcom/tplink/tpm5/component/more/lan/repository/i;", "H", "()Lcom/tplink/tpm5/component/more/lan/repository/i;", "lanRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "D", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoDmzSettingRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f62524a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f62525b = r.a(new TopoDmzSettingRepository$dmzRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f62526c = r.a(new TopoDmzSettingRepository$lanRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f62527d = r.a(new TopoDmzSettingRepository$clientRepository$2(this));

    @Inject
    public TopoDmzSettingRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f62524a = cVar;
    }

    private final DMZSetting A(b bVar) {
        return new DMZSetting(bVar.g(), bVar.h());
    }

    /* access modifiers changed from: private */
    public final b B(DMZSetting dMZSetting) {
        return new b(dMZSetting.isEnable(), dMZSetting.getIp(), (String) null, (String) null, 12, (u) null);
    }

    /* access modifiers changed from: private */
    public final w5.c C(LanIPResult lanIPResult) {
        return new w5.c(vd.b.a(lanIPResult.getLanIPBean().getIp()), vd.b.a(lanIPResult.getLanIPBean().getMask()));
    }

    private final k0 D() {
        return (k0) this.f62527d.getValue();
    }

    /* access modifiers changed from: private */
    public static final b E(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (b) lVar.invoke(obj);
    }

    private final e F() {
        return (e) this.f62525b.getValue();
    }

    /* access modifiers changed from: private */
    public static final w5.c G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (w5.c) lVar.invoke(obj);
    }

    private final i H() {
        return (i) this.f62526c.getValue();
    }

    private final w5.a z(ClientBean clientBean) {
        String ip2 = clientBean.getIp();
        f0.o(ip2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        String name = clientBean.getName();
        f0.o(name, "name");
        String clientType = clientBean.getClientType();
        f0.o(clientType, "clientType");
        return new w5.a(ip2, name, clientType);
    }

    @NotNull
    public z<List<w5.a>> a() {
        List<ClientBean> u02 = D().u0();
        f0.o(u02, "clientRepository.clients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : u02) {
            if (!((ClientBean) next).isOnlyIPV6Client()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (ClientBean clientBean : arrayList) {
            f0.o(clientBean, "it");
            arrayList2.add(z(clientBean));
        }
        z<List<w5.a>> just = z.just(arrayList2);
        f0.o(just, "just(clientRepository.cl…map { it.asDmzClient() })");
        return just;
    }

    @NotNull
    public z<Boolean> b() {
        throw new NotImplementedError("An operation is not implemented: " + "Not yet implemented");
    }

    @NotNull
    public LiveData<Boolean> c() {
        throw new NotImplementedError("An operation is not implemented: " + "Not yet implemented");
    }

    public boolean d() {
        return this.f62524a.X6();
    }

    @NotNull
    public b e() {
        DMZSetting i10 = F().i();
        f0.o(i10, "dmzRepository.dmzSetting");
        return B(i10);
    }

    public boolean f() {
        return this.f62524a.P4();
    }

    @NotNull
    public z<b> h() {
        z<R> map = F().k().map(new g(new TopoDmzSettingRepository$getDMZSettingInfo$1(this)));
        f0.o(map, "override fun getDMZSetti…sDmzSettingInfo() }\n    }");
        return map;
    }

    @NotNull
    public io.reactivex.a i(@NotNull b bVar) {
        f0.p(bVar, "info");
        io.reactivex.a o10 = F().o(A(bVar));
        f0.o(o10, "dmzRepository.setDMZSett…Info(info.asDmzSetting())");
        return o10;
    }

    public boolean j() {
        return true;
    }

    @NotNull
    public z<w5.c> l() {
        z<R> map = H().o().map(new f(new TopoDmzSettingRepository$getLanIpInfo$1(this)));
        f0.o(map, "override fun getLanIpInf… it.asLanIPInfo() }\n    }");
        return map;
    }

    @NotNull
    public LiveData<List<w5.a>> m() {
        throw new NotImplementedError("An operation is not implemented: " + "Not yet implemented");
    }

    public boolean p() {
        return false;
    }
}
