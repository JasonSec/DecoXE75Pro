package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.insight.ParentControlTMInsightsActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.a1;
import gk.od;
import java.util.Set;
import x2.b;
import z3.f;

public class ParentalControlTMScaffoldFragment extends BaseMvvmFragment<od> {

    /* renamed from: j  reason: collision with root package name */
    private od f75905j;

    /* renamed from: k  reason: collision with root package name */
    private a1 f75906k;

    /* renamed from: l  reason: collision with root package name */
    private d0 f75907l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f75908m = false;

    class a implements d0.c {
        a() {
        }

        public void a(View view) {
            Intent intent = new Intent(ParentalControlTMScaffoldFragment.this.getActivity(), ParentControlTMInsightsActivity.class);
            intent.putExtra(ParentControlTMProfileSettingFragment.M4, (OwnerBean) view.getTag());
            ParentalControlTMScaffoldFragment.this.startActivity(intent);
        }

        public void b(View view) {
            OwnerBean ownerBean = (OwnerBean) view.getTag();
            if (ownerBean.isInternetBlock()) {
                ParentalControlTMScaffoldFragment.this.y1(ownerBean);
            } else {
                ParentalControlTMScaffoldFragment.this.H1(ownerBean);
            }
        }

        public void c() {
            ParentalControlTMScaffoldFragment.this.A1();
        }
    }

