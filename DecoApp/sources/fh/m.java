package fh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.g;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingServiceType;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class m extends h {

    /* renamed from: l  reason: collision with root package name */
    public static final int f66126l = -1001;

    /* renamed from: m  reason: collision with root package name */
    public static final int f66127m = -1002;

    /* renamed from: n  reason: collision with root package name */
    public static final int f66128n = -1003;

    /* renamed from: e  reason: collision with root package name */
    private final g f66129e = ((g) t.a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f66130f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, Integer> f66131g = new LinkedHashMap();

    /* renamed from: h  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, Integer> f66132h = new LinkedHashMap();

    /* renamed from: i  reason: collision with root package name */
    private final Map<Integer, EnumTMPPortForwardingProtocol> f66133i = new LinkedHashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map<EnumTMPPortForwardingServiceType, Integer> f66134j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f66135k = new SingleLiveEvent<>();

    public m(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f66135k.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f66135k.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f66135k.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f66135k.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f66135k.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f66135k.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(b bVar) throws Exception {
        this.f66135k.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f66135k.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f66135k.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f66135k.n(1);
        }
    }

    private void x() {
        this.f66134j.put(EnumTMPPortForwardingServiceType.DNS, 53);
        this.f66134j.put(EnumTMPPortForwardingServiceType.FTP, 21);
        this.f66134j.put(EnumTMPPortForwardingServiceType.GOPHER, 70);
        this.f66134j.put(EnumTMPPortForwardingServiceType.HTTP, 80);
        this.f66134j.put(EnumTMPPortForwardingServiceType.NNTP, 119);
        this.f66134j.put(EnumTMPPortForwardingServiceType.POP3, 110);
        this.f66134j.put(EnumTMPPortForwardingServiceType.SMTP, 25);
        this.f66134j.put(EnumTMPPortForwardingServiceType.SOCK, 1080);
        this.f66134j.put(EnumTMPPortForwardingServiceType.TELNET, 23);
    }

    private void y() {
        Map<EnumTMPPortForwardingServiceType, Integer> map = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType = EnumTMPPortForwardingServiceType.DNS;
        map.put(enumTMPPortForwardingServiceType, Integer.valueOf(R.string.port_service_type_dns));
        Map<EnumTMPPortForwardingServiceType, Integer> map2 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType2 = EnumTMPPortForwardingServiceType.FTP;
        map2.put(enumTMPPortForwardingServiceType2, Integer.valueOf(R.string.port_service_type_ftp));
        Map<EnumTMPPortForwardingServiceType, Integer> map3 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType3 = EnumTMPPortForwardingServiceType.GOPHER;
        map3.put(enumTMPPortForwardingServiceType3, Integer.valueOf(R.string.port_service_type_gopher));
        Map<EnumTMPPortForwardingServiceType, Integer> map4 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType4 = EnumTMPPortForwardingServiceType.HTTP;
        map4.put(enumTMPPortForwardingServiceType4, Integer.valueOf(R.string.port_service_type_http));
        Map<EnumTMPPortForwardingServiceType, Integer> map5 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType5 = EnumTMPPortForwardingServiceType.NNTP;
        map5.put(enumTMPPortForwardingServiceType5, Integer.valueOf(R.string.port_service_type_nntp));
        Map<EnumTMPPortForwardingServiceType, Integer> map6 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType6 = EnumTMPPortForwardingServiceType.POP3;
        map6.put(enumTMPPortForwardingServiceType6, Integer.valueOf(R.string.port_service_type_pop));
        Map<EnumTMPPortForwardingServiceType, Integer> map7 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType7 = EnumTMPPortForwardingServiceType.SMTP;
        map7.put(enumTMPPortForwardingServiceType7, Integer.valueOf(R.string.port_service_type_smtp));
        Map<EnumTMPPortForwardingServiceType, Integer> map8 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType8 = EnumTMPPortForwardingServiceType.SOCK;
        map8.put(enumTMPPortForwardingServiceType8, Integer.valueOf(R.string.port_service_type_sock));
        Map<EnumTMPPortForwardingServiceType, Integer> map9 = this.f66131g;
        EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType9 = EnumTMPPortForwardingServiceType.TELNET;
        map9.put(enumTMPPortForwardingServiceType9, Integer.valueOf(R.string.port_service_type_telnet));
        this.f66131g.put(EnumTMPPortForwardingServiceType.CUSTOM, Integer.valueOf(R.string.location_custom));
        Map<EnumTMPPortForwardingServiceType, Integer> map10 = this.f66132h;
        Integer valueOf = Integer.valueOf(R.string.port_protocol_all);
        map10.put(enumTMPPortForwardingServiceType, valueOf);
        Map<EnumTMPPortForwardingServiceType, Integer> map11 = this.f66132h;
        Integer valueOf2 = Integer.valueOf(R.string.port_protocol_tcp);
        map11.put(enumTMPPortForwardingServiceType2, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType3, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType4, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType5, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType6, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType7, valueOf2);
        this.f66132h.put(enumTMPPortForwardingServiceType8, valueOf);
        this.f66132h.put(enumTMPPortForwardingServiceType9, valueOf2);
        this.f66133i.put(valueOf, EnumTMPPortForwardingProtocol.ALL);
        this.f66133i.put(valueOf2, EnumTMPPortForwardingProtocol.TCP);
        this.f66133i.put(Integer.valueOf(R.string.port_protocol_udp), EnumTMPPortForwardingProtocol.UDP);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(b bVar) throws Exception {
        this.f66135k.q(null);
    }

    public void I(FirewallBean firewallBean) {
        this.f66129e.z(firewallBean).R(new j(this)).L0(new k(this), new l(this));
    }

    public Integer J(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        if (enumTMPPortForwardingServiceType != null) {
            return this.f66132h.get(enumTMPPortForwardingServiceType);
        }
        return null;
    }

    public void l(FirewallBean firewallBean) {
        this.f66129e.k(firewallBean).R(new g(this)).L0(new h(this), new i(this));
    }

    public void m(FirewallBean firewallBean) {
        this.f66129e.B(firewallBean).R(new d(this)).L0(new e(this), new f(this));
    }

    public LiveData<Integer> n() {
        return this.f66135k;
    }

    public void o() {
        (this.f60585c.Z1() ? this.f66129e.q() : this.f66130f.l0()).subscribe();
    }

    public List<Integer> p() {
        return new ArrayList(this.f66133i.keySet());
    }

    public EnumTMPPortForwardingProtocol q(Integer num) {
        if (num == null) {
            return EnumTMPPortForwardingProtocol.ALL;
        }
        EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol = this.f66133i.get(num);
        return enumTMPPortForwardingProtocol != null ? enumTMPPortForwardingProtocol : EnumTMPPortForwardingProtocol.ALL;
    }

    public Integer r(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        Integer num;
        int i10 = R.string.port_protocol_all;
        if (enumTMPPortForwardingProtocol == null) {
            return Integer.valueOf(R.string.port_protocol_all);
        }
        Iterator<Map.Entry<Integer, EnumTMPPortForwardingProtocol>> it2 = this.f66133i.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                num = null;
                break;
            }
            Map.Entry next = it2.next();
            if (enumTMPPortForwardingProtocol == next.getValue()) {
                num = (Integer) next.getKey();
                break;
            }
        }
        if (num != null) {
            i10 = num.intValue();
        }
        return Integer.valueOf(i10);
    }

    public Integer s(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        if (enumTMPPortForwardingServiceType == null) {
            return null;
        }
        return this.f66134j.get(enumTMPPortForwardingServiceType);
    }

    public EnumTMPPortForwardingServiceType t(Integer num) {
        if (num == null) {
            return EnumTMPPortForwardingServiceType.CUSTOM;
        }
        for (Map.Entry next : this.f66134j.entrySet()) {
            if (num.intValue() == ((Integer) next.getValue()).intValue()) {
                return (EnumTMPPortForwardingServiceType) next.getKey();
            }
        }
        return EnumTMPPortForwardingServiceType.CUSTOM;
    }

    public Integer u(EnumTMPPortForwardingServiceType enumTMPPortForwardingServiceType) {
        if (enumTMPPortForwardingServiceType == null) {
            return this.f66131g.get(EnumTMPPortForwardingServiceType.CUSTOM);
        }
        Integer num = this.f66131g.get(enumTMPPortForwardingServiceType);
        return num != null ? num : this.f66131g.get(EnumTMPPortForwardingServiceType.CUSTOM);
    }

    public Integer v(Integer num) {
        Map<EnumTMPPortForwardingServiceType, Integer> map;
        Object key;
        if (num != null) {
            Iterator<Map.Entry<EnumTMPPortForwardingServiceType, Integer>> it2 = this.f66134j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry next = it2.next();
                if (num.intValue() == ((Integer) next.getValue()).intValue()) {
                    map = this.f66131g;
                    key = next.getKey();
                    break;
                }
            }
        }
        map = this.f66131g;
        key = EnumTMPPortForwardingServiceType.CUSTOM;
        return map.get(key);
    }

    public void w() {
        y();
        x();
    }
}
