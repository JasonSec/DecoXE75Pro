package com.tplink.apps.feature.parentalcontrols.athome.view.family;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.ParentControlFamilyProfileAdapter;
import com.tplink.apps.feature.parentalcontrols.athome.bean.d;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.ParentControlFamilyTimeViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import g8.y0;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

@AndroidEntryPoint
public class ParentControlFamilyDeviceFragment extends a<y0> {
    public static final String G5 = "mode_edit_devices";
    public static final String M4 = "family_time_device_mode";
    public static final String S4 = "mode_devices";
    private String E3 = S4;
    private a E4;
    private final List<String> M3 = new ArrayList();
    private ParentControlFamilyProfileAdapter O2;
    private ParentControlFamilyProfileAdapter V2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f36565w3 = false;

    /* renamed from: x2  reason: collision with root package name */
    private y0 f36566x2;

    /* renamed from: y2  reason: collision with root package name */
    private ParentControlFamilyTimeViewModel f36567y2;

    public interface a {
        void a(List<String> list);
    }

    private void D3() {
        ParentControlFamilySettingFragment.m4(ParentControlFamilySettingFragment.f36568cc).show(getParentFragmentManager(), ParentControlFamilySettingFragment.class.getName());
    }

    private void E3(List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        List list2;
        ParentControlFamilyProfileAdapter parentControlFamilyProfileAdapter;
        TPBlankView tPBlankView;
        int i10;
        this.f36565w3 = true;
        List<d> p10 = this.f36567y2.p(requireContext(), list);
        if (S4.equals(this.E3)) {
            parentControlFamilyProfileAdapter = this.O2;
            list2 = new ArrayList();
        } else {
            parentControlFamilyProfileAdapter = this.V2;
            list2 = this.M3;
        }
        parentControlFamilyProfileAdapter.o(p10, list2);
        if (K3(p10)) {
            tPBlankView = this.f36566x2.f47738b;
            i10 = 0;
        } else {
            tPBlankView = this.f36566x2.f47738b;
            i10 = 8;
        }
        tPBlankView.setVisibility(i10);
    }

    private void F3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(M4)) {
                this.E3 = getArguments().getString(M4);
            }
            if (G5.equals(this.E3) && getArguments().containsKey(ParentControlFamilySettingFragment.f36571sa)) {
                this.M3.clear();
                this.M3.addAll(getArguments().getStringArrayList(ParentControlFamilySettingFragment.f36571sa));
            }
        }
        this.f36567y2.v();
    }

    private void G3() {
        String str;
        this.f36566x2.f47740d.setVisibility(8);
        C2(Integer.valueOf(c.h.parent_control_select_device_title));
        if (this.M3.isEmpty()) {
            str = getString(c.k.common_next);
        } else {
            str = getString(c.k.common_next) + "(" + this.M3.size() + ")";
        }
        n2(str);
        h2(Boolean.valueOf(!this.M3.isEmpty()));
        ParentControlFamilyProfileAdapter parentControlFamilyProfileAdapter = new ParentControlFamilyProfileAdapter();
        this.V2 = parentControlFamilyProfileAdapter;
        this.f36566x2.f47739c.setAdapter(parentControlFamilyProfileAdapter);
        this.V2.m(new f(this));
    }

    private void H3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        a2(false);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        h2(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_next));
        S1(Integer.valueOf(c.e.layout_parent_control_family_select_devices));
        m2(new d(this));
    }

    private void I3() {
        this.f36566x2.f47740d.setVisibility(0);
        ParentControlFamilyProfileAdapter parentControlFamilyProfileAdapter = new ParentControlFamilyProfileAdapter();
        this.O2 = parentControlFamilyProfileAdapter;
        this.f36566x2.f47739c.setAdapter(parentControlFamilyProfileAdapter);
        this.O2.m(new e(this));
    }

    private void J3() {
        this.f36566x2.f47740d.setText(c.h.parent_control_select_device_title);
        String str = this.E3;
        str.hashCode();
        if (str.equals(S4)) {
            I3();
        } else if (str.equals(G5)) {
            G3();
        }
    }

    private boolean K3(List<d> list) {
        for (d next : list) {
            if (next.b() != null && !next.b().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(List list) {
        Boolean bool;
        if (list.isEmpty()) {
            o2(Integer.valueOf(c.k.common_next));
            bool = Boolean.FALSE;
        } else {
            n2(getString(c.k.common_next) + "(" + list.size() + ")");
            bool = Boolean.TRUE;
        }
        h2(bool);
        this.M3.clear();
        this.M3.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3() {
        b.n(requireContext(), (Integer) null, (CharSequence) null);
        this.f36567y2.o(this.M3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(List list) {
        Boolean bool;
        if (list.isEmpty()) {
            o2(Integer.valueOf(c.k.common_next));
            bool = Boolean.FALSE;
        } else {
            n2(getString(c.k.common_next) + "(" + list.size() + ")");
            bool = Boolean.TRUE;
        }
        h2(bool);
        this.M3.clear();
        this.M3.addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(List list) {
        if (list != null && !this.f36565w3) {
            E3(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(Boolean bool) {
        b.d();
        if (bool != null && bool.booleanValue()) {
            if (S4.equals(this.E3)) {
                D3();
                return;
            }
            a aVar = this.E4;
            if (aVar != null) {
                aVar.a(this.M3);
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            dismiss();
        }
    }

    public static ParentControlFamilyDeviceFragment R3(String str, List<String> list) {
        Bundle bundle = new Bundle();
        bundle.putString(M4, str);
        bundle.putStringArrayList(ParentControlFamilySettingFragment.f36571sa, (ArrayList) list);
        ParentControlFamilyDeviceFragment parentControlFamilyDeviceFragment = new ParentControlFamilyDeviceFragment();
        parentControlFamilyDeviceFragment.setArguments(bundle);
        return parentControlFamilyDeviceFragment;
    }

    private void T3() {
        this.f36567y2.A().j(this, new g(this));
        this.f36567y2.t().j(this, new h(this));
        this.f36567y2.y().j(this, new i(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public y0 G2(@NonNull View view, @Nullable Bundle bundle) {
        y0 a10 = y0.a(view);
        this.f36566x2 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        H3();
    }

    public void S3(a aVar) {
        this.E4 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        Fragment requireParentFragment = requireParentFragment();
        if (requireParentFragment.getParentFragment() != null) {
            requireParentFragment = requireParentFragment.getParentFragment();
        }
        this.f36567y2 = (ParentControlFamilyTimeViewModel) new w0(requireParentFragment).a(ParentControlFamilyTimeViewModel.class);
        F3();
        J3();
        T3();
    }
}
