package com.tplink.tpm5.component.more.wan.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.wan.adapter.e;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import com.tplink.tpm5.component.more.wan.viewmodel.a1;
import com.tplink.tpm5.component.more.wan.viewmodel.f1;
import com.tplink.tpm5.component.more.wan.viewmodel.v0;
import com.tplink.tpm5.component.quicksetup.bean.DslIspInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.dsl.MeshDslIspChooseFragment;
import gk.aa;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kk.a;
import sb.c;

public class WanIspSettingFragment extends BaseMvvmFragment<aa> {

    /* renamed from: j  reason: collision with root package name */
    private f1 f70629j;

    /* renamed from: k  reason: collision with root package name */
    private v0 f70630k;

    /* renamed from: l  reason: collision with root package name */
    private a1 f70631l;

    /* renamed from: m  reason: collision with root package name */
    private e f70632m;

    /* renamed from: n  reason: collision with root package name */
    private long f70633n = 1;

    /* renamed from: o  reason: collision with root package name */
    private MenuItem f70634o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70635p = false;

    /* renamed from: q  reason: collision with root package name */
    private final List<DslIspProfileBean> f70636q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private DslIspProfileBean f70637r;

    /* renamed from: s  reason: collision with root package name */
    private c f70638s;

    private void A1() {
        MeshDslIspChooseFragment C3 = MeshDslIspChooseFragment.C3((String) null, this.f70637r, this.f70636q, true);
        C3.D3(new v3(this));
        C3.show(getParentFragmentManager(), MeshDslIspChooseFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void B1(Integer num) {
        int i10;
        b.d();
        if (num == null) {
            b.l(requireActivity());
            return;
        }
        if (-2101 == num.intValue() || -2002 == num.intValue()) {
            i10 = R.string.advanced_ipv4_pppoe_invalid_user_pwd;
        } else if (-2102 == num.intValue() || -2003 == num.intValue()) {
            i10 = R.string.advanced_ipv4_pppoe_isp_error;
        } else if (-2103 == num.intValue() || -2004 == num.intValue()) {
            i10 = R.string.advanced_ipv4_pppoe_timeout;
        } else if (-2104 == num.intValue() || -2005 == num.intValue()) {
            i10 = R.string.advanced_ipv4_pppoe_unknow_error;
        } else if (num.intValue() == 0) {
            requireActivity().finish();
            return;
        } else if (-2001 == num.intValue()) {
            i10 = R.string.advanced_ipv6_pppoe_username_empty;
        } else {
            J0().postDelayed(new w3(this), 50);
            return;
        }
        nk.b.D(getString(i10), ((aa) this.f28066b).getRoot());
    }

    private void C1(boolean z10) {
        if (z10) {
            requireActivity().finish();
        }
    }

    private void D1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70633n = arguments.getLong(InternetConnectionActivity.X, 1);
        }
    }

    private void E1() {
        Map<String, DslIspInfoBean.IspInfoBean> dslIspInfoMap;
        DslIspInfoBean dslIspInfoBean = (DslIspInfoBean) a.a(requireActivity(), "wan_isp.json", DslIspInfoBean.class);
        if (dslIspInfoBean != null && dslIspInfoBean.getDslIspInfoMap() != null && (dslIspInfoMap = dslIspInfoBean.getDslIspInfoMap()) != null) {
            this.f70636q.clear();
            DslIspInfoBean.IspInfoBean ispInfoBean = dslIspInfoMap.get(RegionCode.DE.getRegionCode());
            if (ispInfoBean != null && ispInfoBean.getIspProfileList() != null) {
                this.f70636q.addAll(ispInfoBean.getIspProfileList());
            }
        }
    }

    private void F1() {
        ((aa) this.f28066b).f80474c.setOnClickListener(new x3(this));
        e eVar = new e(this);
        this.f70632m = eVar;
        ((aa) this.f28066b).f80476e.setAdapter(eVar);
        T t10 = this.f28066b;
        new d(((aa) t10).f80475d, ((aa) t10).f80476e, new o3()).a();
        ((aa) this.f28066b).f80476e.setOffscreenPageLimit(2);
    }

