package com.tplink.tpm5.component.quicksetup.view.ap.step.poeguide;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.mounting.adapter.d;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import gk.id;
import sb.c;

public class MeshPoeGuideFragment extends MeshOnboardingBaseFragment<id, com.tplink.tpm5.component.quicksetup.viewmodel.common.a> {

    /* renamed from: v  reason: collision with root package name */
    private static final String f77146v = "tag_mounting_guide";

    /* renamed from: r  reason: collision with root package name */
    private d f77147r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f77148s;

    /* renamed from: t  reason: collision with root package name */
    private EnumMountingTag f77149t = EnumMountingTag.TAG_POE_MOUNTING;

    /* renamed from: u  reason: collision with root package name */
    private c f77150u;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f77151a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag[] r0 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f77151a = r0
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_WALL_CEILING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f77151a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_JUNCTION_BOX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f77151a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_POLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f77151a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_WALL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.poeguide.MeshPoeGuideFragment.a.<clinit>():void");
        }
    }

    private void K1() {
        if (this.f77877q == null) {
            return;
        }
        if (this.f77875o.D1(this.f77876p.a())) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, !this.f77875o.h1());
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f77875o.h1());
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            this.f77877q.y(Integer.valueOf(MeshOnboardingActivity.f76511y1), intent);
            return;
        }
        this.f77877q.l();
    }

    @NonNull
    private String L1(@NonNull EnumMountingDetailTag enumMountingDetailTag) {
        int i10;
        int i11 = a.f77151a[enumMountingDetailTag.ordinal()];
        if (i11 == 1) {
            i10 = R.string.poe_mounting_on_the_wall_ceiling_title;
        } else if (i11 == 2) {
            i10 = R.string.poe_mounting_on_the_junction_box_title;
        } else if (i11 == 3) {
            i10 = R.string.outdoor_mounting_on_the_pole_title;
        } else if (i11 != 4) {
            return "";
        } else {
            i10 = R.string.poe_mounting_on_the_wall_tips;
        }
        return getString(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            K1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            U1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            if (this.f77148s) {
                W1();
            } else {
                B1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f77150u == null) {
            this.f77150u = new c();
        }
        if (!this.f77150u.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/poeguide/MeshPoeGuideFragment", "lambda$initView$5", new Object[]{view}))) {
            V1((EnumMountingDetailTag) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        K1();
    }

    @NonNull
    public static MeshPoeGuideFragment T1(b<MeshOnboardingCriteria> bVar, EnumMountingTag enumMountingTag) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f77146v, enumMountingTag);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshPoeGuideFragment meshPoeGuideFragment = new MeshPoeGuideFragment();
        meshPoeGuideFragment.setArguments(bundle);
        return meshPoeGuideFragment;
    }

    private void U1() {
        new x2.b(requireContext()).n(Html.fromHtml(getString(R.string.poe_mounting_guide_entry_tips))).B(R.string.common_ok, new g(this)).O();
    }

    private void V1(EnumMountingDetailTag enumMountingDetailTag) {
        this.f77148s = true;
        boolean equals = EnumMountingDetailTag.TAG_POE_JUNCTION_BOX.equals(enumMountingDetailTag);
        ((id) this.f21616j).f82663e.f81084b.setText(L1(enumMountingDetailTag));
        ((id) this.f21616j).f82663e.f81087e.setVisibility(equals ? 0 : 8);
        this.f77147r.k(enumMountingDetailTag, requireContext());
        ((id) this.f21616j).f82663e.f81088f.scrollTo(0, 0);
        ((id) this.f21616j).f82664f.setVisibility(8);
        ((id) this.f21616j).f82661c.setVisibility(8);
        ((id) this.f21616j).f82660b.setVisibility(0);
        ((id) this.f21616j).f82662d.getRoot().setVisibility(8);
        ((id) this.f21616j).f82663e.getRoot().setVisibility(0);
        g.b(((id) this.f21616j).f82663e.f81084b);
    }

    private void W1() {
        this.f77148s = false;
        ((id) this.f21616j).f82664f.setVisibility(0);
        ((id) this.f21616j).f82660b.setVisibility(this.f77875o.h1() ? 8 : 0);
        ((id) this.f21616j).f82661c.setVisibility(this.f77875o.h1() ? 0 : 8);
        ((id) this.f21616j).f82662d.getRoot().setVisibility(0);
        ((id) this.f21616j).f82663e.getRoot().setVisibility(8);
        g.b(((id) this.f21616j).f82662d.f80796e);
    }

    /* access modifiers changed from: protected */
    /* renamed from: J1 */
    public id q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return id.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (this.f77148s) {
            ((id) this.f21616j).f82664f.setVisibility(0);
            ((id) this.f21616j).f82660b.setVisibility(this.f77875o.h1() ? 8 : 0);
            ((id) this.f21616j).f82661c.setVisibility(this.f77875o.h1() ? 0 : 8);
            ((id) this.f21616j).f82662d.getRoot().setVisibility(0);
            ((id) this.f21616j).f82663e.getRoot().setVisibility(8);
            this.f77148s = false;
            return true;
        } else if (this.f77875o.h1()) {
            U1();
            return true;
        } else {
            B1();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null && getArguments().containsKey(f77146v)) {
            this.f77149t = (EnumMountingTag) getArguments().getSerializable(f77146v);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        boolean isHasOutdoorDevice = this.f77876p.b().isHasOutdoorDevice();
        int i10 = 0;
        if (!this.f77876p.b().isHasPoeDevice() || !isHasOutdoorDevice) {
            ((id) this.f21616j).f82662d.f80796e.setText(R.string.poe_mounting_where_mount_deco);
        } else {
            TPTextView tPTextView = ((id) this.f21616j).f82662d.f80796e;
            Object[] objArr = new Object[1];
            objArr[0] = getString(EnumMountingTag.TAG_POE_MOUNTING.equals(this.f77149t) ? R.string.outdoor_mounting_poe_model : R.string.outdoor_mounting_outdoor_model);
            tPTextView.setText(getString(R.string.mount_device_where_mount_deco, objArr));
        }
        ((id) this.f21616j).f82664f.setVisibility(0);
        ((id) this.f21616j).f82660b.setVisibility(this.f77875o.h1() ? 8 : 0);
        ImageView imageView = ((id) this.f21616j).f82661c;
        if (!this.f77875o.h1()) {
            i10 = 8;
        }
        imageView.setVisibility(i10);
        ((id) this.f21616j).f82662d.f80795d.setOnClickListener(new a(this));
        ((id) this.f21616j).f82663e.f81085c.setOnClickListener(new b(this));
        ((id) this.f21616j).f82664f.setOnClickListener(new c(this));
        ((id) this.f21616j).f82661c.setOnClickListener(new d(this));
        ((id) this.f21616j).f82660b.setOnClickListener(new e(this));
        ((id) this.f21616j).f82662d.f80794c.setText(Html.fromHtml(getString(R.string.poe_mounting_guide_entry_tips)));
        com.tplink.tpm5.component.more.mounting.adapter.b bVar = new com.tplink.tpm5.component.more.mounting.adapter.b(this.f77149t);
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        if (onboardingDeviceModel == null) {
            onboardingDeviceModel = OnboardingDeviceModel.X50_OUTDOOR;
        }
        this.f77147r = new d(onboardingDeviceModel);
        bVar.k(new f(this));
        ((id) this.f21616j).f82662d.f80793b.setAdapter(bVar);
        ((id) this.f21616j).f82663e.f81086d.setAdapter(this.f77147r);
        g.g(((id) this.f21616j).f82664f).g();
        g.b(((id) this.f21616j).f82662d.f80796e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
