package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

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
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.quicksetup.bean.DslIspProfileBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshIPTVPortMainDeviceFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshVlanModeSelectFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.hq;
import gk.pk;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.d;

public class MeshWanIspVlanSettingFragment extends BaseMvvmModalSheet<hq> {
    private static final String G5 = "qs_vlan_bean";
    private TextView E3 = null;
    private pk E4;
    private hq M3;
    private v M4;
    private int O2 = -1;
    private sb.c S4;
    private List<EnumVLANMode> V1 = new ArrayList();
    private int V2 = -1;

    /* renamed from: b2  reason: collision with root package name */
    private QsVlanBean f77582b2 = null;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f77583i2;

    /* renamed from: v2  reason: collision with root package name */
    private EnumVLANMode f77584v2;

    /* renamed from: w2  reason: collision with root package name */
    private int f77585w2 = -1;

    /* renamed from: w3  reason: collision with root package name */
    private Boolean f77586w3 = null;

    /* renamed from: x2  reason: collision with root package name */
    private int f77587x2 = -1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f77588y2 = true;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77589a;

        a(TPTextField tPTextField) {
            this.f77589a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if ((!TextUtils.isEmpty(this.f77589a.getText()) ? MeshWanIspVlanSettingFragment.this.L3(this.f77589a.getText()) : -1) <= 4094) {
                tPTextField = this.f77589a;
                str = null;
            } else {
                tPTextField = this.f77589a;
                str = MeshWanIspVlanSettingFragment.this.getString(R.string.advanced_vlan_error_hint, 1, 4094);
            }
            tPTextField.setError((CharSequence) str);
            MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment = MeshWanIspVlanSettingFragment.this;
            meshWanIspVlanSettingFragment.h2(Boolean.valueOf(meshWanIspVlanSettingFragment.O3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77591a;

        b(TPTextField tPTextField) {
            this.f77591a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if ((!TextUtils.isEmpty(this.f77591a.getText()) ? MeshWanIspVlanSettingFragment.this.L3(this.f77591a.getText()) : -1) <= 7) {
                tPTextField = this.f77591a;
                str = null;
            } else {
                tPTextField = this.f77591a;
                str = MeshWanIspVlanSettingFragment.this.getString(R.string.advanced_vlan_priority_error_hint, 0, 7);
            }
            tPTextField.setError((CharSequence) str);
            MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment = MeshWanIspVlanSettingFragment.this;
            meshWanIspVlanSettingFragment.h2(Boolean.valueOf(meshWanIspVlanSettingFragment.O3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPTextField f77593a;

        c(TPTextField tPTextField) {
            this.f77593a = tPTextField;
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if ((!TextUtils.isEmpty(this.f77593a.getText()) ? MeshWanIspVlanSettingFragment.this.L3(this.f77593a.getText()) : -1) <= 4094) {
                tPTextField = this.f77593a;
                str = null;
            } else {
                tPTextField = this.f77593a;
                str = MeshWanIspVlanSettingFragment.this.getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094);
            }
            tPTextField.setError((CharSequence) str);
            MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment = MeshWanIspVlanSettingFragment.this;
            meshWanIspVlanSettingFragment.h2(Boolean.valueOf(meshWanIspVlanSettingFragment.O3()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A4() {
        this.M3.f82504f.setContentText(this.f77584v2.getVlanIspName());
        this.M3.f82507i.setVisibility(0);
        this.E4.getRoot().setVisibility(8);
        this.M3.f82508j.setContentText(this.f77584v2.getVlanId() >= 0 ? String.valueOf(this.f77584v2.getVlanId()) : "");
    }

    private void B4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "2-4094" : "");
        }
    }

    private void C4(int i10) {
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

    private void D4(@NonNull TextView textView) {
        this.E3 = textView;
        z4(textView.getTag() instanceof DevicePortItem ? (DevicePortItem) textView.getTag() : null);
    }

    private void E4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "1-4094" : "");
        }
    }

    private void F4(@NonNull TPTextField tPTextField, boolean z10) {
        if (tPTextField.getEditText() != null) {
            tPTextField.getEditText().setHint(z10 ? "0-7" : "");
        }
    }

    private void G4() {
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
        if (!this.f77583i2) {
            this.E4.f84487q.setVisibility(8);
            this.E4.f84477g.setVisibility(8);
        }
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
    private void H4(android.widget.TextView r5, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r6, boolean r7) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp.MeshWanIspVlanSettingFragment.H4(android.widget.TextView, com.tplink.tpm5.component.more.vlan.bean.DevicePortItem, boolean):void");
    }

    private void I3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new c(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new f0(this, tPTextField));
    }

    private void J3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new a(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new g0(this, tPTextField));
    }

    private void K3(@NonNull TPTextField tPTextField) {
        tPTextField.addTextChangedListener(new b(tPTextField));
        EditText editText = tPTextField.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new h0(this, tPTextField));
    }

