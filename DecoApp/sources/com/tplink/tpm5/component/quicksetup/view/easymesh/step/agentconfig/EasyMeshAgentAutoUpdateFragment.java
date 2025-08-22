package com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentconfig;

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
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import com.zyyoona7.wheel.WheelView;
import gk.mb;
import java.util.ArrayList;
import jk.a;
import sb.c;
import sb.d;

public class EasyMeshAgentAutoUpdateFragment extends MeshOnboardingBaseFragment<mb, o> {

    /* renamed from: u  reason: collision with root package name */
    private static final int f78026u = 1440;

    /* renamed from: v  reason: collision with root package name */
    private static final int f78027v = 180;

    /* renamed from: w  reason: collision with root package name */
    private static final int f78028w = 300;

    /* renamed from: x  reason: collision with root package name */
    private static final int f78029x = 24;

    /* renamed from: y  reason: collision with root package name */
    private static final int f78030y = 2;

    /* renamed from: z  reason: collision with root package name */
    private static final int f78031z = 60;

    /* renamed from: r  reason: collision with root package name */
    private final ArrayList<String> f78032r = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private AutoUpdateBean f78033s;

    /* renamed from: t  reason: collision with root package name */
    private c f78034t;

    @NonNull
    private String I1(int i10, int i11) {
        if (PlatformUtils.h(requireContext())) {
            return getString(R.string.firmware_auto_update_time_select, a.x(i10), a.x(i11));
        }
        return getString(R.string.firmware_auto_update_time_select, a.I(requireContext(), i10 / 60), a.I(requireContext(), i11 / 60));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78034t == null) {
            this.f78034t = new c();
        }
        if (!this.f78034t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/agentconfig/EasyMeshAgentAutoUpdateFragment", "lambda$initView$0", new Object[]{view}))) {
            if (((mb) this.f21616j).f83684g.getVisibility() == 8) {
                ((mb) this.f21616j).f83684g.setVisibility(0);
            } else {
                ((mb) this.f21616j).f83684g.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.f78033s.setTimeBegin(Integer.valueOf((i10 * 60) % 1440));
        this.f78033s.setTimeEnd(Integer.valueOf(((i10 + 2) * 60) % 1440));
        ((mb) this.f21616j).f83679b.setContentText(this.f78032r.get(i10));
        ((mb) this.f21616j).f83684g.setContentDescription(this.f78032r.get(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78034t == null) {
            this.f78034t = new c();
        }
        if (!this.f78034t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/agentconfig/EasyMeshAgentAutoUpdateFragment", "lambda$initView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return g.s(g.s(((mb) this.f21616j).f83679b.getTitle().getText().toString(), ((mb) this.f21616j).f83679b.getContent().getText().toString()), getString(((mb) this.f21616j).f83684g.getVisibility() == 0 ? R.string.mp_security_expanded : R.string.mp_security_collapsed));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N1() {
        return getString(((mb) this.f21616j).f83684g.getVisibility() == 0 ? R.string.more_system_auto_upgrade_schedule_expanded_hint : R.string.more_system_auto_upgrade_schedule_collapsed_hint);
    }

    @NonNull
    public static EasyMeshAgentAutoUpdateFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAgentAutoUpdateFragment easyMeshAgentAutoUpdateFragment = new EasyMeshAgentAutoUpdateFragment();
        easyMeshAgentAutoUpdateFragment.setArguments(bundle);
        return easyMeshAgentAutoUpdateFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: H1 */
    public mb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return mb.d(layoutInflater, viewGroup, false);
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
            this.f78033s.setEnableAutoUpdate((Boolean) null);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.l();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        AutoUpdateBean r10 = ((o) this.f77872l).r();
        this.f78033s = r10;
        r10.setEnableAutoUpdate(Boolean.TRUE);
        if (this.f78033s.getTimeBegin() == null) {
            this.f78033s.setTimeBegin(180);
        }
        if (this.f78033s.getTimeEnd() == null) {
            this.f78033s.setTimeEnd(300);
        }
        this.f78032r.clear();
        for (int i10 = 0; i10 < 24; i10++) {
            this.f78032r.add(I1(i10 * 60, (i10 + 2) * 60));
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((mb) this.f21616j).f83686i.f22378b);
        ((mb) this.f21616j).f83686i.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((mb) this.f21616j).f83686i.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        String I1 = I1(this.f78033s.getTimeBegin().intValue(), this.f78033s.getTimeEnd().intValue());
        ((mb) this.f21616j).f83679b.setContentText(I1);
        ((mb) this.f21616j).f83679b.setOnClickListener(new a(this));
        ((mb) this.f21616j).f83684g.setData(this.f78032r);
        ((mb) this.f21616j).f83684g.setSelectedPosition(this.f78032r.indexOf(I1));
        ((mb) this.f21616j).f83684g.setOnItemSelectedListener(new b(this));
        ((mb) this.f21616j).f83685h.setOnClickListener(new c(this));
        g.g(((mb) this.f21616j).f83679b).r(new d(this)).h(new e(this));
        T t10 = this.f21616j;
        g.x(((mb) t10).f83686i.f22378b, ((mb) t10).f83683f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
