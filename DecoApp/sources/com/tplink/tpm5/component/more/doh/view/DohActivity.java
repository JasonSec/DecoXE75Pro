package com.tplink.tpm5.component.more.doh.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import b.b;
import com.google.android.material.button.MaterialButton;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.feature.ecomode.advanced.widget.a;
import com.tplink.design.dialog.b;
import com.tplink.design.extentions.f;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsMode;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsType;
import com.tplink.tpm5.component.more.doh.repository.bo.DohConfigBean;
import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import gk.p2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import sb.c;
import sb.d;
import vg.k;

public class DohActivity extends BaseActivity<p2> {

    /* renamed from: i1  reason: collision with root package name */
    public static final String f62573i1 = "EXTRA_DNS_SECURE_MODE";
    private g<Intent> Q;
    private com.tplink.tpm5.component.more.doh.viewmodel.g S;
    private k W;
    private MenuItem X;
    private boolean Y;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private c f62574b1;

    private void H2() {
        if (((p2) this.J).f84335j.I()) {
            boolean z10 = true;
            if (this.W.getItemCount() <= 1 || !O1()) {
                z10 = false;
            }
            j3(z10);
            return;
        }
        j3(O1());
    }

    @NonNull
    private String I2(@NonNull List<String> list) {
        if (list.size() == 1) {
            return getString(R.string.advanced_dns_server_detect_failed_message_1, new Object[]{list.get(0)});
        } else if (list.size() == 2) {
            return getString(R.string.advanced_dns_server_detect_failed_message_2, new Object[]{list.get(0), list.get(1)});
        } else {
            return getString(R.string.advanced_dns_server_detect_failed_message_2, new Object[]{String.format(Locale.getDefault(), "%s, %s,", new Object[]{list.get(0), list.get(1)}), list.get(2)});
        }
    }

    @NonNull
    private String J2(String str, String str2) {
        return String.format(Locale.getDefault(), a.f31077a, new Object[]{str, str2});
    }

    private String K2() {
        return getString(R.string.advanced_dns_mode_secure).contentEquals(((p2) this.J).f84328c.getContent().getText()) ? DnsMode.SECURE : "default";
    }

    private String L2() {
        return getString(R.string.advanced_dot_title).contentEquals(((p2) this.J).f84329d.getContent().getText()) ? DnsType.DOT : DnsType.DOH;
    }

    /* access modifiers changed from: private */
    public void M2(ActivityResult activityResult) {
        if (!(activityResult == null || activityResult.c() != -1 || activityResult.b() == null)) {
            String stringExtra = activityResult.b().getStringExtra(DnsConfigActivity.X);
            if (stringExtra != null) {
                ((p2) this.J).f84329d.setContentText(DnsType.DOT.equals(stringExtra) ? R.string.advanced_dot_title : R.string.advanced_doh_title);
                this.W.X((List<String>) null, (List<String>) null);
            }
            String stringExtra2 = activityResult.b().getStringExtra(DnsConfigActivity.Y);
            if (stringExtra2 != null) {
                ((p2) this.J).f84328c.setContentText(DnsMode.SECURE.equals(stringExtra2) ? R.string.advanced_dns_mode_secure : R.string.telephony_voice_mail_setting_default);
            }
        }
        u3();
    }

    private void N2() {
        if (this.W.B()) {
            b.d();
            m3();
            return;
        }
        this.S.A(new DohSettingBean(true, new DohConfigBean(L2(), K2(), this.W.t())));
    }

    private void O2() {
        int i10 = 0;
        k kVar = new k(true, false);
        this.W = kVar;
        kVar.R(new h(this));
        this.W.U(new s(this));
        n nVar = new n(new b0(this.W));
        nVar.k(((p2) this.J).f84331f);
        this.W.V(nVar);
        ((p2) this.J).f84331f.setAdapter(this.W);
        this.W.X((List<String>) null, (List<String>) null);
        MaterialButton action = ((p2) this.J).f84333h.getAction();
        if (this.W.getItemCount() < 2) {
            i10 = 8;
        }
        action.setVisibility(i10);
        ((p2) this.J).f84333h.getAction().setOnClickListener(new t(this));
    }

