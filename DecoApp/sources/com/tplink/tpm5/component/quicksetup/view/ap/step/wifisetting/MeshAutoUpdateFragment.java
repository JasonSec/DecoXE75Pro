package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AutoUpdateInfoAnalysisBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup.MeshAutoBackupConfigFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import com.zyyoona7.wheel.WheelView;
import gk.mb;
import java.util.ArrayList;
import java.util.TimeZone;
import jk.a;
import sb.c;
import sb.d;

public class MeshAutoUpdateFragment extends MeshOnboardingBaseFragment<mb, k0> {

    /* renamed from: r  reason: collision with root package name */
    private final ArrayList<String> f77752r = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private AutoUpdateBean f77753s = null;

    /* renamed from: t  reason: collision with root package name */
    private TimeZone f77754t = null;

    /* renamed from: u  reason: collision with root package name */
    private c f77755u;

    private void I1() {
        T t10 = this.f21616j;
        ((mb) t10).f83684g.setVisibility(((mb) t10).f83684g.getVisibility() == 0 ? 8 : 0);
    }

    private void J1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshAutoBackupConfigFragment.H1(this.f77876p), MeshAutoBackupConfigFragment.class.getSimpleName());
        }
    }

    private void L1() {
        String str;
        ArrayList<String> arrayList;
        this.f77752r.clear();
        for (int i10 = 0; i10 < 24; i10++) {
            if (PlatformUtils.h(requireContext())) {
                arrayList = this.f77752r;
                str = getString(R.string.firmware_auto_update_time_select, a.x(i10 * 60), a.x((i10 + 2) * 60));
            } else {
                arrayList = this.f77752r;
                str = getString(R.string.firmware_auto_update_time_select, a.I(requireContext(), i10), a.I(requireContext(), i10 + 2));
            }
            arrayList.add(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77755u == null) {
            this.f77755u = new c();
        }
        if (!this.f77755u.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshAutoUpdateFragment", "lambda$initView$0", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        ((mb) this.f21616j).f83684g.setContentDescription(this.f77752r.get(i10));
        S1(i10, i10 + 2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f77755u == null) {
            this.f77755u = new c();
        }
        if (!this.f77755u.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wifisetting/MeshAutoUpdateFragment", "lambda$initView$2", new Object[]{view}))) {
            K1(this.f77753s, this.f77754t);
            sk.c.k().v(a.b.f59268c, a.C0470a.f59090b4, new AutoUpdateInfoAnalysisBean(new AutoUpdateBean(this.f77753s.getTimeBegin(), this.f77753s.getTimeEnd())).toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P1() {
        return g.s(g.s(((mb) this.f21616j).f83679b.getTitle().getText().toString(), ((mb) this.f21616j).f83679b.getContent().getText().toString()), getString(((mb) this.f21616j).f83684g.getVisibility() == 0 ? R.string.mp_security_expanded : R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q1() {
        return getString(((mb) this.f21616j).f83684g.getVisibility() == 0 ? R.string.more_system_auto_upgrade_schedule_expanded_hint : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    @NonNull
    public static MeshAutoUpdateFragment R1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshAutoUpdateFragment meshAutoUpdateFragment = new MeshAutoUpdateFragment();
        meshAutoUpdateFragment.setArguments(bundle);
        return meshAutoUpdateFragment;
    }

    private void S1(int i10, int i11) {
        String str;
        int i12 = i10 * 60;
        this.f77753s.setTimeBegin(Integer.valueOf(i12 % 1440));
        int i13 = i11 * 60;
        this.f77753s.setTimeEnd(Integer.valueOf(i13 % 1440));
        if (PlatformUtils.h(requireContext())) {
            str = getString(R.string.firmware_auto_update_time_select, jk.a.x(i12), jk.a.x(i13));
        } else {
            str = getString(R.string.firmware_auto_update_time_select, jk.a.I(requireContext(), i10), jk.a.I(requireContext(), i11));
        }
        ((mb) this.f21616j).f83679b.setContentText(str);
    }

    private void T1() {
        if (this.f77875o.q1()) {
            ((k0) this.f77872l).s(true);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
                this.f77877q.l();
                return;
            }
            return;
        }
        J1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public mb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return mb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void K1(AutoUpdateBean autoUpdateBean, TimeZone timeZone) {
        if (this.f77877q == null) {
            return;
        }
        if (this.f77875o.p1()) {
            if (autoUpdateBean == null) {
                autoUpdateBean = new AutoUpdateBean(Boolean.FALSE, (Integer) null, (Integer) null);
            }
            ((k0) this.f77872l).t(autoUpdateBean, timeZone);
            T1();
            return;
        }
        ((k0) this.f77872l).t(autoUpdateBean, timeZone);
        this.f77877q.g(MeshWifiCreateFragment.K3(this.f77876p), MeshWifiCreateFragment.class.getSimpleName());
    }

    public boolean m() {
        if (!this.f77875o.p1()) {
            return super.m();
        }
        p1();
        return true;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_rescan, menu);
        MenuItem findItem = menu.findItem(R.id.rescan);
        findItem.setTitle(R.string.common_skip);
        p0.p(findItem, getString(R.string.common_skip));
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.rescan) {
            K1((AutoUpdateBean) null, (TimeZone) null);
            sk.c.k().u(a.b.f59268c, a.C0470a.f59098c4);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77754t = TimeZone.getDefault();
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
        this.f77753s = autoUpdateBean;
        autoUpdateBean.setEnableAutoUpdate(Boolean.TRUE);
        this.f77753s.setTimeBegin(180);
        this.f77753s.setTimeEnd(300);
        L1();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((mb) this.f21616j).f83686i.f22378b);
        ((mb) this.f21616j).f83686i.f22378b.setNavigationIcon(this.f77875o.p1() ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross);
        ((mb) this.f21616j).f83686i.f22378b.setNavigationContentDescription(this.f77875o.p1() ? R.string.talkback_back : R.string.talkback_close);
        String string = PlatformUtils.h(requireContext()) ? getString(R.string.firmware_auto_update_time_select, jk.a.x(180), jk.a.x(300)) : getString(R.string.firmware_auto_update_time_select, jk.a.I(requireContext(), 3), jk.a.I(requireContext(), 5));
        ((mb) this.f21616j).f83679b.setContentText(string);
        ((mb) this.f21616j).f83679b.setOnClickListener(new k(this));
        ((mb) this.f21616j).f83684g.setData(this.f77752r);
        ((mb) this.f21616j).f83684g.setSelectedPosition(this.f77752r.indexOf(string));
        ((mb) this.f21616j).f83684g.setOnItemSelectedListener(new l(this));
        ((mb) this.f21616j).f83685h.setOnClickListener(new m(this));
        g.g(((mb) this.f21616j).f83679b).r(new n(this)).h(new o(this));
        T t10 = this.f21616j;
        g.x(((mb) t10).f83686i.f22378b, ((mb) t10).f83683f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
