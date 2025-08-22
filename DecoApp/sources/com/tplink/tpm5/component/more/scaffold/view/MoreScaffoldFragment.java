package com.tplink.tpm5.component.more.scaffold.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.scaffold.adapter.ToolsAdapter;
import com.tplink.tpm5.component.more.scaffold.adapter.c;
import com.tplink.tpm5.component.more.scaffold.adapter.d;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel;
import com.tplink.tpm5.component.more.scaffold.viewmodel.n0;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.web.ThirdPartySubscribeActivity;
import gk.sc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MoreScaffoldFragment extends BaseFragment<sc> {

    /* renamed from: l  reason: collision with root package name */
    private c f64763l;

    /* renamed from: m  reason: collision with root package name */
    private ToolsAdapter f64764m;

    /* renamed from: n  reason: collision with root package name */
    private d f64765n;

    /* renamed from: o  reason: collision with root package name */
    private d f64766o;

    /* renamed from: p  reason: collision with root package name */
    private n0 f64767p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public SearchModuleViewModel f64768q;

    /* renamed from: r  reason: collision with root package name */
    private sc f64769r;

    /* renamed from: s  reason: collision with root package name */
    private NetworkErrorTipsFragment f64770s;

    /* renamed from: t  reason: collision with root package name */
    private g<Intent> f64771t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public long f64772u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public String f64773v;

    /* renamed from: w  reason: collision with root package name */
    private sb.c f64774w;

    class a implements TPMaterialSearchView.g {
        a() {
        }

        public void a() {
            sk.c.k().u(a.b.f59292k, a.C0470a.Q1);
        }

        public void b() {
            long unused = MoreScaffoldFragment.this.f64772u = System.currentTimeMillis() / 1000;
            ArrayList arrayList = new ArrayList();
            if (!(MoreScaffoldFragment.this.f64768q == null || MoreScaffoldFragment.this.f64768q.m().f() == null)) {
                for (MoreFunctionComponent searchContent : new ArrayList(MoreScaffoldFragment.this.f64768q.m().f().a().keySet())) {
                    arrayList.add(searchContent.getSearchContent(MoreScaffoldFragment.this.getContext()));
                }
            }
            p.t().J1(arrayList);
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            String unused = MoreScaffoldFragment.this.f64773v = str;
            MoreScaffoldFragment.this.f64768q.k(str);
            return true;
        }

        public boolean onQueryTextSubmit(String str) {
            String unused = MoreScaffoldFragment.this.f64773v = str;
            MoreScaffoldFragment.this.f64768q.k(str);
            return true;
        }
    }

    private void M1() {
        if (getChildFragmentManager().s0(TPSearchBar.f46655w3) != null) {
            ((sc) this.f21616j).f85271g.J();
        }
    }

    private g<Intent> N1() {
        return registerForActivityResult(new b.n(), new f0(this));
    }

    private void O1(Class<? extends Activity> cls, Bundle bundle) {
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), cls);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            startActivity(intent);
        }
    }

    private void P1() {
        if (this.f64771t != null) {
            Intent intent = new Intent(getContext(), ThirdPartySubscribeActivity.class);
            intent.putExtra("entry", a.c.C4);
            this.f64771t.b(intent);
        }
    }

    private void Q1(MoreFunctionComponent moreFunctionComponent, boolean z10) {
        String str;
        if (this.f64767p.J() && (MoreFunctionComponent.NETWORK_OPTIMIZATION.equals(moreFunctionComponent) || MoreFunctionComponent.NETWORK_PERFORMANCE_OPTIMIZATION.equals(moreFunctionComponent) || MoreFunctionComponent.WPS.equals(moreFunctionComponent))) {
            n2(moreFunctionComponent);
        } else if (moreFunctionComponent.isSubmoduleSupport()) {
            U0(moreFunctionComponent.getSubmoduleUrl(), moreFunctionComponent.getBundle());
        } else {
            String id2 = moreFunctionComponent.getId();
            id2.hashCode();
            char c10 = 65535;
            switch (id2.hashCode()) {
                case -1636370390:
                    if (id2.equals("MONTHLY_REPORT_AVIRA")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 1214607347:
                    if (id2.equals("QOS_DPI")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1679842737:
                    if (id2.equals("ECO_MODE")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    if (!this.f64767p.A()) {
                        str = "tplink://modular.platform/feature/report/avira_report";
                        break;
                    } else {
                        str = "tplink://modular.platform/feature/report/dpi_report";
                        break;
                    }
                case 1:
                    str = "tplink://modular.platform/feature/qos/dpi_qos";
                    break;
                case 2:
                    str = "tplink://modular.platform/feature/more/ecomode/general";
                    break;
                default:
                    O1(moreFunctionComponent.getComponentTarget(), moreFunctionComponent.getBundle());
                    break;
            }
            T0(str);
            if (z10) {
                M1();
                sk.c.k().v(a.b.f59289j, a.C0470a.U, moreFunctionComponent.getSearchLabel(requireContext()));
                return;
            }
            this.f64767p.Y(moreFunctionComponent);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d8, code lost:
        O0(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00dc, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00dd, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00df, code lost:
        sk.c.k().v(com.tplink.tpm5.component.analysis.a.b.f59289j, "ActionEntry", java.lang.String.format(java.util.Locale.US, com.tplink.tpm5.component.analysis.a.c.B, new java.lang.Object[]{r1}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R1(int r5) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r1 = "reportsTM"
            switch(r5) {
                case 3: goto L_0x00d6;
                case 4: goto L_0x00d3;
                case 5: goto L_0x00b4;
                case 6: goto L_0x00ac;
                case 7: goto L_0x00a6;
                case 8: goto L_0x00a6;
                case 9: goto L_0x0095;
                case 10: goto L_0x008d;
                case 11: goto L_0x0085;
                case 12: goto L_0x007d;
                case 13: goto L_0x0074;
                case 14: goto L_0x006b;
                case 15: goto L_0x0062;
                case 16: goto L_0x0059;
                case 17: goto L_0x0050;
                case 18: goto L_0x0047;
                case 19: goto L_0x003e;
                case 20: goto L_0x0035;
                case 21: goto L_0x002c;
                case 22: goto L_0x0023;
                case 23: goto L_0x0008;
                default: goto L_0x0006;
            }
        L_0x0006:
            goto L_0x00dc
        L_0x0008:
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            boolean r5 = r5.F()
            if (r5 == 0) goto L_0x001a
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            r5.U(r0)
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            r5.V()
        L_0x001a:
            java.lang.Class<com.tplink.tpm5.component.account.about.view.DiscoverActivity> r5 = com.tplink.tpm5.component.account.about.view.DiscoverActivity.class
            r4.O0(r5)
            java.lang.String r1 = "discover"
            goto L_0x00dd
        L_0x0023:
            java.lang.Class<com.tplink.tpm5.component.network.client.view.ClientAccessControlActivity> r5 = com.tplink.tpm5.component.network.client.view.ClientAccessControlActivity.class
            r4.O0(r5)
            java.lang.String r1 = "wifiAccessControl"
            goto L_0x00dd
        L_0x002c:
            java.lang.String r5 = "tplink://modular.platform/feature/more/ecomode/general"
            r4.T0(r5)
            java.lang.String r1 = "ecoMode"
            goto L_0x00dd
        L_0x0035:
            java.lang.String r5 = "tplink://modular.platform/feature/more/ecomode"
            r4.T0(r5)
            java.lang.String r1 = "ecoModeAdvanced"
            goto L_0x00dd
        L_0x003e:
            java.lang.Class<com.tplink.tpm5.component.network.client.view.ClientBlockListActivity> r5 = com.tplink.tpm5.component.network.client.view.ClientBlockListActivity.class
            r4.O0(r5)
            java.lang.String r1 = "blockList"
            goto L_0x00dd
        L_0x0047:
            java.lang.Class<com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity> r5 = com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity.class
            r4.O0(r5)
            java.lang.String r1 = "dataSettings"
            goto L_0x00dd
        L_0x0050:
            java.lang.Class<com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity> r5 = com.tplink.tpm5.component.more.wireless.view.WirelessGuestHomeActivity.class
            r4.O0(r5)
            java.lang.String r1 = "guest"
            goto L_0x00dd
        L_0x0059:
            java.lang.Class<com.tplink.tpm5.component.more.wireless.view.WirelessHomeActivity> r5 = com.tplink.tpm5.component.more.wireless.view.WirelessHomeActivity.class
            r4.O0(r5)
            java.lang.String r1 = "wifi"
            goto L_0x00dd
        L_0x0062:
            java.lang.Class<com.tplink.tpm5.component.more.pair.view.PairActivity> r5 = com.tplink.tpm5.component.more.pair.view.PairActivity.class
            r4.O0(r5)
            java.lang.String r1 = "pair"
            goto L_0x00dd
        L_0x006b:
            java.lang.Class<com.tplink.tpm5.component.more.voip.voicemail.view.VoiceMailActivity> r5 = com.tplink.tpm5.component.more.voip.voicemail.view.VoiceMailActivity.class
            r4.O0(r5)
            java.lang.String r1 = "voiceMail"
            goto L_0x00dd
        L_0x0074:
            java.lang.Class<com.tplink.tpm5.component.more.sms.view.SmsActivity> r5 = com.tplink.tpm5.component.more.sms.view.SmsActivity.class
            r4.O0(r5)
            java.lang.String r1 = "sms"
            goto L_0x00dd
        L_0x007d:
            java.lang.Class<com.tplink.tpm5.component.more.avs.view.AvsActivity> r5 = com.tplink.tpm5.component.more.avs.view.AvsActivity.class
            r4.O0(r5)
            java.lang.String r1 = "avs"
            goto L_0x00dd
        L_0x0085:
            java.lang.String r5 = "tplink://modular.platform/feature/qos/dpi_qos"
            r4.T0(r5)
            java.lang.String r1 = "qosDPI"
            goto L_0x00dd
        L_0x008d:
            java.lang.Class<com.tplink.tpm5.component.network.qos.view.QosAviraActivity> r5 = com.tplink.tpm5.component.network.qos.view.QosAviraActivity.class
            r4.O0(r5)
            java.lang.String r1 = "qosAvira"
            goto L_0x00dd
        L_0x0095:
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            boolean r5 = r5.G()
            if (r5 == 0) goto L_0x00a0
            java.lang.String r5 = "qosHomecare"
            goto L_0x00a2
        L_0x00a0:
            java.lang.String r5 = "qosTM"
        L_0x00a2:
            r1 = r5
            java.lang.Class<com.tplink.tpm5.component.network.qos.view.QoSSettingActivity> r5 = com.tplink.tpm5.component.network.qos.view.QoSSettingActivity.class
            goto L_0x00d8
        L_0x00a6:
            java.lang.Class<com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity> r5 = com.tplink.tpm5.component.more.speedtest.view.SpeedTestActivity.class
            r4.O0(r5)
            goto L_0x00dc
        L_0x00ac:
            java.lang.Class<com.tplink.tpm5.component.more.lab.LaboratoryFeatureActivity> r5 = com.tplink.tpm5.component.more.lab.LaboratoryFeatureActivity.class
            r4.O0(r5)
            java.lang.String r1 = "decoLab"
            goto L_0x00dd
        L_0x00b4:
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            boolean r5 = r5.A()
            if (r5 == 0) goto L_0x00bf
            java.lang.String r5 = "reportsDPI"
            goto L_0x00c1
        L_0x00bf:
            java.lang.String r5 = "reportsAvira"
        L_0x00c1:
            r1 = r5
            com.tplink.tpm5.component.more.scaffold.viewmodel.n0 r5 = r4.f64767p
            boolean r5 = r5.A()
            if (r5 == 0) goto L_0x00cd
            java.lang.String r5 = "tplink://modular.platform/feature/report/dpi_report"
            goto L_0x00cf
        L_0x00cd:
            java.lang.String r5 = "tplink://modular.platform/feature/report/avira_report"
        L_0x00cf:
            r4.T0(r5)
            goto L_0x00dd
        L_0x00d3:
            java.lang.Class<com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportSettingActivity> r5 = com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportSettingActivity.class
            goto L_0x00d8
        L_0x00d6:
            java.lang.Class<com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity> r5 = com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity.class
        L_0x00d8:
            r4.O0(r5)
            goto L_0x00dd
        L_0x00dc:
            r1 = 0
        L_0x00dd:
            if (r1 == 0) goto L_0x00f7
            sk.c r5 = sk.c.k()
            java.util.Locale r2 = java.util.Locale.US
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r0] = r1
            java.lang.String r0 = "%s-Card"
            java.lang.String r0 = java.lang.String.format(r2, r0, r3)
            java.lang.String r1 = "CategoryMore"
            java.lang.String r2 = "ActionEntry"
            r5.v(r1, r2, r0)
        L_0x00f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.view.MoreScaffoldFragment.R1(int):void");
    }

    private void S1() {
        if (this.f64767p.I()) {
            this.f64767p.y();
            this.f64771t = N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view, MoreFunctionComponent moreFunctionComponent) {
        this.f64768q.r(this.f64763l.m(moreFunctionComponent));
        Q1(moreFunctionComponent, true);
        p.t().z3(this.f64773v, (System.currentTimeMillis() / 1000) - this.f64772u, moreFunctionComponent.getSearchContent(getContext()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$1", new Object[]{view}))) {
            MoreFunctionComponent moreFunctionComponent = (MoreFunctionComponent) view.getTag();
            sk.c.k().u(a.b.f59292k, a.C0470a.M1);
            if (moreFunctionComponent != null) {
                this.f64768q.r(this.f64763l.m(moreFunctionComponent));
                Q1(moreFunctionComponent, true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(boolean z10) {
        this.f64767p.T(z10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W1(String str) {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$3", new Object[]{view}))) {
            R1(((Integer) view.getTag()).intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$4", new Object[]{view}))) {
            Q1((MoreFunctionComponent) view.getTag(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$5", new Object[]{view}))) {
            Q1((MoreFunctionComponent) view.getTag(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$6", new Object[]{view}))) {
            m2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b2() {
        return com.tplink.design.util.accessibility.g.s(this.f64769r.f85278n.getText().toString(), this.f64769r.f85277m.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$8", new Object[]{view}))) {
            P1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.f64774w == null) {
            this.f64774w = new sb.c();
        }
        if (!this.f64774w.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/MoreScaffoldFragment", "lambda$bindView$9", new Object[]{view}))) {
            this.f64767p.X();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(ActivityResult activityResult) {
        String stringExtra;
        if (activityResult.c() == -1 && activityResult.b() != null && (stringExtra = activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69807x1)) != null) {
            Intent intent = new Intent(getContext(), VPNClientActivity.class);
            intent.putExtra(ThirdPartySubscribeActivity.f69807x1, stringExtra);
            intent.putExtra(ThirdPartySubscribeActivity.f69808y1, activityResult.b().getStringExtra(ThirdPartySubscribeActivity.f69808y1));
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(DialogInterface dialogInterface, int i10) {
        if (isAdded()) {
            T0("tplink://modular.platform/feature/more/ecomode/general");
        }
        M1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(Triple triple) {
        this.f64764m.p((List) triple.getFirst());
        this.f64765n.h((List) triple.getSecond());
        this.f64766o.h((List) triple.getThird());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(com.tplink.tpm5.component.more.scaffold.bean.a aVar) {
        String str;
        this.f64763l.p(aVar);
        if (aVar.a().isEmpty() && (str = this.f64773v) != null && !str.isEmpty()) {
            p.t().y3(this.f64773v);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(Boolean bool) {
        this.f64764m.n(bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(Boolean bool) {
        k2(Boolean.TRUE.equals(bool));
    }

    private void k2(boolean z10) {
        this.f64767p.W(z10);
    }

    /* access modifiers changed from: private */
    public void l2(Boolean bool) {
        this.f64764m.m(bool.booleanValue(), this.f64767p.u());
    }

    private void m2() {
        if (this.f64770s == null) {
            this.f64770s = new NetworkErrorTipsFragment();
        }
        this.f64770s.show(getChildFragmentManager(), NetworkErrorTipsFragment.class.getName());
    }

    private void n2(MoreFunctionComponent moreFunctionComponent) {
        new x2.b(requireContext()).m((MoreFunctionComponent.NETWORK_OPTIMIZATION.equals(moreFunctionComponent) || MoreFunctionComponent.NETWORK_PERFORMANCE_OPTIMIZATION.equals(moreFunctionComponent)) ? R.string.wifi_schedule_cannot_use_optimization : R.string.wifi_schedule_cannot_use_wps).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.wifi_schedule_go_to_set, new n(this)).O();
    }

    private void o2() {
        this.f64767p.x().j(getViewLifecycleOwner(), new y(this));
        this.f64768q.m().j(getViewLifecycleOwner(), new z(this));
        this.f64767p.v().j(getViewLifecycleOwner(), new a0(this));
        this.f64767p.t().j(getViewLifecycleOwner(), new b0(this));
        this.f64767p.q().j(getViewLifecycleOwner(), new c0(this));
        this.f64767p.r().j(getViewLifecycleOwner(), new d0(this));
        this.f64767p.z().j(getViewLifecycleOwner(), new e0(this));
    }

    /* access modifiers changed from: private */
    public void p2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            ((sc) this.f21616j).f85267c.setVisibility(8);
            NetworkErrorTipsFragment networkErrorTipsFragment = this.f64770s;
            if (networkErrorTipsFragment != null) {
                networkErrorTipsFragment.dismiss();
                return;
            }
            return;
        }
        ((sc) this.f21616j).f85267c.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void q2(Boolean bool) {
        if (bool != null) {
            ((sc) this.f21616j).f85275k.setVisibility(Boolean.TRUE.equals(bool) ? 0 : 8);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public sc q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        sc d10 = sc.d(layoutInflater, viewGroup, false);
        this.f64769r = d10;
        d10.f85273i.f81576g.setTitle((int) R.string.m6_setting_more_title);
        this.f64769r.f85273i.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
        c cVar = new c((com.tplink.tpm5.component.more.scaffold.bean.a) null);
        this.f64763l = cVar;
        cVar.k(new g0(this));
        this.f64763l.n(new p(this));
        this.f64769r.f85271g.setManager(getChildFragmentManager());
        this.f64769r.f85271g.setSearchViewAdapter(this.f64763l);
        this.f64769r.f85271g.setPreSearchViewText(getString(R.string.more_search_for_a_feature));
        this.f64769r.f85271g.setTextChangeListener(new q());
        this.f64769r.f85271g.setSearchViewListener(new a());
        this.f64769r.f85271g.setOnQueryTextListener(new b());
        this.f64769r.f85272h.setLayoutManager(com.tplink.design.util.accessibility.g.E(requireContext()) ? new GridLayoutManager(getContext(), 1) : new GridLayoutManager(getContext(), 2));
        ToolsAdapter toolsAdapter = new ToolsAdapter();
        this.f64764m = toolsAdapter;
        toolsAdapter.o(new r(this));
        this.f64769r.f85272h.setAdapter(this.f64764m);
        d dVar = new d();
        this.f64765n = dVar;
        dVar.g(new s(this));
        this.f64765n.setHasStableIds(true);
        this.f64769r.f85270f.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f64769r.f85270f.setAdapter(this.f64765n);
        d dVar2 = new d();
        this.f64766o = dVar2;
        dVar2.g(new t(this));
        this.f64766o.setHasStableIds(true);
        this.f64769r.f85268d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f64769r.f85268d.setAdapter(this.f64766o);
        this.f64769r.f85267c.setOnClickListener(new u(this));
        com.tplink.design.util.accessibility.g.g(this.f64769r.f85275k).g().r(new v(this));
        this.f64769r.f85275k.setOnClickListener(new w(this));
        this.f64769r.f85276l.setOnClickListener(new x(this));
        h.b0().g(IAMPageId.PAGE_MORE, this.f64769r.f85266b, new o(this));
        return this.f64769r;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((sc) this.f21616j).f85273i.f81576g);
        this.f64767p.S();
        if (!S0()) {
            this.f64768q.n();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        i iVar = new i((Fragment) this);
        this.f64767p = (n0) new w0((a1) this, (w0.b) iVar).a(n0.class);
        this.f64768q = (SearchModuleViewModel) new w0((a1) this, (w0.b) iVar).a(SearchModuleViewModel.class);
        S1();
        o2();
        this.f64767p.R();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }
}
