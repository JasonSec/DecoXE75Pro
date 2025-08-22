package com.tplink.tpm5.component.quicksetup.view.re.step.avssetting;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.avs.bean.AvsDeviceReItem;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.viewmodel.r;
import com.tplink.tpm5.component.quicksetup.adapter.MeshAvsDeviceReListAdapter;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.avssetting.MeshAvsLoginFailedFragment;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.xb;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import nk.b;
import sb.c;

public class MeshReOnboardingAvsLoginFragment extends MeshOnboardingBaseFragment<xb, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: w  reason: collision with root package name */
    private static final String f78264w = "com.amazon.dee.app";
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f78265r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public r f78266s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public MeshAvsDeviceReListAdapter f78267t;

    /* renamed from: u  reason: collision with root package name */
    private final List<AvsDeviceReItem> f78268u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private c f78269v;

    class a implements MeshAvsLoginFailedFragment.a {
        a() {
        }

        public void a() {
            MeshReOnboardingAvsLoginFragment.this.N1();
        }

        public void b() {
            MeshReOnboardingAvsLoginFragment.this.f78266s.E0(MeshReOnboardingAvsLoginFragment.this.f78265r);
            HashSet hashSet = new HashSet(MeshReOnboardingAvsLoginFragment.this.f78266s.x());
            hashSet.add(MeshReOnboardingAvsLoginFragment.this.f78265r);
            MeshReOnboardingAvsLoginFragment.this.f78267t.k(hashSet);
        }
    }

    private SpannableString M1() {
        return d.H().p(requireContext(), R.string.avs_extend_note, getString(R.string.avs_extend_alexa), true, b.t(this), b.w(this), new c(this));
    }

    /* access modifiers changed from: private */
    public void N1() {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public void O1(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            T1();
            this.f78267t.k(this.f78266s.x());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        V1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view, boolean z10) {
        String str = (String) view.getTag();
        if (z10) {
            this.f78265r = str;
            this.f78266s.E0(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f78269v == null) {
            this.f78269v = new c();
        }
        if (!this.f78269v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/avssetting/MeshReOnboardingAvsLoginFragment", "lambda$initView$1", new Object[]{view}))) {
            N1();
        }
    }

    @NonNull
    public static MeshReOnboardingAvsLoginFragment S1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingAvsLoginFragment meshReOnboardingAvsLoginFragment = new MeshReOnboardingAvsLoginFragment();
        meshReOnboardingAvsLoginFragment.setArguments(bundle);
        return meshReOnboardingAvsLoginFragment;
    }

    private void T1() {
        MeshAvsLoginFailedFragment z32 = MeshAvsLoginFailedFragment.z3(this.f77876p.b().getMasterResult() != null ? this.f77876p.b().getMasterResult().getWirelessSsid() : this.f78266s.o0());
        z32.A3(new a());
        z32.show(getChildFragmentManager(), MeshAvsLoginFailedFragment.class.getName());
    }

    private void U1() {
        Intent launchIntentForPackage = requireActivity().getPackageManager().getLaunchIntentForPackage("com.amazon.dee.app");
        if (launchIntentForPackage != null) {
            launchIntentForPackage.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + requireActivity().getPackageName()));
        }
        startActivity(launchIntentForPackage);
    }

    private void V1() {
        if (PlatformUtils.q(requireContext(), "com.amazon.dee.app")) {
            U1();
        } else {
            ExtensionsKt.x(requireActivity(), "com.amazon.dee.app");
        }
    }

    /* access modifiers changed from: private */
    public void W1(List<ProductInfoBean> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (AvsDeviceReItem next : this.f78268u) {
                for (ProductInfoBean next2 : list) {
                    if (next.getDeviceId().equals(next2.getDeviceId())) {
                        next.setStatus(next2.getStatus());
                        arrayList.add(next);
                    }
                }
            }
            this.f78267t.j(arrayList);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public xb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return xb.d(layoutInflater, viewGroup, false);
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
            N1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void onResume() {
        super.onResume();
        this.f78267t.k(this.f78266s.x());
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        this.f78266s = (r) new w0((a1) this, (w0.b) new i((Fragment) this)).a(r.class);
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (this.f77876p.b().getAvsDeviceList() != null) {
            this.f78268u.clear();
            this.f78268u.addAll(this.f77876p.b().getAvsDeviceList());
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((xb) this.f21616j).f86412h.f22378b);
        ((xb) this.f21616j).f86412h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((xb) this.f21616j).f86412h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        MeshAvsDeviceReListAdapter meshAvsDeviceReListAdapter = new MeshAvsDeviceReListAdapter(requireContext(), new ArrayList());
        this.f78267t = meshAvsDeviceReListAdapter;
        meshAvsDeviceReListAdapter.i(new f(this));
        this.f78267t.setHasStableIds(true);
        ((xb) this.f21616j).f86406b.setAdapter(this.f78267t);
        ((xb) this.f21616j).f86406b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((xb) this.f21616j).f86409e.setOnClickListener(new g(this));
        ((xb) this.f21616j).f86407c.setText(M1());
        T t10 = this.f21616j;
        g.x(((xb) t10).f86412h.f22378b, ((xb) t10).f86410f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f78266s.D().j(getViewLifecycleOwner(), new d(this));
        this.f78266s.A().j(getViewLifecycleOwner(), new e(this));
    }
}
