package com.tplink.tpm5.component.more.vlan.viewmodel;

import android.app.Application;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.m;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.repository.k;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.s;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.quicksetup.repository.bo.DslMode;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class i extends h {

    /* renamed from: l  reason: collision with root package name */
    public static final String f65907l = "Personal";

    /* renamed from: e  reason: collision with root package name */
    private final k f65908e;

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f65909f;

    /* renamed from: g  reason: collision with root package name */
    private final m f65910g;

    /* renamed from: h  reason: collision with root package name */
    private final s f65911h;

    /* renamed from: i  reason: collision with root package name */
    private VlanBean f65912i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<VlanBean> f65913j;

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f65914k = new SingleLiveEvent<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f65915a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode[] r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f65915a = r0
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.BRIDGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.TELEKOM     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.ONE_AND_ONE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.VODAFONE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.O2     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.DEUTSCHE_GLASFASER     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.M_NET     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.NETCOLOGNE_NETAACHEN     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.EWE_TEL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.WILHELM_TEL     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.WILLY_TEL     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f65915a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.DOKOM21     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.a.<clinit>():void");
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private String f65916a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f65917b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f65918c;

        /* renamed from: d  reason: collision with root package name */
        private String f65919d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f65920e;

        /* renamed from: f  reason: collision with root package name */
        private Integer f65921f;

        /* renamed from: g  reason: collision with root package name */
        private IPTVWanBean f65922g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f65923h;

        public b() {
        }

        public b(String str, Integer num, Integer num2, String str2, Integer num3, Integer num4, IPTVWanBean iPTVWanBean) {
            this.f65916a = str;
            this.f65917b = num;
            this.f65918c = num2;
            this.f65919d = str2;
            this.f65920e = num3;
            this.f65921f = num4;
            this.f65922g = iPTVWanBean;
            this.f65923h = str2 != null && !str2.isEmpty();
        }

        public String a() {
            return this.f65919d;
        }

        public Integer b() {
            Integer num = this.f65920e;
            return Integer.valueOf(num == null ? -1 : num.intValue());
        }

        public Integer c() {
            Integer num = this.f65921f;
            return Integer.valueOf(num == null ? -1 : num.intValue());
        }

        public IPTVWanBean d() {
            return this.f65922g;
        }

        public String e() {
            return this.f65916a;
        }

        public Integer f() {
            Integer num = this.f65918c;
            return Integer.valueOf(num == null ? -1 : num.intValue());
        }

        public Integer g() {
            Integer num = this.f65917b;
            return Integer.valueOf(num == null ? -1 : num.intValue());
        }

        public String h() {
            return this.f65916a;
        }

        public boolean i() {
            return this.f65923h;
        }

        public void j(boolean z10) {
            this.f65923h = z10;
        }

        public void k(String str) {
            this.f65919d = str;
        }

        public void l(Integer num) {
            this.f65920e = num;
        }

        public void m(Integer num) {
            this.f65921f = num;
        }

        public void n(IPTVWanBean iPTVWanBean) {
            this.f65922g = iPTVWanBean;
        }

        public void o(String str) {
            this.f65916a = str;
        }

        public void p(Integer num) {
            this.f65918c = num;
        }

        public void q(Integer num) {
            this.f65917b = num;
        }

        public void r(String str) {
            this.f65916a = str;
        }
    }

    public class c implements Comparable<c> {

        /* renamed from: a  reason: collision with root package name */
        private EnumVLANMode f65924a;

        /* renamed from: b  reason: collision with root package name */
        private b f65925b;

        /* renamed from: c  reason: collision with root package name */
        private int f65926c;

        /* renamed from: d  reason: collision with root package name */
        private int f65927d;

        /* renamed from: e  reason: collision with root package name */
        private int f65928e;

        /* renamed from: f  reason: collision with root package name */
        private int f65929f;

        c(EnumVLANMode enumVLANMode) {
            this.f65925b = null;
            this.f65926c = -1;
            this.f65927d = -1;
            this.f65928e = -1;
            this.f65929f = -1;
            this.f65924a = enumVLANMode;
        }

        c(EnumVLANMode enumVLANMode, b bVar) {
            this.f65926c = -1;
            this.f65927d = -1;
            this.f65928e = -1;
            this.f65929f = -1;
            this.f65925b = bVar;
            this.f65924a = enumVLANMode;
        }

        /* renamed from: a */
        public int compareTo(@NonNull c cVar) {
            EnumVLANMode enumVLANMode = this.f65924a;
            EnumVLANMode enumVLANMode2 = EnumVLANMode.CUSTOM;
            if (enumVLANMode == enumVLANMode2) {
                return 1;
            }
            EnumVLANMode enumVLANMode3 = cVar.f65924a;
            if (enumVLANMode3 == enumVLANMode2) {
                return -1;
            }
            EnumVLANMode enumVLANMode4 = EnumVLANMode.BRIDGE;
            if (enumVLANMode == enumVLANMode4) {
                return 1;
            }
            if (enumVLANMode3 == enumVLANMode4) {
                return -1;
            }
            return enumVLANMode.getVlanIspName().compareToIgnoreCase(cVar.f65924a.getVlanIspName());
        }

        public int c() {
            return this.f65928e;
        }

        public int e() {
            return this.f65929f;
        }

        public int g() {
            return this.f65926c;
        }

        public int h() {
            return this.f65927d;
        }

        public String j() {
            Application application;
            int i10;
            EnumVLANMode enumVLANMode = this.f65924a;
            if (enumVLANMode == EnumVLANMode.BRIDGE) {
                application = i.this.getApplication();
                i10 = R.string.advanced_bridge_ipv6;
            } else if (enumVLANMode != null && enumVLANMode != EnumVLANMode.CUSTOM) {
                return enumVLANMode == EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE ? "New Zealand UFB" : enumVLANMode == EnumVLANMode.MALAYSIA_CELCOM ? "Malaysia-CELCOM EAST(HOME)" : enumVLANMode == EnumVLANMode.MALAYSIA_TM_UNIFI ? "Malaysia-Unifi" : enumVLANMode.getVlanIspName();
            } else {
                b bVar = this.f65925b;
                if (bVar == null || enumVLANMode != null) {
                    application = i.this.getApplication();
                    i10 = R.string.location_custom;
                } else {
                    String a10 = bVar.e() == null ? this.f65925b.a() : this.f65925b.e();
                    return i.f65907l.equals(a10) ? i.this.getApplication().getString(R.string.advanced_iptv_default_isp) : a10;
                }
            }
            return application.getString(i10);
        }

        public b k() {
            return this.f65925b;
        }

        public int l() {
            EnumVLANMode enumVLANMode = this.f65924a;
            if (enumVLANMode != null) {
                switch (a.f65915a[enumVLANMode.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return this.f65928e;
                    default:
                        return this.f65924a.getIptvVlanId();
                }
            } else {
                b bVar = this.f65925b;
                if (bVar != null) {
                    return bVar.b().intValue();
                }
                return -1;
            }
        }

        public int m() {
            EnumVLANMode enumVLANMode = this.f65924a;
            if (enumVLANMode != null) {
                switch (a.f65915a[enumVLANMode.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return this.f65929f;
                    default:
                        return this.f65924a.getIptvVlanPriority();
                }
            } else {
                b bVar = this.f65925b;
                if (bVar != null) {
                    return bVar.c().intValue();
                }
                return -1;
            }
        }

        public EnumVLANMode p() {
            return this.f65924a;
        }

        public int q() {
            EnumVLANMode enumVLANMode = this.f65924a;
            if (enumVLANMode != null) {
                int i10 = a.f65915a[enumVLANMode.ordinal()];
                return (i10 == 1 || i10 == 2) ? this.f65926c : this.f65924a.getVlanId();
            }
            b bVar = this.f65925b;
            if (bVar != null) {
                return bVar.g().intValue();
            }
            return -1;
        }

        public int r() {
            EnumVLANMode enumVLANMode = this.f65924a;
            if (enumVLANMode != null) {
                int i10 = a.f65915a[enumVLANMode.ordinal()];
                return (i10 == 1 || i10 == 2) ? this.f65927d : this.f65924a.getVlanPriority();
            }
            b bVar = this.f65925b;
            if (bVar != null) {
                return bVar.f().intValue();
            }
            return -1;
        }

        public void s(int i10) {
            this.f65928e = i10;
        }

        public void t(int i10) {
            this.f65929f = i10;
        }

        public void u(int i10) {
            this.f65926c = i10;
        }

        public void v(int i10) {
            this.f65927d = i10;
        }

        public void w(b bVar) {
            this.f65925b = bVar;
        }

        public void x(EnumVLANMode enumVLANMode) {
            this.f65924a = enumVLANMode;
        }
    }

    public i(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        z zVar;
        d0<VlanBean> d0Var = new d0<>();
        this.f65913j = d0Var;
        k kVar = (k) t.a(this.f60585c, k.class);
        this.f65908e = kVar;
        this.f65909f = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        this.f65910g = (m) t.a(this.f60585c, m.class);
        s sVar = (s) t.a(this.f60585c, s.class);
        this.f65911h = sVar;
        if (Y()) {
            d0Var.r(sVar.X(), new g(this));
            if (sVar.V() != null) {
                VlanBean clone = sVar.V().getVlan().clone();
                this.f65912i = clone;
                d0Var.q(clone);
            }
            zVar = sVar.W();
        } else {
            d0Var.r(kVar.C(), new h(this));
            if (kVar.B() == null) {
                zVar = kVar.A();
            } else {
                VlanBean clone2 = kVar.B().clone();
                this.f65912i = clone2;
                d0Var.q(clone2);
                return;
            }
        }
        zVar.subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar != null) {
            VlanBean vlanBean = (VlanBean) kVar.c();
            this.f65912i = vlanBean;
            this.f65913j.q(vlanBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(io.reactivex.disposables.b bVar) throws Exception {
        this.f65914k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0() throws Exception {
        this.f65914k.n(0);
    }

    private List<Integer> D(int i10, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            Integer valueOf = Integer.valueOf(i11);
            if (valueOf.intValue() >= i10) {
                return arrayList;
            }
            if (list == null || !list.contains(valueOf)) {
                arrayList.add(valueOf);
            }
            i11 = valueOf.intValue() + 1;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f65914k.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f65914k.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(io.reactivex.disposables.b bVar) throws Exception {
        this.f65914k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0() throws Exception {
        this.f65914k.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f65914k.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f65914k.n(1);
        }
    }

    private void I0(VlanBean vlanBean) {
        this.f65908e.U(vlanBean).R(new d(this)).M(new e(this)).O(new f(this)).J0();
    }

    private void K0(VlanBean vlanBean) {
        WanIspResult wanIspResult = new WanIspResult();
        VlanBean vlanBean2 = (VlanBean) com.tplink.libtputility.serialize.a.a(vlanBean);
        vlanBean2.setEnableQTag(Boolean.valueOf(vlanBean2.getEnable().booleanValue() && !EnumVLANMode.CUSTOM.getVlanIspName().equals(vlanBean2.getIspName())));
        wanIspResult.setVlan(vlanBean2);
        this.f65911h.G0(wanIspResult).R(new a(this)).L0(new b(this), new c(this));
    }

    private boolean P() {
        int i10 = 0;
        for (GenericDevice q02 : this.f60585c.u().j()) {
            if (ld.b.q0(q02)) {
                if (i10 != 0) {
                    return false;
                }
                i10++;
            }
        }
        return true;
    }

    private boolean R(boolean z10, boolean z11, boolean z12, c cVar, IPTVPortBean iPTVPortBean) {
        if (cVar.q() != this.f65912i.getVlanId() || ((this.f65912i.getPriority() != null && this.f65912i.getPriority().intValue() != cVar.r()) || (this.f65912i.getEnableQTag() != null && this.f65912i.getEnableQTag().booleanValue() != z11))) {
            return true;
        }
        if (c0()) {
            Integer iptvVlanId = this.f65912i.getIptvVlanId();
            int l10 = cVar.l();
            Integer iptvVlanPriority = this.f65912i.getIptvVlanPriority();
            int m10 = cVar.m();
            Boolean enableIptvQTag = this.f65912i.getEnableIptvQTag();
            if (z10 != this.f65912i.getIptvEnable().booleanValue()) {
                return true;
            }
            if ((iptvVlanId != null && iptvVlanId.intValue() != l10) || (l10 != -1 && iptvVlanId == null)) {
                return true;
            }
            if ((iptvVlanPriority != null && iptvVlanPriority.intValue() != m10) || (m10 != -1 && iptvVlanPriority == null)) {
                return true;
            }
            if (p0() && enableIptvQTag != null && enableIptvQTag.booleanValue() != z12) {
                return true;
            }
            if (d0() && this.f65912i.getIptvWan() != null) {
                Integer vpi = this.f65912i.getIptvWan().getVpi();
                Integer vci = this.f65912i.getIptvWan().getVci();
                String dialType = this.f65912i.getIptvWan().getDialType();
                String xdslMode = this.f65912i.getIptvWan().getXdslMode();
                if (!(cVar.k() == null || cVar.k().d() == null)) {
                    Integer vpi2 = cVar.k().d().getVpi();
                    Integer vci2 = cVar.k().d().getVci();
                    String dialType2 = cVar.k().d().getDialType();
                    String xdslMode2 = cVar.k().d().getXdslMode();
                    if (dialType2 != null && !dialType2.equals(dialType)) {
                        return true;
                    }
                    if (xdslMode2 != null && !xdslMode2.equals(xdslMode)) {
                        return true;
                    }
                    if (DslMode.ADSL.equals(xdslMode2) && ((vpi2 != null && !vpi2.equals(vpi)) || (vci2 != null && !vci2.equals(vci)))) {
                        return true;
                    }
                    if (!(!"pppoe".equals(dialType) || this.f65912i.getIptvWan().getUserInfo() == null || cVar.k().d().getUserInfo() == null)) {
                        String username = this.f65912i.getIptvWan().getUserInfo().getUsername();
                        String password = this.f65912i.getIptvWan().getUserInfo().getPassword();
                        String username2 = cVar.k().d().getUserInfo().getUsername();
                        String password2 = cVar.k().d().getUserInfo().getPassword();
                        if ((username != null && !username.equals(username2)) || (password != null && !password.equals(password2))) {
                            return true;
                        }
                    }
                }
            }
            if (!(cVar.p() == null || cVar.k() == null || cVar.k().d() == null || !o0(cVar.k().d())) || (!d0() && a0())) {
                if (iPTVPortBean == null || iPTVPortBean.equals(this.f65912i.getIptvPort())) {
                    return iPTVPortBean == null && this.f65912i.getIptvPort() != null;
                }
                return true;
            }
        }
        return false;
    }

    private boolean m0(Map<String, List<Integer>> map) {
        List list;
        for (GenericDevice next : this.f60585c.i()) {
            if (ld.b.q0(next) && ((list = map.get(next.getDeviceId())) == null || ((Integer) list.get(0)).intValue() == 0 || ((Integer) list.get(0)).intValue() == 1)) {
                return false;
            }
        }
        return true;
    }

    private Map<String, List<Integer>> r(List<DevicePortItem> list) {
        HashMap hashMap = new HashMap();
        if (list != null) {
            for (DevicePortItem next : list) {
                List list2 = (List) hashMap.get(next.getDevice().getDeviceId());
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(Integer.valueOf(next.getPort().getPortId()));
                hashMap.put(next.getDevice().getDeviceId(), list2);
            }
        }
        return hashMap;
    }

    private Map<String, List<Integer>> s(List<IPTVPortBean.Port> list) {
        HashMap hashMap = new HashMap();
        if (list != null) {
            for (IPTVPortBean.Port next : list) {
                List list2 = (List) hashMap.get(next.getDeviceId());
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(Integer.valueOf(next.getPortId()));
                hashMap.put(next.getDeviceId(), list2);
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar != null && kVar.c() != null) {
            VlanBean vlan = ((WanIspResult) kVar.c()).getVlan();
            this.f65912i = vlan;
            this.f65913j.q(vlan);
        }
    }

    public GenericDevice A() {
        return this.f60585c.j();
    }

    public List<c> B() {
        if (Y()) {
            return N();
        }
        if (d0()) {
            ArrayList arrayList = new ArrayList();
            VlanBean u10 = this.f65908e.u();
            b bVar = null;
            if (u10 != null) {
                if (u10.getIspName() == null && u10.getIptvIspName() == null) {
                    u10.setIspName(getApplication().getString(R.string.advanced_iptv_default_isp));
                }
                arrayList.add(new c((EnumVLANMode) null, new b(u10.getIspName(), Integer.valueOf(u10.getVlanId()), u10.getPriority(), u10.getIptvIspName(), u10.getIptvVlanId(), u10.getIptvVlanPriority(), u10.getIptvWan())));
            }
            VlanBean vlanBean = this.f65912i;
            if (vlanBean != null) {
                bVar = new b(vlanBean.getIspName(), Integer.valueOf(this.f65912i.getVlanId()), this.f65912i.getPriority(), this.f65912i.getIptvIspName(), this.f65912i.getIptvVlanId(), this.f65912i.getIptvVlanPriority(), this.f65912i.getIptvWan());
            }
            arrayList.add(new c(EnumVLANMode.CUSTOM, bVar));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (EnumVLANMode enumVLANMode : EnumVLANMode.values()) {
            if (!EnumVLANMode.isSkipModeBelowV3(enumVLANMode) && !EnumVLANMode.isSkipWanIspMode(enumVLANMode)) {
                arrayList2.add(new c(enumVLANMode));
            }
        }
        if (c0()) {
            arrayList2.add(new c(EnumVLANMode.AUSTRALIA_NBN));
            arrayList2.add(new c(EnumVLANMode.PORTUGAL_VODAFONE));
            arrayList2.add(new c(EnumVLANMode.VIETNAM_VIETTEL));
            arrayList2.add(new c(EnumVLANMode.BRIDGE));
            arrayList2.add(new c(EnumVLANMode.AMERICA_CENTURYLINK_FIBER));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_CELCOM));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_CELCOM_WEST_HOME));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_CELCOM_EAST_BIZ));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_CELCOM_WEST_BIZ));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_TM));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_SACOFA));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_DIGI));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_TIME));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_CTS));
            arrayList2.add(new c(EnumVLANMode.MALAYSIA_DIGI_ALLO));
        }
        Collections.sort(arrayList2);
        return arrayList2;
    }

    public DevicePortItem C(List<DevicePortItem> list) {
        GenericDevice j10 = this.f60585c.j();
        if (!ld.b.q0(j10)) {
            return null;
        }
        IPTVPortBean E = E();
        DevicePortItem devicePortItem = new DevicePortItem(j10, new Integer[0]);
        ArrayList arrayList = new ArrayList();
        if (!(!ld.b.W(j10) || E == null || E.getWanPort() == null)) {
            for (int i10 = 0; i10 < ld.b.G(j10); i10++) {
                if (i10 != E.getWanPort().intValue()) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
        }
        for (DevicePortItem next : list) {
            if (next.getPort() != null) {
                arrayList.remove(Integer.valueOf(next.getPort().getPortId()));
            }
        }
        devicePortItem.setPortIds(arrayList);
        return devicePortItem;
    }

    public IPTVPortBean E() {
        VlanBean vlanBean = this.f65912i;
        if (vlanBean == null) {
            return null;
        }
        return vlanBean.getIptvPort();
    }

    public List<IPTVPortBean.Port> F(List<DevicePortItem> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                IPTVPortBean.Port G = G(list.get(i10), i10);
                if (G != null) {
                    arrayList.add(G);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public IPTVPortBean.Port G(DevicePortItem devicePortItem, int i10) {
        if (devicePortItem == null || devicePortItem.getPort() == null) {
            return null;
        }
        IPTVPortBean.Port port = devicePortItem.getPort();
        port.setIndex(i10);
        return port;
    }

    public List<String> H() {
        VlanBean vlanBean = this.f65912i;
        if (vlanBean == null) {
            return null;
        }
        return vlanBean.getSupportDialTypes();
    }

    public void H0(EnumIPTVType enumIPTVType, boolean z10, boolean z11, String str, String str2, int i10, int i11, int i12, int i13, boolean z12, boolean z13, IPTVPortBean iPTVPortBean, IPTVWanBean iPTVWanBean) {
        VlanBean vlanBean;
        Boolean valueOf;
        Boolean bool;
        VlanBean vlanBean2;
        EnumIPTVType enumIPTVType2 = enumIPTVType;
        String str3 = str;
        int i14 = i10;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        IPTVWanBean iPTVWanBean2 = iPTVWanBean;
        if (this.f65912i == null) {
            this.f65912i = new VlanBean();
        }
        EnumIPTVType enumIPTVType3 = EnumIPTVType.BRIDGE;
        boolean z14 = true;
        if (enumIPTVType2 == enumIPTVType3) {
            if (EnumVLANMode.PHILIPPINES_PLDT.getVlanIspName().equals(str3)) {
                vlanBean2 = this.f65912i;
                bool = Boolean.TRUE;
            } else {
                vlanBean2 = this.f65912i;
                bool = Boolean.FALSE;
            }
            vlanBean2.setEnable(bool);
            this.f65912i.setIptvEnable(Boolean.TRUE);
            this.f65912i.setIptvPort(a0() ? iPTVPortBean : null);
        } else {
            this.f65912i.setEnable(Boolean.valueOf(z10 && !(i14 == -1 && i15 == -1)));
        }
        VlanBean vlanBean3 = this.f65912i;
        vlanBean3.setIspName(vlanBean3.getEnable().booleanValue() ? str3 : null);
        this.f65912i.setId(i14 == -1 ? null : Integer.valueOf(i10));
        this.f65912i.setIptvMode(enumIPTVType2);
        if (c0()) {
            this.f65912i.setPriority(i15 == -1 ? null : Integer.valueOf(i11));
            this.f65912i.setEnableQTag(q0() ? Boolean.valueOf(z12) : null);
            if (enumIPTVType2 != enumIPTVType3) {
                if (d0()) {
                    vlanBean = this.f65912i;
                    valueOf = Boolean.valueOf(z11);
                } else {
                    vlanBean = this.f65912i;
                    if (!z11 || i16 == -1 || i17 == -1) {
                        z14 = false;
                    }
                    valueOf = Boolean.valueOf(z14);
                }
                vlanBean.setIptvEnable(valueOf);
            }
            VlanBean vlanBean4 = this.f65912i;
            vlanBean4.setIptvIspName((!vlanBean4.getIptvEnable().booleanValue() || str2 == null || str2.isEmpty()) ? null : str2);
            this.f65912i.setIptvVlanId(i16 == -1 ? null : Integer.valueOf(i12));
            this.f65912i.setIptvVlanPriority(i17 == -1 ? null : Integer.valueOf(i13));
            this.f65912i.setEnableIptvQTag(p0() ? Boolean.valueOf(z13) : null);
            this.f65912i.setIptvPort(a0() ? iPTVPortBean : null);
            if (d0()) {
                if (iPTVWanBean2 != null && iPTVWanBean.getXdslMode() == null) {
                    iPTVWanBean2.setXdslMode(this.f65912i.getTrainedXdslMode() != null ? this.f65912i.getTrainedXdslMode() : DslMode.VDSL);
                }
                this.f65912i.setIptvWan(iPTVWanBean2);
                this.f65912i.setSupportDialTypes((List<String>) null);
            }
        } else {
            if (!v0() || !EnumVLANMode.CUSTOM.getVlanIspName().equals(str3)) {
                this.f65912i.setPriority((Integer) null);
                this.f65912i.setEnableQTag((Boolean) null);
            } else {
                this.f65912i.setPriority(i15 == -1 ? null : Integer.valueOf(i11));
                this.f65912i.setEnableQTag(q0() ? Boolean.valueOf(z12) : null);
            }
            this.f65912i.setIptvEnable((Boolean) null);
            this.f65912i.setIptvIspName((String) null);
            this.f65912i.setIptvVlanId((Integer) null);
            this.f65912i.setIptvVlanPriority((Integer) null);
            this.f65912i.setEnableIptvQTag((Boolean) null);
            this.f65912i.setIptvPort((IPTVPortBean) null);
            this.f65912i.setIptvWan((IPTVWanBean) null);
        }
        if (Y()) {
            K0(this.f65912i);
        } else {
            I0(this.f65912i);
        }
    }

    public String I() {
        VlanBean vlanBean = this.f65912i;
        if (vlanBean == null) {
            return null;
        }
        return vlanBean.getTrainedXdslMode();
    }

    public LiveData<VlanBean> J() {
        return this.f65913j;
    }

    public void J0(boolean z10, String str, int i10, int i11, boolean z11) {
        if (this.f65912i == null) {
            this.f65912i = new VlanBean();
        }
        this.f65912i.setEnable(Boolean.valueOf(z10 && !(i10 == -1 && i11 == -1)));
        VlanBean vlanBean = this.f65912i;
        vlanBean.setIspName(Boolean.TRUE.equals(vlanBean.getEnable()) ? str : null);
        this.f65912i.setId(i10 == -1 ? null : Integer.valueOf(i10));
        if (!v0() || !EnumVLANMode.CUSTOM.getVlanIspName().equals(str)) {
            this.f65912i.setPriority((Integer) null);
            this.f65912i.setEnableQTag((Boolean) null);
        } else {
            this.f65912i.setPriority(i11 == -1 ? null : Integer.valueOf(i11));
            this.f65912i.setEnableQTag(q0() ? Boolean.valueOf(z11) : null);
        }
        this.f65912i.setIptvEnable((Boolean) null);
        this.f65912i.setIptvIspName((String) null);
        this.f65912i.setIptvVlanId((Integer) null);
        this.f65912i.setIptvVlanPriority((Integer) null);
        this.f65912i.setEnableIptvQTag((Boolean) null);
        this.f65912i.setIptvPort((IPTVPortBean) null);
        this.f65912i.setIptvWan((IPTVWanBean) null);
        I0(this.f65912i);
    }

    public String K(String str) {
        EnumVLANMode enumVLANMode;
        if ("New Zealand UFB".equals(str)) {
            enumVLANMode = EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE;
        } else if (!"Malaysia Celcom".equals(str) && !"Malaysia-CELCOM EAST(HOME)".equals(str)) {
            return str;
        } else {
            enumVLANMode = EnumVLANMode.MALAYSIA_CELCOM;
        }
        return enumVLANMode.getVlanIspName();
    }

    public LiveData<Integer> L() {
        return this.f65914k;
    }

    public int L0(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            td.a.A("stringToInt NumberFormatException");
            return -1;
        }
    }

    public WanIspResult M() {
        return this.f65911h.V();
    }

    public void M0(boolean z10) {
        p.t().N2(this.f60585c, z10);
    }

    public List<c> N() {
        ArrayList arrayList = new ArrayList();
        for (EnumVLANMode cVar : EnumVLANMode.getWanIspList()) {
            arrayList.add(new c(cVar));
        }
        return arrayList;
    }

    public void O() {
        this.f65909f.n0().subscribe();
    }

    public boolean Q(int i10) {
        if (H() != null && !H().isEmpty()) {
            for (String k10 : H()) {
                if (k(k10) == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean S(List<DevicePortItem> list) {
        return m0(r(list));
    }

    public boolean T() {
        com.tplink.apps.extensions.resource.k f10 = this.f65910g.w().f();
        return (f10 == null || f10.c() == null || ((EcoModeAdvancedBean) f10.c()).getPowerModeBean() == null || !"always".equals(((EcoModeAdvancedBean) f10.c()).getPowerModeBean().getScheduleMode())) ? false : true;
    }

    public boolean U() {
        com.tplink.apps.extensions.resource.k f10 = this.f65910g.w().f();
        return V() ? (f10 == null || f10.c() == null || !((EcoModeAdvancedBean) f10.c()).isEcoAutoLevel3()) ? false : true : f10 != null && f10.c() != null && Boolean.TRUE.equals(((EcoModeAdvancedBean) f10.c()).getActive()) && ((EcoModeAdvancedBean) f10.c()).isEcoLevel3();
    }

    public boolean V() {
        return this.f60585c.z3();
    }

    public boolean W() {
        return this.f60585c.y3();
    }

    public boolean X() {
        if (this.f60585c.R4() || !this.f60585c.E3()) {
            return this.f60585c.R4() && (this.f60585c.v0() == 1 || (this.f60585c.v0() > 1 && P())) && ld.b.G(this.f60585c.j()) > 2;
        }
        return true;
    }

    public boolean Y() {
        return this.f60585c.Z8() && ExtensionsKt.E(this.f60585c.p0());
    }

    public boolean Z(Integer num) {
        return num != null && num.intValue() >= 2 && num.intValue() <= 4094;
    }

    public boolean a0() {
        return X() || b0();
    }

    public boolean b0() {
        return this.f60585c.R4() && this.f60585c.v0() > 1 && !P();
    }

    public boolean c0() {
        return this.f60585c.J8(3);
    }

    public boolean d0() {
        return this.f60585c.V4();
    }

    public boolean e0() {
        return this.f60585c.o0();
    }

    public boolean f0() {
        return this.f60585c.O() || this.f60585c.N();
    }

    public boolean g0(List<DevicePortItem> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        DevicePortItem devicePortItem = list.get(0);
        if (devicePortItem.isEmpty() || devicePortItem.getDevice() == null || !ld.b.W(devicePortItem.getDevice())) {
            return false;
        }
        return (E() == null || E().getWanPort() == null || E().getWanPort().intValue() != -1) ? list.size() + 1 >= ld.b.G(devicePortItem.getDevice()) - 1 : list.size() + 1 > ld.b.G(devicePortItem.getDevice()) - 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r0 = ((com.tplink.tpm5.component.more.iptv.repository.c) com.tplink.libtpnetwork.mesh.context.base.t.a(r3.f60585c, com.tplink.tpm5.component.more.iptv.repository.c.class)).h();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h0() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            r1 = 2
            boolean r0 = r0.U4(r1)
            r1 = 0
            if (r0 == 0) goto L_0x0032
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            r2 = 3
            boolean r0 = r0.J8(r2)
            if (r0 != 0) goto L_0x0032
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.iptv.repository.c> r2 = com.tplink.tpm5.component.more.iptv.repository.c.class
            com.tplink.libtpnetwork.mesh.context.base.d r0 = com.tplink.libtpnetwork.mesh.context.base.t.a(r0, r2)
            com.tplink.tpm5.component.more.iptv.repository.c r0 = (com.tplink.tpm5.component.more.iptv.repository.c) r0
            com.tplink.tpm5.component.more.iptv.repository.bo.IPTVBean r0 = r0.h()
            if (r0 == 0) goto L_0x0032
            boolean r2 = r0.isEnable()
            if (r2 == 0) goto L_0x0032
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r0 = r0.getType()
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r2 = com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType.BRIDGE
            if (r0 != r2) goto L_0x0032
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.h0():boolean");
    }

    public boolean i0() {
        return c0() || this.f60585c.T4();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0085, code lost:
        if (r0.getIptvIspName().equals(r5.f65912i.getIptvIspName()) == false) goto L_0x0087;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j0() {
        /*
            r5 = this;
            boolean r0 = r5.c0()
            r1 = 0
            if (r0 == 0) goto L_0x0093
            com.tplink.tpm5.component.more.vlan.repository.k r0 = r5.f65908e
            boolean r0 = r0.D()
            if (r0 != 0) goto L_0x0093
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r5.f65912i
            if (r0 == 0) goto L_0x0093
            boolean r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.existMode(r0)
            if (r0 != 0) goto L_0x008e
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r5.f65912i
            java.lang.Boolean r0 = r0.getEnable()
            if (r0 == 0) goto L_0x002c
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r5.f65912i
            java.lang.Boolean r0 = r0.getEnable()
            boolean r0 = r0.booleanValue()
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r2 = r5.f65912i
            java.lang.Boolean r2 = r2.getIptvEnable()
            if (r2 == 0) goto L_0x0040
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r2 = r5.f65912i
            java.lang.Boolean r2 = r2.getIptvEnable()
            boolean r2 = r2.booleanValue()
            goto L_0x0041
        L_0x0040:
            r2 = r1
        L_0x0041:
            if (r0 != 0) goto L_0x0045
            if (r2 == 0) goto L_0x008e
        L_0x0045:
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r3 = r5.f65912i
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r3 = r3.getIptvMode()
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r4 = com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType.BRIDGE
            if (r3 == r4) goto L_0x008e
            if (r0 == 0) goto L_0x0063
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            java.lang.String r0 = r0.getIptvAlternativeName()
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r3 = r5.f65912i
            java.lang.String r3 = r3.getIptvIspName()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0087
        L_0x0063:
            if (r2 == 0) goto L_0x008e
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            java.lang.String r2 = r0.getVlanIspName()
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r3 = r5.f65912i
            java.lang.String r3 = r3.getIspName()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x008e
            java.lang.String r0 = r0.getIptvIspName()
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r2 = r5.f65912i
            java.lang.String r2 = r2.getIptvIspName()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x008e
        L_0x0087:
            com.tplink.tpm5.component.more.vlan.repository.k r0 = r5.f65908e
            r0.V()
            r0 = 1
            return r0
        L_0x008e:
            com.tplink.tpm5.component.more.vlan.repository.k r0 = r5.f65908e
            r0.V()
        L_0x0093:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.j0():boolean");
    }

    public int k(String str) {
        return "pppoe".equals(str) ? R.string.advanced_pppoe : "bridge".equals(str) ? R.string.advanced_bridge_ipv6 : R.string.advanced_dynamic_ip;
    }

    public boolean k0() {
        return this.f60585c.y9() && (this.f60585c.w9(1) || this.f60585c.w9(3));
    }

    public IPTVWanBean l() {
        VlanBean u10 = this.f65908e.u();
        if (u10 != null) {
            return u10.getIptvWan();
        }
        return null;
    }

    public boolean l0(List<IPTVPortBean.Port> list) {
        if (X()) {
            return false;
        }
        return m0(s(list));
    }

    public VlanBean m() {
        return this.f65908e.u();
    }

    public IPTVPortBean n() {
        VlanBean u10 = this.f65908e.u();
        if (u10 != null) {
            return u10.getIptvPort();
        }
        return null;
    }

    public boolean n0() {
        return this.f60585c.P();
    }

    public List<DevicePortItem> o(DevicePortItem devicePortItem, List<DevicePortItem> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (DevicePortItem next : list) {
                if (!(next == null || next.isEmpty() || next == devicePortItem)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public boolean o0(IPTVWanBean iPTVWanBean) {
        if (a0()) {
            if (!d0() || H() == null || H().isEmpty()) {
                return true;
            }
            if (!(iPTVWanBean == null || iPTVWanBean.getDialType() == null)) {
                for (String equals : H()) {
                    if (equals.equals(iPTVWanBean.getDialType())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public SparseArray<DevicePortItem> p(List<IPTVPortBean.Port> list) {
        SparseArray<DevicePortItem> sparseArray = new SparseArray<>();
        if (list != null) {
            for (IPTVPortBean.Port next : list) {
                DevicePortItem t10 = t(next);
                if (t10 != null) {
                    sparseArray.put(next.getIndex(), t10);
                }
            }
        }
        return sparseArray;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r2.f65912i;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean p0() {
        /*
            r2 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f60585c
            r1 = 4
            boolean r0 = r0.J8(r1)
            if (r0 == 0) goto L_0x0021
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r2.f65912i
            if (r0 == 0) goto L_0x0021
            java.lang.Boolean r0 = r0.getSupportIptvQTag()
            if (r0 == 0) goto L_0x001f
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r2.f65912i
            java.lang.Boolean r0 = r0.getSupportIptvQTag()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0021
        L_0x001f:
            r0 = 1
            goto L_0x0022
        L_0x0021:
            r0 = 0
        L_0x0022:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.p0():boolean");
    }

    public List<DevicePortItem> q(DevicePortItem devicePortItem, DevicePortItem devicePortItem2, List<DevicePortItem> list) {
        DevicePortItem devicePortItem3;
        ArrayList arrayList = new ArrayList();
        for (DevicePortItem next : list) {
            if (!(next == null || next.isEmpty() || next == devicePortItem)) {
                arrayList.add(next);
            }
        }
        if (E() == null || E().getWanPort() == null) {
            if (devicePortItem2 != null) {
                devicePortItem3 = new DevicePortItem(devicePortItem2.getPort().getPortId() == 0 ? 1 : 0, devicePortItem2.getDevice());
            }
            return arrayList;
        }
        devicePortItem3 = new DevicePortItem(E().getWanPort().intValue(), z());
        arrayList.add(devicePortItem3);
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f65912i;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean q0() {
        /*
            r1 = this;
            boolean r0 = r1.c0()
            if (r0 == 0) goto L_0x001f
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r1.f65912i
            if (r0 == 0) goto L_0x001f
            java.lang.Boolean r0 = r0.getSupportQTag()
            if (r0 == 0) goto L_0x001f
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r1.f65912i
            java.lang.Boolean r0 = r0.getSupportQTag()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r0 = 0
            goto L_0x0020
        L_0x001f:
            r0 = 1
        L_0x0020:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.q0():boolean");
    }

    public boolean r0() {
        return this.f60585c.P() ? f0() && !U() : x0();
    }

    public boolean s0(Integer num) {
        return num != null && num.intValue() >= 1 && num.intValue() <= 4094;
    }

    public DevicePortItem t(IPTVPortBean.Port port) {
        GenericDevice g10 = this.f60585c.u().g(port.getDeviceId());
        if (g10 != null) {
            return new DevicePortItem(g10, port);
        }
        return null;
    }

    public boolean t0(boolean z10, c cVar, boolean z11) {
        VlanBean vlanBean = this.f65912i;
        if (vlanBean == null) {
            return true;
        }
        Boolean bool = Boolean.TRUE;
        if (z10 != bool.equals(vlanBean.getEnable())) {
            return true;
        }
        if (!z10 || cVar == null) {
            return z10;
        }
        EnumVLANMode p10 = cVar.p();
        String ispName = this.f65912i.getIspName();
        if (p10 == null || !p10.getVlanIspName().equals(ispName) || cVar.q() != this.f65912i.getId().intValue()) {
            return true;
        }
        if (v0()) {
            return (cVar.r() == this.f65912i.getPriority().intValue() && z11 == bool.equals(this.f65912i.getEnableQTag())) ? false : true;
        }
        return false;
    }

    public List<DevicePortItem> u(DevicePortItem devicePortItem, DevicePortItem devicePortItem2, List<DevicePortItem> list) {
        return v(q(devicePortItem, devicePortItem2, list));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x011e, code lost:
        if (r8.h().equals(r2) != false) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean u0(boolean r8, boolean r9, boolean r10, boolean r11, com.tplink.tpm5.component.more.vlan.viewmodel.i.c r12, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r13) {
        /*
            r7 = this;
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r7.f65912i
            r1 = 1
            if (r0 == 0) goto L_0x0144
            java.lang.Boolean r0 = r0.getEnable()
            boolean r0 = r0.booleanValue()
            if (r8 == r0) goto L_0x0023
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r7.f65912i
            java.lang.Boolean r0 = r0.getIptvEnable()
            if (r0 == 0) goto L_0x0144
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r0 = r7.f65912i
            java.lang.Boolean r0 = r0.getIptvEnable()
            boolean r0 = r0.booleanValue()
            if (r8 != r0) goto L_0x0144
        L_0x0023:
            r0 = 0
            if (r8 == 0) goto L_0x0122
            if (r12 == 0) goto L_0x0122
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r8 = r12.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r2 = r7.f65912i
            java.lang.String r2 = r2.getIspName()
            java.lang.String r2 = r7.K(r2)
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r3 = r7.f65912i
            java.lang.String r3 = r3.getIptvIspName()
            if (r8 == 0) goto L_0x00e9
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.PHILIPPINES_PLDT
            if (r8 == r4) goto L_0x0048
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r5 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.BRIDGE
            if (r8 != r5) goto L_0x0089
            if (r2 != 0) goto L_0x0089
        L_0x0048:
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r5 = r7.f65912i
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r5 = r5.getIptvMode()
            com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType r6 = com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType.BRIDGE
            if (r5 != r6) goto L_0x0089
            if (r8 != r4) goto L_0x0067
            java.lang.String r9 = r8.getVlanIspName()
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L_0x0067
            if (r3 == 0) goto L_0x0066
            boolean r8 = r8.iptvIspNameEquals(r3)
            if (r8 != 0) goto L_0x0067
        L_0x0066:
            return r1
        L_0x0067:
            boolean r8 = r7.a0()
            if (r8 == 0) goto L_0x0088
            if (r13 == 0) goto L_0x007b
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r8.getIptvPort()
            boolean r8 = r13.equals(r8)
            if (r8 == 0) goto L_0x0087
        L_0x007b:
            if (r13 != 0) goto L_0x0086
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r8.getIptvPort()
            if (r8 == 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r1 = r0
        L_0x0087:
            return r1
        L_0x0088:
            return r0
        L_0x0089:
            java.lang.String r4 = r8.getVlanIspName()
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x009c
            if (r3 == 0) goto L_0x009b
            boolean r4 = r8.iptvIspNameEquals(r3)
            if (r4 != 0) goto L_0x009c
        L_0x009b:
            return r1
        L_0x009c:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            if (r8 != r4) goto L_0x00b0
            java.lang.String r5 = r4.getVlanIspName()
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00b6
            boolean r2 = r4.iptvIspNameEquals(r3)
            if (r2 != 0) goto L_0x00b6
        L_0x00b0:
            boolean r2 = r7.Y()
            if (r2 == 0) goto L_0x00c1
        L_0x00b6:
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            boolean r8 = r0.R(r1, r2, r3, r4, r5)
            return r8
        L_0x00c1:
            boolean r8 = r8.isIptvEnable()
            if (r8 == 0) goto L_0x00e8
            boolean r8 = r7.a0()
            if (r8 == 0) goto L_0x00e8
            if (r13 == 0) goto L_0x00db
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r8.getIptvPort()
            boolean r8 = r13.equals(r8)
            if (r8 == 0) goto L_0x00e7
        L_0x00db:
            if (r13 != 0) goto L_0x00e6
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r8.getIptvPort()
            if (r8 == 0) goto L_0x00e6
            goto L_0x00e7
        L_0x00e6:
            r1 = r0
        L_0x00e7:
            return r1
        L_0x00e8:
            return r0
        L_0x00e9:
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r8 = r12.k()
            if (r8 == 0) goto L_0x0121
            java.lang.String r4 = r8.h()
            if (r4 == 0) goto L_0x00ff
            java.lang.String r4 = r8.h()
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x010f
        L_0x00ff:
            java.lang.String r4 = r8.a()
            if (r4 == 0) goto L_0x0110
            java.lang.String r4 = r8.a()
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0110
        L_0x010f:
            return r1
        L_0x0110:
            java.lang.String r1 = r8.h()
            if (r1 == 0) goto L_0x0121
            java.lang.String r8 = r8.h()
            boolean r8 = r8.equals(r2)
            if (r8 == 0) goto L_0x0121
            goto L_0x00b6
        L_0x0121:
            return r0
        L_0x0122:
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            java.lang.Boolean r8 = r8.getEnable()
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x0144
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            java.lang.Boolean r8 = r8.getIptvEnable()
            if (r8 == 0) goto L_0x0143
            com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r8 = r7.f65912i
            java.lang.Boolean r8 = r8.getIptvEnable()
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0143
            goto L_0x0144
        L_0x0143:
            r1 = r0
        L_0x0144:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.viewmodel.i.u0(boolean, boolean, boolean, boolean, com.tplink.tpm5.component.more.vlan.viewmodel.i$c, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean):boolean");
    }

    public List<DevicePortItem> v(List<DevicePortItem> list) {
        DevicePortItem devicePortItem;
        Map<String, List<Integer>> r10 = r(list);
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.u().F()) {
            if (ld.b.q0(next)) {
                List list2 = r10.get(next.getDeviceId());
                if (!ld.b.W(next)) {
                    if (list2 == null) {
                        devicePortItem = new DevicePortItem(next, 0, 1);
                    } else if (list2.size() == 1 && ((Integer) list2.get(0)).intValue() == 0) {
                        devicePortItem = new DevicePortItem(next, 1);
                    } else if (list2.size() == 1 && ((Integer) list2.get(0)).intValue() == 1) {
                        devicePortItem = new DevicePortItem(next, 0);
                    }
                    arrayList.add(devicePortItem);
                } else {
                    arrayList.add(new DevicePortItem(next, D(ld.b.G(next), list2)));
                }
            }
        }
        return arrayList;
    }

    public boolean v0() {
        return this.f60585c.J8(2);
    }

    public String w(EnumVLANMode enumVLANMode) {
        Application application;
        int i10;
        if (enumVLANMode == EnumVLANMode.BRIDGE) {
            application = getApplication();
            i10 = R.string.advanced_bridge_ipv6;
        } else if (enumVLANMode != null && enumVLANMode != EnumVLANMode.CUSTOM) {
            return enumVLANMode == EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE ? "New Zealand UFB" : enumVLANMode == EnumVLANMode.MALAYSIA_CELCOM ? "Malaysia-CELCOM EAST(HOME)" : enumVLANMode == EnumVLANMode.MALAYSIA_TM_UNIFI ? "Malaysia-Unifi" : enumVLANMode.getVlanIspName();
        } else {
            application = getApplication();
            i10 = R.string.location_custom;
        }
        return application.getString(i10);
    }

    public boolean w0(Integer num) {
        return num != null && num.intValue() >= 0 && num.intValue() <= 7;
    }

    public IPTVPortBean x(List<DevicePortItem> list) {
        if (!a0()) {
            return null;
        }
        IPTVPortBean iPTVPortBean = new IPTVPortBean();
        iPTVPortBean.setPortMode(IPTVPortBean.PortMode.WAN);
        iPTVPortBean.setPorts(F(list));
        return iPTVPortBean;
    }

    public boolean x0() {
        return this.f60585c.H8();
    }

    public IPTVWanBean y() {
        VlanBean vlanBean = this.f65912i;
        if (vlanBean == null) {
            return null;
        }
        return vlanBean.getIptvWan();
    }

    public boolean y0(c cVar) {
        if (!(cVar == null || cVar.p() == EnumVLANMode.BRIDGE)) {
            GenericNetwork u10 = this.f60585c.u();
            if (u10.k() > 1) {
                int i10 = 0;
                for (GenericDevice o02 : u10.j()) {
                    if (ld.b.o0(o02)) {
                        i10++;
                        continue;
                    }
                    if (i10 > 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public GenericDevice z() {
        return this.f60585c.j();
    }
}
