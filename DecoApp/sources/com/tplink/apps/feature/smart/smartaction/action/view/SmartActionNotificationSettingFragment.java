package com.tplink.apps.feature.smart.smartaction.action.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import b.b;
import com.tplink.apps.data.iot.client.model.iotdetail.NotificationActionDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.notification.NotificationFunction;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.text.TPTextField;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import p9.k0;
import p9.v;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class SmartActionNotificationSettingFragment extends h {
    private final g<Intent> P9 = P4();
    /* access modifiers changed from: private */
    public k0 S7;

    /* renamed from: sa  reason: collision with root package name */
    private c f42293sa;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 100) {
                tPTextField = SmartActionNotificationSettingFragment.this.S7.f51478f;
                str = SmartActionNotificationSettingFragment.this.getString(c.f.mp_iot_common_invalid_params_exceed_limit, 100);
            } else {
                tPTextField = SmartActionNotificationSettingFragment.this.S7.f51478f;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            SmartActionNotificationSettingFragment.this.N4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void N4() {
        h2(Boolean.valueOf(!this.S7.f51478f.getText().trim().isEmpty() && e7.c.o(getContext()) && this.S7.f51478f.getError() == null));
    }

    private void O4() {
        if (!e7.c.o(getContext())) {
            this.S7.f51475c.setVisibility(0);
            this.S7.f51474b.setOnClickListener(new a1(this));
        } else {
            this.S7.f51475c.setVisibility(8);
        }
        N4();
    }

    private g<Intent> P4() {
        return registerForActivityResult(new b.n(), new z0(this));
    }

    private void Q4(g<Intent> gVar) {
        if (this.E3.H()) {
            l3(((v) this.Y).getRoot());
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", getActivity().getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", getActivity().getApplicationInfo().uid);
        intent.putExtra("app_package", getActivity().getPackageName());
        intent.putExtra("app_uid", getActivity().getApplicationInfo().uid);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(View view) {
        if (this.f42293sa == null) {
            this.f42293sa = new sb.c();
        }
        if (!this.f42293sa.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNotificationSettingFragment", "lambda$bindView$0", new Object[]{view}))) {
            l3(((v) this.Y).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S4(View view) {
        if (this.f42293sa == null) {
            this.f42293sa = new sb.c();
        }
        if (!this.f42293sa.b(d.b("com/tplink/apps/feature/smart/smartaction/action/view/SmartActionNotificationSettingFragment", "lambda$checkNotificationSetting$3", new Object[]{view}))) {
            Q4(this.P9);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T4(ActivityResult activityResult) {
        O4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(List list) {
        if (list != null && !list.isEmpty()) {
            this.f42511w3.getActionBean().setIot_client_list(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V4(Boolean bool) {
        dismiss();
    }

    public static SmartActionNotificationSettingFragment W4(String str, String str2, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartActionBaseSettingFragment.E4, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartActionNotificationSettingFragment smartActionNotificationSettingFragment = new SmartActionNotificationSettingFragment();
        smartActionNotificationSettingFragment.setArguments(bundle);
        return smartActionNotificationSettingFragment;
    }

    private NotificationActionDetail X4() {
        NotificationActionDetail notificationActionDetail = new NotificationActionDetail();
        NotificationFunction notificationFunction = new NotificationFunction();
        notificationFunction.setCustom_info(this.S7.f51478f.getText());
        notificationActionDetail.setNotificationFunction(notificationFunction);
        return notificationActionDetail;
    }

    /* access modifiers changed from: protected */
    public void D4() {
        this.E3.r().j(getViewLifecycleOwner(), new c1(this));
        this.E3.u().j(getViewLifecycleOwner(), new d1(this));
    }

    /* access modifiers changed from: protected */
    public void M3(View view) {
        String custom_info;
        this.S7 = k0.a(view);
        Y3(true);
        X3();
        O4();
        this.S7.f51476d.setText(String.format(getString(c.f.mp_iot_smart_trigger_notification_allow_message_place_holder), new Object[]{e7.c.b(requireContext())}));
        this.S7.f51477e.setText(String.format(getString(c.f.mp_iot_smart_trigger_notification_second_tips_place_holder), new Object[]{e7.c.b(requireContext())}));
        this.S7.f51478f.addTextChangedListener(new a());
        if (this.S7.f51478f.getEditText() != null) {
            this.S7.f51478f.getEditText().setFocusableInTouchMode(true ^ this.E3.H());
        }
        if (this.E3.H()) {
            this.S7.f51478f.setOnClickListener(new b1(this));
        }
        Object detail = this.f42511w3.getActionBean().getDetail();
        if ((detail instanceof NotificationActionDetail) && (custom_info = ((NotificationActionDetail) detail).getCustom_info()) != null && custom_info.length() > 0) {
            if (custom_info.length() > 100) {
                custom_info = custom_info.substring(0, 100);
            }
            this.S7.f51478f.setText(custom_info);
            this.S7.f51478f.getEditText().setSelection(custom_info.length());
        }
    }

    /* access modifiers changed from: protected */
    public int P3() {
        return c.d.mp_iot_viewstub_smart_action_notification_setting;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartActionBaseSettingFragment.E4)) {
                this.O2 = getArguments().getString(SmartActionBaseSettingFragment.E4);
            }
            if (getArguments().containsKey(SmartActionBaseSettingFragment.M4)) {
                this.V2 = getArguments().getString(SmartActionBaseSettingFragment.M4);
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42511w3 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean S3() {
        this.f42511w3.getActionBean().setAction_name(getString(c.k.advanced_notifications));
        this.f42511w3.getActionBean().setDetail(X4());
        return this.f42511w3;
    }

    /* access modifiers changed from: protected */
    public boolean e4() {
        return false;
    }
}