    private boolean G1() {
        WanIspResult W = this.f70629j.W();
        if (W == null || W.getIsp() == null) {
            return false;
        }
        String name = W.getIsp().getName();
        String type = W.getIsp().getType();
        if (!Objects.equals(type, this.f70637r.getType())) {
            return true;
        }
        if ("custom".equals(type)) {
            return this.f70635p;
        }
        if (!Objects.equals(name, this.f70637r.getIspName())) {
            return true;
        }
        return this.f70635p;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(DslIspProfileBean dslIspProfileBean) {
        if (this.f70637r != null && Objects.equals(dslIspProfileBean.getType(), this.f70637r.getType())) {
            if ("custom".equals(this.f70637r.getType())) {
                return;
            }
            if ("isp".equals(this.f70637r.getType()) && Objects.equals(dslIspProfileBean.getIspName(), this.f70637r.getIspName())) {
                return;
            }
        }
        this.f70637r = dslIspProfileBean;
        ((aa) this.f28066b).f80474c.setContentText("custom".equals(dslIspProfileBean.getType()) ? getString(R.string.location_custom) : this.f70637r.getIspName());
        this.f70629j.h0(this.f70637r);
        S1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1() {
        nk.b.D(getString(R.string.advanced_setting_failed), ((aa) this.f28066b).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f70638s == null) {
            this.f70638s = new c();
        }
        if (!this.f70638s.b(sb.d.b("com/tplink/tpm5/component/more/wan/view/WanIspSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            A1();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K1(TabLayout.g gVar, int i10) {
        gVar.C(i10 != 1 ? R.string.advanced_ipv4 : R.string.advanced_ipv6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(Boolean bool) {
        C1(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(EnumWanConnectType enumWanConnectType) {
        this.f70631l.E(enumWanConnectType);
    }

    private void N1() {
        VlanBean vlanBean;
        QsIspBean qsIspBean;
        QsIspBean isp = this.f70629j.W().getIsp();
        WanIPv6Result U = this.f70629j.U();
        IPv4WanBean T = this.f70629j.T();
        if (!Objects.equals(isp.getType(), this.f70637r.getType()) || (Objects.equals(isp.getType(), this.f70637r.getType()) && "isp".equals(this.f70637r.getType()) && !Objects.equals(isp.getName(), this.f70637r.getIspName()))) {
            VlanBean vlanBean2 = new VlanBean();
            if (this.f70637r.getVlanId() != null) {
                vlanBean2.setEnable(Boolean.TRUE);
                vlanBean2.setId(this.f70637r.getVlanId());
                vlanBean2.setPriority(0);
                vlanBean2.setIspName(this.f70637r.getIspName());
            } else {
                vlanBean2.setEnable(Boolean.FALSE);
            }
            QsIspBean qsIspBean2 = new QsIspBean();
            qsIspBean2.setCountry(RegionCode.DE.getRegionCode());
            qsIspBean2.setName(this.f70637r.getIspName());
            qsIspBean2.setType(this.f70637r.getType());
            QsIspBean qsIspBean3 = qsIspBean2;
            vlanBean = vlanBean2;
            qsIspBean = qsIspBean3;
        } else {
            qsIspBean = null;
            vlanBean = null;
        }
        WanIspResult wanIspResult = new WanIspResult();
        if (T != null) {
            WanIPv4Result wanIPv4Result = new WanIPv4Result();
            wanIPv4Result.setIPv4WanBean(T);
            wanIspResult.setIpv4(wanIPv4Result);
        }
        wanIspResult.setIpv6(U);
        wanIspResult.setIsp(qsIspBean);
        wanIspResult.setVlan(vlanBean);
        this.f70629j.i0(wanIspResult);
    }

    /* access modifiers changed from: private */
    public void O1(Boolean bool) {
        this.f70635p = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public void P1(List<Long> list) {
        this.f70632m.y(list);
        if (list != null) {
            ((aa) this.f28066b).f80475d.setVisibility(list.size() < 2 ? 8 : 0);
        }
    }

    /* access modifiers changed from: private */
    public void Q1(Boolean bool) {
        MenuItem menuItem = this.f70634o;
        if (menuItem != null) {
            menuItem.setEnabled(Boolean.TRUE.equals(bool));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void R1(com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x007f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r0 = r5.getIsp()
            if (r0 != 0) goto L_0x000a
            goto L_0x007f
        L_0x000a:
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r0 = r5.getIsp()
            java.lang.String r0 = r0.getName()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean r5 = r5.getIsp()
            java.lang.String r5 = r5.getType()
            java.lang.String r1 = "custom"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x002a
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r5 = new com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean
            r5.<init>((java.lang.String) r1)
        L_0x0027:
            r4.f70637r = r5
            goto L_0x0052
        L_0x002a:
            java.util.List<com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean> r5 = r4.f70636q
            java.util.Iterator r5 = r5.iterator()
        L_0x0030:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x0048
            java.lang.Object r2 = r5.next()
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r2 = (com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean) r2
            java.lang.String r3 = r2.getIspName()
            boolean r3 = java.util.Objects.equals(r0, r3)
            if (r3 == 0) goto L_0x0030
            r4.f70637r = r2
        L_0x0048:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r5 = r4.f70637r
            if (r5 != 0) goto L_0x0052
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r5 = new com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean
            r5.<init>((java.lang.String) r1)
            goto L_0x0027
        L_0x0052:
            T r5 = r4.f28066b
            gk.aa r5 = (gk.aa) r5
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f80474c
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r4.f70637r
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x006c
            r0 = 2131954719(0x7f130c1f, float:1.9545945E38)
            java.lang.String r0 = r4.getString(r0)
            goto L_0x0072
        L_0x006c:
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r4.f70637r
            java.lang.String r0 = r0.getIspName()
        L_0x0072:
            r5.setContentText((java.lang.String) r0)
            com.tplink.tpm5.component.more.wan.viewmodel.f1 r5 = r4.f70629j
            com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean r0 = r4.f70637r
            r5.h0(r0)
            r4.S1()
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.view.WanIspSettingFragment.R1(com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult):void");
    }

    private void S1() {
        WanIspResult W = this.f70629j.W();
        if (W != null && W.getIsp() != null && this.f70637r != null) {
            WanIPv4Result ipv4 = W.getIpv4();
            WanIPv6Result ipv6 = W.getIpv6();
            QsIspBean isp = W.getIsp();
            IPv4InfoBean K = this.f70629j.K(ipv4, isp);
            IPv6InfoBean L = this.f70629j.L(ipv6, isp);
            if (!(K.getIPv4WanBean() == null || K.getIPv4WanBean().getWanConnectType() == null)) {
                this.f70631l.E(K.getIPv4WanBean().getWanConnectType());
            }
            this.f70630k.F(K);
            this.f70631l.F(L);
        }
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return G1();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((aa) this.f28066b).f80476e.setCurrentItem(this.f70633n == 1 ? 0 : 1, true);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        E1();
        this.f70629j = (f1) new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity())).a(f1.class);
        this.f70630k = (v0) new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity())).a(v0.class);
        this.f70631l = (a1) new w0((androidx.lifecycle.a1) requireActivity(), (w0.b) new i(requireActivity())).a(a1.class);
        this.f70629j.f().j(getViewLifecycleOwner(), new n3(this));
        this.f70629j.j().j(getViewLifecycleOwner(), new p3(this));
        this.f70629j.e().j(getViewLifecycleOwner(), new q3(this));
        this.f70629j.Y().j(getViewLifecycleOwner(), new r3(this));
        this.f70629j.S().j(getViewLifecycleOwner(), new s3(this));
        this.f70629j.R().j(getViewLifecycleOwner(), new t3(this));
        this.f70630k.h().j(getViewLifecycleOwner(), new u3(this));
        this.f70629j.V();
        D1();
        F1();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f70634o = findItem;
        findItem.setEnabled(this.f70635p);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        N1();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: z1 */
    public aa q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return aa.d(layoutInflater, viewGroup, false);
    }
}