    /* access modifiers changed from: private */
    public int L3(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            td.a.i(e10, "", new Object[0]);
            return -1;
        }
    }

    private void N3(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77583i2 && this.f77584v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (!TextUtils.isEmpty(text)) {
                int L3 = L3(text);
                if (j4(L3)) {
                    this.f77585w2 = L3;
                    return;
                }
                tPTextField.setError((CharSequence) getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094));
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean O3() {
        if (this.f77584v2 == EnumVLANMode.CUSTOM) {
            return this.E4.f84480j.getError() == null && this.E4.f84486p.getError() == null && this.E4.f84474d.getError() == null && this.E4.f84476f.getError() == null && (!TextUtils.isEmpty(this.E4.f84480j.getText()) || !TextUtils.isEmpty(this.E4.f84486p.getText()) || !TextUtils.isEmpty(this.E4.f84474d.getText()) || !TextUtils.isEmpty(this.E4.f84476f.getText()));
        }
        return true;
    }

    private void P3(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77583i2 && this.f77584v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (!TextUtils.isEmpty(text)) {
                int L3 = L3(text);
                if (l4(L3)) {
                    this.f77585w2 = L3;
                    return;
                }
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
            }
        }
    }

    private void Q3(@NonNull TPTextField tPTextField) {
        tPTextField.setError((CharSequence) null);
        if (this.f77583i2 && this.f77584v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            if (!TextUtils.isEmpty(text)) {
                int L3 = L3(text);
                if (m4(L3)) {
                    this.f77587x2 = L3;
                    return;
                }
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_priority_error_hint, 0, 7));
            }
        }
    }

    private boolean R3(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4) {
        Integer num = null;
        tPTextField.setError((CharSequence) null);
        tPTextField2.setError((CharSequence) null);
        tPTextField3.setError((CharSequence) null);
        tPTextField4.setError((CharSequence) null);
        if (this.f77583i2 && this.f77584v2 == EnumVLANMode.CUSTOM) {
            String text = tPTextField.getText();
            Integer valueOf = !TextUtils.isEmpty(text) ? Integer.valueOf(L3(text)) : null;
            String text2 = tPTextField2.getText();
            Integer valueOf2 = !TextUtils.isEmpty(text2) ? Integer.valueOf(L3(text2)) : null;
            String text3 = tPTextField3.getText();
            Integer valueOf3 = !TextUtils.isEmpty(text3) ? Integer.valueOf(L3(text3)) : null;
            String text4 = tPTextField4.getText();
            if (!TextUtils.isEmpty(text4)) {
                num = Integer.valueOf(L3(text4));
            }
            if (valueOf3 != null) {
                if (j4(valueOf3.intValue())) {
                    this.O2 = valueOf3.intValue();
                } else {
                    tPTextField3.setError((CharSequence) getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094));
                    return false;
                }
            }
            if (num != null) {
                if (m4(num.intValue())) {
                    this.V2 = num.intValue();
                } else {
                    tPTextField4.setError((CharSequence) getString(R.string.advanced_iptv_vlan_priority_error_hint, 0, 7));
                    return false;
                }
            }
            if (valueOf != null) {
                if (l4(valueOf.intValue())) {
                    this.f77585w2 = valueOf.intValue();
                } else {
                    tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_error_hint, 1, 4094));
                    return false;
                }
            }
            if (valueOf2 != null) {
                if (m4(valueOf2.intValue())) {
                    this.f77587x2 = valueOf2.intValue();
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
            } else if (valueOf != null && valueOf2 == null) {
                tPTextField2.setError((CharSequence) getString(R.string.advanced_vlan_priority_required_tip));
                return false;
            } else if (valueOf == null && valueOf2 != null) {
                tPTextField.setError((CharSequence) getString(R.string.advanced_vlan_id_required_tip));
                return false;
            } else if (this.M4.g0() && !this.E4.f84488r.I() && !this.E4.f84478h.I()) {
                nk.b.B(getDialog(), getString(R.string.advanced_vlan_tag_at_least_tip), W0() != null ? W0().getMeasuredHeight() : 0);
                return false;
            }
        }
        return true;
    }

    private boolean S3() {
        if (this.f77583i2 && this.f77584v2 == null) {
            return false;
        }
        if (this.f77584v2 != EnumVLANMode.CUSTOM) {
            return true;
        }
        pk pkVar = this.E4;
        return R3(pkVar.f84480j, pkVar.f84486p, pkVar.f84474d, pkVar.f84476f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        if (r1 != r4) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008c, code lost:
        if (r1 != r4) goto L_0x008e;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> T3(com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp.MeshWanIspVlanSettingFragment.T3(com.tplink.tpm5.component.more.vlan.bean.DevicePortItem):java.util.List");
    }

    @NonNull
    private IPTVPortBean U3() {
        IPTVPortBean iPTVPortBean = new IPTVPortBean();
        iPTVPortBean.setPortMode(IPTVPortBean.PortMode.WAN);
        iPTVPortBean.setPorts(Y3());
        return iPTVPortBean;
    }

    @NonNull
    private DevicePortItem V3(List<DevicePortItem> list) {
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
        TMPDeviceBean tMPDeviceBean = new TMPDeviceBean();
        tMPDeviceBean.setDeviceModel(this.M4.m());
        devicePortItem.setDevice(new GenericDevice((TDPGenericDevice) null, ld.b.x(tMPDeviceBean)));
        devicePortItem.setPortIds(arrayList);
        return devicePortItem;
    }

    @NonNull
    private QsVlanBean W3() {
        return X3();
    }

    @NonNull
    private QsVlanBean X3() {
        QsVlanBean qsVlanBean = new QsVlanBean();
        boolean z10 = false;
        if (!this.f77583i2) {
            qsVlanBean.setEnable(false);
        } else if (this.f77584v2 == EnumVLANMode.CUSTOM) {
            qsVlanBean.setEnable((this.f77585w2 == -1 || this.f77587x2 == -1) ? false : true);
            Boolean bool = null;
            qsVlanBean.setIspName(qsVlanBean.isEnable() ? this.f77584v2.getVlanIspName() : null);
            qsVlanBean.setId(Integer.valueOf(this.f77585w2));
            int i10 = this.f77587x2;
            if (i10 >= 0) {
                qsVlanBean.setPriority(Integer.valueOf(i10));
            }
            qsVlanBean.setVlanTag(this.M4.f0() ? Boolean.valueOf(this.E4.f84488r.I()) : Boolean.TRUE);
            qsVlanBean.setIptvMode("normal");
            if (!(this.O2 == -1 || this.V2 == -1)) {
                z10 = true;
            }
            qsVlanBean.setIptvEnable(Boolean.valueOf(z10));
            if (qsVlanBean.getIptvEnable().booleanValue()) {
                qsVlanBean.setIptvIspName(this.f77584v2.getIptvIspName());
                qsVlanBean.setIptvId(Integer.valueOf(this.O2));
                qsVlanBean.setIptvPriority(Integer.valueOf(this.V2));
            } else {
                qsVlanBean.setIptvIspName((String) null);
            }
            if (this.M4.g0()) {
                bool = Boolean.valueOf(this.E4.f84478h.I());
            }
            qsVlanBean.setIptvTag(bool);
            if (this.M4.Y()) {
                qsVlanBean.setIptvPort(U3());
            }
            return qsVlanBean;
        } else {
            qsVlanBean.setEnable(true);
            qsVlanBean.setIspName(this.f77584v2.getVlanIspName());
            qsVlanBean.setId(Integer.valueOf(this.f77585w2));
            int i11 = this.f77587x2;
            if (i11 >= 0) {
                qsVlanBean.setPriority(Integer.valueOf(i11));
            }
            qsVlanBean.setVlanTag(Boolean.valueOf(this.E4.f84488r.I()));
            qsVlanBean.setIptvMode("normal");
        }
        qsVlanBean.setIptvEnable(Boolean.FALSE);
        return qsVlanBean;
    }

    @Nullable
    private List<IPTVPortBean.Port> Y3() {
        ArrayList arrayList = new ArrayList();
        IPTVPortBean.Port Z3 = Z3((DevicePortItem) this.E4.f84481k.getContent().getTag(), 0);
        if (Z3 != null) {
            arrayList.add(Z3);
        }
        IPTVPortBean.Port Z32 = Z3((DevicePortItem) this.E4.f84482l.getContent().getTag(), 1);
        if (Z32 != null) {
            arrayList.add(Z32);
        }
        IPTVPortBean.Port Z33 = Z3((DevicePortItem) this.E4.f84483m.getContent().getTag(), 2);
        if (Z33 != null) {
            arrayList.add(Z33);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private IPTVPortBean.Port Z3(DevicePortItem devicePortItem, int i10) {
        if (devicePortItem == null || devicePortItem.getPort() == null) {
            return null;
        }
        IPTVPortBean.Port port = devicePortItem.getPort();
        port.setIndex(i10);
        return port;
    }

    private void a4() {
        List<EnumVLANMode> list = this.V1;
        if (list != null && !list.isEmpty()) {
            EnumVLANMode enumVLANMode = this.f77584v2;
            MeshVlanModeSelectFragment.z3(enumVLANMode == EnumVLANMode.CUSTOM ? getString(R.string.location_custom) : enumVLANMode == null ? null : enumVLANMode.getVlanIspName()).show(getParentFragmentManager(), MeshVlanModeSelectFragment.class.getName());
        }
    }

    private void b4() {
        if (this.f77584v2 == null) {
            this.M3.f82501c.setVisibility(0);
            this.M3.f82504f.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
            this.M3.f82507i.setVisibility(8);
            this.E4.getRoot().setVisibility(8);
            h2(Boolean.FALSE);
            return;
        }
        g4();
    }

    /* access modifiers changed from: private */
    public void c4(int i10) {
        EnumVLANMode enumVLANMode = this.V1.get(i10);
        this.f77584v2 = enumVLANMode;
        this.f77585w2 = enumVLANMode.getVlanId();
        this.f77587x2 = this.f77584v2.getVlanPriority();
        this.O2 = this.f77584v2.getIptvVlanId();
        this.V2 = this.f77584v2.getIptvVlanPriority();
        g4();
    }

    private void d4() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        C2(Integer.valueOf(R.string.advanced_iptv_vlan_title));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_wan_isp_vlan_setting));
        V1(new y(this));
    }

    private void e4() {
        if (getArguments() != null && getArguments().containsKey(G5)) {
            this.f77582b2 = (QsVlanBean) getArguments().getSerializable(G5);
        }
        this.V1 = this.M4.x();
        DslIspProfileBean f10 = this.M4.P().f();
        if ((f10 == null || f10.getVlanId() == null) && this.f77582b2 == null) {
            this.f77584v2 = null;
        }
    }

    private void f4() {
        this.f77588y2 = true;
        this.f77584v2 = null;
        this.f77585w2 = -1;
        this.f77587x2 = -1;
        this.O2 = -1;
        this.V2 = -1;
        this.f77586w3 = null;
        this.M3.f82501c.setVisibility(8);
        this.M3.f82506h.setActionChecked(false);
    }

    private void g4() {
        this.M3.f82501c.setVisibility(0);
        boolean z10 = true;
        this.M3.f82506h.setActionChecked(true);
        EnumVLANMode enumVLANMode = this.f77584v2;
        EnumVLANMode enumVLANMode2 = EnumVLANMode.CUSTOM;
        if (enumVLANMode == enumVLANMode2) {
            this.M3.f82504f.setContentText((int) R.string.location_custom);
            int i10 = 8;
            this.M3.f82507i.setVisibility(8);
            this.E4.getRoot().setVisibility(0);
            this.E4.f84480j.setEnabled(true);
            String str = "";
            this.E4.f84480j.setText(l4(this.f77585w2) ? String.valueOf(this.f77585w2) : str);
            this.E4.f84480j.setVisibility(0);
            this.E4.f84479i.setVisibility(8);
            E4(this.E4.f84480j, true);
            this.E4.f84486p.setEnabled(true);
            this.E4.f84486p.setText(m4(this.f77587x2) ? String.valueOf(this.f77587x2) : str);
            this.E4.f84486p.setVisibility(0);
            this.E4.f84485o.setVisibility(this.M4.f0() ? 0 : 8);
            F4(this.E4.f84486p, true);
            this.E4.f84488r.setActionChecked(this.f77588y2);
            this.E4.f84488r.setVisibility(this.M4.f0() ? 0 : 8);
            if (this.E4.f84480j.getEditText() != null) {
                this.E4.f84480j.getEditText().setSelection(this.E4.f84480j.getText().length());
            }
            if (this.E4.f84486p.getEditText() != null) {
                this.E4.f84486p.getEditText().setSelection(this.E4.f84486p.getText().length());
            }
            this.E4.f84474d.setEnabled(true);
            this.E4.f84474d.setText(j4(this.O2) ? String.valueOf(this.O2) : str);
            this.E4.f84474d.setVisibility(0);
            this.E4.f84473c.setVisibility(8);
            B4(this.E4.f84474d, true);
            this.E4.f84476f.setEnabled(true);
            TPTextField tPTextField = this.E4.f84476f;
            if (m4(this.V2)) {
                str = String.valueOf(this.V2);
            }
            tPTextField.setText(str);
            this.E4.f84476f.setVisibility(0);
            this.E4.f84475e.setVisibility(this.M4.g0() ? 0 : 8);
            F4(this.E4.f84476f, true);
            TPSingleLineItemView tPSingleLineItemView = this.E4.f84478h;
            Boolean bool = this.f77586w3;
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
            G4();
        } else {
            A4();
        }
        if (!this.M4.Y() || ((!j4(this.O2) || !m4(this.V2)) && this.f77584v2 != enumVLANMode2)) {
            C4(0);
        } else {
            C4(this.M4.u().intValue());
        }
        h2(Boolean.valueOf(O3()));
    }

    private void h4() {
        int i10;
        TextView textView;
        this.E4.getRoot().setVisibility(0);
        J3(this.E4.f84480j);
        K3(this.E4.f84486p);
        I3(this.E4.f84474d);
        K3(this.E4.f84476f);
        this.E4.f84474d.setEnabled(false);
        E4(this.E4.f84480j, false);
        this.E4.f84476f.setEnabled(false);
        E4(this.E4.f84476f, false);
        this.E4.f84481k.setOnClickListener(new c0(this));
        this.E4.f84482l.setOnClickListener(new d0(this));
        this.E4.f84483m.setOnClickListener(new e0(this));
        if (this.f77582b2 != null) {
            y4();
        }
        if (this.M4.Y()) {
            textView = this.E4.f84472b;
            i10 = R.string.advanced_fap_iptv_vlan_mode_port_tip;
        } else {
            textView = this.E4.f84472b;
            i10 = R.string.advanced_iptv_vlan_mode_port_tip;
        }
        textView.setText(i10);
        if (this.f77583i2) {
            g4();
        } else {
            f4();
        }
    }

    private void i4() {
        this.M3.f82506h.setActionCheckedChangeListener(new z(this));
        this.M3.f82504f.setOnClickListener(new a0(this));
        h4();
    }

    private boolean j4(int i10) {
        return i10 >= 2 && i10 <= 4094;
    }

    private boolean k4(List<DevicePortItem> list) {
        return list != null && !list.isEmpty() && this.M4.B() != null && list.size() + 1 >= this.M4.B().intValue() - 1;
    }

    private boolean l4(int i10) {
        return i10 >= 1 && i10 <= 4094;
    }

    private boolean m4(int i10) {
        return i10 >= 0 && i10 <= 7;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            N3(tPTextField);
            h2(Boolean.valueOf(O3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            P3(tPTextField);
            h2(Boolean.valueOf(O3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(TPTextField tPTextField, View view, boolean z10) {
        if (!z10) {
            Q3(tPTextField);
            h2(Boolean.valueOf(O3()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(TPModalBottomSheet tPModalBottomSheet) {
        if (S3()) {
            this.M4.D0(W3());
            dismissAllowingStateLoss();
            return;
        }
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspVlanSettingFragment", "lambda$initVLanViewV3$3", new Object[]{view}))) {
            D4(this.E4.f84481k.getContent());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspVlanSettingFragment", "lambda$initVLanViewV3$4", new Object[]{view}))) {
            D4(this.E4.f84482l.getContent());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspVlanSettingFragment", "lambda$initVLanViewV3$5", new Object[]{view}))) {
            D4(this.E4.f84483m.getContent());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.M3.f82501c.setVisibility(z10 ? 0 : 8);
        this.f77583i2 = z10;
        if (z10) {
            b4();
            return;
        }
        this.M3.f82501c.setVisibility(8);
        this.M3.f82506h.setActionChecked(false);
        h2(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view) {
        if (this.S4 == null) {
            this.S4 = new sb.c();
        }
        if (!this.S4.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/router/isp/MeshWanIspVlanSettingFragment", "lambda$initView$2", new Object[]{view}))) {
            a4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(List list, DevicePortItem devicePortItem) {
        TextView content;
        TPTwoLineItemView tPTwoLineItemView;
        if (devicePortItem != null && devicePortItem.isEmpty()) {
            devicePortItem.setPort((IPTVPortBean.Port) null);
        }
        TextView textView = this.E3;
        if (textView != null) {
            textView.setTag(devicePortItem);
        }
        boolean z10 = devicePortItem != null && !devicePortItem.isEmpty() && k4(list);
        H4(this.E4.f84481k.getContent(), (DevicePortItem) this.E4.f84481k.getContent().getTag(), z10);
        if (this.M4.u() != null) {
            if (this.M4.u().intValue() >= 3) {
                H4(this.E4.f84482l.getContent(), (DevicePortItem) this.E4.f84482l.getContent().getTag(), z10);
                content = this.E4.f84483m.getContent();
                tPTwoLineItemView = this.E4.f84483m;
            } else if (this.M4.u().intValue() == 2) {
                content = this.E4.f84482l.getContent();
                tPTwoLineItemView = this.E4.f84482l;
            } else {
                return;
            }
            H4(content, (DevicePortItem) tPTwoLineItemView.getContent().getTag(), z10);
        }
    }

    @NonNull
    public static MeshWanIspVlanSettingFragment x4(Bundle bundle, QsVlanBean qsVlanBean) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable(G5, qsVlanBean);
        MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment = new MeshWanIspVlanSettingFragment();
        meshWanIspVlanSettingFragment.setArguments(bundle);
        return meshWanIspVlanSettingFragment;
    }

    private void y4() {
        boolean isEnable = this.f77582b2.isEnable();
        boolean isIptvEnable = this.f77582b2.isIptvEnable();
        boolean z10 = isEnable || isIptvEnable;
        this.f77583i2 = z10;
        if (z10) {
            if (isEnable) {
                this.f77584v2 = this.M4.s0(this.f77582b2.getIspName());
                this.f77585w2 = this.f77582b2.getId().intValue();
                if (this.f77582b2.getPriority() != null) {
                    this.f77587x2 = this.f77582b2.getPriority().intValue();
                }
                this.f77588y2 = this.f77582b2.isVlanTag().booleanValue();
            } else {
                this.f77584v2 = this.M4.r0(this.f77582b2.getIptvIspName());
            }
            if (isIptvEnable) {
                if (this.f77582b2.getIptvId() != null) {
                    this.O2 = this.f77582b2.getIptvId().intValue();
                }
                if (this.f77582b2.getIptvPriority() != null) {
                    this.V2 = this.f77582b2.getIptvPriority().intValue();
                }
                this.f77586w3 = this.f77582b2.getIptvTag();
            }
        }
    }

    private void z4(DevicePortItem devicePortItem) {
        MeshIPTVPortMainDeviceFragment meshIPTVPortMainDeviceFragment = new MeshIPTVPortMainDeviceFragment();
        List<DevicePortItem> T3 = T3(devicePortItem);
        meshIPTVPortMainDeviceFragment.w3(V3(T3));
        meshIPTVPortMainDeviceFragment.x3(devicePortItem);
        meshIPTVPortMainDeviceFragment.y3(new x(this, T3));
        meshIPTVPortMainDeviceFragment.show(getChildFragmentManager(), MeshIPTVPortMainDeviceFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        d4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: M3 */
    public hq G2(@NonNull View view, @Nullable Bundle bundle) {
        hq a10 = hq.a(view);
        this.M3 = a10;
        this.E4 = a10.f82502d;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        v vVar = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        this.M4 = vVar;
        vVar.I().j(this, new b0(this));
        e4();
        i4();
    }
}