    /* access modifiers changed from: private */
    public void A1() {
        if (this.f75907l.getItemCount() < this.f75906k.D()) {
            ParentControlTMProfileSettingFragment.y4(new OwnerBean()).show(getChildFragmentManager(), ParentControlTMProfileSettingFragment.class.getName());
        } else {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public void B1(Boolean bool) {
        if (isAdded() && Boolean.TRUE.equals(bool)) {
            Class<ParentalControlTMProfileUpdateFragment> cls = ParentalControlTMProfileUpdateFragment.class;
            if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
                new ParentalControlTMProfileUpdateFragment().show(getChildFragmentManager(), cls.getSimpleName());
            }
        }
    }

    private void C1() {
        d0 d0Var = new d0();
        this.f75907l = d0Var;
        d0Var.s(new a());
        this.f75905j.f84188e.setAdapter(this.f75907l);
        this.f75905j.f84187d.P(new t0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(f fVar) {
        this.f75906k.W();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(OwnerBean ownerBean, DialogInterface dialogInterface, int i10) {
        y1(ownerBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(DialogInterface dialogInterface, int i10) {
        L1(this.f75906k.C().f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(DialogInterface dialogInterface) {
        L1(this.f75906k.C().f());
    }

    /* access modifiers changed from: private */
    public void H1(OwnerBean ownerBean) {
        new b(requireContext()).J(R.string.parent_control_block_internet_access).n(getString(R.string.parent_control_block_internet_message, ownerBean.getName() == null ? "" : ownerBean.getName())).B(R.string.common_block, new q0(this, ownerBean)).r(R.string.common_cancel, new r0(this)).x(new s0(this)).O();
    }

    private void I1() {
        new b(requireContext()).m(R.string.parent_control_add_client_range_out).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void J1() {
        if (this.f75906k.z().f() == null || this.f75906k.z().f().isEmpty()) {
            this.f75905j.f84187d.n0();
        }
        this.f75906k.z().j(getViewLifecycleOwner(), new u0(this));
        this.f75906k.C().j(getViewLifecycleOwner(), new v0(this));
        this.f75906k.E().j(getViewLifecycleOwner(), new w0(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        if (r0.getChildCount() != 0) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K1(java.util.List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> r8) {
        /*
            r7 = this;
            gk.od r0 = r7.f75905j
            com.tplink.design.layout.TPRefreshLayout r0 = r0.f84187d
            r0.w()
            gk.od r0 = r7.f75905j
            com.tplink.design.card.TPConstraintCardView r0 = r0.f84185b
            r1 = 0
            if (r8 == 0) goto L_0x0027
            boolean r2 = r8.isEmpty()
            if (r2 != 0) goto L_0x0027
            gk.od r2 = r7.f75905j
            com.tplink.tpm5.widget.ImmersiveCoordinatorLayout r2 = r2.getRoot()
            r3 = 2131232259(0x7f080603, float:1.8080622E38)
            r2.setBackgroundResource(r3)
            int r2 = r0.getChildCount()
            if (r2 == 0) goto L_0x0035
            goto L_0x0032
        L_0x0027:
            gk.od r2 = r7.f75905j
            com.tplink.tpm5.widget.ImmersiveCoordinatorLayout r2 = r2.getRoot()
            r2.setBackgroundResource(r1)
            r1 = 8
        L_0x0032:
            r0.setVisibility(r1)
        L_0x0035:
            if (r8 == 0) goto L_0x0097
            java.util.HashMap r0 = new java.util.HashMap
            int r1 = r8.size()
            r0.<init>(r1)
            java.util.HashMap r1 = new java.util.HashMap
            int r2 = r8.size()
            r1.<init>(r2)
            java.util.Iterator r2 = r8.iterator()
        L_0x004d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x008c
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r3 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) r3
            java.lang.String r4 = r3.getOwnerId()
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.a1 r5 = r7.f75906k
            java.lang.String r6 = r3.getOwnerId()
            int r5 = r5.B(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.put(r4, r5)
            java.lang.String r4 = r3.getOwnerId()
            com.tplink.apps.feature.parentalcontrols.athome.bean.g$a r4 = r7.z1(r4)
            java.lang.String r4 = r4.a()
            if (r4 == 0) goto L_0x004d
            java.lang.String r4 = r3.getOwnerId()
            java.lang.String r3 = r3.getOwnerId()
            com.tplink.apps.feature.parentalcontrols.athome.bean.g$a r3 = r7.z1(r3)
            r1.put(r4, r3)
            goto L_0x004d
        L_0x008c:
            com.tplink.tpm5.component.parentalcontrol.tm.adapter.d0 r2 = r7.f75907l
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.a1 r3 = r7.f75906k
            java.util.List r3 = r3.F()
            r2.r(r8, r0, r1, r3)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.ParentalControlTMScaffoldFragment.K1(java.util.List):void");
    }

    /* access modifiers changed from: private */
    public void y1(OwnerBean ownerBean) {
        this.f75906k.n(ownerBean.getOwnerId(), !ownerBean.isInternetBlock());
    }

    private g.a z1(String str) {
        String s10;
        g.a aVar = new g.a();
        String p10 = this.f75906k.p(str);
        if (p10 != null) {
            aVar.f(p10);
            if (("custom".equals(p10) || "default".equals(p10)) && (s10 = this.f75906k.s(str)) != null) {
                aVar.h(s10);
            }
        }
        return aVar;
    }

    public void L1(Set<String> set) {
        if (set != null) {
            this.f75907l.t(set);
        }
    }

    public boolean b1(Intent intent) {
        boolean z10 = false;
        if (intent.getExtras() != null && intent.getExtras().getBoolean(i.H, false)) {
            z10 = true;
        }
        this.f75908m = z10;
        return super.b1(intent);
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        this.f75906k.Z();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(this.f75905j.f84189f.f81576g);
        this.f75906k.W();
        if (this.f75908m) {
            A1();
            this.f75908m = false;
            if (getArguments() != null) {
                getArguments().remove(i.H);
            }
            if (getParentFragment() != null && getParentFragment().getArguments() != null) {
                getParentFragment().getArguments().remove(i.H);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f75906k = (a1) new w0((androidx.lifecycle.a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(a1.class);
        J1();
        this.f75906k.t();
        h.b0().H(IAMPageId.PAGE_HOMECARE, this.f75905j.f84185b);
        this.f75905j.f84189f.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(R.menu.mp_menu_add, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        A1();
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public od q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z10 = false;
        od d10 = od.d(layoutInflater, viewGroup, false);
        this.f75905j = d10;
        d10.f84189f.f81576g.setTitle((int) R.string.m6_setting_setting_parent_control);
        setHasOptionsMenu(true);
        if (getArguments() != null && getArguments().getBoolean(i.H, false)) {
            z10 = true;
        }
        this.f75908m = z10;
        C1();
        return this.f75905j;
    }
}
