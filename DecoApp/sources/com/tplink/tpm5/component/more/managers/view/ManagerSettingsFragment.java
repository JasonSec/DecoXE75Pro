package com.tplink.tpm5.component.more.managers.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.bumptech.glide.k;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.up;
import java.util.ArrayList;
import java.util.Objects;
import nk.b;
import sb.c;
import sb.d;

public class ManagerSettingsFragment extends BaseMvvmModalSheet<up> {

    /* renamed from: x2  reason: collision with root package name */
    private static final int f63860x2 = 40;

    /* renamed from: y2  reason: collision with root package name */
    private static final String f63861y2 = "manager_item";
    private z V1;

    /* renamed from: b2  reason: collision with root package name */
    private ManagerListItem f63862b2;

    /* renamed from: i2  reason: collision with root package name */
    private ManagerConfigBean f63863i2;

    /* renamed from: v2  reason: collision with root package name */
    private ManagerConfigBean f63864v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f63865w2;

    private void F3() {
        h2(Boolean.valueOf(L3()));
    }

    private void G3() {
        this.V1.J0(this.f63864v2);
    }

    /* access modifiers changed from: private */
    public void H3(Boolean bool) {
        int i10 = 0;
        if (bool == null) {
            if (W0() != null) {
                W0().setEndOptionLoadingIndicatorVisible(true);
            }
            ((up) this.Y).f85771d.setEnabled(false);
            ((up) this.Y).f85774g.setEnabled(false);
            ((up) this.Y).f85779l.setEnabled(false);
            return;
        }
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(false);
        }
        ((up) this.Y).f85771d.setEnabled(true);
        ((up) this.Y).f85774g.setEnabled(true);
        ((up) this.Y).f85779l.setEnabled(true);
        if (bool.booleanValue()) {
            dismiss();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.common_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        b.B(dialog, string, i10);
    }

    private void I3(ManagerListItem managerListItem) {
        if (managerListItem != null) {
            ((up) this.Y).f85775h.setLongClickable(false);
            ((up) this.Y).f85775h.setEndIcon((Drawable) null);
            int b10 = a.b(requireContext(), 40.0f);
            ((up) this.Y).f85775h.getStartIcon().setMaxHeight(b10);
            ((up) this.Y).f85775h.getStartIcon().setMaxWidth(b10);
            ((up) this.Y).f85775h.getTitle().setText(managerListItem.getName());
            ((up) this.Y).f85775h.setContentText(String.format("%s%s", new Object[]{"‎", managerListItem.getDetail()}));
            ((up) this.Y).f85775h.getStartIcon().setVisibility(0);
            ((k) (managerListItem.getAvatarUrl() == null ? com.bumptech.glide.c.E(requireContext()).p(Integer.valueOf(R.drawable.svg_user_icon_default)) : (k) ((k) com.bumptech.glide.c.E(requireContext()).r(managerListItem.getAvatarUrl()).B0(R.drawable.svg_user_icon_default)).j1(com.bumptech.glide.c.G(this).p(Integer.valueOf(R.drawable.svg_user_icon_default))).A0(b10, b10)).k()).u1(((up) this.Y).f85775h.getStartIcon());
        }
    }

    private void J3() {
        if (getArguments() != null && getArguments().containsKey(f63861y2)) {
            this.f63862b2 = (ManagerListItem) getArguments().getSerializable(f63861y2);
        }
    }

    private void K3() {
        I3(this.f63862b2);
        ((up) this.Y).f85771d.setOnClickListener(new h(this));
        ((up) this.Y).f85774g.setOnClickListener(new k(this));
        ((up) this.Y).f85779l.setOnClickListener(new l(this));
    }