    private void P2() {
        l2(R.string.advanced_doh_dot_title);
        if (this.S.s()) {
            ((p2) this.J).f84336k.getRoot().setVisibility(0);
        }
        ((p2) this.J).f84335j.setActionCheckedChangeListener(new n(this));
        ((p2) this.J).f84329d.setOnClickListener(new o(this));
        ((p2) this.J).f84328c.setOnClickListener(new p(this));
        O2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f62574b1 == null) {
            this.f62574b1 = new c();
        }
        if (this.f62574b1.b(d.b("com/tplink/tpm5/component/more/doh/view/DohActivity", "lambda$initDnsServerList$3", new Object[]{view})) || ((p2) this.J).f84335j.getActionSwitch().r()) {
            return;
        }
        if (this.S.s()) {
            onPageReadOnly(((p2) this.J).getRoot());
        } else if (this.W.getItemCount() > this.S.m()) {
            q3();
        } else {
            l3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.f62574b1 == null) {
            this.f62574b1 = new c();
        }
        if (!this.f62574b1.b(d.b("com/tplink/tpm5/component/more/doh/view/DohActivity", "lambda$initDnsServerList$4", new Object[]{view}))) {
            u3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f62574b1 == null) {
            this.f62574b1 = new c();
        }
        if (this.f62574b1.b(d.b("com/tplink/tpm5/component/more/doh/view/DohActivity", "lambda$initDnsServerList$5", new Object[]{view})) || this.W.A()) {
            return;
        }
        if (this.S.s()) {
            onPageReadOnly(((p2) this.J).getRoot());
            return;
        }
        this.S.j(new DohSettingBean(new DohConfigBean(L2(), this.W.t())), true);
        this.W.S(true);
        u3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 0;
        if (z11) {
            s3(false);
            if (this.S.s()) {
                ((p2) this.J).f84335j.setActionChecked(!z10);
                onPageReadOnly(((p2) this.J).getRoot());
                return;
            }
        }
        ((p2) this.J).f84327b.setVisibility(z10 ? 0 : 8);
        ((p2) this.J).f84333h.setVisibility(z10 ? 0 : 8);
        ((p2) this.J).f84331f.setVisibility(z10 ? 0 : 8);
        TextView textView = ((p2) this.J).f84332g;
        if (!z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        H2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f62574b1 == null) {
            this.f62574b1 = new c();
        }
        if (!this.f62574b1.b(d.b("com/tplink/tpm5/component/more/doh/view/DohActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.s()) {
                onPageReadOnly(((p2) this.J).getRoot());
                return;
            }
            Intent intent = new Intent(this, DnsConfigActivity.class);
            intent.putExtra(DnsConfigActivity.W, 0);
            intent.putExtra(DnsConfigActivity.X, L2());
            this.Q.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f62574b1 == null) {
            this.f62574b1 = new c();
        }
        if (!this.f62574b1.b(d.b("com/tplink/tpm5/component/more/doh/view/DohActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.s()) {
                onPageReadOnly(((p2) this.J).getRoot());
                return;
            }
            Intent intent = new Intent(this, DnsConfigActivity.class);
            intent.putExtra(DnsConfigActivity.W, 1);
            intent.putExtra(DnsConfigActivity.Y, K2());
            this.Q.b(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(androidx.appcompat.app.c cVar, int i10) {
        if (i10 == 0) {
            n3();
        } else if (i10 == 1) {
            p3();
        }
        cVar.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(List list, List list2, androidx.appcompat.app.c cVar) {
        RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
        ej.b bVar = new ej.b(list, list2);
        bVar.i(new w(this, cVar));
        if (recyclerView != null) {
            recyclerView.setAdapter(bVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(DialogInterface dialogInterface, int i10) {
        this.S.A(new DohSettingBean(true, new DohConfigBean(L2(), K2(), this.W.t())));
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(List list) {
        this.W.p(list);
        u3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(List list) {
        this.W.p(list);
        u3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar == null) {
            t3(false);
            y3((DohSettingBean) null);
            k3(true);
            return;
        }
        if (kVar.e() != ResourceStatus.LOADING) {
            t3(false);
            y3((DohSettingBean) kVar.c());
            k3(true);
        } else {
            s3(true);
            t3(true);
            k3(false);
        }
        if (kVar.c() != null && ((DohSettingBean) kVar.c()).isSupportDohUrl() != null) {
            this.Z = ((DohSettingBean) kVar.c()).isSupportDohUrl().booleanValue();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(Boolean bool) {
        if (bool == null) {
            this.W.S(false);
            u3();
            b.d();
            nk.b.D(getString(R.string.common_failed), ((p2) this.J).getRoot());
        } else if (Boolean.TRUE.equals(bool)) {
            o3();
        } else {
            N2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            b.u(this, Integer.valueOf(R.string.billing_success), (CharSequence) null);
            this.M.postDelayed(new x(this), 500);
        } else if (Boolean.FALSE.equals(bool)) {
            b.d();
            nk.b.D(getString(R.string.common_save_failed), ((p2) this.J).getRoot());
        } else {
            b.l(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(List list) {
        k kVar = this.W;
        kVar.X(kVar.t(), list);
        u3();
    }

    private void i3() {
        if (getIntent() == null || !getIntent().hasExtra(f62573i1) || !getIntent().getBooleanExtra(f62573i1, false)) {
            this.S.k();
            this.S.i();
            return;
        }
        this.Y = true;
        this.S.j((DohSettingBean) null, true);
    }

    private void j3(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void k3(boolean z10) {
        if (z10) {
            t3(false);
        } else {
            s3(true);
            t3(true);
        }
        if (this.S.s()) {
            this.W.T(false);
        } else {
            this.W.T(z10);
        }
        ((p2) this.J).f84328c.setEnabled(z10);
        ((p2) this.J).f84329d.setEnabled(z10);
        ((p2) this.J).f84333h.getAction().setEnabled(z10);
        if (this.Y && ((p2) this.J).f84335j.getActionSwitch().r()) {
            this.W.S(true);
            u3();
        }
    }

    private void l3() {
        f.o(new x2.b(this).L(R.layout.layout_vpn_type_select), new r(this, Arrays.asList(new String[]{getString(R.string.advanced_enter_dns_server_address), getString(R.string.advanced_select_dns_server)}), Arrays.asList(new Integer[]{0, 1}))).show();
    }

    private void m3() {
        new x2.b(this, 2132017852).d(false).n(J2(I2(this.W.s()), getString(R.string.advanced_dns_server_save_anyway_tip))).B(R.string.advanced_dns_server_edit_config, new k()).r(R.string.advanced_dns_server_save_anyway, new l(this)).O();
    }

    private void n3() {
        DnsServerCustomFragment F3 = DnsServerCustomFragment.F3(this.W.t(), this.Z);
        F3.G3(new v(this));
        F3.show(B0(), DnsServerCustomFragment.class.getSimpleName());
    }

    private void o3() {
        String str;
        int i10;
        if (this.W.s().isEmpty()) {
            i10 = R.string.advanced_dns_server_detect_result_success;
        } else if (this.W.s().size() > 2) {
            i10 = R.string.advanced_dns_server_detect_result_failed;
        } else {
            str = I2(this.W.s());
            new x2.b(this).n(str).B(R.string.common_ok, new j()).O();
        }
        str = getString(i10);
        new x2.b(this).n(str).B(R.string.common_ok, new j()).O();
    }

    private void p3() {
        DnsServerRecommendFragment C3 = DnsServerRecommendFragment.C3(L2(), this.W.t());
        C3.D3(new q(this));
        C3.show(B0(), DnsServerRecommendFragment.class.getSimpleName());
    }

    private void q3() {
        new x2.b(this).n(getString(R.string.advanced_dns_server_limit_message, new Object[]{Integer.valueOf(this.S.m())})).B(R.string.common_ok, new m()).O();
    }

    private void r3() {
        this.S.l().j(this, new y(this));
        this.S.p().j(this, new z(this));
        this.S.n().j(this, new a0(this));
        this.S.q().j(this, new i(this));
    }

    private void s3(boolean z10) {
        ((p2) this.J).f84335j.getActionSwitch().setLoadingEnable(z10);
        ((p2) this.J).f84335j.getActionSwitch().setClickable(false);
    }

    private void t3(boolean z10) {
        ((p2) this.J).f84335j.getActionSwitch().setStateLoading(z10);
        ((p2) this.J).f84335j.getActionSwitch().setClickable(false);
    }

    private void u3() {
        int i10 = 8;
        ((p2) this.J).f84333h.getAction().setVisibility((this.W.A() || this.W.getItemCount() >= 2) ? 0 : 8);
        if (this.W.A()) {
            w3();
            return;
        }
        ((p2) this.J).f84333h.getAction().setTextColor(ContextCompat.getColor(this, C1(R.attr.colorPrimary)));
        T t10 = this.J;
        TextView textView = ((p2) t10).f84332g;
        if (((p2) t10).f84335j.I()) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        x3();
        k3(true);
        H2();
    }

    private void v3(DohConfigBean dohConfigBean, List<String> list) {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        TPTwoLineItemView tPTwoLineItemView2;
        if (dohConfigBean == null) {
            k kVar = this.W;
            kVar.X(kVar.t(), list);
        } else {
            if (DnsType.DOT.equals(dohConfigBean.getDnsType())) {
                tPTwoLineItemView = ((p2) this.J).f84329d;
                i10 = R.string.advanced_dot_title;
            } else {
                tPTwoLineItemView = ((p2) this.J).f84329d;
                i10 = R.string.advanced_doh_title;
            }
            tPTwoLineItemView.setContentText(i10);
            if (DnsMode.SECURE.equals(dohConfigBean.getDnsMode())) {
                tPTwoLineItemView2 = ((p2) this.J).f84328c;
                i11 = R.string.advanced_dns_mode_secure;
            } else {
                tPTwoLineItemView2 = ((p2) this.J).f84328c;
                i11 = R.string.telephony_voice_mail_setting_default;
            }
            tPTwoLineItemView2.setContentText(i11);
            this.W.X(dohConfigBean.getDnsServer(), list);
        }
        u3();
    }

    private void w3() {
        ((p2) this.J).f84333h.getAction().setTextColor(ContextCompat.getColor(this, C1(16842808)));
        ((p2) this.J).f84332g.setText(R.string.advanced_dns_server_detect_tip);
        j3(false);
        if (!this.Y || !((p2) this.J).f84335j.getActionSwitch().r()) {
            k3(false);
            return;
        }
        this.Y = false;
        if (!((p2) this.J).f84335j.I()) {
            ((p2) this.J).f84332g.setVisibility(0);
            ((p2) this.J).f84332g.setText(R.string.advanced_dns_server_loading_and_detect_tip);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0026, code lost:
        if (com.tplink.tpm5.component.more.doh.repository.bo.DnsMode.SECURE.equals(K2()) != false) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0050, code lost:
        if (com.tplink.tpm5.component.more.doh.repository.bo.DnsMode.SECURE.equals(K2()) != false) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void x3() {
        /*
            r6 = this;
            vg.k r0 = r6.W
            int r0 = r0.getItemCount()
            r1 = 2131951912(0x7f130128, float:1.9540252E38)
            r2 = 2131951911(0x7f130127, float:1.954025E38)
            java.lang.String r3 = "secure"
            r4 = 2
            if (r0 <= r4) goto L_0x0033
            T r0 = r6.J
            gk.p2 r0 = (gk.p2) r0
            android.widget.TextView r0 = r0.f84332g
            r4 = 2131951909(0x7f130125, float:1.9540246E38)
            java.lang.String r4 = r6.getString(r4)
            java.lang.String r5 = r6.K2()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r1 = r2
        L_0x002a:
            java.lang.String r1 = r6.getString(r1)
            java.lang.String r1 = r6.J2(r4, r1)
            goto L_0x005a
        L_0x0033:
            vg.k r0 = r6.W
            int r0 = r0.getItemCount()
            if (r0 != r4) goto L_0x0053
            T r0 = r6.J
            gk.p2 r0 = (gk.p2) r0
            android.widget.TextView r0 = r0.f84332g
            r4 = 2131951918(0x7f13012e, float:1.9540264E38)
            java.lang.String r4 = r6.getString(r4)
            java.lang.String r5 = r6.K2()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0053:
            T r0 = r6.J
            gk.p2 r0 = (gk.p2) r0
            android.widget.TextView r0 = r0.f84332g
            r1 = 0
        L_0x005a:
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.doh.view.DohActivity.x3():void");
    }

    private void y3(DohSettingBean dohSettingBean) {
        if (dohSettingBean == null) {
            v3((DohConfigBean) null, (List<String>) null);
            ((p2) this.J).f84335j.setActionChecked(false);
            return;
        }
        v3(dohSettingBean.getConfig(), dohSettingBean.getUnavailableServer());
        ((p2) this.J).f84335j.setActionChecked(dohSettingBean.isEnable());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G2 */
    public p2 t1(@Nullable Bundle bundle) {
        return p2.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (this.S.l().f() == null || !this.S.l().f().h()) {
            return ((p2) this.J).f84335j.I() ? this.S.t(true, L2(), K2(), this.W.t()) : this.S.t(false, (String) null, (String) null, (List<String>) null);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (com.tplink.tpm5.component.more.doh.viewmodel.g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(com.tplink.tpm5.component.more.doh.viewmodel.g.class);
        this.Q = registerForActivityResult(new b.n(), new u(this));
        P2();
        r3();
        i3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.X = menu.findItem(R.id.common_save);
        H2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem == this.X) {
            if (this.S.s()) {
                onPageReadOnly(((p2) this.J).getRoot());
            } else if (((p2) this.J).f84335j.I()) {
                this.S.j(new DohSettingBean(new DohConfigBean(L2(), this.W.t())), false);
                com.tplink.design.dialog.b.l(this);
            } else {
                this.S.A(new DohSettingBean(false));
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
