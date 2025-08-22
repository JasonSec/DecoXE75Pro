package com.tplink.apps.feature.smart.onboarding.view.step.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.template.e;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.view.step.quicksetup.IoTDeviceSpaceSettingFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceQsViewModel;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.design.util.accessibility.g;
import sb.c;
import sb.d;
import y8.u;

public class IoTDeviceNameSettingFragment extends IoTBaseFragment<u, IoTDeviceQsViewModel> {
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public u f41472n;

    /* renamed from: o  reason: collision with root package name */
    private String f41473o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f41474p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public IotClientBean f41475q;

    /* renamed from: r  reason: collision with root package name */
    private b f41476r;

    /* renamed from: s  reason: collision with root package name */
    private c f41477s;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            int s10 = ((IoTDeviceQsViewModel) IoTDeviceNameSettingFragment.this.f41092j).s(IoTDeviceNameSettingFragment.this.f41475q);
            if (editable.toString().length() > s10) {
                IoTDeviceNameSettingFragment.this.f41472n.f53251c.setError((CharSequence) IoTDeviceNameSettingFragment.this.getString(c.k.please_enter_from_to_characters, 1, Integer.valueOf(s10)));
                IoTDeviceNameSettingFragment.this.f41472n.f53253e.setEnabled(false);
                return;
            }
            IoTDeviceNameSettingFragment.this.f41472n.f53251c.setError((CharSequence) null);
            IoTDeviceNameSettingFragment.this.f41472n.f53253e.setEnabled(!TextUtils.isEmpty(editable.toString()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    interface b {
        void a(String str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f41477s == null) {
            this.f41477s = new sb.c();
        }
        if (!this.f41477s.b(d.b("com/tplink/apps/feature/smart/onboarding/view/step/quicksetup/IoTDeviceNameSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D1(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6 || !this.f41472n.f53253e.isEnabled()) {
            return false;
        }
        F1();
        return false;
    }

    public static IoTDeviceNameSettingFragment E1(IotClientBean iotClientBean, boolean z10, b bVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("iot_device", iotClientBean);
        bundle.putBoolean(IoTDeviceAddedListFragment.f41467q, z10);
        IoTDeviceNameSettingFragment ioTDeviceNameSettingFragment = new IoTDeviceNameSettingFragment();
        ioTDeviceNameSettingFragment.G1(bVar);
        ioTDeviceNameSettingFragment.setArguments(bundle);
        return ioTDeviceNameSettingFragment;
    }

    private void F1() {
        b bVar;
        com.tplink.libtputility.platform.a.m(requireActivity());
        String text = this.f41472n.f53251c.getText();
        IotClientBean iotClientBean = this.f41475q;
        if (iotClientBean != null) {
            iotClientBean.setName(text);
        }
        if (this.f41474p) {
            if (this.f41095m != null && (bVar = this.f41476r) != null) {
                bVar.a(this.f41472n.f53251c.getText());
                this.f41095m.e();
            }
        } else if (this.f41095m != null) {
            this.f41095m.g(IoTDeviceSpaceSettingFragment.O1(this.f41475q, false, (IoTDeviceSpaceSettingFragment.a) null), IoTDeviceSpaceSettingFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public u q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        u d10 = u.d(layoutInflater, viewGroup, false);
        this.f41472n = d10;
        j1(d10.f53254f.f22378b);
        return this.f41472n;
    }

    public void G1(b bVar) {
        this.f41476r = bVar;
    }

    public boolean m() {
        e<IoTOnboardingCriteria, OnboardingStep> eVar;
        if (!this.f41474p || (eVar = this.f41095m) == null) {
            return super.m();
        }
        eVar.e();
        return true;
    }

    public void onPause() {
        com.tplink.libtputility.platform.a.m(requireActivity());
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public Class<IoTDeviceQsViewModel> p1() {
        return IoTDeviceQsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getArguments() != null) {
            if (getArguments().containsKey("iot_device")) {
                this.f41475q = (IotClientBean) getArguments().getSerializable("iot_device");
            }
            if (getArguments().containsKey(IoTDeviceAddedListFragment.f41467q)) {
                this.f41474p = getArguments().getBoolean(IoTDeviceAddedListFragment.f41467q, false);
            }
            IotClientBean iotClientBean = this.f41475q;
            if (iotClientBean != null) {
                String name = iotClientBean.getName();
                this.f41473o = name;
                if (TextUtils.isEmpty(name)) {
                    this.f41473o = com.tplink.apps.feature.smart.onboarding.view.utils.a.k(this.f41475q);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        int i10;
        TPMaterialToolBar tPMaterialToolBar;
        int i11;
        Button button;
        g.g(this.f41472n.f53252d).m(true);
        if (this.f41474p) {
            this.f41472n.f53254f.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
            tPMaterialToolBar = this.f41472n.f53254f.f22378b;
            i10 = c.k.talkback_back;
        } else {
            this.f41472n.f53254f.f22378b.setNavigationIcon(c.f.mp_svg_nav_cross);
            tPMaterialToolBar = this.f41472n.f53254f.f22378b;
            i10 = c.i.mp_iot_talkback_close;
        }
        tPMaterialToolBar.setNavigationContentDescription(i10);
        this.f41472n.f53251c.addTextChangedListener(new a());
        if (!TextUtils.isEmpty(this.f41473o)) {
            this.f41472n.f53251c.setText(this.f41473o);
            if (this.f41472n.f53251c.getEditText() != null) {
                this.f41472n.f53251c.getEditText().setSelection(this.f41472n.f53251c.getEditText().length());
            }
        }
        this.f41472n.f53253e.setOnClickListener(new j(this));
        if (this.f41474p) {
            button = this.f41472n.f53253e;
            i11 = c.k.common_save;
        } else {
            button = this.f41472n.f53253e;
            i11 = c.k.common_next;
        }
        button.setText(i11);
        u uVar = this.f41472n;
        uVar.f53253e.setEnabled(!TextUtils.isEmpty(uVar.f53251c.getText()));
        if (this.f41472n.f53251c.getEditText() != null) {
            this.f41472n.f53251c.getEditText().setImeOptions(6);
            this.f41472n.f53251c.getEditText().setOnEditorActionListener(new k(this));
            this.f41472n.f53251c.getEditText().requestFocus();
            com.tplink.libtputility.platform.a.v(requireActivity());
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
    }
}
