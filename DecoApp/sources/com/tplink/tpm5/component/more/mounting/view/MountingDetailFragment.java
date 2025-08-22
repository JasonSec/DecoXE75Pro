package com.tplink.tpm5.component.more.mounting.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.mounting.adapter.d;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.cl;

public class MountingDetailFragment extends BaseFragment<cl> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f63986n = "tag_mounting_guide_detail";

    /* renamed from: l  reason: collision with root package name */
    private EnumMountingDetailTag f63987l = EnumMountingDetailTag.TAG_POE_JUNCTION_BOX;

    /* renamed from: m  reason: collision with root package name */
    private rh.a f63988m;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63989a;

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
                f63989a = r0
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_WALL_CEILING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63989a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_JUNCTION_BOX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63989a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_POLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63989a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_WALL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.mounting.view.MountingDetailFragment.a.<clinit>():void");
        }
    }

    private void p1() {
        if (getArguments() != null && getArguments().containsKey(f63986n)) {
            this.f63987l = (EnumMountingDetailTag) getArguments().getSerializable(f63986n);
        }
    }

    @NonNull
    private String q1(@NonNull EnumMountingDetailTag enumMountingDetailTag) {
        int i10;
        int i11 = a.f63989a[enumMountingDetailTag.ordinal()];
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

    private void r1() {
        int i10 = 8;
        ((cl) this.f21616j).f81085c.setVisibility(8);
        d dVar = new d(OnboardingDeviceModel.fromCloudModelOrDefault(this.f63988m.c()));
        ((cl) this.f21616j).f81086d.setAdapter(dVar);
        ((cl) this.f21616j).f81084b.requestFocus();
        ((cl) this.f21616j).f81084b.setText(q1(this.f63987l));
        ((cl) this.f21616j).f81087e.setText(R.string.poe_mounting_on_the_junction_box_note);
        TextView textView = ((cl) this.f21616j).f81087e;
        if (EnumMountingDetailTag.TAG_POE_JUNCTION_BOX.equals(this.f63987l)) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        dVar.k(this.f63987l, requireContext());
        g.g(((cl) this.f21616j).f81084b).t();
    }

    @NonNull
    public static MountingDetailFragment s1(EnumMountingDetailTag enumMountingDetailTag) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f63986n, enumMountingDetailTag);
        MountingDetailFragment mountingDetailFragment = new MountingDetailFragment();
        mountingDetailFragment.setArguments(bundle);
        return mountingDetailFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f63988m = (rh.a) new w0((a1) this, (w0.b) new i((Fragment) this)).a(rh.a.class);
        p1();
        r1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public cl q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return cl.d(getLayoutInflater(), viewGroup, false);
    }
}