    private boolean L3() {
        return !Objects.equals(this.f63863i2.getDeviceSettings(), this.f63864v2.getDeviceSettings()) || !Objects.equals(this.f63863i2.getHomeshieldFeatures(), this.f63864v2.getHomeshieldFeatures());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(TPModalBottomSheet tPModalBottomSheet) {
        G3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(TPModalBottomSheet tPModalBottomSheet) {
        if (L3()) {
            Y3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f63865w2 == null) {
            this.f63865w2 = new c();
        }
        if (!this.f63865w2.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagerSettingsFragment", "lambda$initView$2", new Object[]{view}))) {
            X3(this.f63862b2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(AdapterView adapterView, View view, int i10, long j10) {
        this.f63864v2.setDeviceSettings(i10 == 0 ? ManagerPermissionType.EDIT : "read");
        b4(this.f63864v2);
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(AdapterView adapterView, View view, int i10, long j10) {
        this.f63864v2.setHomeshieldFeatures(i10 == 0 ? ManagerPermissionType.EDIT : ManagerPermissionType.HIDE);
        b4(this.f63864v2);
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(ManagerListItem managerListItem, DialogInterface dialogInterface, int i10) {
        this.V1.G(managerListItem.getDetail());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    @NonNull
    public static ManagerSettingsFragment T3(ManagerListItem managerListItem) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f63861y2, managerListItem);
        ManagerSettingsFragment managerSettingsFragment = new ManagerSettingsFragment();
        managerSettingsFragment.setArguments(bundle);
        return managerSettingsFragment;
    }

    /* access modifiers changed from: private */
    public void U3(View view) {
        if (this.f63865w2 == null) {
            this.f63865w2 = new c();
        }
        int i10 = 0;
        if (!this.f63865w2.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagerSettingsFragment", "showDeviceSettingsPopMenu", new Object[]{view}))) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.manager_editable, ManagerPermissionType.EDIT.equals(this.f63864v2.getDeviceSettings()) ? R.drawable.mp_svg_hook : 0));
            if (!ManagerPermissionType.EDIT.equals(this.f63864v2.getDeviceSettings())) {
                i10 = R.drawable.mp_svg_hook;
            }
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.manager_read_only, i10));
            new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new m(this)).l(d0.f9815c).f().a();
        }
    }

    /* access modifiers changed from: private */
    public void V3(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() == 0) {
            dismiss();
        } else {
            b.D(getString(R.string.managers_remove_admin_failed), ((up) this.Y).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public void W3(View view) {
        if (this.f63865w2 == null) {
            this.f63865w2 = new c();
        }
        int i10 = 0;
        if (!this.f63865w2.b(d.b("com/tplink/tpm5/component/more/managers/view/ManagerSettingsFragment", "showHomeshieldFeaturesPopMenu", new Object[]{view}))) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.manager_accessible, ManagerPermissionType.EDIT.equals(this.f63864v2.getHomeshieldFeatures()) ? R.drawable.mp_svg_hook : 0));
            if (!ManagerPermissionType.EDIT.equals(this.f63864v2.getHomeshieldFeatures())) {
                i10 = R.drawable.mp_svg_hook;
            }
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.manager_no_access, i10));
            new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new r(this)).l(d0.f9815c).f().a();
        }
    }

    private void X3(@NonNull ManagerListItem managerListItem) {
        new x2.b(requireContext(), 2132017987).K(getString(R.string.managers_remove_dialog_title, managerListItem.getName())).n(getString(R.string.managers_remove_dialog_message, managerListItem.getName())).B(R.string.common_remove, new n(this, managerListItem)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void Y3() {
        new x2.b(requireContext(), 2132017852).m(R.string.parent_control_discard_change_message).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new q(this)).O();
    }

    private void Z3() {
        this.V1.N(this.f63862b2.getDetail()).j(getViewLifecycleOwner(), new s(this));
        this.V1.R().j(getViewLifecycleOwner(), new i(this));
        this.V1.K().j(getViewLifecycleOwner(), new j(this));
    }

    /* access modifiers changed from: private */
    public void a4(ManagerConfigBean managerConfigBean) {
        this.f63863i2 = managerConfigBean;
        ManagerConfigBean clone = managerConfigBean.clone();
        this.f63864v2 = clone;
        b4(clone);
        F3();
    }

    private void b4(ManagerConfigBean managerConfigBean) {
        if (managerConfigBean != null) {
            boolean equals = ManagerPermissionType.EDIT.equals(managerConfigBean.getDeviceSettings());
            boolean equals2 = ManagerPermissionType.EDIT.equals(managerConfigBean.getHomeshieldFeatures());
            ((up) this.Y).f85771d.getContent().setText(equals ? R.string.manager_editable : R.string.manager_read_only);
            ((up) this.Y).f85770c.setText(getString(equals ? R.string.manager_device_settings_editable_tip : R.string.manager_device_settings_read_only_tip, this.f63862b2.getName()));
            ((up) this.Y).f85774g.getContent().setText(equals2 ? R.string.manager_accessible : R.string.manager_no_access);
            ((up) this.Y).f85773f.setText(getString(equals2 ? R.string.manager_homeshield_features_accessible_tip : R.string.manager_homeshield_features_no_access_tip, this.f63862b2.getName()));
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public up G2(@NonNull View view, @Nullable Bundle bundle) {
        return up.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.manager_settings_title));
        S1(Integer.valueOf(R.layout.sheet_manager_settings));
        V1(new o(this));
        b2(new p(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (z) new w0((a1) this, (w0.b) new i((Fragment) this)).a(z.class);
        J3();
        K3();
        Z3();
    }
}
