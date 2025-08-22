package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.common.MeshTmpDevice;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.gq;
import gk.ok;
import gk.pk;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MeshVlanSettingFragment extends BaseMvvmModalSheet<gq> {
    private static final String G5 = "qs_vlan_bean";
    private TextView E3 = null;
    /* access modifiers changed from: private */
    public pk E4;
    private ok M3;
    private v M4;
    private int O2 = -1;
    private sb.c S4;
    private List<EnumVLANMode> V1 = new ArrayList();
    private int V2 = -1;

    /* renamed from: b2  reason: collision with root package name */
    private QsVlanBean f77501b2 = null;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f77502i2;

    /* renamed from: v2  reason: collision with root package name */
    private EnumVLANMode f77503v2;

    /* renamed from: w2  reason: collision with root package name */
    private int f77504w2 = -1;

    /* renamed from: w3  reason: collision with root package name */
    private Boolean f77505w3 = null;

    /* renamed from: x2  reason: collision with root package name */
    private int f77506x2 = -1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f77507y2 = true;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77508a;

        a(TPTextField tPTextField) {
            this.f77508a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if ((!TextUtils.isEmpty(this.f77508a.getText()) ? MeshVlanSettingFragment.this.P3(this.f77508a.getText()) : -1) <= 4094) {
                tPTextField = this.f77508a;
                str = null;
            } else {
                tPTextField = this.f77508a;
                str = MeshVlanSettingFragment.this.getString(R.string.advanced_vlan_error_hint, 1, 4094);
            }
            tPTextField.setError((CharSequence) str);
            MeshVlanSettingFragment meshVlanSettingFragment = MeshVlanSettingFragment.this;
            meshVlanSettingFragment.h2(Boolean.valueOf(meshVlanSettingFragment.S3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77510a;

        b(TPTextField tPTextField) {
            this.f77510a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if ((!TextUtils.isEmpty(this.f77510a.getText()) ? MeshVlanSettingFragment.this.P3(this.f77510a.getText()) : -1) <= 7) {
                tPTextField = this.f77510a;
                str = null;
            } else {
                tPTextField = this.f77510a;
                str = MeshVlanSettingFragment.this.getString(R.string.advanced_vlan_priority_error_hint, 0, 7);
            }
            tPTextField.setError((CharSequence) str);
            MeshVlanSettingFragment meshVlanSettingFragment = MeshVlanSettingFragment.this;
            meshVlanSettingFragment.h2(Boolean.valueOf(meshVlanSettingFragment.S3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77512a;

        c(TPTextField tPTextField) {
            this.f77512a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            if ((!TextUtils.isEmpty(this.f77512a.getText()) ? MeshVlanSettingFragment.this.P3(this.f77512a.getText()) : -1) <= 4094) {
                this.f77512a.setError((CharSequence) null);
            } else {
                this.f77512a.setError((CharSequence) MeshVlanSettingFragment.this.getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094));
            }
            if ((TextUtils.isEmpty(this.f77512a.getText()) && TextUtils.isEmpty(MeshVlanSettingFragment.this.E4.f84476f.getText())) || (!TextUtils.isEmpty(this.f77512a.getText()) && !TextUtils.isEmpty(MeshVlanSettingFragment.this.E4.f84476f.getText()))) {
                this.f77512a.setError((CharSequence) null);
                MeshVlanSettingFragment.this.E4.f84476f.setError((CharSequence) null);
            }
            MeshVlanSettingFragment meshVlanSettingFragment = MeshVlanSettingFragment.this;
            meshVlanSettingFragment.h2(Boolean.valueOf(meshVlanSettingFragment.S3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77514a;

        d(TPTextField tPTextField) {
            this.f77514a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            if ((!TextUtils.isEmpty(this.f77514a.getText()) ? MeshVlanSettingFragment.this.P3(this.f77514a.getText()) : -1) <= 7) {
                this.f77514a.setError((CharSequence) null);
            } else {
                this.f77514a.setError((CharSequence) MeshVlanSettingFragment.this.getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
            }
            if ((TextUtils.isEmpty(this.f77514a.getText()) && TextUtils.isEmpty(MeshVlanSettingFragment.this.E4.f84474d.getText())) || (!TextUtils.isEmpty(this.f77514a.getText()) && !TextUtils.isEmpty(MeshVlanSettingFragment.this.E4.f84474d.getText()))) {
                this.f77514a.setError((CharSequence) null);
                MeshVlanSettingFragment.this.E4.f84474d.setError((CharSequence) null);
            }
            MeshVlanSettingFragment meshVlanSettingFragment = MeshVlanSettingFragment.this;
            meshVlanSettingFragment.h2(Boolean.valueOf(meshVlanSettingFragment.S3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean A4() {
        QsVlanBean qsVlanBean = this.f77501b2;
        if (qsVlanBean == null) {
            qsVlanBean = new QsVlanBean();
        }
        if (!this.M4.j0()) {
            return this.M4.i0() ? !i4(qsVlanBean.getId()).equals(this.M3.f84216b.getText()) || !i4(qsVlanBean.getPriority()).equals(this.M3.f84217c.getText()) : !i4(qsVlanBean.getId()).equals(this.M3.f84216b.getText());
        }
        if (this.E4.f84484n.getVisibility() == 0) {
            TextView textView = this.E3;
            if ((textView == null || textView.getTag() == null) ? false : true) {
                return true;
            }
        }
        return !i4(qsVlanBean.getId()).equals(this.E4.f84480j.getText()) || !i4(qsVlanBean.getPriority()).equals(this.E4.f84486p.getText()) || !i4(qsVlanBean.getIptvId()).equals(this.E4.f84474d.getText()) || !i4(qsVlanBean.getIptvPriority()).equals(this.E4.f84476f.getText());
    }

    private boolean B4(int i10) {
        return i10 >= 1 && i10 <= 4094;
    }

    private boolean C4(int i10) {
        return i10 >= 0 && i10 <= 7;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            R3(tPTextField, this.E4.f84476f, true);
            h2(Boolean.valueOf(S3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            R3(this.E4.f84474d, tPTextField, false);
            h2(Boolean.valueOf(S3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            if (this.M4.i0()) {
                T3(tPTextField);
            } else {
                Y3();
            }
            h2(Boolean.valueOf(S3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            U3(tPTextField);
            h2(Boolean.valueOf(S3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H4(TPModalBottomSheet tPModalBottomSheet) {
        if (X3()) {
            this.M4.D0(c4());
            dismiss();
            return;
        }
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshVlanSettingFragment", "lambda$initVLanViewV3$3", new Object[]{view}))) {
            X4(this.E4.f84481k.getContent());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshVlanSettingFragment", "lambda$initVLanViewV3$4", new Object[]{view}))) {
            X4(this.E4.f84482l.getContent());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshVlanSettingFragment", "lambda$initVLanViewV3$5", new Object[]{view}))) {
            X4(this.E4.f84483m.getContent());
        }
    }

    private void L3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new c(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new x1(this, tPTextField));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L4(CompoundButton compoundButton, boolean z10, boolean z11) {
        QsVlanBean qsVlanBean;
        boolean z12 = false;
        ((gq) this.Y).f82217c.setVisibility(z10 ? 0 : 8);
        this.f77502i2 = z10;
        a5();
        if (!z10 ? !((qsVlanBean = this.f77501b2) == null || (!qsVlanBean.isEnable() && !this.f77501b2.isIptvEnable())) : !(!X3() || !S3())) {
            z12 = true;
        }
        h2(Boolean.valueOf(z12));
    }

    private void M3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new d(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new z1(this, tPTextField));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/MeshVlanSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            j4();
        }
    }

    private void N3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new a(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new c2(this, tPTextField));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N4(List list, DevicePortItem devicePortItem) {
        TextView content;
        TPTwoLineItemView tPTwoLineItemView;
        if (devicePortItem != null && devicePortItem.isEmpty()) {
            devicePortItem.setPort((IPTVPortBean.Port) null);
        }
        TextView textView = this.E3;
        if (textView != null) {
            textView.setTag(devicePortItem);
        }
        boolean z10 = devicePortItem != null && !devicePortItem.isEmpty() && z4(list);
        b5(this.E4.f84481k.getContent(), (DevicePortItem) this.E4.f84481k.getContent().getTag(), z10);
        if (this.M4.u() != null) {
            if (this.M4.u().intValue() >= 3) {
                b5(this.E4.f84482l.getContent(), (DevicePortItem) this.E4.f84482l.getContent().getTag(), z10);
                content = this.E4.f84483m.getContent();
                tPTwoLineItemView = this.E4.f84483m;
            } else if (this.M4.u().intValue() == 2) {
                content = this.E4.f84482l.getContent();
                tPTwoLineItemView = this.E4.f84482l;
            }
            b5(content, (DevicePortItem) tPTwoLineItemView.getContent().getTag(), z10);
        }
        h2(Boolean.valueOf(S3()));
    }

    private void O3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new b(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new b2(this, tPTextField));
    }

    @NonNull
    public static MeshVlanSettingFragment O4(QsVlanBean qsVlanBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(G5, qsVlanBean);
        MeshVlanSettingFragment meshVlanSettingFragment = new MeshVlanSettingFragment();
        meshVlanSettingFragment.setArguments(bundle);
        return meshVlanSettingFragment;
    }

    /* access modifiers changed from: private */
    public int P3(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    private void P4() {
        EnumVLANMode enumVLANMode;
        boolean isEnable = this.f77501b2.isEnable();
        boolean isIptvEnable = this.f77501b2.isIptvEnable();
        boolean z10 = isEnable || isIptvEnable;
        this.f77502i2 = z10;
        if (z10) {
            if (isEnable) {
                this.f77503v2 = this.M4.s0(this.f77501b2.getIspName());
                this.f77504w2 = this.f77501b2.getId().intValue();
                if (this.f77501b2.getPriority() != null) {
                    this.f77506x2 = this.f77501b2.getPriority().intValue();
                }
                this.f77507y2 = this.f77501b2.isVlanTag().booleanValue();
            } else {
                this.f77503v2 = "bridge".equals(this.f77501b2.getIptvMode()) ? EnumVLANMode.BRIDGE : this.M4.r0(this.f77501b2.getIptvIspName());
            }
            if (isIptvEnable) {
                if (this.f77501b2.getIptvId() != null) {
                    this.O2 = this.f77501b2.getIptvId().intValue();
                }
                if (this.f77501b2.getIptvPriority() != null) {
                    this.V2 = this.f77501b2.getIptvPriority().intValue();
                }
                this.f77505w3 = this.f77501b2.getIptvTag();
            }
            if (!this.M4.Y()) {
                return;
            }
            if (((w4(this.O2) && C4(this.V2)) || (enumVLANMode = this.f77503v2) == EnumVLANMode.BRIDGE || enumVLANMode == EnumVLANMode.CUSTOM) && this.f77501b2.getIptvPort() != null && this.f77501b2.getIptvPort().getPorts() != null) {
                List<IPTVPortBean.Port> ports = this.f77501b2.getIptvPort().getPorts();
                if (!ports.isEmpty() && ports.get(0) != null) {
                    b5(this.E4.f84481k.getContent(), R4(ports.get(0)), false);
                }
                if (ports.size() >= 2 && ports.get(1) != null) {
                    b5(this.E4.f84482l.getContent(), R4(ports.get(1)), false);
                }
                if (ports.size() >= 3 && ports.get(2) != null) {
                    b5(this.E4.f84483m.getContent(), R4(ports.get(2)), false);
                }
            }
        }
    }

    private void Q4(boolean z10, boolean z11, QsVlanBean qsVlanBean) {
        if (z10) {
            qsVlanBean.setIptvIspName(this.f77503v2.getIptvIspName());
            if (!z11) {
                qsVlanBean.setIptvId(Integer.valueOf(this.f77503v2.getIptvVlanId()));
                qsVlanBean.setIptvPriority(Integer.valueOf(this.f77503v2.getIptvVlanPriority()));
            }
            qsVlanBean.setIptvTag(this.M4.g0() ? Boolean.valueOf(this.E4.f84478h.I()) : null);
            if (this.M4.Y()) {
                qsVlanBean.setIptvPort(a4());
            }
        }
    }

    private void R3(TPTextField tPTextField, TPTextField tPTextField2, boolean z10) {
        if (z10) {
            tPTextField.setError((CharSequence) null);
        } else {
            tPTextField2.setError((CharSequence) null);
        }
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            String text2 = tPTextField2.getText();
            if (z10) {
                if (TextUtils.isEmpty(text) && !TextUtils.isEmpty(text2)) {
                    tPTextField.setError((CharSequence) getString(R.string.advanced_iptv_id_required_tip));
                } else if ((!TextUtils.isEmpty(text) || !TextUtils.isEmpty(text2)) && (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2))) {
                    int P3 = P3(text);
                    if (w4(P3)) {
                        this.f77504w2 = P3;
                        return;
                    }
                    tPTextField.setError((CharSequence) getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094));
                } else {
                    tPTextField2.setError((CharSequence) null);
                }
            } else if (TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text)) {
                tPTextField2.setError((CharSequence) getString(R.string.advanced_iptv_priority_required_tip));
            } else if ((!TextUtils.isEmpty(text) || !TextUtils.isEmpty(text2)) && (TextUtils.isEmpty(text) || TextUtils.isEmpty(text2))) {
                int P32 = P3(text2);
                if (C4(P32)) {
                    this.f77506x2 = P32;
                    return;
                }
                tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
            } else {
                tPTextField.setError((CharSequence) null);
            }
        }
    }

    private DevicePortItem R4(IPTVPortBean.Port port) {
        if (port == null) {
            return null;
        }
        DevicePortItem devicePortItem = new DevicePortItem();
        devicePortItem.setPort(port);
        devicePortItem.setDevice(new GenericDevice((TDPGenericDevice) null, new MeshTmpDevice("", this.M4.m())));
        return devicePortItem;
    }

    /* access modifiers changed from: private */
    public boolean S3() {
        EnumVLANMode enumVLANMode = this.f77503v2;
        if (enumVLANMode == null) {
            return false;
        }
        if (enumVLANMode == EnumVLANMode.CUSTOM) {
            return !x4() && y4() && A4();
        }
        return true;
    }

    private void S4() {
        this.M4.I().j(getViewLifecycleOwner(), new a2(this));
    }

    private void T3(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (!TextUtils.isEmpty(text)) {
                int P3 = P3(text);
                if (B4(P3)) {
                    this.f77504w2 = P3;
                    return;
                }
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
            }
        }
    }

    private void T4(DevicePortItem devicePortItem) {
        MeshIPTVPortMainDeviceFragment meshIPTVPortMainDeviceFragment = new MeshIPTVPortMainDeviceFragment();
        List<DevicePortItem> Z3 = Z3(devicePortItem);
        meshIPTVPortMainDeviceFragment.w3(b4(Z3));
        meshIPTVPortMainDeviceFragment.x3(devicePortItem);
        meshIPTVPortMainDeviceFragment.y3(new h2(this, Z3));
        meshIPTVPortMainDeviceFragment.show(getChildFragmentManager(), MeshIPTVPortMainDeviceFragment.class.getName());
    }

    private void U3(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (!TextUtils.isEmpty(text)) {
                int P3 = P3(text);
                if (C4(P3)) {
                    this.f77506x2 = P3;
                    return;
                }
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
            }
        }
    }

    private void U4() {
        TPTwoLineItemView tPTwoLineItemView;
        String vlanIspName;
        if (EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE.equals(this.f77503v2)) {
            tPTwoLineItemView = ((gq) this.Y).f82221g;
            vlanIspName = "New Zealand UFB";
        } else if (EnumVLANMode.MALAYSIA_CELCOM.equals(this.f77503v2)) {
            tPTwoLineItemView = ((gq) this.Y).f82221g;
            vlanIspName = "Malaysia-CELCOM EAST(HOME)";
        } else if (EnumVLANMode.MALAYSIA_TM_UNIFI.equals(this.f77503v2)) {
            tPTwoLineItemView = ((gq) this.Y).f82221g;
            vlanIspName = "Malaysia-Unifi";
        } else {
            tPTwoLineItemView = ((gq) this.Y).f82221g;
            vlanIspName = this.f77503v2.getVlanIspName();
        }
        tPTwoLineItemView.setContentText(vlanIspName);
        this.E4.f84488r.setActionChecked(this.f77507y2);
        int i10 = 8;
        this.E4.f84488r.setVisibility(8);
        this.E4.f84480j.setEnabled(false);
        this.E4.f84486p.setEnabled(false);
        Y4(this.E4.f84480j, false);
        Z4(this.E4.f84486p, false);
        TPSingleLineItemView tPSingleLineItemView = this.E4.f84478h;
        Boolean bool = this.f77505w3;
        tPSingleLineItemView.setActionChecked(bool == null || bool.booleanValue());
        this.E4.f84478h.setVisibility(8);
        this.E4.f84474d.setEnabled(false);
        this.E4.f84476f.setEnabled(false);
        V4(this.E4.f84474d, false);
        Z4(this.E4.f84476f, false);
        String str = "";
        this.E4.f84480j.setText(this.f77503v2.getVlanId() >= 0 ? String.valueOf(this.f77503v2.getVlanId()) : str);
        this.E4.f84480j.setVisibility(this.f77503v2.getVlanId() >= 0 ? 0 : 8);
        this.E4.f84486p.setText(this.f77503v2.getVlanPriority() >= 0 ? String.valueOf(this.f77503v2.getVlanPriority()) : str);
        this.E4.f84486p.setVisibility(this.f77503v2.getVlanPriority() >= 0 ? 0 : 8);
        this.E4.f84474d.setText(this.f77503v2.getIptvVlanId() >= 0 ? String.valueOf(this.f77503v2.getIptvVlanId()) : str);
        this.E4.f84474d.setVisibility(this.f77503v2.getIptvVlanId() >= 0 ? 0 : 8);
        TPTextField tPTextField = this.E4.f84476f;
        if (this.f77503v2.getIptvVlanPriority() >= 0) {
            str = String.valueOf(this.f77503v2.getIptvVlanPriority());
        }
        tPTextField.setText(str);
        TPTextField tPTextField2 = this.E4.f84476f;
        if (this.f77503v2.getIptvVlanPriority() >= 0) {
            i10 = 0;
        }
        tPTextField2.setVisibility(i10);
        a5();
    }

    private boolean V3(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        tPTextField.setError((CharSequence) null);
        tPTextField2.setError((CharSequence) null);
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (TextUtils.isEmpty(text)) {
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
                return false;
            }
            int P3 = P3(text);
            if (B4(P3)) {
                this.f77504w2 = P3;
                String text2 = tPTextField2.getText();
                if (TextUtils.isEmpty(text2)) {
                    tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
                    return false;
                }
                int P32 = P3(text2);
                if (C4(P32)) {
                    this.f77506x2 = P32;
                } else {
                    tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
                    return false;
                }
            } else {
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
                return false;
            }
        }
        return true;
    }

    private void V4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "2-4094" : "");
        }
    }

    private boolean W3(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4) {
        Integer num = null;
        tPTextField.setError((CharSequence) null);
        tPTextField2.setError((CharSequence) null);
        tPTextField3.setError((CharSequence) null);
        tPTextField4.setError((CharSequence) null);
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            Integer valueOf = !TextUtils.isEmpty(text) ? Integer.valueOf(P3(text)) : null;
            String text2 = tPTextField2.getText();
            Integer valueOf2 = !TextUtils.isEmpty(text2) ? Integer.valueOf(P3(text2)) : null;
            String text3 = tPTextField3.getText();
            Integer valueOf3 = !TextUtils.isEmpty(text3) ? Integer.valueOf(P3(text3)) : null;
            String text4 = tPTextField4.getText();
            if (!TextUtils.isEmpty(text4)) {
                num = Integer.valueOf(P3(text4));
            }
            if (valueOf3 != null) {
                if (w4(valueOf3.intValue())) {
                    this.O2 = valueOf3.intValue();
                } else {
                    tPTextField3.setError((CharSequence) getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094));
                    return false;
                }
            }
            if (num != null) {
                if (C4(num.intValue())) {
                    this.V2 = num.intValue();
                } else {
                    tPTextField4.setError((CharSequence) getString(R.string.advanced_iptv_vlan_priority_error_hint, 0, 7));
                    return false;
                }
            }
            if (valueOf != null) {
                if (B4(valueOf.intValue())) {
                    this.f77504w2 = valueOf.intValue();
                } else {
                    tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
                    return false;
                }
            }
            if (valueOf2 != null) {
                if (C4(valueOf2.intValue())) {
                    this.f77506x2 = valueOf2.intValue();
                } else {
                    tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
                    return false;
                }
            }
            if (valueOf3 != null && valueOf3.equals(valueOf)) {
                nk.b.B(getDialog(), getString(R.string.advanced_vlan_id_conflict_with_iptv_id_tip), W0() != null ? W0().getMeasuredHeight() : 0);
                return false;
            } else if (valueOf3 != null && num == null) {
                tPTextField4.setError((CharSequence) getString(R.string.advanced_iptv_priority_required_tip));
                return false;
            } else if (valueOf3 == null && num != null) {
                tPTextField3.setError((CharSequence) getString(R.string.advanced_iptv_id_required_tip));
                return false;
            } else if (valueOf2 == null) {
                tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_required_tip));
                return false;
            } else if (valueOf == null) {
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_id_required_tip));
                return false;
            } else if (this.M4.g0() && !this.E4.f84488r.I() && !this.E4.f84478h.I()) {
                nk.b.B(getDialog(), getString(R.string.advanced_vlan_tag_at_least_tip), W0() != null ? W0().getMeasuredHeight() : 0);
                return false;
            }
        }
        return true;
    }

    private void W4(int i10) {
        View view;
        if (i10 == 0) {
            view = this.E4.f84484n;
        } else {
            this.E4.f84484n.setVisibility(0);
            this.E4.f84481k.setVisibility(0);
            if (i10 >= 3) {
                this.E4.f84481k.K(true);
                this.E4.f84482l.setVisibility(0);
                this.E4.f84482l.K(true);
                this.E4.f84483m.setVisibility(0);
                return;
            }
            if (i10 == 2) {
                this.E4.f84481k.K(true);
                this.E4.f84482l.setVisibility(0);
            } else if (i10 == 1) {
                this.E4.f84481k.K(false);
                this.E4.f84482l.setVisibility(8);
            } else {
                return;
            }
            this.E4.f84482l.K(false);
            view = this.E4.f84483m;
        }
        view.setVisibility(8);
    }

    private boolean X3() {
        if (this.M4.j0()) {
            pk pkVar = this.E4;
            return W3(pkVar.f84480j, pkVar.f84486p, pkVar.f84474d, pkVar.f84476f);
        } else if (!this.M4.i0()) {
            return Y3();
        } else {
            ok okVar = this.M3;
            return V3(okVar.f84216b, okVar.f84217c);
        }
    }

    private void X4(@NonNull TextView textView) {
        this.E3 = textView;
        T4(textView.getTag() instanceof DevicePortItem ? (DevicePortItem) textView.getTag() : null);
    }

    private boolean Y3() {
        int i10;
        TPTextField tPTextField;
        String string;
        this.M3.f84216b.setError((CharSequence) null);
        if (this.f77502i2 && this.f77503v2 == EnumVLANMode.CUSTOM) {
            String text = this.M3.f84216b.getText();
            if (TextUtils.isEmpty(text)) {
                tPTextField = this.M3.f84216b;
                string = getString(R.string.advanced_vlan_error_hint, 1, 4094);
            } else {
                try {
                    i10 = Integer.parseInt(text);
                } catch (NumberFormatException unused) {
                    i10 = 0;
                }
                if (B4(i10)) {
                    this.f77504w2 = i10;
                } else {
                    tPTextField = this.M3.f84216b;
                    string = getString(R.string.advanced_vlan_error_hint, 1, 4094);
                }
            }
            tPTextField.setError((CharSequence) string);
            return false;
        }
        return true;
    }

    private void Y4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "1-4094" : "");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        if (r1 != r4) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008c, code lost:
        if (r1 != r4) goto L_0x008e;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> Z3(com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r4) {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            gk.pk r1 = r3.E4
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84481k
            android.widget.TextView r1 = r1.getContent()
            java.lang.Object r1 = r1.getTag()
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r1 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r1
            if (r1 == 0) goto L_0x0020
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0020
            if (r1 == r4) goto L_0x0020
            r0.add(r1)
        L_0x0020:
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r3.M4
            java.lang.Integer r1 = r1.u()
            if (r1 == 0) goto L_0x0091
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r3.M4
            java.lang.Integer r1 = r1.u()
            int r1 = r1.intValue()
            r2 = 3
            if (r1 < r2) goto L_0x0069
            gk.pk r1 = r3.E4
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84482l
            android.widget.TextView r1 = r1.getContent()
            java.lang.Object r1 = r1.getTag()
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r1 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r1
            if (r1 == 0) goto L_0x0050
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0050
            if (r1 == r4) goto L_0x0050
            r0.add(r1)
        L_0x0050:
            gk.pk r1 = r3.E4
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84483m
            android.widget.TextView r1 = r1.getContent()
            java.lang.Object r1 = r1.getTag()
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r1 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r1
            if (r1 == 0) goto L_0x0091
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0091
            if (r1 == r4) goto L_0x0091
            goto L_0x008e
        L_0x0069:
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r3.M4
            java.lang.Integer r1 = r1.u()
            int r1 = r1.intValue()
            r2 = 2
            if (r1 != r2) goto L_0x0091
            gk.pk r1 = r3.E4
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f84482l
            android.widget.TextView r1 = r1.getContent()
            java.lang.Object r1 = r1.getTag()
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r1 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r1
            if (r1 == 0) goto L_0x0091
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0091
            if (r1 == r4) goto L_0x0091
        L_0x008e:
            r0.add(r1)
        L_0x0091:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshVlanSettingFragment.Z3(com.tplink.tpm5.component.more.vlan.bean.DevicePortItem):java.util.List");
    }

    private void Z4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "0-7" : "");
        }
    }

    @NonNull
    private IPTVPortBean a4() {
        IPTVPortBean iPTVPortBean = new IPTVPortBean();
        iPTVPortBean.setPortMode(IPTVPortBean.PortMode.WAN);
        iPTVPortBean.setPorts(g4());
        return iPTVPortBean;
    }

    private void a5() {
        if (this.M4.j0()) {
            if (this.E4.f84480j.getVisibility() == 0 || this.E4.f84486p.getVisibility() == 0 || this.E4.f84488r.getVisibility() == 0) {
                this.E4.f84487q.setVisibility(0);
            } else {
                this.E4.f84487q.setVisibility(8);
            }
            if (this.E4.f84474d.getVisibility() == 0 || this.E4.f84476f.getVisibility() == 0 || this.E4.f84478h.getVisibility() == 0) {
                this.E4.f84477g.setVisibility(0);
            } else {
                this.E4.f84477g.setVisibility(8);
            }
            if (!this.f77502i2) {
                this.E4.f84487q.setVisibility(8);
                this.E4.f84477g.setVisibility(8);
            }
        }
    }

    @NonNull
    private DevicePortItem b4(List<DevicePortItem> list) {
        DevicePortItem devicePortItem = new DevicePortItem();
        ArrayList arrayList = new ArrayList();
        if (!(this.M4.B() == null || this.M4.R() == null)) {
            for (int i10 = 0; i10 < this.M4.B().intValue(); i10++) {
                if (i10 != this.M4.R().intValue()) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
        }
        for (DevicePortItem next : list) {
            if (next.getPort() != null) {
                arrayList.remove(Integer.valueOf(next.getPort().getPortId()));
            }
        }
        devicePortItem.setDevice(new GenericDevice((TDPGenericDevice) null, new MeshTmpDevice("", this.M4.m())));
        devicePortItem.setPortIds(arrayList);
        return devicePortItem;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0049, code lost:
        if (r7 != false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0061, code lost:
        if (r7 != false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0074, code lost:
        if (r7 != false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b5(android.widget.TextView r5, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r6, boolean r7) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r6 == 0) goto L_0x002a
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto L_0x002a
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            android.content.Context r3 = r4.getContext()
            java.lang.String r3 = r6.getDeviceMultiPortString(r3)
            r2[r1] = r3
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r3 = r4.M4
            java.lang.String r3 = r3.z()
            r2[r0] = r3
            r3 = 2131958776(0x7f131bf8, float:1.9554174E38)
            java.lang.String r2 = r4.getString(r3, r2)
            r5.setText(r2)
            goto L_0x0036
        L_0x002a:
            if (r7 == 0) goto L_0x0030
            r2 = 2131958797(0x7f131c0d, float:1.9554216E38)
            goto L_0x0033
        L_0x0030:
            r2 = 2131958784(0x7f131c00, float:1.955419E38)
        L_0x0033:
            r5.setText(r2)
        L_0x0036:
            r5.setTag(r6)
            gk.pk r2 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f84481k
            android.widget.TextView r2 = r2.getContent()
            if (r5 != r2) goto L_0x0051
            gk.pk r5 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f84481k
            if (r6 != 0) goto L_0x004d
            if (r7 != 0) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r0 = r1
        L_0x004d:
            r5.setEnabled(r0)
            goto L_0x0077
        L_0x0051:
            gk.pk r2 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f84482l
            android.widget.TextView r2 = r2.getContent()
            if (r5 != r2) goto L_0x0064
            gk.pk r5 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f84482l
            if (r6 != 0) goto L_0x004d
            if (r7 != 0) goto L_0x004c
            goto L_0x004d
        L_0x0064:
            gk.pk r2 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f84483m
            android.widget.TextView r2 = r2.getContent()
            if (r5 != r2) goto L_0x0077
            gk.pk r5 = r4.E4
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f84483m
            if (r6 != 0) goto L_0x004d
            if (r7 != 0) goto L_0x004c
            goto L_0x004d
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshVlanSettingFragment.b5(android.widget.TextView, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem, boolean):void");
    }

    private QsVlanBean c4() {
        return this.M4.j0() ? f4() : this.M4.i0() ? e4() : d4();
    }

    @NonNull
    private QsVlanBean d4() {
        QsVlanBean qsVlanBean = new QsVlanBean();
        if (!this.f77502i2 || this.f77503v2 == null) {
            qsVlanBean.setEnable(false);
        } else {
            qsVlanBean.setEnable(true);
            qsVlanBean.setIspName(this.f77503v2.getVlanIspName());
            qsVlanBean.setId(Integer.valueOf(this.f77504w2));
        }
        return qsVlanBean;
    }

    @NonNull
    private QsVlanBean e4() {
        Boolean bool;
        QsVlanBean qsVlanBean = new QsVlanBean();
        if (!this.f77502i2 || this.f77503v2 == null) {
            qsVlanBean.setEnable(false);
        } else {
            qsVlanBean.setEnable(true);
            qsVlanBean.setIspName(this.f77503v2.getVlanIspName());
            qsVlanBean.setId(Integer.valueOf(this.f77504w2));
            if (this.f77503v2 == EnumVLANMode.CUSTOM) {
                int i10 = this.f77506x2;
                if (i10 >= 0) {
                    qsVlanBean.setPriority(Integer.valueOf(i10));
                }
                bool = Boolean.valueOf(this.M3.f84219e.I());
            } else {
                qsVlanBean.setPriority(0);
                bool = Boolean.TRUE;
            }
            qsVlanBean.setVlanTag(bool);
        }
        return qsVlanBean;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00df, code lost:
        if (r7.M4.Y() != false) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0025, code lost:
        if (r7.M4.Y() != false) goto L_0x0027;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean f4() {
        /*
            r7 = this;
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r0 = new com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean
            r0.<init>()
            boolean r1 = r7.f77502i2
            r2 = 0
            if (r1 == 0) goto L_0x0142
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r7.f77503v2
            if (r1 == 0) goto L_0x0142
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r3 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.BRIDGE
            java.lang.String r4 = "bridge"
            if (r1 != r3) goto L_0x0030
            r0.setEnable(r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setIptvEnable(r1)
            r0.setIptvMode(r4)
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r7.M4
            boolean r1 = r1.Y()
            if (r1 == 0) goto L_0x014a
        L_0x0027:
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r1 = r7.a4()
            r0.setIptvPort(r1)
            goto L_0x014a
        L_0x0030:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r3 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            java.lang.String r5 = "normal"
            r6 = 1
            if (r1 != r3) goto L_0x00e3
            int r1 = r7.f77504w2
            r3 = -1
            if (r1 == r3) goto L_0x0042
            int r1 = r7.f77506x2
            if (r1 == r3) goto L_0x0042
            r1 = r6
            goto L_0x0043
        L_0x0042:
            r1 = r2
        L_0x0043:
            r0.setEnable(r1)
            boolean r1 = r0.isEnable()
            r4 = 0
            if (r1 == 0) goto L_0x0054
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r7.f77503v2
            java.lang.String r1 = r1.getVlanIspName()
            goto L_0x0055
        L_0x0054:
            r1 = r4
        L_0x0055:
            r0.setIspName(r1)
            int r1 = r7.f77504w2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setId(r1)
            int r1 = r7.f77506x2
            if (r1 < 0) goto L_0x006c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setPriority(r1)
        L_0x006c:
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r7.M4
            boolean r1 = r1.f0()
            if (r1 == 0) goto L_0x0081
            gk.pk r1 = r7.E4
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f84488r
            boolean r1 = r1.I()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L_0x0083
        L_0x0081:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L_0x0083:
            r0.setVlanTag(r1)
            r0.setIptvMode(r5)
            int r1 = r7.O2
            if (r1 == r3) goto L_0x0092
            int r1 = r7.V2
            if (r1 == r3) goto L_0x0092
            r2 = r6
        L_0x0092:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.setIptvEnable(r1)
            java.lang.Boolean r1 = r0.getIptvEnable()
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00bf
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r7.f77503v2
            java.lang.String r1 = r1.getIptvIspName()
            r0.setIptvIspName(r1)
            int r1 = r7.O2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setIptvId(r1)
            int r1 = r7.V2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setIptvPriority(r1)
            goto L_0x00c2
        L_0x00bf:
            r0.setIptvIspName(r4)
        L_0x00c2:
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r7.M4
            boolean r1 = r1.g0()
            if (r1 == 0) goto L_0x00d6
            gk.pk r1 = r7.E4
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f84478h
            boolean r1 = r1.I()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
        L_0x00d6:
            r0.setIptvTag(r4)
            com.tplink.tpm5.component.quicksetup.viewmodel.ap.v r1 = r7.M4
            boolean r1 = r1.Y()
            if (r1 == 0) goto L_0x014a
            goto L_0x0027
        L_0x00e3:
            r0.setEnable(r6)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r7.f77503v2
            java.lang.String r1 = r1.getVlanIspName()
            r0.setIspName(r1)
            int r1 = r7.f77504w2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setId(r1)
            int r1 = r7.f77506x2
            if (r1 < 0) goto L_0x0103
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setPriority(r1)
        L_0x0103:
            gk.pk r1 = r7.E4
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f84488r
            boolean r1 = r1.I()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setVlanTag(r1)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r7.f77503v2
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r3 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.PHILIPPINES_PLDT
            if (r1 != r3) goto L_0x011a
            r1 = r6
            goto L_0x011b
        L_0x011a:
            r1 = r2
        L_0x011b:
            if (r1 == 0) goto L_0x0121
            r0.setIptvMode(r4)
            goto L_0x0124
        L_0x0121:
            r0.setIptvMode(r5)
        L_0x0124:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r3 = r7.f77503v2
            int r3 = r3.getIptvVlanId()
            if (r3 < 0) goto L_0x0134
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r3 = r7.f77503v2
            int r3 = r3.getIptvVlanPriority()
            if (r3 >= 0) goto L_0x0136
        L_0x0134:
            if (r1 == 0) goto L_0x0137
        L_0x0136:
            r2 = r6
        L_0x0137:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            r0.setIptvEnable(r3)
            r7.Q4(r2, r1, r0)
            goto L_0x014a
        L_0x0142:
            r0.setEnable(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setIptvEnable(r1)
        L_0x014a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshVlanSettingFragment.f4():com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean");
    }

    @Nullable
    private List<IPTVPortBean.Port> g4() {
        ArrayList arrayList = new ArrayList();
        IPTVPortBean.Port h42 = h4((DevicePortItem) this.E4.f84481k.getContent().getTag(), 0);
        if (h42 != null) {
            arrayList.add(h42);
        }
        IPTVPortBean.Port h43 = h4((DevicePortItem) this.E4.f84482l.getContent().getTag(), 1);
        if (h43 != null) {
            arrayList.add(h43);
        }
        IPTVPortBean.Port h44 = h4((DevicePortItem) this.E4.f84483m.getContent().getTag(), 2);
        if (h44 != null) {
            arrayList.add(h44);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private IPTVPortBean.Port h4(DevicePortItem devicePortItem, int i10) {
        if (devicePortItem == null || devicePortItem.getPort() == null) {
            return null;
        }
        IPTVPortBean.Port port = devicePortItem.getPort();
        port.setIndex(i10);
        return port;
    }

    @NonNull
    private String i4(Integer num) {
        return num == null ? "" : String.valueOf(num);
    }

    private void j4() {
        String str;
        int i10;
        List<EnumVLANMode> list = this.V1;
        if (list != null && !list.isEmpty()) {
            EnumVLANMode enumVLANMode = this.f77503v2;
            if (enumVLANMode == EnumVLANMode.BRIDGE) {
                i10 = R.string.advanced_bridge_ipv6;
            } else {
                if (enumVLANMode == EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE) {
                    str = "New Zealand UFB";
                } else if (enumVLANMode == EnumVLANMode.MALAYSIA_CELCOM) {
                    str = "Malaysia-CELCOM EAST(HOME)";
                } else if (enumVLANMode == EnumVLANMode.MALAYSIA_TM_UNIFI) {
                    str = "Malaysia-Unifi";
                } else if (enumVLANMode == EnumVLANMode.CUSTOM) {
                    i10 = R.string.location_custom;
                } else {
                    str = enumVLANMode == null ? null : enumVLANMode.getVlanIspName();
                }
                MeshVlanModeSelectFragment.z3(str).show(getParentFragmentManager(), MeshVlanModeSelectFragment.class.getName());
            }
            str = getString(i10);
            MeshVlanModeSelectFragment.z3(str).show(getParentFragmentManager(), MeshVlanModeSelectFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public void k4(int i10) {
        this.f77503v2 = this.V1.get(i10);
        if (this.M4.j0()) {
            this.f77504w2 = this.f77503v2.getVlanId();
            this.f77506x2 = this.f77503v2.getVlanPriority();
            this.O2 = this.f77503v2.getIptvVlanId();
            this.V2 = this.f77503v2.getIptvVlanPriority();
            r4();
        } else if (this.M4.i0()) {
            this.f77504w2 = this.f77503v2.getVlanId();
            this.f77506x2 = this.f77503v2.getVlanPriority();
            q4();
        } else if (this.M4.h0()) {
            this.f77504w2 = this.f77503v2.getVlanId();
            p4();
        }
        h2(Boolean.valueOf(S3()));
    }

    private void l4() {
        if (getArguments() != null) {
            this.f77501b2 = (QsVlanBean) getArguments().getSerializable(G5);
        }
        this.V1 = this.M4.x();
    }

    private void m4() {
        String str;
        TPTextField tPTextField;
        this.f77503v2 = null;
        this.f77504w2 = -1;
        ((gq) this.Y).f82217c.setVisibility(8);
        ((gq) this.Y).f82223i.setActionChecked(false);
        ((gq) this.Y).f82221g.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
        this.M3.f84216b.setEnabled(this.f77503v2 == EnumVLANMode.CUSTOM);
        if (B4(this.f77504w2)) {
            tPTextField = this.M3.f84216b;
            str = String.valueOf(this.f77504w2);
        } else {
            tPTextField = this.M3.f84216b;
            str = "";
        }
        tPTextField.setText(str);
        Y4(this.M3.f84216b, false);
        if (this.M3.f84216b.getEditText() != null) {
            this.M3.f84216b.getEditText().setSelection(this.M3.f84216b.getText().length());
        }
        this.M3.f84216b.setVisibility(8);
    }

    private void n4() {
        this.f77506x2 = -1;
        this.f77507y2 = true;
        this.f77503v2 = null;
        this.f77504w2 = -1;
        ((gq) this.Y).f82217c.setVisibility(8);
        ((gq) this.Y).f82223i.setActionChecked(false);
        ((gq) this.Y).f82221g.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
        this.M3.f84216b.setEnabled(false);
        this.M3.f84216b.setText(B4(this.f77504w2) ? String.valueOf(this.f77504w2) : "");
        Y4(this.M3.f84216b, false);
        this.M3.f84217c.setText("");
        this.M3.f84217c.setVisibility(8);
        this.M3.f84216b.setVisibility(8);
        this.M3.f84219e.setActionChecked(this.f77507y2);
    }

    private void o4() {
        this.f77507y2 = true;
        this.f77503v2 = null;
        this.f77504w2 = -1;
        this.f77506x2 = -1;
        this.O2 = -1;
        this.V2 = -1;
        this.f77505w3 = null;
        ((gq) this.Y).f82217c.setVisibility(8);
        ((gq) this.Y).f82223i.setActionChecked(false);
        ((gq) this.Y).f82221g.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
    }

    private void p4() {
        String str;
        TPTextField tPTextField;
        boolean z10 = false;
        ((gq) this.Y).f82217c.setVisibility(0);
        this.M3.f84216b.setVisibility(0);
        ((gq) this.Y).f82223i.setActionChecked(true);
        TPTwoLineItemView tPTwoLineItemView = ((gq) this.Y).f82221g;
        EnumVLANMode enumVLANMode = this.f77503v2;
        EnumVLANMode enumVLANMode2 = EnumVLANMode.CUSTOM;
        tPTwoLineItemView.setContentText(enumVLANMode == enumVLANMode2 ? getString(R.string.location_custom) : enumVLANMode.getVlanIspName());
        this.M3.f84216b.setEnabled(this.f77503v2 == enumVLANMode2);
        if (B4(this.f77504w2)) {
            tPTextField = this.M3.f84216b;
            str = String.valueOf(this.f77504w2);
        } else {
            tPTextField = this.M3.f84216b;
            str = "";
        }
        tPTextField.setText(str);
        TPTextField tPTextField2 = this.M3.f84216b;
        if (this.f77503v2 == enumVLANMode2) {
            z10 = true;
        }
        Y4(tPTextField2, z10);
        if (this.M3.f84216b.getEditText() != null) {
            this.M3.f84216b.getEditText().setSelection(this.M3.f84216b.getText().length());
        }
    }

    private void q4() {
        ((gq) this.Y).f82217c.setVisibility(0);
        boolean z10 = true;
        ((gq) this.Y).f82223i.setActionChecked(true);
        TPTextField tPTextField = this.M3.f84216b;
        EnumVLANMode enumVLANMode = this.f77503v2;
        EnumVLANMode enumVLANMode2 = EnumVLANMode.CUSTOM;
        tPTextField.setEnabled(enumVLANMode == enumVLANMode2);
        if (B4(this.f77504w2)) {
            this.M3.f84216b.setText(String.valueOf(this.f77504w2));
        } else {
            this.M3.f84216b.setText("");
        }
        TPTextField tPTextField2 = this.M3.f84216b;
        if (this.f77503v2 != enumVLANMode2) {
            z10 = false;
        }
        Y4(tPTextField2, z10);
        EnumVLANMode enumVLANMode3 = this.f77503v2;
        if (enumVLANMode3 == enumVLANMode2) {
            ((gq) this.Y).f82221g.setContentText((int) R.string.location_custom);
            if (C4(this.f77506x2)) {
                this.M3.f84217c.setText(String.valueOf(this.f77506x2));
            } else {
                this.M3.f84217c.setText("");
            }
            this.M3.f84217c.setVisibility(0);
            this.M3.f84219e.setVisibility(0);
            this.M3.f84219e.setActionChecked(this.f77507y2);
        } else {
            ((gq) this.Y).f82221g.setContentText(enumVLANMode3.getVlanIspName());
            this.M3.f84217c.setText("");
            this.M3.f84217c.setVisibility(8);
            this.M3.f84219e.setVisibility(8);
        }
        if (this.M3.f84216b.getEditText() != null) {
            this.M3.f84216b.getEditText().setSelection(this.M3.f84216b.getText().length());
        }
        if (this.M3.f84217c.getEditText() != null) {
            this.M3.f84217c.getEditText().setSelection(this.M3.f84217c.getText().length());
        }
    }

    private void r4() {
        EnumVLANMode enumVLANMode;
        ((gq) this.Y).f82217c.setVisibility(0);
        boolean z10 = true;
        ((gq) this.Y).f82223i.setActionChecked(true);
        EnumVLANMode enumVLANMode2 = this.f77503v2;
        EnumVLANMode enumVLANMode3 = EnumVLANMode.CUSTOM;
        int i10 = 8;
        if (enumVLANMode2 == enumVLANMode3) {
            ((gq) this.Y).f82221g.setContentText((int) R.string.location_custom);
            this.E4.f84480j.setEnabled(true);
            String str = "";
            this.E4.f84480j.setText(B4(this.f77504w2) ? String.valueOf(this.f77504w2) : str);
            this.E4.f84480j.setVisibility(0);
            this.E4.f84479i.setVisibility(8);
            Y4(this.E4.f84480j, true);
            this.E4.f84486p.setEnabled(true);
            this.E4.f84486p.setText(C4(this.f77506x2) ? String.valueOf(this.f77506x2) : str);
            this.E4.f84486p.setVisibility(0);
            this.E4.f84485o.setVisibility(this.M4.f0() ? 0 : 8);
            Z4(this.E4.f84486p, true);
            this.E4.f84488r.setActionChecked(this.f77507y2);
            this.E4.f84488r.setVisibility(this.M4.f0() ? 0 : 8);
            if (this.E4.f84480j.getEditText() != null) {
                this.E4.f84480j.getEditText().setSelection(this.E4.f84480j.getText().length());
            }
            if (this.E4.f84486p.getEditText() != null) {
                this.E4.f84486p.getEditText().setSelection(this.E4.f84486p.getText().length());
            }
            this.E4.f84474d.setEnabled(true);
            this.E4.f84474d.setText(w4(this.O2) ? String.valueOf(this.O2) : str);
            this.E4.f84474d.setVisibility(0);
            this.E4.f84473c.setVisibility(8);
            V4(this.E4.f84474d, true);
            this.E4.f84476f.setEnabled(true);
            TPTextField tPTextField = this.E4.f84476f;
            if (C4(this.V2)) {
                str = String.valueOf(this.V2);
            }
            tPTextField.setText(str);
            this.E4.f84476f.setVisibility(0);
            this.E4.f84475e.setVisibility(this.M4.g0() ? 0 : 8);
            Z4(this.E4.f84476f, true);
            TPSingleLineItemView tPSingleLineItemView = this.E4.f84478h;
            Boolean bool = this.f77505w3;
            if (bool != null && !bool.booleanValue()) {
                z10 = false;
            }
            tPSingleLineItemView.setActionChecked(z10);
            TPSingleLineItemView tPSingleLineItemView2 = this.E4.f84478h;
            if (this.M4.g0()) {
                i10 = 0;
            }
            tPSingleLineItemView2.setVisibility(i10);
            if (this.E4.f84474d.getEditText() != null) {
                this.E4.f84474d.getEditText().setSelection(this.E4.f84474d.getText().length());
            }
            if (this.E4.f84476f.getEditText() != null) {
                this.E4.f84476f.getEditText().setSelection(this.E4.f84476f.getText().length());
            }
        } else if (enumVLANMode2 == EnumVLANMode.BRIDGE) {
            ((gq) this.Y).f82221g.setContentText((int) R.string.advanced_bridge_ipv6);
            this.E4.f84474d.setVisibility(8);
            this.E4.f84473c.setVisibility(8);
            this.E4.f84476f.setVisibility(8);
            this.E4.f84475e.setVisibility(8);
            this.E4.f84480j.setVisibility(8);
            this.E4.f84479i.setVisibility(8);
            this.E4.f84486p.setVisibility(8);
            this.E4.f84485o.setVisibility(8);
            this.E4.f84488r.setVisibility(8);
            this.E4.f84478h.setVisibility(8);
        } else {
            U4();
        }
        if (!this.M4.Y() || !((w4(this.O2) && C4(this.V2)) || (enumVLANMode = this.f77503v2) == EnumVLANMode.BRIDGE || enumVLANMode == enumVLANMode3)) {
            W4(0);
        } else {
            W4(this.M4.u().intValue());
        }
        a5();
    }

    private void s4() {
        this.M3.getRoot().setVisibility(0);
        this.M3.f84217c.setVisibility(8);
        this.M3.f84219e.setVisibility(8);
        N3(this.M3.f84216b);
        QsVlanBean qsVlanBean = this.f77501b2;
        if (qsVlanBean != null) {
            boolean isEnable = qsVlanBean.isEnable();
            this.f77502i2 = isEnable;
            if (isEnable) {
                this.f77503v2 = this.M4.s0(this.f77501b2.getIspName());
                this.f77504w2 = this.f77501b2.getId().intValue();
            }
        }
        if (this.f77502i2) {
            p4();
        } else {
            m4();
        }
    }

    private void t4() {
        this.M3.getRoot().setVisibility(0);
        N3(this.M3.f84216b);
        O3(this.M3.f84217c);
        Z4(this.M3.f84217c, true);
        QsVlanBean qsVlanBean = this.f77501b2;
        if (qsVlanBean != null) {
            boolean isEnable = qsVlanBean.isEnable();
            this.f77502i2 = isEnable;
            if (isEnable) {
                this.f77503v2 = this.M4.s0(this.f77501b2.getIspName());
                this.f77504w2 = this.f77501b2.getId().intValue();
                if (this.f77501b2.getPriority() != null) {
                    this.f77506x2 = this.f77501b2.getPriority().intValue();
                }
                this.f77507y2 = this.f77501b2.isVlanTag().booleanValue();
            }
        }
        if (this.f77502i2) {
            q4();
        } else {
            n4();
        }
    }

    private void u4() {
        int i10;
        TextView textView;
        this.E4.getRoot().setVisibility(0);
        N3(this.E4.f84480j);
        O3(this.E4.f84486p);
        L3(this.E4.f84474d);
        M3(this.E4.f84476f);
        this.E4.f84474d.setEnabled(false);
        Y4(this.E4.f84480j, false);
        this.E4.f84476f.setEnabled(false);
        Y4(this.E4.f84476f, false);
        this.E4.f84481k.setOnClickListener(new d2(this));
        this.E4.f84482l.setOnClickListener(new e2(this));
        this.E4.f84483m.setOnClickListener(new f2(this));
        if (this.f77501b2 != null) {
            P4();
        }
        if (this.M4.Y()) {
            textView = this.E4.f84472b;
            i10 = R.string.advanced_fap_iptv_vlan_mode_port_tip;
        } else {
            textView = this.E4.f84472b;
            i10 = R.string.advanced_iptv_vlan_mode_port_tip;
        }
        textView.setText(i10);
        if (this.f77502i2) {
            r4();
        } else {
            o4();
        }
    }

    private void v4() {
        boolean j02 = this.M4.j0();
        int i10 = R.string.advanced_iptv_vlan_title;
        C2(Integer.valueOf(j02 ? R.string.advanced_iptv_vlan_title : R.string.quicksetup_vlan_setting_vlan));
        TPSingleLineItemView tPSingleLineItemView = ((gq) this.Y).f82223i;
        if (!this.M4.j0()) {
            i10 = R.string.quicksetup_vlan_setting_vlan;
        }
        tPSingleLineItemView.setTitleText(i10);
        ((gq) this.Y).f82221g.setTitleText(this.M4.j0() ? R.string.advanced_iptv_vlan_mode_title : R.string.quicksetup_vlan_setting_vlan_mode);
        ((gq) this.Y).f82223i.setActionCheckedChangeListener(new i2(this));
        ((gq) this.Y).f82221g.setOnClickListener(new y1(this));
        if (this.M4.j0()) {
            u4();
        } else if (this.M4.i0()) {
            t4();
        } else if (this.M4.h0()) {
            s4();
        }
        h2(Boolean.FALSE);
        g.x(W0(), ((gq) this.Y).f82216b);
    }

    private boolean w4(int i10) {
        return i10 >= 2 && i10 <= 4094;
    }

    private boolean x4() {
        return this.M4.j0() ? TextUtils.isEmpty(this.E4.f84480j.getText()) || TextUtils.isEmpty(this.E4.f84486p.getText()) : this.M4.i0() ? TextUtils.isEmpty(this.M3.f84216b.getText()) || TextUtils.isEmpty(this.M3.f84217c.getText()) : TextUtils.isEmpty(this.M3.f84216b.getText());
    }

    private boolean y4() {
        return this.M4.j0() ? this.E4.f84480j.getError() == null && this.E4.f84486p.getError() == null && this.E4.f84474d.getError() == null && this.E4.f84476f.getError() == null : this.M4.i0() ? this.M3.f84216b.getError() == null && this.M3.f84217c.getError() == null : this.M3.f84216b.getError() == null;
    }

    private boolean z4(List<DevicePortItem> list) {
        return list != null && !list.isEmpty() && this.M4.B() != null && list.size() + 1 >= this.M4.B().intValue() - 1;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        setCancelable(false);
        a2(false);
        R1(false);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        V1(new g2(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_vlan_setting));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: Q3 */
    public gq G2(@NonNull View view, @Nullable Bundle bundle) {
        return gq.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.M4 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        T t10 = this.Y;
        this.M3 = ((gq) t10).f82218d;
        this.E4 = ((gq) t10).f82219e;
        S4();
        l4();
        v4();
    }
}
