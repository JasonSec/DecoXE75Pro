package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.quicksetup.adapter.f;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import gk.wt;
import java.util.ArrayList;

public class MeshIPv6SelectFragment extends BaseMvvmModalSheet<wt> {
    public static final String E3 = "data_detail";
    public static final int E4 = 1;
    public static final int M3 = 0;
    public static final int M4 = 2;
    private static final String O2 = "extra_ipv4_connect_type";
    public static final int S4 = 3;
    private static final String V2 = "extra_ipv6_6rd_dial_support";

    /* renamed from: w3  reason: collision with root package name */
    public static final String f77419w3 = "data_type";
    private int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private QsWanIPv6Bean f77420b2 = null;

    /* renamed from: i2  reason: collision with root package name */
    private String f77421i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f77422v2 = false;

    /* renamed from: w2  reason: collision with root package name */
    private f f77423w2;

    /* renamed from: x2  reason: collision with root package name */
    private d f77424x2;

    /* renamed from: y2  reason: collision with root package name */
    private sb.c f77425y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((wt) MeshIPv6SelectFragment.this.Y).f86308e.setError((CharSequence) null);
            if (((wt) MeshIPv6SelectFragment.this.Y).f86309f.getError() == MeshIPv6SelectFragment.this.getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns)) {
                ((wt) MeshIPv6SelectFragment.this.Y).f86309f.setError((CharSequence) null);
            }
            MeshIPv6SelectFragment meshIPv6SelectFragment = MeshIPv6SelectFragment.this;
            meshIPv6SelectFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(((wt) meshIPv6SelectFragment.Y).f86308e.getText()) && TextUtils.isEmpty(((wt) MeshIPv6SelectFragment.this.Y).f86309f.getError())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            ((wt) MeshIPv6SelectFragment.this.Y).f86309f.setError((CharSequence) null);
            MeshIPv6SelectFragment meshIPv6SelectFragment = MeshIPv6SelectFragment.this;
            meshIPv6SelectFragment.h2(Boolean.valueOf(TextUtils.isEmpty(((wt) meshIPv6SelectFragment.Y).f86308e.getError()) && !TextUtils.isEmpty(((wt) MeshIPv6SelectFragment.this.Y).f86309f.getText())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f77428a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f77429b;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|(2:11|12)|13|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f77429b = r0
                r1 = 1
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r2 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.ND_PROXY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f77429b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.SLAAC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f77429b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.DHCPV6     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f77429b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType.RDNSS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType[] r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f77428a = r3
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATEFUL     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f77428a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r3 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.STATELESS     // Catch:{ NoSuchFieldError -> 0x004e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f77428a     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType.NON_ADDRESS     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshIPv6SelectFragment.c.<clinit>():void");
        }
    }

    public interface d {
        void a(QsWanIPv6Bean qsWanIPv6Bean);
    }

    @NonNull
    private ArrayList<Integer> J3() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_nd_proxy));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_dhcp_v6));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_assigned_type_slaac_rdnss));
        return arrayList;
    }

    @NonNull
    private ArrayList<Integer> K3() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_dynamic_ip));
        arrayList.add(Integer.valueOf(R.string.advanced_pppoe));
        boolean z10 = !"v6_plus".equals(this.f77421i2) && !"ocn".equals(this.f77421i2) && !DialType.MAP_E_V6_PLUS.equals(this.f77421i2) && !DialType.MAP_E_IPV6_OPTION.equals(this.f77421i2) && !DialType.MAP_E_OCN.equals(this.f77421i2);
        if (z10) {
            arrayList.add(Integer.valueOf(R.string.advanced_tunnel_6to4));
        }
        if (("dynamic_ip".equals(this.f77421i2) || "static_ip".equals(this.f77421i2) || "pppoe".equals(this.f77421i2)) && this.f77422v2) {
            arrayList.add(Integer.valueOf(R.string.advanced_6rd));
        }
        if (z10) {
            arrayList.add(Integer.valueOf(R.string.advanced_bridge_ipv6));
        }
        return arrayList;
    }

    @NonNull
    private ArrayList<Integer> L3() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_auto));
        arrayList.add(Integer.valueOf(R.string.internet_connection_dns_manual));
        return arrayList;
    }

    @NonNull
    private ArrayList<Integer> M3() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(R.string.advanced_address_stateful));
        arrayList.add(Integer.valueOf(R.string.advanced_get_ipv6_stateless));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_non_address));
        arrayList.add(Integer.valueOf(R.string.advanced_ipv6_address_type_auto));
        return arrayList;
    }

    private QsWanIPv6Bean N3() {
        int g10 = this.f77423w2.g();
        int i10 = this.V1;
        if (i10 == 0) {
            h4(g10);
        } else if (i10 == 1) {
            k4(g10);
        } else if (i10 == 2) {
            i4(g10);
        } else if (i10 == 3) {
            m4(g10);
        }
        return this.f77420b2;
    }

    private int O3(EnumWanAssignedType enumWanAssignedType) {
        int i10;
        if (enumWanAssignedType == null || (i10 = c.f77429b[enumWanAssignedType.ordinal()]) == 1) {
            return R.string.advanced_ipv6_assigned_type_nd_proxy;
        }
        if (i10 == 2) {
            return R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp;
        }
        if (i10 == 3) {
            return R.string.advanced_ipv6_assigned_type_dhcp_v6;
        }
        if (i10 != 4) {
            return 0;
        }
        return R.string.advanced_ipv6_assigned_type_slaac_rdnss;
    }

    private int P3(String str) {
        if (str == null) {
            return R.string.advanced_dynamic_ip;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1380801655:
                if (str.equals("bridge")) {
                    c10 = 0;
                    break;
                }
                break;
            case -365495994:
                if (str.equals("pppoev6")) {
                    c10 = 1;
                    break;
                }
                break;
            case 55528:
                if (str.equals(DialType.IPV6_6RD)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1723683:
                if (str.equals("6to4")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return R.string.advanced_bridge_ipv6;
            case 1:
                return R.string.advanced_pppoe;
            case 2:
                return R.string.advanced_6rd;
            case 3:
                return R.string.advanced_tunnel_6to4;
            default:
                return R.string.advanced_dynamic_ip;
        }
    }

    private int Q3(Boolean bool) {
        return Boolean.FALSE.equals(bool) ? R.string.internet_connection_dns_manual : R.string.advanced_ipv6_address_type_auto;
    }

    private int R3(EnumIPv6AddressType enumIPv6AddressType) {
        if (enumIPv6AddressType == null) {
            return R.string.advanced_ipv6_address_type_auto;
        }
        int i10 = c.f77428a[enumIPv6AddressType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? R.string.advanced_ipv6_address_type_auto : R.string.advanced_ipv6_address_type_non_address : R.string.advanced_get_ipv6_stateless : R.string.advanced_address_stateful;
    }

    private void S3() {
        int i10 = this.V1;
        if (!(i10 == 0 || i10 == 1)) {
            if (i10 == 2) {
                T3();
                return;
            } else if (i10 != 3) {
                return;
            }
        }
        l4();
    }

    private void T3() {
        if (this.f77423w2.g() != R.string.internet_connection_dns_manual || I3()) {
            l4();
        }
    }

    private void U3() {
        C2(Integer.valueOf(R.string.advanced_ipv6_assigned_type_title));
        f fVar = new f(J3(), Integer.valueOf(O3(this.f77420b2.getLanAssignedType())));
        this.f77423w2 = fVar;
        fVar.setHasStableIds(true);
        ((wt) this.Y).f86307d.setAdapter(this.f77423w2);
        ((wt) this.Y).f86307d.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    private void V3() {
        C2(Integer.valueOf(R.string.advanced_internet_connection_type));
        f fVar = new f(K3(), Integer.valueOf(P3(this.f77420b2.getDialType())));
        this.f77423w2 = fVar;
        ((wt) this.Y).f86307d.setAdapter(fVar);
    }

    private void W3() {
        C2(Integer.valueOf(R.string.internet_connection_dns_address));
        ArrayList<Integer> L3 = L3();
        int Q3 = Q3(this.f77420b2.getEnableAutoDNS());
        f fVar = new f(L3, Integer.valueOf(Q3));
        this.f77423w2 = fVar;
        fVar.l(new k(this));
        this.f77423w2.setHasStableIds(true);
        ((wt) this.Y).f86307d.setAdapter(this.f77423w2);
        ((wt) this.Y).f86307d.setItemAnimator((RecyclerView.ItemAnimator) null);
        j4(Q3);
        IPInfoBean ipInfoBean = this.f77420b2.getIpInfoBean();
        String str = "";
        String primaryDNS = (ipInfoBean == null || ipInfoBean.getPrimaryDNS() == null) ? str : ipInfoBean.getPrimaryDNS();
        if (!(ipInfoBean == null || ipInfoBean.getSecondaryDNS() == null)) {
            str = ipInfoBean.getSecondaryDNS();
        }
        ((wt) this.Y).f86308e.setText(primaryDNS);
        ((wt) this.Y).f86309f.setText(str);
        Y3();
    }

    private void X3() {
        C2(Integer.valueOf(R.string.advanced_get_ipv6_address));
        f fVar = new f(M3(), Integer.valueOf(R3(this.f77420b2.getAddressType())));
        this.f77423w2 = fVar;
        ((wt) this.Y).f86307d.setAdapter(fVar);
    }

    private void Y3() {
        ((wt) this.Y).f86308e.addTextChangedListener(new a());
        ((wt) this.Y).f86309f.addTextChangedListener(new b());
        if (((wt) this.Y).f86308e.getEditText() != null) {
            ((wt) this.Y).f86308e.getEditText().setImeOptions(5);
            ((wt) this.Y).f86308e.getEditText().setOnFocusChangeListener(new l(this));
        }
        if (((wt) this.Y).f86309f.getEditText() != null) {
            ((wt) this.Y).f86309f.getEditText().setImeOptions(6);
            ((wt) this.Y).f86309f.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            ((wt) this.Y).f86309f.getEditText().setOnFocusChangeListener(new m(this));
        }
    }

    private void Z3() {
        if (this.f77420b2 != null) {
            int i10 = this.V1;
            if (i10 == 0) {
                V3();
            } else if (i10 == 1) {
                X3();
            } else if (i10 == 2) {
                W3();
            } else if (i10 == 3) {
                U3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(TPModalBottomSheet tPModalBottomSheet) {
        S3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        Integer num;
        if (this.f77425y2 == null) {
            this.f77425y2 = new sb.c();
        }
        if (!this.f77425y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshIPv6SelectFragment", "lambda$initDnsAddressView$1", new Object[]{view})) && (num = (Integer) view.getTag()) != null) {
            j4(num.intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view, boolean z10) {
        if (z10) {
            ((wt) this.Y).f86308e.getEditText().setSelection(((wt) this.Y).f86308e.getText().length());
        } else if (this.f77423w2.g() == R.string.internet_connection_dns_manual && !TextUtils.isEmpty(((wt) this.Y).f86308e.getText())) {
            H3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view, boolean z10) {
        if (z10) {
            ((wt) this.Y).f86309f.getEditText().setSelection(((wt) this.Y).f86309f.getText().length());
        } else if (this.f77423w2.g() == R.string.internet_connection_dns_manual && !TextUtils.isEmpty(((wt) this.Y).f86308e.getText())) {
            H3();
        }
    }

    @NonNull
    public static MeshIPv6SelectFragment e4(int i10, QsWanIPv6Bean qsWanIPv6Bean) {
        Bundle bundle = new Bundle();
        bundle.putInt(f77419w3, i10);
        bundle.putSerializable(E3, qsWanIPv6Bean);
        MeshIPv6SelectFragment meshIPv6SelectFragment = new MeshIPv6SelectFragment();
        meshIPv6SelectFragment.setArguments(bundle);
        return meshIPv6SelectFragment;
    }

    @NonNull
    public static MeshIPv6SelectFragment f4(int i10, QsWanIPv6Bean qsWanIPv6Bean, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f77419w3, i10);
        bundle.putSerializable(E3, qsWanIPv6Bean);
        bundle.putString(O2, str);
        bundle.putBoolean(V2, z10);
        MeshIPv6SelectFragment meshIPv6SelectFragment = new MeshIPv6SelectFragment();
        meshIPv6SelectFragment.setArguments(bundle);
        return meshIPv6SelectFragment;
    }

    private void h4(int i10) {
        String str = i10 == R.string.advanced_dynamic_ip ? "dynamic_ipv6" : i10 == R.string.advanced_pppoe ? "pppoev6" : i10 == R.string.advanced_tunnel_6to4 ? "6to4" : i10 == R.string.advanced_bridge_ipv6 ? "bridge" : i10 == R.string.advanced_6rd ? DialType.IPV6_6RD : null;
        if (str != null) {
            this.f77420b2.setDialType(str);
        }
    }

    private void i4(int i10) {
        if (i10 != R.string.internet_connection_dns_manual || !TextUtils.isEmpty(((wt) this.Y).f86308e.getError()) || !TextUtils.isEmpty(((wt) this.Y).f86309f.getError()) || TextUtils.isEmpty(((wt) this.Y).f86308e.getText())) {
            this.f77420b2.setEnableAutoDNS(Boolean.TRUE);
            this.f77420b2.setIpInfoBean((IPInfoBean) null);
            return;
        }
        this.f77420b2.setEnableAutoDNS(Boolean.FALSE);
        IPInfoBean iPInfoBean = new IPInfoBean();
        iPInfoBean.setPrimaryDNS(((wt) this.Y).f86308e.getText());
        iPInfoBean.setSecondaryDNS(((wt) this.Y).f86309f.getText());
        this.f77420b2.setIpInfoBean(iPInfoBean);
    }

    private void j4(int i10) {
        if (i10 == R.string.internet_connection_dns_manual) {
            ((wt) this.Y).f86306c.setVisibility(0);
            I3();
            return;
        }
        ((wt) this.Y).f86306c.setVisibility(8);
        h2(Boolean.TRUE);
    }

    private void k4(int i10) {
        EnumIPv6AddressType enumIPv6AddressType = i10 == R.string.advanced_address_stateful ? EnumIPv6AddressType.STATEFUL : i10 == R.string.advanced_get_ipv6_stateless ? EnumIPv6AddressType.STATELESS : i10 == R.string.advanced_ipv6_address_type_non_address ? EnumIPv6AddressType.NON_ADDRESS : i10 == R.string.advanced_ipv6_address_type_auto ? EnumIPv6AddressType.AUTO : null;
        if (enumIPv6AddressType != null) {
            this.f77420b2.setAddressType(enumIPv6AddressType);
        }
    }

    private void l4() {
        QsWanIPv6Bean N3 = N3();
        d dVar = this.f77424x2;
        if (dVar != null) {
            dVar.a(N3);
        }
        dismiss();
    }

    private void m4(int i10) {
        EnumWanAssignedType enumWanAssignedType = i10 == R.string.advanced_ipv6_assigned_type_nd_proxy ? EnumWanAssignedType.ND_PROXY : i10 == R.string.advanced_ipv6_assigned_type_slaac_stateless_dhcp ? EnumWanAssignedType.SLAAC : i10 == R.string.advanced_ipv6_assigned_type_dhcp_v6 ? EnumWanAssignedType.DHCPV6 : i10 == R.string.advanced_ipv6_assigned_type_slaac_rdnss ? EnumWanAssignedType.RDNSS : null;
        if (enumWanAssignedType != null) {
            this.f77420b2.setLanAssignedType(enumWanAssignedType);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: G3 */
    public wt G2(@NonNull View view, @Nullable Bundle bundle) {
        return wt.a(view);
    }

    public void H3() {
        Boolean bool;
        TPTextField tPTextField;
        String string;
        String text = ((wt) this.Y).f86308e.getText();
        String text2 = ((wt) this.Y).f86309f.getText();
        if (!vd.b.k(text)) {
            tPTextField = ((wt) this.Y).f86308e;
        } else if (!TextUtils.isEmpty(text2) && !vd.b.k(text2)) {
            tPTextField = ((wt) this.Y).f86309f;
        } else if (text.equals(text2)) {
            tPTextField = ((wt) this.Y).f86309f;
            string = getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns);
            tPTextField.setError((CharSequence) string);
            bool = Boolean.FALSE;
            h2(bool);
        } else {
            bool = Boolean.TRUE;
            h2(bool);
        }
        string = getString(R.string.advanced_ip_invalid);
        tPTextField.setError((CharSequence) string);
        bool = Boolean.FALSE;
        h2(bool);
    }

    public boolean I3() {
        String text = ((wt) this.Y).f86308e.getText();
        String text2 = ((wt) this.Y).f86309f.getText();
        boolean z10 = false;
        boolean z11 = !TextUtils.isEmpty(text) || !TextUtils.isEmpty(text2);
        if (!TextUtils.isEmpty(text) && !vd.b.k(text)) {
            ((wt) this.Y).f86308e.setError((CharSequence) getString(R.string.advanced_ip_invalid));
            z11 = false;
        }
        if (!TextUtils.isEmpty(text2) && !vd.b.k(text2)) {
            ((wt) this.Y).f86309f.setError((CharSequence) getString(R.string.advanced_ip_invalid));
            z11 = false;
        }
        if (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2) || !text.equals(text2) || !TextUtils.isEmpty(((wt) this.Y).f86309f.getError())) {
            z10 = z11;
        } else {
            ((wt) this.Y).f86309f.setError((CharSequence) getString(R.string.advanced_ipv4_pri_dns_conflict_with_sec_dns));
        }
        h2(Boolean.valueOf(z10));
        return z10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        R1(false);
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_wan_ipv6_select));
        V1(new j(this));
    }

    public void g4(d dVar) {
        this.f77424x2 = dVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V1 = arguments.getInt(f77419w3);
            this.f77420b2 = (QsWanIPv6Bean) arguments.getSerializable(E3);
            this.f77421i2 = arguments.getString(O2, (String) null);
            this.f77422v2 = arguments.getBoolean(V2, false);
        }
        Z3();
    }
}
