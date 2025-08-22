package bf;

import com.tplink.tmp.client.v;
import com.tplink.tmp.transport.EnumTransportStatus;
import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.ata.g;
import com.tplink.tmp.transport.ble.e;
import com.tplink.tmp.transport.k;
import com.tplink.tmp.transport.l;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class h extends v {

    /* renamed from: i  reason: collision with root package name */
    private static final String f53664i = "TMPMultiTransportAdapter";

    /* renamed from: c  reason: collision with root package name */
    private final String f53665c;

    /* renamed from: d  reason: collision with root package name */
    private final a f53666d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, k> f53667e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private boolean f53668f = false;

    /* renamed from: g  reason: collision with root package name */
    private final List<k> f53669g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final l f53670h = b.b();

    public interface a {
        Map<String, com.tplink.tmp.transport.a> a(String str);

        void b(String str);
    }

    public h(String str, List<com.tplink.tmp.transport.a> list, a aVar) {
        super((k) null);
        this.f53666d = aVar;
        this.f53665c = str;
        if (list != null) {
            for (com.tplink.tmp.transport.a a10 : list) {
                L(this.f53670h.a(a10));
            }
        }
    }

    private boolean L(k kVar) {
        k put = this.f53667e.put(kVar.A(), kVar);
        kVar.Q(this);
        if (put == kVar) {
            return false;
        }
        M(put);
        return true;
    }

    private void M(k kVar) {
        if (kVar != null) {
            kVar.Q((k.b) null);
            kVar.t().N0(b.d()).J0();
        }
    }

    private k N() {
        k kVar = null;
        for (String str : new ArrayList(Arrays.asList(new String[]{"TLS", com.tplink.tmp.transport.ssh2.h.f58044m, g.f57986n, e.f58000n}))) {
            k kVar2 = this.f53667e.get(str);
            if (kVar2 != null && !this.f53669g.contains(kVar2)) {
                kVar = W(kVar, kVar2);
            }
        }
        com.tplink.tmp.util.a.b(1, f53664i, "findCacheTransportLayer " + kVar);
        return kVar;
    }

    private boolean O(k kVar) {
        return (kVar instanceof com.tplink.tmp.transport.ssh2.h) || (kVar instanceof com.tplink.tmp.transport.tls.k);
    }

    private boolean P(String str) {
        return com.tplink.tmp.transport.ssh2.h.f58044m.equals(str) || "TLS".equals(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(k kVar) throws Exception {
        if (this.f53667e.containsValue(kVar)) {
            kVar.Q(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        k kVar = this.f57920a;
        h(kVar, EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED, new TransportLayerException(TransportLayerException.ERR_TRANSPORT_DYNAMIC_SWITCHING));
        if (kVar != null) {
            kVar.t().R(new f(kVar)).L(new g(this, kVar)).J0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(io.reactivex.disposables.b bVar) throws Exception {
        k U = U();
        if (U != null) {
            this.f57920a = U;
            this.f53666d.b(U.A());
        }
    }

    private k U() {
        k kVar = this.f57920a;
        if (kVar == null) {
            k N = N();
            return ((N == null || N.z() == EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED || N.C()) && Y(N)) ? N() : N;
        } else if (kVar.z() != EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED) {
            return null;
        } else {
            k N2 = N();
            return (N2 != null || !Y((k) null)) ? N2 : N();
        }
    }

    private k W(k kVar, k kVar2) {
        EnumTransportStatus enumTransportStatus;
        if (kVar == null && kVar2 == null) {
            return null;
        }
        if (kVar == null) {
            return kVar2;
        }
        if (kVar2 == null) {
            return kVar;
        }
        EnumTransportStatus z10 = kVar.z();
        EnumTransportStatus z11 = kVar2.z();
        boolean C = kVar.C();
        boolean C2 = kVar2.C();
        if (z10 == z11) {
            return X(kVar, kVar2, C, C2);
        }
        EnumTransportStatus enumTransportStatus2 = EnumTransportStatus.TRANSPORT_STATUS_CONNECTED;
        if (z10 == enumTransportStatus2 || z10 == (enumTransportStatus = EnumTransportStatus.TRANSPORT_STATUS_CONNECTING)) {
            return kVar;
        }
        if (z11 == enumTransportStatus2 || z11 == enumTransportStatus) {
            return kVar2;
        }
        EnumTransportStatus enumTransportStatus3 = EnumTransportStatus.TRANSPORT_STATUS_IDLE;
        return (z10 == enumTransportStatus3 || ((kVar instanceof com.tplink.tmp.transport.ssh2.h) && !C)) ? kVar : (z11 == enumTransportStatus3 || ((kVar2 instanceof com.tplink.tmp.transport.ssh2.h) && !C2)) ? kVar2 : X(kVar, kVar2, C, C2);
    }

    private k X(k kVar, k kVar2, boolean z10, boolean z11) {
        String A = kVar.A();
        String A2 = kVar2.A();
        return (!P(A) || z10) ? (!P(A2) || z11) ? g.f57986n.equals(A) ? kVar : g.f57986n.equals(A2) ? kVar2 : (!P(A) && P(A2)) ? kVar2 : kVar : kVar2 : kVar;
    }

    private boolean Y(k kVar) {
        if (this.f53666d == null) {
            return false;
        }
        if (!O(kVar) || kVar.C() || kVar.D()) {
            Map<String, com.tplink.tmp.transport.a> a10 = this.f53666d.a(this.f53665c);
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(new String[]{"TLS", com.tplink.tmp.transport.ssh2.h.f58044m, g.f57986n, e.f58000n}));
            for (Map.Entry next : a10.entrySet()) {
                arrayList.remove(next.getKey());
                L(this.f53670h.a((com.tplink.tmp.transport.a) next.getValue()));
            }
            for (String remove : arrayList) {
                M(this.f53667e.remove(remove));
            }
            this.f53668f = false;
            Z();
            return true;
        }
        boolean L = L(this.f53670h.a(kVar.y()));
        this.f53668f = false;
        Z();
        return L;
    }

    private void Z() {
        this.f53669g.clear();
        for (Map.Entry next : this.f53667e.entrySet()) {
            if (this.f53667e.size() - 1 > this.f53669g.size() && ((k) next.getValue()).C()) {
                this.f53669g.add((k) next.getValue());
            }
        }
    }

    public void V() {
        if (!O(this.f57920a)) {
            if (!this.f53667e.containsKey(com.tplink.tmp.transport.ssh2.h.f58044m) && !this.f53667e.containsKey("TLS")) {
                for (Map.Entry next : this.f53666d.a(this.f53665c).entrySet()) {
                    if (!this.f53667e.containsKey(next.getKey())) {
                        L(this.f53670h.a((com.tplink.tmp.transport.a) next.getValue()));
                    }
                }
            }
            k kVar = this.f53667e.get("TLS");
            if (kVar == null) {
                kVar = this.f53667e.get(com.tplink.tmp.transport.ssh2.h.f58044m);
            }
            if (kVar != null && kVar != this.f57920a && EnumTransportStatus.TRANSPORT_STATUS_IDLE.equals(kVar.z()) && !kVar.C()) {
                com.tplink.tmp.util.a.b(1, f53664i, "preConnectLocalTransportLayer");
                kVar.s().K0(new e(this));
            }
        }
    }

    public void close() {
        super.close();
        this.f53668f = false;
        this.f53667e.clear();
    }

    public void h(k kVar, EnumTransportStatus enumTransportStatus, Throwable th2) {
        if (enumTransportStatus == EnumTransportStatus.TRANSPORT_STATUS_CONNECTED) {
            this.f53668f = true;
            this.f53669g.clear();
        }
        if (enumTransportStatus == EnumTransportStatus.TRANSPORT_STATUS_DISCONNECTED && !this.f53668f && this.f57920a != null && this.f53667e.size() - 1 > this.f53669g.size()) {
            this.f53669g.add(this.f57920a);
        }
        super.h(kVar, enumTransportStatus, th2);
    }

    public io.reactivex.a write(byte[] bArr) {
        return super.write(bArr).R(new d(this));
    }
}
