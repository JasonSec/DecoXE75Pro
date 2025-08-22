package com.tplink.tpm5.component.dashboard.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import b.b;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ConfigBackupAnalysisBean;
import com.tplink.tpm5.component.dashboard.adapter.f;
import com.tplink.tpm5.component.dashboard.adapter.h;
import com.tplink.tpm5.component.dashboard.viewmodel.g1;
import com.tplink.tpm5.component.quicksetup.bean.MeshISPInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import gk.m4;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import ub.b;

public class NetworkListActivity extends BaseActivity {
    private final int Q = 10;
    private m4 S;
    private final g<Intent> V1 = x2();
    /* access modifiers changed from: private */
    public g1 W = null;
    private f X = null;
    private h Y = null;
    private ub.b<GenericNetwork> Z;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f60738b1 = false;

    /* renamed from: b2  reason: collision with root package name */
    private c f60739b2;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f60740i1 = false;

    /* renamed from: v1  reason: collision with root package name */
    private QsMasterResult f60741v1 = null;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f60742x1 = false;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f60743y1 = false;

    class a implements b.a<GenericNetwork> {

        /* renamed from: b  reason: collision with root package name */
        private c f60745b;

        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(boolean z10, GenericNetwork genericNetwork, View view) {
            if (this.f60745b == null) {
                this.f60745b = new c();
            }
            if (!this.f60745b.b(d.b("com/tplink/tpm5/component/dashboard/view/NetworkListActivity$1", "lambda$onBindViewHolder$0", new Object[]{view}))) {
                f0 u10 = NetworkListActivity.this.B0().u();
                Fragment s02 = NetworkListActivity.this.B0().s0(TPSearchBar.f46655w3);
                Objects.requireNonNull(s02);
                u10.B(s02).q();
                if (!z10) {
                    sk.c.k().v("CategoryButtonClicks", a.C0470a.E0, a.c.f59400l3);
                    String m10 = NetworkListActivity.this.W.m(genericNetwork);
                    Intent intent = new Intent();
                    intent.putExtra("switch_network_key", m10);
                    NetworkListActivity.this.setResult(-1, intent);
                    NetworkListActivity.this.finish();
                }
            }
        }

        public int c(int i10) {
            return R.layout.item_network_list;
        }

