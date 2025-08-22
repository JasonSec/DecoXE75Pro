package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import p9.z;

@AndroidEntryPoint
public class SmartAutomationNameFragment extends d<z> {
    private SmartAutomationViewModel O2;

    /* renamed from: x2  reason: collision with root package name */
    private String f42377x2;

    /* renamed from: y2  reason: collision with root package name */
    private AutomationTaskBean f42378y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            SmartAutomationNameFragment.this.h2(Boolean.valueOf(editable != null && !editable.toString().isEmpty() && !editable.toString().equals(SmartAutomationNameFragment.this.B3())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        r0 = r3.O2.G();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String B3() {
        /*
            r3 = this;
            com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean r0 = r3.f42378y2
            java.lang.String r0 = r0.getTask_id()
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x000b
            return r1
        L_0x000b:
            com.tplink.apps.feature.smart.smartaction.automation.viewmodel.SmartAutomationViewModel r0 = r3.O2
            com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean r0 = r0.G()
            if (r0 == 0) goto L_0x0022
            java.lang.String r2 = r0.getTask_name()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0022
            java.lang.String r0 = r0.getTask_name()
            return r0
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.automation.view.SmartAutomationNameFragment.B3():java.lang.String");
    }

    private void C3() {
        if (getArguments() != null) {
            if (getArguments().containsKey("automation_mode")) {
                this.f42377x2 = getArguments().getString("automation_mode");
            }
            if (getArguments().containsKey("AutomationTaskBean")) {
                this.f42378y2 = (AutomationTaskBean) getArguments().getSerializable("AutomationTaskBean");
            }
        }
    }

    private void D3() {
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf("automation_mode_create".equals(this.f42377x2) ? c.f.mp_svg_nav_arrow_start : c.f.mp_svg_nav_cross));
        q2(Integer.valueOf("automation_mode_create".equals(this.f42377x2) ? c.k.talkback_back : c.f.mp_iot_talkback_close));
        C2(Integer.valueOf("automation_mode_create".equals(this.f42377x2) ? c.f.mp_iot_smart_automation_new : c.f.mp_iot_smart_shortcut_name_detail));
        o2(Integer.valueOf(c.k.common_done));
        h2(bool);
        m2(new e0(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_name));
    }

    private void E3() {
        ((z) this.Y).f51589b.setVisibility(8);
        ((z) this.Y).f51590c.setVisibility(8);
        ((z) this.Y).f51591d.getEditText().setHint(c.f.mp_iot_m6_automation_add_new_task_name);
        ((z) this.Y).f51591d.setText(B3());
        ((z) this.Y).f51591d.getEditText().setSelection(B3().length());
        ((z) this.Y).f51591d.addTextChangedListener(new a());
        com.tplink.libtputility.platform.a.u(getActivity(), getDialog());
    }

    private boolean F3() {
        String text = ((z) this.Y).f51591d.getText();
        List<AutomationTaskBean> z10 = this.O2.z();
        if (z10 == null || z10.isEmpty()) {
            return true;
        }
        for (AutomationTaskBean next : z10) {
            if ((this.f42378y2.getTask_id() == null || !this.f42378y2.getTask_id().equals(next.getTask_id())) && next.getTask_name() != null && next.getTask_name().equals(text)) {
                TPSnackBar.t(getDialog(), getString(c.f.mp_iot_m6_shortcut_function_describe_input_error_exist_name), W0());
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3() {
        if (F3()) {
            this.O2.k0(((z) this.Y).f51591d.getText());
            if ("automation_mode_edit".equals(this.f42377x2)) {
                this.O2.f0();
                dismiss();
                return;
            }
            this.O2.o0("automation_mode_create");
            b.n(requireContext(), (Integer) null, (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(Boolean bool) {
        b.d();
        if (bool.booleanValue()) {
            dismiss();
        } else {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
        }
    }

    public static SmartAutomationNameFragment I3(AutomationTaskBean automationTaskBean, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("AutomationTaskBean", automationTaskBean);
        bundle.putString("automation_mode", str);
        SmartAutomationNameFragment smartAutomationNameFragment = new SmartAutomationNameFragment();
        smartAutomationNameFragment.setArguments(bundle);
        return smartAutomationNameFragment;
    }

    private void J3() {
        this.O2.A().j(this, new d0(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public z G2(@NonNull View view, @Nullable Bundle bundle) {
        return z.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        C3();
        D3();
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.O2 = (SmartAutomationViewModel) new w0(requireActivity()).a(SmartAutomationViewModel.class);
        E3();
        J3();
    }
}
