package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import gk.b5;

public class ParentControlTMProfileCreateActivity extends BaseMvvmActivity<b5> {
    private static final String M = "client_mac";

    private void h2() {
        ParentControlTMProfileSettingFragment z42 = ParentControlTMProfileSettingFragment.z4(new OwnerBean(), (getIntent() == null || !getIntent().hasExtra("client_mac")) ? null : getIntent().getStringExtra("client_mac"));
        z42.show(B0(), ParentControlTMProfileSettingFragment.class.getName());
        z42.C4(new g(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public b5 t1(@Nullable Bundle bundle) {
        return b5.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        h2();
    }
}