        /* renamed from: f */
        public void b(GenericNetwork genericNetwork, ub.c cVar, int i10, int i11) {
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) cVar.T(R.id.network_item);
            tPTwoLineItemView.setTag(genericNetwork);
            tPTwoLineItemView.setTitleText(genericNetwork.L());
            tPTwoLineItemView.setContentText(genericNetwork.A());
            tPTwoLineItemView.setStartIcon(OnboardingDeviceModel.fromCloudModelOrDefault(genericNetwork.B()).getDeviceLargeImageResource(ld.b.v(genericNetwork)));
            boolean W = genericNetwork.W(NetworkListActivity.this.W.e());
            if (W) {
                tPTwoLineItemView.setLabelText((int) R.string.m6_automation_add_new_task_trigger_complete_connected);
            } else {
                tPTwoLineItemView.setLabelText((String) null);
            }
            tPTwoLineItemView.setOnClickListener(new i3(this, W, genericNetwork));
        }
    }

    class b implements TPMaterialSearchView.f {
        b() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    private void A2(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f60740i1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f60738b1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f60741v1 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
            com.tplink.tpm5.component.quicksetup.view.common.d.g(this, this.V1, this.f60741v1, !intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false));
        }
    }

    private void B2(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f60740i1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f60738b1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f60741v1 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
        }
        z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76511y1) {
            B2(b10);
        } else if (c10 == MeshOnboardingActivity.V1) {
            A2(b10);
        } else if (c10 == MeshOnboardingActivity.f76505b2) {
            this.f60742x1 = true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f60739b2 == null) {
            this.f60739b2 = new c();
        }
        if (!this.f60739b2.b(d.b("com/tplink/tpm5/component/dashboard/view/NetworkListActivity", "lambda$setupNetworkList$0", new Object[]{view}))) {
            I2((GenericNetwork) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f60739b2 == null) {
            this.f60739b2 = new c();
        }
        if (!this.f60739b2.b(d.b("com/tplink/tpm5/component/dashboard/view/NetworkListActivity", "lambda$setupNetworkList$1", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.E0, a.c.f59394k3);
            com.tplink.tpm5.component.quicksetup.view.common.d.h(this);
        }
    }

    private void G2(List<GenericNetwork> list) {
        this.Z = new ub.b<>(list, new a());
        this.S.f83647c.setTextChangeListener(new c3(this, list));
        this.S.f83647c.setOnQueryTextListener(new b());
        this.S.f83647c.setManager(B0());
        this.S.f83647c.setSearchViewAdapter(this.Z);
    }

    private void H2() {
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        GenericNetwork e10 = this.W.e();
        List<GenericNetwork> h10 = this.W.h();
        if (this.f60743y1 && e10 != null) {
            h10.remove(e10);
        }
        f fVar = new f(h10, e10, this.W.i());
        this.X = fVar;
        fVar.p(new d3(this));
        this.Y = new h();
        com.tplink.tpm5.component.dashboard.adapter.g gVar = new com.tplink.tpm5.component.dashboard.adapter.g();
        gVar.g(new e3(this));
        concatAdapter.f(this.X);
        concatAdapter.f(this.Y);
        concatAdapter.f(gVar);
        this.S.f83646b.setAdapter(concatAdapter);
        if (h10.size() < 10) {
            this.S.f83647c.setVisibility(8);
        } else {
            this.S.f83647c.setVisibility(0);
        }
        G2(h10);
    }

    private void I2(GenericNetwork genericNetwork) {
        if (genericNetwork != null && !genericNetwork.W(this.X.h())) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.E0, a.c.f59400l3);
            String m10 = this.W.m(genericNetwork);
            Intent intent = new Intent();
            intent.putExtra("switch_network_key", m10);
            setResult(-1, intent);
        }
        finish();
    }

    private void J2() {
        f fVar = this.X;
        if (fVar != null && fVar.i() != null && !this.X.i().isEmpty()) {
            I2(this.X.i().get(0));
        }
    }

    /* access modifiers changed from: private */
    public void K2(Boolean bool) {
        if (this.X != null && this.Y != null && bool != null) {
            List<GenericNetwork> h10 = this.W.h();
            GenericNetwork e10 = this.W.e();
            if (this.f60743y1 && e10 != null) {
                h10.remove(e10);
            }
            this.X.q(h10, e10, this.W.i());
            this.Y.g(bool.booleanValue());
            L2(h10);
        }
    }

    private void L2(List<GenericNetwork> list) {
        int i10;
        TPSearchBar tPSearchBar;
        if (list.size() < 10) {
            tPSearchBar = this.S.f83647c;
            i10 = 8;
        } else {
            tPSearchBar = this.S.f83647c;
            i10 = 0;
        }
        tPSearchBar.setVisibility(i10);
        ub.b<GenericNetwork> bVar = this.Z;
        if (bVar != null) {
            bVar.l(list);
        }
    }

    private boolean u2() {
        f fVar = this.X;
        if (fVar == null || fVar.h() == null || this.f60743y1) {
            J2();
            return false;
        }
        w2();
        return false;
    }

    /* access modifiers changed from: private */
    /* renamed from: v2 */
    public void D2(String str, List<GenericNetwork> list) {
        if (str.isEmpty()) {
            this.Z.l(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (GenericNetwork next : list) {
            if (next.L().toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(next);
            }
        }
        this.Z.l(arrayList);
    }

    private void w2() {
        K1(MainActivity.class);
        finish();
    }

    private g<Intent> x2() {
        return registerForActivityResult(new b.n(), new f3(this));
    }

    /* access modifiers changed from: private */
    public void y2(TDPMeshDevice tDPMeshDevice) {
        OnboardingDeviceModel fromModelOrDefault;
        if (!this.f60742x1 && tDPMeshDevice != null && tDPMeshDevice.getGroupName() != null && tDPMeshDevice.getExtraIsp() != null && (fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(tDPMeshDevice.getDeviceModel())) != null) {
            MeshOnboardingActivity.H2(this, this.V1, fromModelOrDefault, new MeshOnboardingAttachmentBean(new MeshISPInfoBean(fromModelOrDefault, tDPMeshDevice.getGroupName(), tDPMeshDevice.getExtraIsp().getProvider(), tDPMeshDevice.getExtraIsp().getDisplayName())));
        }
    }

    private void z2() {
        Intent intent = new Intent(this, MainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f60738b1);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, this.f60740i1);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f60741v1);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.W = (g1) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(g1.class);
        if (getIntent() != null) {
            this.f60743y1 = getIntent().getBooleanExtra(ConfigBackupAnalysisBean.ConfigBackupEntry.DELETE_NETWORK, false);
        }
        H2();
        this.W.g().j(this, new g3(this));
        this.W.f().j(this, new h3(this));
    }

    public void onBackPressed() {
        u2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return 16908332 == menuItem.getItemId() ? u2() : super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        this.W.d();
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.W.l();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        m4 c10 = m4.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.dashboard_drop_down_view_header_title);
        i2(R.drawable.mp_svg_nav_cross);
        k2(R.string.talkback_close);
    }
}
