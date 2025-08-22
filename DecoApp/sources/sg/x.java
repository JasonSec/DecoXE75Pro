package sg;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuConfigurationBackupRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.configbackup.bean.AppConfigBackupBean;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupAutoResult;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupFileResult;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv4Params;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv6Params;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import rg.a;

public class x extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.configbackup.repository.h f68037e;

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f68038f;

    /* renamed from: g  reason: collision with root package name */
    private final j f68039g;

    /* renamed from: h  reason: collision with root package name */
    private final s f68040h;

    /* renamed from: i  reason: collision with root package name */
    private final NbuConfigurationBackupRepository f68041i;

    /* renamed from: j  reason: collision with root package name */
    private final m f68042j;

    /* renamed from: k  reason: collision with root package name */
    private final d0<Integer> f68043k;

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f68044l = new SingleLiveEvent<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f68045m = new SingleLiveEvent<>();

    /* renamed from: n  reason: collision with root package name */
    private final d0<ConfigBackupBean> f68046n;

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f68047o;

    public x(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<Integer> d0Var = new d0<>();
        this.f68043k = d0Var;
        d0<ConfigBackupBean> d0Var2 = new d0<>();
        this.f68046n = d0Var2;
        this.f68047o = new SingleLiveEvent<>();
        this.f68037e = (com.tplink.tpm5.component.more.configbackup.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.configbackup.repository.h.class);
        this.f68038f = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        this.f68040h = (s) t.a(this.f60585c, s.class);
        this.f68039g = (j) t.a(this.f60585c, j.class);
        NbuConfigurationBackupRepository nbuConfigurationBackupRepository = (NbuConfigurationBackupRepository) com.tplink.apps.network.cloud.c.a(this.f60392b, NbuConfigurationBackupRepository.class);
        this.f68041i = nbuConfigurationBackupRepository;
        this.f68042j = (m) t.a(this.f60585c, m.class);
        nbuConfigurationBackupRepository.B4();
        d0Var.r(nbuConfigurationBackupRepository.u4(), new n(this));
        d0Var2.r(nbuConfigurationBackupRepository.m4(), new o(this));
    }

    private void B(boolean z10) {
        List<z<?>> U = this.f68040h.U();
        U.add(this.f68038f.n0());
        if (this.f60585c.b8()) {
            U.add(this.f68038f.r0());
        }
        U.add(this.f68039g.t());
        z.mergeDelayError(U).doOnSubscribe(new e(this)).doOnError(new f(this)).doOnComplete(new g(this, z10)).subscribe();
    }

    private ConfigBackupBean C() {
        ConfigBackupBean configBackupBean = new ConfigBackupBean();
        configBackupBean.setGroupId(this.f60585c.x());
        configBackupBean.setNetworkName(this.f60585c.u().L());
        configBackupBean.setDeviceMac(this.f60585c.q());
        configBackupBean.setDeviceModel(this.f60585c.r());
        configBackupBean.setDeviceColor(this.f60585c.z0());
        configBackupBean.setOperationMode(this.f60585c.F0().getName());
        return configBackupBean;
    }

    private z<Boolean> D() {
        return z.zip(this.f68037e.m(), this.f68041i.V(), new p(this)).doOnNext(new q(this));
    }

    private byte[] E() {
        int parseInt = Integer.parseInt(a.f67969b, 16);
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(parseInt);
        return allocate.array();
    }

    private byte[] F() {
        byte[] bytes = this.f60585c.F0().getName().getBytes();
        ByteBuffer allocate = ByteBuffer.allocate(16);
        allocate.put(bytes);
        return allocate.array();
    }

    private void M() {
        this.f68041i.V().doOnNext(new t(this)).subscribe();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0066, code lost:
        if (r0 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0092, code lost:
        if (r0 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0099, code lost:
        if (r0 == null) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean N() {
        /*
            r6 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r6.f60585c
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r0.u()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean r1 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean
            r1.<init>()
            java.lang.String r2 = ""
            r1.setDeviceId(r2)
            android.app.Application r3 = r6.getApplication()
            r4 = 2131954724(0x7f130c24, float:1.9545955E38)
            java.lang.String r3 = r3.getString(r4)
            java.lang.String r4 = r0.u()
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.g(r4)
            if (r0 != 0) goto L_0x0026
            return r1
        L_0x0026:
            java.lang.String r4 = ld.b.H(r0)
            boolean r5 = r4.equals(r3)
            if (r5 == 0) goto L_0x005b
            java.lang.String r4 = r0.getDeviceModel()
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r4 = com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel.fromCloudModelOrDefault(r4)
            boolean r4 = r4.isOutdoor()
            java.lang.String r5 = ld.b.E(r0)
            java.lang.String r4 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.getNicknameFromMagicNickname(r4, r5)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x004e
            java.lang.String r2 = r0.getDeviceNickname()
        L_0x004e:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.CUSTOM
            java.lang.String r0 = r0.getName()
            r1.setNickname(r0)
            r1.setCustomNickname(r2)
            goto L_0x009c
        L_0x005b:
            boolean r0 = r6.T()
            r2 = 0
            if (r0 == 0) goto L_0x0071
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.fromString(r4)
            if (r0 != 0) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            java.lang.String r2 = r0.getName()
        L_0x006d:
            r1.setNickname(r2)
            goto L_0x009c
        L_0x0071:
            boolean r0 = r6.S()
            if (r0 != 0) goto L_0x0095
            java.lang.String r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.getCustomNicknameWithMagicIfNeed(r4)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L_0x008e
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.CUSTOM
            java.lang.String r2 = r2.getName()
            r1.setNickname(r2)
            r1.setCustomNickname(r0)
            goto L_0x009c
        L_0x008e:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.fromString(r4)
            if (r0 != 0) goto L_0x0069
            goto L_0x006d
        L_0x0095:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.fromString(r4)
            if (r0 != 0) goto L_0x0069
            goto L_0x006d
        L_0x009c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.x.N():com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean");
    }

    private void Q(String str, boolean z10) {
        ConfigBackupBean C = C();
        C.setGenerateFromDevice(a.f(str));
        this.f68041i.V().flatMap(new k(C, str)).doOnNext(new m(this, C, str, z10)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean U() throws Exception {
        return Boolean.valueOf(Boolean.TRUE.equals(this.f68041i.Y4().f()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V(Boolean bool) throws Exception {
        td.a.c("ConfigBackupViewModel -> autoBackupConfigImmediately -> cloudFetchDone: " + bool);
        return bool.booleanValue() ? D() : z.never();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(boolean z10, ConfigBackupFileResult configBackupFileResult) throws Exception {
        Q(configBackupFileResult.getConfigFile(), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        this.f68043k.n(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        this.f68043k.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        this.f68043k.n(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean b0(ConfigBackupAutoResult configBackupAutoResult, List list) throws Exception {
        ConfigBackupBean configBackupBean;
        boolean z10 = true;
        boolean z11 = configBackupAutoResult != null && configBackupAutoResult.isEnable();
        String x10 = this.f60585c.x();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                configBackupBean = null;
                break;
            }
            configBackupBean = (ConfigBackupBean) it2.next();
            if (Objects.equals(configBackupBean.getGroupId(), x10)) {
                break;
            }
        }
        if (configBackupBean == null) {
            return Boolean.valueOf(z11);
        }
        if (!z11 || System.currentTimeMillis() - configBackupBean.getBackupTime() <= 2592000000L) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(Boolean bool) throws Exception {
        boolean equals = Boolean.TRUE.equals(bool);
        td.a.c("ConfigBackupViewModel -> autoBackupConfigImmediately -> autoBackup: " + equals);
        if (equals) {
            A(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ConfigBackupBean configBackupBean = (ConfigBackupBean) it2.next();
            if (Objects.equals(this.f60585c.x(), configBackupBean.getGroupId())) {
                this.f68046n.n(configBackupBean);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Boolean bool) throws Exception {
        boolean equals = Boolean.TRUE.equals(bool);
        boolean z10 = true;
        boolean z11 = this.f68037e.n() != null && this.f68037e.n().isEnable();
        if (equals || z11) {
            A(false);
            if (!equals) {
                v0(true);
            }
        }
        SingleLiveEvent<Boolean> singleLiveEvent = this.f68044l;
        if (!equals && !z11) {
            z10 = false;
        }
        singleLiveEvent.n(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(Throwable th2) throws Exception {
        this.f68044l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 g0(ConfigBackupBean configBackupBean, String str, List list) throws Exception {
        ConfigBackupBean g10 = a.g(configBackupBean, list);
        return z.just(new Pair(Boolean.valueOf(a.e(g10, str)), Boolean.valueOf((g10 == null || g10.getConfigFileStatus() == 0) ? false : true)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(ConfigBackupBean configBackupBean, String str, boolean z10, Pair pair) throws Exception {
        this.f68041i.u(configBackupBean, str, ((Boolean) pair.first).booleanValue(), z10, ((Boolean) pair.second).booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Integer num) {
        if (num != null) {
            this.f68043k.n(num);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(ConfigBackupBean configBackupBean) {
        if (configBackupBean != null) {
            this.f68046n.n(configBackupBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(b bVar) throws Exception {
        this.f68045m.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Boolean bool) throws Exception {
        SingleLiveEvent<Boolean> singleLiveEvent = this.f68045m;
        Boolean bool2 = Boolean.TRUE;
        singleLiveEvent.n(bool2);
        if (bool2.equals(bool)) {
            A(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(Throwable th2) throws Exception {
        this.f68045m.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(b bVar) throws Exception {
        this.f68044l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(Boolean bool) throws Exception {
        Boolean bool2 = Boolean.TRUE;
        boolean equals = bool2.equals(bool);
        if (equals) {
            u0(bool2);
        }
        this.f68044l.n(Boolean.valueOf(equals));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        this.f68044l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(ConfigBackupBean configBackupBean, int i10, List list) throws Exception {
        Iterator it2 = list.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            ConfigBackupBean configBackupBean2 = (ConfigBackupBean) it2.next();
            if (Objects.equals(configBackupBean.getGroupId(), configBackupBean2.getGroupId())) {
                configBackupBean2.setConfigFileStatus(i10);
                z10 = true;
            }
        }
        if (z10) {
            this.f68041i.o1(rd.b.a().z(list));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: t0 */
    public void a0(boolean z10) {
        Boolean bool;
        WirelessMloBean i02;
        QsIspBean qsIspBean = null;
        IPv4InfoBean iPv4InfoBean = this.f68040h.E().f() == null ? null : (IPv4InfoBean) this.f68040h.E().f().c();
        IPv6InfoBean iPv6InfoBean = this.f68040h.J().f() == null ? null : (IPv6InfoBean) this.f68040h.J().f().c();
        AppConfigBackupBean appConfigBackupBean = new AppConfigBackupBean();
        WanIPv4Params wanIPv4Params = new WanIPv4Params();
        wanIPv4Params.setPv4WanBean(iPv4InfoBean == null ? null : iPv4InfoBean.getIPv4WanBean());
        appConfigBackupBean.setIpv4(wanIPv4Params);
        WanIPv6Params wanIPv6Params = new WanIPv6Params();
        wanIPv6Params.setEnableIPv6(iPv6InfoBean != null && iPv6InfoBean.isEnable());
        wanIPv6Params.setIPv6WanBean(iPv6InfoBean == null ? null : iPv6InfoBean.getIPv6WanBean());
        wanIPv6Params.setIPv6LanBean(iPv6InfoBean == null ? null : iPv6InfoBean.getIPv6LanBean());
        appConfigBackupBean.setIpv6(wanIPv6Params);
        appConfigBackupBean.setOperationMode(this.f60585c.F0());
        if (this.f68040h.a0() && this.f68040h.V() != null) {
            qsIspBean = this.f68040h.V().getIsp();
        }
        if (qsIspBean != null) {
            appConfigBackupBean.setIsp(qsIspBean);
        }
        QsWirelessBean qsWirelessBean = new QsWirelessBean();
        WirelessHostBean l02 = this.f68038f.l0(MeshWirelessRepository.f70962i);
        if (l02 != null) {
            qsWirelessBean.setSsid(l02.getSsid());
            qsWirelessBean.setPassword(l02.getPassword());
        }
        WirelessHostBean l03 = this.f68038f.l0("band6");
        if (l03 != null) {
            qsWirelessBean.setSsid6g(l03.getSsid());
            qsWirelessBean.setPassword6g(l03.getPassword());
        }
        if (this.f60585c.b8() && (i02 = this.f68038f.i0()) != null) {
            qsWirelessBean.setSsidMlo(i02.getSsid());
            qsWirelessBean.setPasswordMlo(i02.getPassword());
        }
        appConfigBackupBean.setWireless(qsWirelessBean);
        appConfigBackupBean.setEnableAutoBackup(Boolean.valueOf(this.f68037e.n() != null && this.f68037e.n().isEnable()));
        if (this.f60585c.v8()) {
            bool = Boolean.valueOf((this.f68042j.t().f() == null || this.f68042j.t().f().c() == null || !Boolean.TRUE.equals(((AutoUpdateBean) this.f68042j.t().f().c()).getEnableAutoUpdate())) ? false : true);
        } else {
            bool = Boolean.FALSE;
        }
        appConfigBackupBean.setEnableAutoUpdate(bool);
        appConfigBackupBean.setReCount(this.f60585c.s0() - 1);
        appConfigBackupBean.setNickNameBean(N());
        Q(xd.a.f(a.a(E(), F(), rd.b.a().z(appConfigBackupBean).getBytes())), z10);
    }

    public void A(boolean z10) {
        if (R()) {
            this.f68037e.p().doOnNext(new r(this, z10)).doOnError(new s(this)).subscribe();
        } else {
            B(z10);
        }
    }

    public void G() {
        this.f68037e.m().subscribe();
        M();
    }

    public LiveData<Boolean> H() {
        return this.f68044l;
    }

    public LiveData<Boolean> I() {
        return this.f68045m;
    }

    public LiveData<Integer> J() {
        return this.f68043k;
    }

    public LiveData<k<ConfigBackupAutoResult>> K() {
        return this.f68037e.o();
    }

    public LiveData<ConfigBackupBean> L() {
        return this.f68046n;
    }

    public LiveData<Boolean> O() {
        return this.f68047o;
    }

    public void P() {
        this.f68037e.q().doOnNext(new a(this)).doOnError(new l(this)).subscribe();
    }

    public boolean R() {
        return this.f60585c.r2();
    }

    public boolean S() {
        return this.f60585c.c3();
    }

    public boolean T() {
        return this.f60585c.W5();
    }

    public void r0(boolean z10) {
        this.f68047o.n(Boolean.valueOf(z10));
    }

    public void s0() {
        this.f68043k.n(null);
    }

    public void u0(Boolean bool) {
        if (bool.booleanValue()) {
            v0(true);
        }
        this.f68037e.B(bool.booleanValue()).N0(io.reactivex.schedulers.b.d()).R(new h(this)).L0(new i(this, bool), new j(this));
    }

    public void v0(boolean z10) {
        this.f68037e.D(z10);
    }

    public void w0(boolean z10) {
        if (!z10) {
            v0(true);
            u0(Boolean.FALSE);
            return;
        }
        this.f68037e.q().doOnSubscribe(new b(this)).doOnNext(new c(this)).doOnError(new d(this)).subscribe();
    }

    public void x0(ConfigBackupBean configBackupBean, int i10) {
        this.f68041i.V().doOnNext(new w(this, configBackupBean, i10)).subscribe();
    }

    public void z() {
        z.fromCallable(new u(this)).flatMap(new v(this)).subscribe();
    }
}
