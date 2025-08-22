package com.tplink.tpm5.component.more.managers.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.managers.bean.ManagerListItem;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerConfigBean;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerPermissionType;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.ft;

public class ManagerViewPermissionFragment extends BaseMvvmModalSheet<ft> {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f63866i2 = "manager_item";
    private z V1;

    /* renamed from: b2  reason: collision with root package name */
    private ManagerListItem f63867b2;

    private void u3() {
        if (getArguments() != null && getArguments().containsKey(f63866i2)) {
            this.f63867b2 = (ManagerListItem) getArguments().getSerializable(f63866i2);
        }
    }

    @NonNull
    public static ManagerViewPermissionFragment v3(ManagerListItem managerListItem) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f63866i2, managerListItem);
        ManagerViewPermissionFragment managerViewPermissionFragment = new ManagerViewPermissionFragment();
        managerViewPermissionFragment.setArguments(bundle);
        return managerViewPermissionFragment;
    }

    private void w3() {
        this.V1.N(this.f63867b2.getDetail()).j(getViewLifecycleOwner(), new t(this));
    }

    /* access modifiers changed from: private */
    public void x3(ManagerConfigBean managerConfigBean) {
        if (managerConfigBean != null) {
            boolean equals = ManagerPermissionType.EDIT.equals(managerConfigBean.getDeviceSettings());
            boolean equals2 = ManagerPermissionType.EDIT.equals(managerConfigBean.getHomeshieldFeatures());
            ((ft) this.Y).f81972d.getContent().setText(equals ? R.string.manager_editable : R.string.manager_read_only);
            ((ft) this.Y).f81971c.setText(getString(equals ? R.string.manager_device_settings_editable_tip : R.string.manager_device_settings_read_only_tip, getString(R.string.common_you)));
            ((ft) this.Y).f81975g.getContent().setText(equals2 ? R.string.manager_accessible : R.string.manager_no_access);
            ((ft) this.Y).f81974f.setText(getString(equals2 ? R.string.manager_homeshield_features_accessible_tip : R.string.manager_homeshield_features_no_access_tip, getString(R.string.common_you)));
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_manger_edit));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_view_permissions));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (z) new w0((a1) this, (w0.b) new i((Fragment) this)).a(z.class);
        u3();
        w3();
        g.g(((ft) this.Y).f81976h).t();
        C0(((ft) this.Y).f81976h);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: t3 */
    public ft G2(@NonNull View view, @Nullable Bundle bundle) {
        return ft.a(view);
    }
}
