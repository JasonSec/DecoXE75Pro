package com.tplink.tpm5.component.more.vlan.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import b.b;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import com.tplink.tpm5.component.more.iptv.view.IPTVSettingActivity;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.viewmodel.i;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DslMode;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.de;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VlanWithIPTVSettingFragment extends BaseFragment<de> implements View.OnFocusChangeListener {
    public static final String K = "device_port_list";
    public static final String L = "device_port_selected";
    public static final String M = "device_port_item";
    public static final String P = "commonSelectList";
    public static final String Q = "isDslMode";
    public static final String S = "currentCommonSelect";
    private static final String W = "iptv_wan_info";
    private final androidx.activity.result.g<Intent> A = c2();
    private final androidx.activity.result.g<Intent> B = f2();
    private final androidx.activity.result.g<Intent> C = g2();
    private final TextWatcher D = new a();
    private final TextWatcher E = new b();
    private final TextWatcher F = new c();
    private final TextWatcher G = new d();
    private final TextWatcher H = new e();
    private final TextWatcher I = new f();
    private sb.c J;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public i f65839l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public de f65840m;

    /* renamed from: n  reason: collision with root package name */
    private MenuItem f65841n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public IPTVWanBean f65842o = new IPTVWanBean();

    /* renamed from: p  reason: collision with root package name */
    private EnumVLANMode f65843p = null;

    /* renamed from: q  reason: collision with root package name */
    private DevicePortItem f65844q;

    /* renamed from: r  reason: collision with root package name */
    private oi.e f65845r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f65846s = false;

    /* renamed from: t  reason: collision with root package name */
    private final List<DevicePortItem> f65847t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    private final ArrayList<Integer> f65848u = new ArrayList<>();

    /* renamed from: v  reason: collision with root package name */
    private final ArrayList<Integer> f65849v = new ArrayList<>();

    /* renamed from: w  reason: collision with root package name */
    private final ArrayList<String> f65850w = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public final Map<String, i.c> f65851x = new HashMap();

    /* renamed from: y  reason: collision with root package name */
    private final Map<String, i.c> f65852y = new HashMap();

    /* renamed from: z  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f65853z = e2();

    class a extends g {
        a() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            TPTextField tPTextField2;
            String string;
            VlanWithIPTVSettingFragment.this.f65840m.f81325v.setError((CharSequence) null);
            i.c cVar = (i.c) VlanWithIPTVSettingFragment.this.f65851x.get(VlanWithIPTVSettingFragment.this.f65840m.A.getContent().getText().toString());
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (cVar != null) {
                if (cVar.p() != null) {
                    cVar.u(L0);
                } else if (cVar.k() != null) {
                    cVar.k().q(Integer.valueOf(L0));
                }
            }
            VlanWithIPTVSettingFragment.this.a2();
            if (editable.length() == 0 || VlanWithIPTVSettingFragment.this.D2(L0)) {
                if (editable.length() != 0) {
                    int L02 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.f81310h.getText());
                    if (L0 != -1 && L02 == L0) {
                        tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81325v;
                        string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_conflict_with_iptv_id_tip);
                    } else if (VlanWithIPTVSettingFragment.this.f65840m.f81310h.getError() != null && VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_conflict_with_iptv_id_tip).equals(VlanWithIPTVSettingFragment.this.f65840m.f81310h.getError().toString())) {
                        tPTextField = VlanWithIPTVSettingFragment.this.f65840m.f81310h;
                    } else {
                        return;
                    }
                } else {
                    int L03 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.C.getText());
                    if (VlanWithIPTVSettingFragment.this.f65840m.C.getText().length() == 0) {
                        tPTextField = VlanWithIPTVSettingFragment.this.f65840m.C;
                    } else if (VlanWithIPTVSettingFragment.this.F2(L03)) {
                        tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81325v;
                        string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_and_priority_required);
                    } else {
                        return;
                    }
                }
                tPTextField.setError((CharSequence) null);
                return;
            }
            tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81325v;
            string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 1, 4094);
            tPTextField2.setError((CharSequence) string);
        }
    }

    class b extends g {
        b() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String string;
            VlanWithIPTVSettingFragment.this.f65840m.C.setError((CharSequence) null);
            i.c cVar = (i.c) VlanWithIPTVSettingFragment.this.f65851x.get(VlanWithIPTVSettingFragment.this.f65840m.A.getContent().getText().toString());
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (cVar != null) {
                if (cVar.p() != null) {
                    cVar.v(L0);
                } else if (cVar.k() != null) {
                    cVar.k().p(Integer.valueOf(L0));
                }
            }
            VlanWithIPTVSettingFragment.this.a2();
            if (editable.length() != 0 && !VlanWithIPTVSettingFragment.this.F2(L0)) {
                tPTextField = VlanWithIPTVSettingFragment.this.f65840m.C;
                string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 0, 7);
            } else if (editable.length() == 0) {
                int L02 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.f81325v.getText());
                if (VlanWithIPTVSettingFragment.this.f65840m.f81325v.getText().length() == 0) {
                    VlanWithIPTVSettingFragment.this.f65840m.f81325v.setError((CharSequence) null);
                    return;
                } else if (VlanWithIPTVSettingFragment.this.D2(L02)) {
                    tPTextField = VlanWithIPTVSettingFragment.this.f65840m.C;
                    string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_and_priority_required);
                } else {
                    return;
                }
            } else {
                return;
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    class c extends g {
        c() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            TPTextField tPTextField2;
            String string;
            VlanWithIPTVSettingFragment.this.f65840m.f81310h.setError((CharSequence) null);
            i.c cVar = (i.c) VlanWithIPTVSettingFragment.this.f65851x.get(VlanWithIPTVSettingFragment.this.f65840m.A.getContent().getText().toString());
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (cVar != null) {
                if (cVar.p() != null) {
                    cVar.s(L0);
                } else if (cVar.k() != null) {
                    cVar.k().l(Integer.valueOf(L0));
                }
            }
            VlanWithIPTVSettingFragment.this.a2();
            if (editable.length() == 0 || VlanWithIPTVSettingFragment.this.A2(L0)) {
                if (editable.length() != 0) {
                    int L02 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.f81325v.getText());
                    if (L02 != -1 && L0 == L02) {
                        tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81310h;
                        string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_conflict_with_iptv_id_tip);
                    } else if (VlanWithIPTVSettingFragment.this.f65840m.f81325v.getError() != null && VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_id_conflict_with_iptv_id_tip).equals(VlanWithIPTVSettingFragment.this.f65840m.f81325v.getError().toString())) {
                        tPTextField = VlanWithIPTVSettingFragment.this.f65840m.f81325v;
                    } else {
                        return;
                    }
                } else if (editable.length() == 0) {
                    int L03 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.f81314k.getText());
                    if (VlanWithIPTVSettingFragment.this.f65840m.f81314k.getText().length() == 0) {
                        tPTextField = VlanWithIPTVSettingFragment.this.f65840m.f81314k;
                    } else if (VlanWithIPTVSettingFragment.this.B2(L03)) {
                        tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81310h;
                        string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_iptv_id_and_priority_required);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                tPTextField.setError((CharSequence) null);
                return;
            }
            tPTextField2 = VlanWithIPTVSettingFragment.this.f65840m.f81310h;
            string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 2, 4094);
            tPTextField2.setError((CharSequence) string);
        }
    }

    class d extends g {
        d() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String string;
            VlanWithIPTVSettingFragment.this.f65840m.f81314k.setError((CharSequence) null);
            i.c cVar = (i.c) VlanWithIPTVSettingFragment.this.f65851x.get(VlanWithIPTVSettingFragment.this.f65840m.A.getContent().getText().toString());
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (cVar != null) {
                if (cVar.p() != null) {
                    cVar.t(L0);
                } else if (cVar.k() != null) {
                    cVar.k().m(Integer.valueOf(L0));
                }
            }
            VlanWithIPTVSettingFragment.this.a2();
            if (editable.length() != 0 && !VlanWithIPTVSettingFragment.this.B2(L0)) {
                tPTextField = VlanWithIPTVSettingFragment.this.f65840m.f81314k;
                string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 0, 7);
            } else if (editable.length() == 0) {
                int L02 = VlanWithIPTVSettingFragment.this.f65839l.L0(VlanWithIPTVSettingFragment.this.f65840m.f81310h.getText());
                if (VlanWithIPTVSettingFragment.this.f65840m.f81310h.getText().length() == 0) {
                    VlanWithIPTVSettingFragment.this.f65840m.f81310h.setError((CharSequence) null);
                    return;
                } else if (VlanWithIPTVSettingFragment.this.A2(L02)) {
                    tPTextField = VlanWithIPTVSettingFragment.this.f65840m.f81314k;
                    string = VlanWithIPTVSettingFragment.this.getString(R.string.advanced_iptv_id_and_priority_required);
                } else {
                    return;
                }
            } else {
                return;
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    class e extends g {
        e() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (editable.length() == 0 || VlanWithIPTVSettingFragment.this.G2(L0)) {
                if (VlanWithIPTVSettingFragment.this.G2(L0)) {
                    VlanWithIPTVSettingFragment.this.f65842o.setVpi(Integer.valueOf(L0));
                    VlanWithIPTVSettingFragment.this.c3();
                }
                VlanWithIPTVSettingFragment.this.f65840m.f81303b1.setError((CharSequence) null);
            } else {
                VlanWithIPTVSettingFragment.this.f65840m.f81303b1.setError((CharSequence) VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 0, 255));
            }
            VlanWithIPTVSettingFragment.this.a2();
        }
    }

    class f extends g {
        f() {
            super((a) null);
        }

        public void afterTextChanged(Editable editable) {
            int L0 = VlanWithIPTVSettingFragment.this.f65839l.L0(editable.toString());
            if (editable.length() == 0 || VlanWithIPTVSettingFragment.this.C2(L0)) {
                if (VlanWithIPTVSettingFragment.this.C2(L0)) {
                    VlanWithIPTVSettingFragment.this.f65842o.setVci(Integer.valueOf(L0));
                    VlanWithIPTVSettingFragment.this.c3();
                }
                VlanWithIPTVSettingFragment.this.f65840m.Y.setError((CharSequence) null);
            } else {
                VlanWithIPTVSettingFragment.this.f65840m.Y.setError((CharSequence) VlanWithIPTVSettingFragment.this.getString(R.string.advanced_vlan_error_range_hint_format, 1, 65535));
            }
            VlanWithIPTVSettingFragment.this.a2();
        }
    }

    private static class g implements TextWatcher {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public boolean A2(int i10) {
        if (this.f65840m.f81310h.getVisibility() == 0) {
            return this.f65839l.Z(Integer.valueOf(i10));
        }
        return true;
    }

    private void A3() {
        String string = getString(R.string.advanced_vlan_priority_error_hint, 0, 7);
        if (this.f65840m.C.getVisibility() == 0) {
            this.f65840m.C.setError((CharSequence) string);
        }
        u3(string);
    }

    /* access modifiers changed from: private */
    public boolean B2(int i10) {
        if (this.f65840m.f81314k.getVisibility() == 0) {
            return this.f65839l.w0(Integer.valueOf(i10));
        }
        return true;
    }

    private void B3(boolean z10, boolean z11) {
        int i10 = 8;
        if (z10) {
            this.f65840m.f81325v.setVisibility(0);
            this.f65840m.C.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView = this.f65840m.H;
            if (this.f65839l.q0()) {
                i10 = 0;
            }
            tPTwoLineItemView.setVisibility(i10);
            this.f65840m.D.K(this.f65839l.q0());
        } else {
            if (z11) {
                t2();
                this.f65840m.f81325v.setText("");
                this.f65840m.C.setText("");
            }
            this.f65840m.f81325v.setVisibility(8);
            this.f65840m.C.setVisibility(8);
            this.f65840m.H.setVisibility(8);
            this.f65840m.D.K(false);
        }
        if (!this.f65846s && z11) {
            this.f65846s = true;
        }
    }

    /* access modifiers changed from: private */
    public boolean C2(int i10) {
        if (this.f65840m.V1.getVisibility() == 0 && this.f65840m.Y.getVisibility() == 0) {
            return i10 >= 1 && i10 <= 65535;
        }
        return true;
    }

    private void C3(boolean z10, boolean z11, int i10, int i11) {
        this.f65840m.f81325v.setVisibility(8);
        this.f65840m.f81327w.setContentText(String.valueOf(i10));
        if (z10) {
            this.f65840m.f81327w.setVisibility(0);
        } else {
            this.f65840m.f81327w.setVisibility(8);
        }
        TPTwoLineItemView tPTwoLineItemView = this.f65840m.D;
        if (z11) {
            tPTwoLineItemView.setVisibility(0);
            this.f65840m.D.setContentText(String.valueOf(i11));
            return;
        }
        tPTwoLineItemView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public boolean D2(int i10) {
        if (this.f65840m.f81325v.getVisibility() == 0) {
            return this.f65839l.s0(Integer.valueOf(i10));
        }
        return true;
    }

    private void D3(boolean z10, boolean z11, int i10, int i11, boolean z12) {
        this.f65840m.A.setContentText((int) R.string.location_custom);
        if (z10) {
            this.f65840m.f81325v.setText(String.valueOf(i10));
        } else {
            this.f65840m.f81325v.setText("");
        }
        b3(this.f65840m.f81325v.getEditText());
        TPTextField tPTextField = this.f65840m.C;
        if (z11) {
            tPTextField.setText(String.valueOf(i11));
        } else {
            tPTextField.setText("");
        }
        b3(this.f65840m.C.getEditText());
        this.f65840m.H.setActionChecked(z12);
    }

    private boolean E2(int i10, int i11, int i12, int i13) {
        String string;
        int i14;
        if (i12 != -1 && !this.f65839l.Z(Integer.valueOf(i12))) {
            e3();
            return true;
        } else if (i13 != -1 && !this.f65839l.w0(Integer.valueOf(i13))) {
            h3();
            return true;
        } else if (i10 != -1 && !this.f65839l.s0(Integer.valueOf(i10))) {
            x3();
            return true;
        } else if (i11 == -1 || this.f65839l.w0(Integer.valueOf(i11))) {
            if (i10 != -1 && i12 == i10) {
                i14 = R.string.advanced_vlan_id_conflict_with_iptv_id_tip;
            } else if (i12 != -1 && i13 == -1) {
                this.f65840m.f81314k.setError((CharSequence) getString(R.string.advanced_iptv_id_and_priority_required));
                i14 = R.string.advanced_iptv_priority_required_tip;
            } else if (i12 == -1 && i13 != -1) {
                this.f65840m.f81310h.setError((CharSequence) getString(R.string.advanced_iptv_id_and_priority_required));
                i14 = R.string.advanced_iptv_id_required_tip;
            } else if (i10 != -1 && i11 == -1) {
                this.f65840m.C.setError((CharSequence) getString(R.string.advanced_vlan_id_and_priority_required));
                i14 = R.string.advanced_vlan_priority_required_tip;
            } else if (i10 == -1 && i11 != -1) {
                this.f65840m.f81325v.setError((CharSequence) getString(R.string.advanced_vlan_id_and_priority_required));
                i14 = R.string.advanced_vlan_id_required_tip;
            } else if (this.f65840m.G.I() && i10 == -1) {
                string = getString(R.string.advanced_vlan_id_and_priority_required);
                u3(string);
                return true;
            } else if (!this.f65839l.d0() && this.f65840m.f81307e.I() && i12 == -1) {
                string = getString(R.string.advanced_iptv_id_and_priority_required);
                u3(string);
                return true;
            } else if (!this.f65839l.p0() || this.f65840m.H.I() || this.f65840m.f81320q.I()) {
                return false;
            } else {
                s3();
                return true;
            }
            string = getString(i14);
            u3(string);
            return true;
        } else {
            A3();
            return true;
        }
    }

    private void E3(EnumVLANMode enumVLANMode, IPTVWanBean iPTVWanBean) {
        if (this.f65839l.d0()) {
            if (iPTVWanBean != null) {
                this.f65840m.f81312i1.setContentText(String.valueOf(iPTVWanBean.getVpi()));
                this.f65840m.Z.setContentText(String.valueOf(iPTVWanBean.getVci()));
                this.f65840m.M.setContentText(this.f65839l.k(iPTVWanBean.getDialType()));
                this.f65840m.f81331y1.setContentText(DslMode.ADSL.equals(iPTVWanBean.getXdslMode()) ? R.string.common_adsl : R.string.common_vdsl);
            }
            if (enumVLANMode != null || this.f65839l.m() == null) {
                this.f65840m.A.setContentText((int) R.string.advanced_iptv_default_isp);
                return;
            }
            String iptvIspName = this.f65839l.m().getIspName() == null ? this.f65839l.m().getIptvIspName() : this.f65839l.m().getIspName();
            TPTwoLineItemView tPTwoLineItemView = this.f65840m.A;
            if (i.f65907l.equals(iptvIspName)) {
                iptvIspName = getString(R.string.advanced_iptv_default_isp);
            }
            tPTwoLineItemView.setContentText(iptvIspName);
            return;
        }
        this.f65840m.A.setContentText(this.f65839l.w(enumVLANMode));
    }

    /* access modifiers changed from: private */
    public boolean F2(int i10) {
        if (this.f65840m.C.getVisibility() == 0) {
            return this.f65839l.w0(Integer.valueOf(i10));
        }
        return true;
    }

    private void F3(List<DevicePortItem> list, boolean z10) {
        IPTVPortBean.Port port;
        if (list != null && this.f65847t.size() >= list.size()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (i10 < this.f65847t.size()) {
                    if (list.get(i10).getPort() != null) {
                        port = new IPTVPortBean.Port();
                        port.setDeviceId(list.get(i10).getPort().getDeviceId());
                        port.setPortId(list.get(i10).getPort().getPortId());
                        port.setIndex(list.get(i10).getPort().getIndex());
                    } else {
                        port = null;
                    }
                    int index = list.get(i10).getIndex();
                    if (index < this.f65847t.size()) {
                        this.f65847t.get(index).setDevice(list.get(i10).getDevice());
                        this.f65847t.get(index).setPort(port);
                        this.f65847t.get(index).setPortIds(list.get(i10).getPortIds());
                        this.f65847t.get(index).setIndex(index);
                        this.f65847t.get(index).setDevice(list.get(i10).getDevice());
                    }
                }
            }
        }
        this.f65845r.h(this.f65847t, z10);
    }

    /* access modifiers changed from: private */
    public boolean G2(int i10) {
        if (this.f65840m.V1.getVisibility() != 0 || this.f65840m.f81303b1.getVisibility() != 0) {
            return true;
        }
        return i10 == 0 ? this.f65840m.f81303b1.getText().length() == 1 : i10 >= 0 && i10 <= 255;
    }

    /* access modifiers changed from: private */
    public void G3(VlanBean vlanBean) {
        WanIspResult M2;
        i.c cVar;
        if (!this.f65846s) {
            if (vlanBean != null) {
                boolean booleanValue = vlanBean.getEnable().booleanValue();
                boolean booleanValue2 = vlanBean.getEnableQTag() != null ? vlanBean.getEnableQTag().booleanValue() : !booleanValue;
                boolean booleanValue3 = vlanBean.getIptvEnable() != null ? vlanBean.getIptvEnable().booleanValue() : false;
                boolean booleanValue4 = vlanBean.getEnableIptvQTag() != null ? vlanBean.getEnableIptvQTag().booleanValue() : false;
                if (booleanValue || booleanValue3) {
                    J3(vlanBean, booleanValue, booleanValue3, booleanValue2, booleanValue4);
                    this.f65839l.M0(true);
                } else {
                    this.f65840m.f81330y.setActionChecked(false);
                    this.f65840m.G.setActionChecked(false);
                    this.f65840m.f81307e.setActionChecked(false);
                    this.f65840m.f81319p.setActionChecked(false);
                    this.f65839l.M0(false);
                }
            }
            i.c cVar2 = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
            if (cVar2 != null) {
                I3(cVar2);
            }
            if (this.f65839l.W()) {
                v2();
            }
            if (this.f65839l.Y() && (M2 = this.f65839l.M()) != null && M2.getIsp() != null && (cVar = this.f65851x.get(M2.getIsp().getName())) != null && this.f65839l.s0(Integer.valueOf(cVar.q()))) {
                this.f65840m.A.setEnabled(false);
                this.f65840m.A.getContent().setEnabled(false);
                this.f65840m.A.getTitle().setEnabled(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            o2(b10);
        }
    }

    private void H3(EnumVLANMode enumVLANMode, int i10, int i11, int i12, int i13, boolean z10, boolean z11, IPTVPortBean iPTVPortBean, IPTVWanBean iPTVWanBean) {
        IPTVWanBean iPTVWanBean2;
        EnumVLANMode enumVLANMode2 = enumVLANMode;
        int i14 = i10;
        int i15 = i11;
        IPTVPortBean iPTVPortBean2 = iPTVPortBean;
        IPTVWanBean iPTVWanBean3 = iPTVWanBean;
        this.f65843p = enumVLANMode2;
        if (enumVLANMode2 == null && !this.f65839l.d0()) {
            this.f65840m.A.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
            y3(false, false);
            g3(false, false);
            r3(false, iPTVPortBean2);
        } else if (enumVLANMode2 == EnumVLANMode.BRIDGE) {
            this.f65840m.A.setContentText((int) R.string.advanced_bridge_ipv6);
            y3(false, false);
            g3(false, false);
            r3(this.f65839l.a0(), iPTVPortBean2);
        } else {
            boolean z12 = enumVLANMode2 == EnumVLANMode.CUSTOM;
            y3(z12 || !(i14 == -1 || i15 == -1), z12);
            boolean s02 = this.f65839l.s0(Integer.valueOf(i10));
            boolean w02 = this.f65839l.w0(Integer.valueOf(i11));
            if (z12) {
                D3(s02, w02, i10, i11, z10);
            } else {
                E3(enumVLANMode2, iPTVWanBean3);
                C3(s02, w02, i14, i15);
            }
            IPTVWanBean iPTVWanBean4 = this.f65842o;
            if (iPTVWanBean4 == null) {
                if (iPTVWanBean3 != null) {
                    new IPTVWanBean(iPTVWanBean.getXdslMode(), iPTVWanBean.getDialType(), iPTVWanBean.getVpi(), iPTVWanBean.getVci(), iPTVWanBean.getUserInfo());
                }
                this.f65842o = iPTVWanBean2;
            } else if (iPTVWanBean3 != null) {
                iPTVWanBean4.setXdslMode(iPTVWanBean.getXdslMode());
                this.f65842o.setDialType(iPTVWanBean.getDialType());
                this.f65842o.setVpi(iPTVWanBean.getVpi());
                this.f65842o.setVci(iPTVWanBean.getVci());
                this.f65842o.setUserInfo(iPTVWanBean.getUserInfo());
            }
            f3(z12 || this.f65839l.Y(), i12, i13, z11, iPTVPortBean, iPTVWanBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            p2(b10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void I3(com.tplink.tpm5.component.more.vlan.viewmodel.i.c r11) {
        /*
            r10 = this;
            int r2 = r11.q()
            int r3 = r11.r()
            int r4 = r11.l()
            int r5 = r11.m()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            boolean r0 = r0.d0()
            if (r0 == 0) goto L_0x008a
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r11.p()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x006c
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r1 = r11.k()
            if (r1 == 0) goto L_0x006c
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r10.f65843p
            boolean r0 = r0.equals(r1)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r11.p()
            if (r0 == 0) goto L_0x0067
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r11.k()
            java.lang.Integer r0 = r0.g()
            int r2 = r0.intValue()
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r11.k()
            java.lang.Integer r0 = r0.f()
            int r3 = r0.intValue()
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r11.k()
            java.lang.Integer r0 = r0.b()
            int r4 = r0.intValue()
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r11.k()
            java.lang.Integer r0 = r0.c()
            int r5 = r0.intValue()
            goto L_0x008e
        L_0x0067:
            r2 = -1
            r3 = -1
            r4 = -1
            r5 = -1
            goto L_0x008e
        L_0x006c:
            r1 = 0
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.H
            boolean r6 = r0.I()
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81320q
            boolean r7 = r0.I()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r0.n()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r9 = r0.l()
            goto L_0x00aa
        L_0x008a:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r11.p()
        L_0x008e:
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.H
            boolean r6 = r0.I()
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81320q
            boolean r7 = r0.I()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r8 = r0.E()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r9 = r0.y()
        L_0x00aa:
            r0 = r10
            r0.H3(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            gk.de r0 = r10.f65840m
            android.widget.TextView r0 = r0.f81305c
            com.tplink.tpm5.component.more.vlan.viewmodel.i r1 = r10.f65839l
            boolean r1 = r1.i0()
            if (r1 == 0) goto L_0x00bc
            r1 = 0
            goto L_0x00be
        L_0x00bc:
            r1 = 8
        L_0x00be:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.I3(com.tplink.tpm5.component.more.vlan.viewmodel.i$c):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            q2(b10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J3(com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r20, boolean r21, boolean r22, boolean r23, boolean r24) {
        /*
            r19 = this;
            r10 = r19
            r11 = r21
            r12 = r22
            r0 = 0
            if (r11 == 0) goto L_0x0026
            int r1 = r20.getVlanId()
            java.lang.String r2 = r20.getIspName()
            java.lang.Integer r3 = r20.getPriority()
            if (r3 == 0) goto L_0x0023
            java.lang.Integer r3 = r20.getPriority()
            int r3 = r3.intValue()
            r6 = r1
            r4 = r2
            r7 = r3
            goto L_0x0029
        L_0x0023:
            r6 = r1
            r4 = r2
            goto L_0x0028
        L_0x0026:
            r4 = r0
            r6 = -1
        L_0x0028:
            r7 = -1
        L_0x0029:
            if (r12 == 0) goto L_0x005d
            java.lang.Integer r1 = r20.getIptvVlanId()
            if (r1 == 0) goto L_0x003a
            java.lang.Integer r1 = r20.getIptvVlanId()
            int r1 = r1.intValue()
            goto L_0x003b
        L_0x003a:
            r1 = -1
        L_0x003b:
            java.lang.Integer r2 = r20.getIptvVlanPriority()
            if (r2 == 0) goto L_0x004a
            java.lang.Integer r2 = r20.getIptvVlanPriority()
            int r2 = r2.intValue()
            goto L_0x004b
        L_0x004a:
            r2 = -1
        L_0x004b:
            java.lang.String r3 = r20.getIptvIspName()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0059
            java.lang.String r0 = r20.getIptvIspName()
        L_0x0059:
            r5 = r0
            r14 = r1
            r15 = r2
            goto L_0x0060
        L_0x005d:
            r5 = r0
            r14 = -1
            r15 = -1
        L_0x0060:
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r9 = r0.d2(r1, r2, r3, r4, r5)
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81330y
            r8 = 1
            r0.setActionChecked(r8)
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r16 = r20.getIptvPort()
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r17 = r20.getIptvWan()
            r0 = r19
            r1 = r9
            r2 = r6
            r3 = r7
            r4 = r14
            r5 = r15
            r6 = r23
            r7 = r24
            r18 = r8
            r8 = r16
            r13 = r9
            r9 = r17
            r0.H3(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            gk.de r0 = r10.f65840m
            android.widget.TextView r0 = r0.f81305c
            com.tplink.tpm5.component.more.vlan.viewmodel.i r1 = r10.f65839l
            boolean r1 = r1.i0()
            r8 = 0
            if (r1 == 0) goto L_0x00a0
            r1 = r8
            goto L_0x00a2
        L_0x00a0:
            r1 = 8
        L_0x00a2:
            r0.setVisibility(r1)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            if (r13 != r0) goto L_0x00b7
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.G
            r0.setActionChecked(r11)
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81307e
            r0.setActionChecked(r12)
        L_0x00b7:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            boolean r0 = r0.Y()
            if (r0 == 0) goto L_0x00c6
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81307e
            r0.setActionChecked(r12)
        L_0x00c6:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r10.f65839l
            boolean r0 = r0.j0()
            if (r0 == 0) goto L_0x00d1
            r19.z3()
        L_0x00d1:
            gk.de r0 = r10.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81319p
            if (r12 == 0) goto L_0x00de
            r1 = -1
            if (r14 == r1) goto L_0x00de
            if (r15 == r1) goto L_0x00de
            r8 = r18
        L_0x00de:
            r0.setActionChecked(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.J3(com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean, boolean, boolean, boolean, boolean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            n2(b10);
        }
    }

    private void K3() {
        TPTwoLineItemView tPTwoLineItemView;
        String xdslMode = this.f65842o.getXdslMode();
        int i10 = R.string.common_vdsl;
        if (xdslMode == null) {
            this.f65842o.setXdslMode(DslMode.VDSL);
        } else {
            IPTVWanBean iPTVWanBean = this.f65842o;
            iPTVWanBean.setXdslMode(iPTVWanBean.getXdslMode());
            if (!DslMode.VDSL.equals(this.f65842o.getXdslMode())) {
                tPTwoLineItemView = this.f65840m.f81329x1;
                i10 = R.string.common_adsl;
                tPTwoLineItemView.setContentText(i10);
            }
        }
        tPTwoLineItemView = this.f65840m.f81329x1;
        tPTwoLineItemView.setContentText(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            k3(z10, z11);
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.f81319p.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            if (!this.f65846s && z11) {
                this.f65846s = true;
            }
            a2();
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.f81320q.setActionChecked(true ^ z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initIPTVView$12", new Object[]{view}))) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
            } else {
                q3(view.getTag() instanceof DevicePortItem ? (DevicePortItem) view.getTag() : null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            i3(z10, z11);
            a2();
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.f81307e.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initIPTVView$7", new Object[]{view}))) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
            } else {
                j2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initIPTVView$8", new Object[]{view}))) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
            } else {
                h2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initIPTVView$9", new Object[]{view}))) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
            } else {
                m2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            v3(z10, z11);
            a2();
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.f81330y.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initView$1", new Object[]{view}))) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
                return;
            }
            this.f65846s = true;
            l2();
        }
    }

    private void U1() {
        if (Q0()) {
            t3();
        } else if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        ExtensionsKt.w(requireActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.J == null) {
            this.J = new sb.c();
        }
        if (!this.J.b(sb.d.b("com/tplink/tpm5/component/more/vlan/view/VlanWithIPTVSettingFragment", "lambda$initView$3", new Object[]{view}))) {
            Bundle bundle = new Bundle();
            bundle.putString("entry", a.c.f59419o4);
            U0("tplink://modular.platform/feature/more/ecomode", bundle);
        }
    }

    private void W1(i.c cVar, VlanBean vlanBean) {
        if (cVar != null && cVar.p() != null && cVar.p() == EnumVLANMode.PHILIPPINES_PLDT) {
            vlanBean.setIptvPort(this.f65839l.x(this.f65847t));
        } else if (Boolean.TRUE.equals(vlanBean.getIptvEnable())) {
            IPTVPortBean x10 = this.f65839l.x(this.f65847t);
            IPTVWanBean iPTVWanBean = this.f65842o;
            if (iPTVWanBean == null) {
                vlanBean.setIptvPort(x10);
                return;
            }
            if (DslMode.ADSL.equals(iPTVWanBean.getXdslMode())) {
                iPTVWanBean.setVpi(Integer.valueOf((this.f65840m.V1.getVisibility() == 0 && this.f65840m.f81303b1.getVisibility() == 0 && this.f65840m.f81303b1.getText().isEmpty()) ? 0 : this.f65839l.L0(this.f65840m.f81303b1.getText())));
            }
            if (DslMode.ADSL.equals(iPTVWanBean.getXdslMode())) {
                iPTVWanBean.setVci(Integer.valueOf((this.f65840m.V1.getVisibility() == 0 && this.f65840m.Y.getVisibility() == 0 && this.f65840m.Y.getText().isEmpty()) ? 1 : this.f65839l.L0(this.f65840m.Y.getText())));
            }
            if ("pppoe".equals(iPTVWanBean.getDialType()) && iPTVWanBean.getUserInfo() == null) {
                UserInfoBean userInfoBean = new UserInfoBean();
                userInfoBean.setUsername("");
                userInfoBean.setPassword("");
                iPTVWanBean.setUserInfo(userInfoBean);
            }
            vlanBean.setIptvPort(x10);
            vlanBean.setIptvWan(iPTVWanBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            B3(z10, z11);
            a2();
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.G.setActionChecked(!z10);
    }

    private EnumIPTVType X1(i.c cVar) {
        return (cVar.p() == EnumVLANMode.BRIDGE || cVar.p() == EnumVLANMode.PHILIPPINES_PLDT) ? EnumIPTVType.BRIDGE : EnumIPTVType.NORMAL;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11 || !this.f65839l.x0()) {
            if (!this.f65846s && z11) {
                this.f65846s = true;
            }
            a2();
            return;
        }
        e1(this.f65840m.getRoot());
        this.f65840m.H.setActionChecked(true ^ z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ba  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Y1(com.tplink.tpm5.component.more.vlan.viewmodel.i.c r6, com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean r7) {
        /*
            r5 = this;
            int r0 = r6.q()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.setId(r0)
            int r0 = r6.r()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.setPriority(r0)
            int r0 = r6.l()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.setIptvVlanId(r0)
            int r0 = r6.m()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.setIptvVlanPriority(r0)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = r6.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.BRIDGE
            r2 = 1
            if (r0 != r1) goto L_0x003b
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r7.setIptvEnable(r6)
            return r2
        L_0x003b:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = r6.p()
            if (r0 == 0) goto L_0x0058
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = r6.p()
            java.lang.String r0 = r0.getVlanIspName()
            r7.setIspName(r0)
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = r6.p()
            java.lang.String r0 = r0.getIptvIspName()
        L_0x0054:
            r7.setIptvIspName(r0)
            goto L_0x0072
        L_0x0058:
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r6.k()
            if (r0 == 0) goto L_0x0072
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r6.k()
            java.lang.String r0 = r0.h()
            r7.setIspName(r0)
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r6.k()
            java.lang.String r0 = r0.a()
            goto L_0x0054
        L_0x0072:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r0 = r6.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            r3 = 0
            r4 = -1
            if (r0 == r1) goto L_0x00ba
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r5.f65839l
            boolean r0 = r0.Y()
            if (r0 == 0) goto L_0x0085
            goto L_0x00ba
        L_0x0085:
            java.lang.Integer r0 = r7.getIptvVlanId()
            int r0 = r0.intValue()
            if (r0 == r4) goto L_0x0099
            java.lang.Integer r0 = r7.getIptvVlanPriority()
            int r0 = r0.intValue()
            if (r0 != r4) goto L_0x00b1
        L_0x0099:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r5.f65839l
            boolean r0 = r0.d0()
            if (r0 == 0) goto L_0x00b2
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r0 = r6.k()
            if (r0 == 0) goto L_0x00b2
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r6 = r6.k()
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r6 = r6.d()
            if (r6 == 0) goto L_0x00b2
        L_0x00b1:
            r3 = r2
        L_0x00b2:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            r7.setIptvEnable(r6)
            goto L_0x012e
        L_0x00ba:
            gk.de r0 = r5.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f81307e
            boolean r0 = r0.I()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.setIptvEnable(r0)
            gk.de r0 = r5.f65840m
            com.tplink.design.list.TPTwoLineItemView r0 = r0.G
            boolean r0 = r0.I()
            if (r0 != 0) goto L_0x00e7
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r6 = r6.p()
            if (r6 != r1) goto L_0x00e7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r7.setId(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r7.setPriority(r6)
        L_0x00e7:
            java.lang.Integer r6 = r7.getId()
            int r6 = r6.intValue()
            java.lang.Integer r0 = r7.getPriority()
            int r0 = r0.intValue()
            java.lang.Integer r1 = r7.getIptvVlanId()
            int r1 = r1.intValue()
            java.lang.Integer r7 = r7.getIptvVlanPriority()
            int r7 = r7.intValue()
            boolean r6 = r5.E2(r6, r0, r1, r7)
            if (r6 == 0) goto L_0x010e
            return r3
        L_0x010e:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r6 = r5.f65839l
            boolean r6 = r6.p0()
            if (r6 == 0) goto L_0x012e
            gk.de r6 = r5.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.H
            boolean r6 = r6.I()
            if (r6 != 0) goto L_0x012e
            gk.de r6 = r5.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f81320q
            boolean r6 = r6.I()
            if (r6 != 0) goto L_0x012e
            r5.s3()
            return r3
        L_0x012e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.Y1(com.tplink.tpm5.component.more.vlan.viewmodel.i$c, com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(DialogInterface dialogInterface, int i10) {
        O0(IPTVSettingActivity.class);
    }

    private void Z1(boolean z10) {
        MenuItem menuItem = this.f65841n;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void Z2() {
        VlanBean vlanBean = new VlanBean();
        vlanBean.setId(-1);
        vlanBean.setPriority(-1);
        vlanBean.setIptvVlanId(-1);
        vlanBean.setIptvVlanPriority(-1);
        vlanBean.setIptvEnable(Boolean.FALSE);
        EnumIPTVType enumIPTVType = null;
        if (this.f65840m.f81330y.I()) {
            i.c cVar = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
            if (cVar != null) {
                enumIPTVType = X1(cVar);
                if (!Y1(cVar, vlanBean)) {
                    return;
                }
            }
            if (this.f65839l.h0()) {
                d3();
                return;
            }
            W1(cVar, vlanBean);
        }
        this.f65839l.H0(enumIPTVType, this.f65840m.f81330y.I(), vlanBean.getIptvEnable().booleanValue(), vlanBean.getIspName(), vlanBean.getIptvIspName(), vlanBean.getId().intValue(), vlanBean.getPriority().intValue(), vlanBean.getIptvVlanId().intValue(), vlanBean.getIptvVlanPriority().intValue(), this.f65840m.H.I(), this.f65840m.f81320q.I(), vlanBean.getIptvPort(), vlanBean.getIptvWan());
    }

    /* access modifiers changed from: private */
    public void a2() {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.f65839l.c0()) {
            i.c cVar = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
            z10 = cVar != null ? b2(cVar) : false;
        } else {
            z10 = true;
        }
        if (!this.f65851x.containsKey(this.f65840m.A.getContent().getText().toString())) {
            z10 = !this.f65840m.f81330y.I();
        }
        if (this.f65840m.V1.getVisibility() == 0 && this.f65840m.Y.getVisibility() == 0 && this.f65840m.f81303b1.getVisibility() == 0) {
            int L0 = this.f65839l.L0(this.f65840m.f81303b1.getText());
            int L02 = this.f65839l.L0(this.f65840m.Y.getText());
            if (!G2(L0) || !C2(L02)) {
                z11 = false;
                if (z10 && z11 && Q0()) {
                    z12 = true;
                }
                Z1(z12);
            }
        }
        z11 = true;
        z12 = true;
        Z1(z12);
    }

    private void a3(EditText editText, String str) {
        if (editText != null) {
            editText.setHint(str);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b2(com.tplink.tpm5.component.more.vlan.viewmodel.i.c r10) {
        /*
            r9 = this;
            int r0 = r10.l()
            int r1 = r10.m()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r2 = r9.f65839l
            boolean r2 = r2.d0()
            r3 = 0
            r4 = -1
            r5 = 1
            if (r2 == 0) goto L_0x0015
        L_0x0013:
            r2 = r5
            goto L_0x001b
        L_0x0015:
            if (r0 != r4) goto L_0x0013
            if (r1 == r4) goto L_0x001a
            goto L_0x0013
        L_0x001a:
            r2 = r3
        L_0x001b:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r6 = r10.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r7 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.CUSTOM
            if (r6 != r7) goto L_0x007b
            int r6 = r10.q()
            int r7 = r10.r()
            gk.de r8 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r8 = r8.f81330y
            boolean r8 = r8.I()
            if (r8 == 0) goto L_0x007b
            gk.de r8 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r8 = r8.f81307e
            boolean r8 = r8.I()
            if (r8 == 0) goto L_0x0055
            gk.de r8 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r8 = r8.f81319p
            boolean r8 = r8.I()
            if (r8 == 0) goto L_0x0055
            if (r0 != r4) goto L_0x0055
            if (r1 != r4) goto L_0x0055
            com.tplink.tpm5.component.more.vlan.viewmodel.i r8 = r9.f65839l
            boolean r8 = r8.d0()
            if (r8 != 0) goto L_0x0079
        L_0x0055:
            gk.de r8 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r8 = r8.G
            boolean r8 = r8.I()
            if (r8 != 0) goto L_0x0069
            gk.de r8 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r8 = r8.f81307e
            boolean r8 = r8.I()
            if (r8 == 0) goto L_0x0079
        L_0x0069:
            if (r6 != r4) goto L_0x007b
            if (r7 != r4) goto L_0x007b
            if (r0 != r4) goto L_0x007b
            if (r1 != r4) goto L_0x007b
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r9.f65839l
            boolean r0 = r0.d0()
            if (r0 != 0) goto L_0x007b
        L_0x0079:
            r0 = r3
            goto L_0x007c
        L_0x007b:
            r0 = r5
        L_0x007c:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r10.p()
            if (r1 != 0) goto L_0x009e
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r1 = r10.k()
            java.lang.String r1 = r1.a()
            if (r1 == 0) goto L_0x009c
            com.tplink.tpm5.component.more.vlan.viewmodel.i$b r1 = r10.k()
            java.lang.String r1 = r1.a()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x009c
            r1 = r5
            goto L_0x00b7
        L_0x009c:
            r1 = r3
            goto L_0x00b7
        L_0x009e:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r1 = r10.p()
            boolean r1 = r1.isIptvEnable()
            com.tplink.tpm5.component.more.vlan.viewmodel.i r4 = r9.f65839l
            boolean r4 = r4.d0()
            if (r4 == 0) goto L_0x00b7
            gk.de r4 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81307e
            boolean r4 = r4.I()
            r1 = r1 & r4
        L_0x00b7:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = r10.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r6 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.BRIDGE
            if (r4 == r6) goto L_0x00cb
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r10 = r10.p()
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r4 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.PHILIPPINES_PLDT
            if (r10 == r4) goto L_0x00cb
            if (r1 == 0) goto L_0x00f3
            if (r2 == 0) goto L_0x00f3
        L_0x00cb:
            gk.de r10 = r9.f65840m
            com.tplink.design.list.TPTwoLineItemView r10 = r10.f81330y
            boolean r10 = r10.I()
            if (r10 == 0) goto L_0x00f3
            com.tplink.tpm5.component.more.vlan.viewmodel.i r10 = r9.f65839l
            boolean r10 = r10.a0()
            if (r10 == 0) goto L_0x00f3
            gk.de r10 = r9.f65840m
            com.tplink.design.card.TPConstraintCardView r10 = r10.f81321r
            int r10 = r10.getVisibility()
            if (r10 != 0) goto L_0x00f3
            com.tplink.tpm5.component.more.vlan.viewmodel.i r10 = r9.f65839l
            java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> r1 = r9.f65847t
            java.util.List r10 = r10.F(r1)
            if (r10 == 0) goto L_0x00f2
            r3 = r5
        L_0x00f2:
            r0 = r0 & r3
        L_0x00f3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.b2(com.tplink.tpm5.component.more.vlan.viewmodel.i$c):boolean");
    }

    private void b3(EditText editText) {
        if (editText != null && editText.getText() != null) {
            editText.setSelection(editText.getText().length());
        }
    }

    private androidx.activity.result.g<Intent> c2() {
        return registerForActivityResult(new b.n(), new a0(this));
    }

    /* access modifiers changed from: private */
    public void c3() {
        i.c cVar = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
        if (!(cVar == null || cVar.k() == null)) {
            cVar.k().n(this.f65842o);
        }
        a2();
    }

    private EnumVLANMode d2(VlanBean vlanBean, boolean z10, boolean z11, String str, String str2) {
        i.c cVar;
        i.c cVar2;
        if (z11 && vlanBean.getIptvMode() == EnumIPTVType.BRIDGE && vlanBean.getIspName() == null) {
            return EnumVLANMode.BRIDGE;
        }
        if (z10) {
            EnumVLANMode enumVLANMode = EnumVLANMode.NEW_ZEALAND_UFB_SPARK_FIBRE;
            if (enumVLANMode.getVlanIspName().equals(str)) {
                return enumVLANMode;
            }
        }
        if (z10) {
            EnumVLANMode enumVLANMode2 = EnumVLANMode.MALAYSIA_CELCOM;
            if (enumVLANMode2.getVlanIspName().equals(str)) {
                return enumVLANMode2;
            }
        }
        if (z10) {
            EnumVLANMode enumVLANMode3 = EnumVLANMode.MALAYSIA_TM_UNIFI;
            if (enumVLANMode3.getVlanIspName().equals(str)) {
                return enumVLANMode3;
            }
        }
        if (z10 && str != null && (cVar2 = this.f65851x.get(str)) != null) {
            EnumVLANMode p10 = cVar2.p();
            if (str2 == null || p10 == null || p10.iptvIspNameEquals(str2)) {
                return p10;
            }
        } else if (z11 && str2 != null && (cVar = this.f65852y.get(str2)) != null) {
            EnumVLANMode p11 = cVar.p();
            if (str == null || p11 == null || str.equals(p11.getVlanIspName())) {
                return p11;
            }
        } else if ((str != null && !str.equals(EnumVLANMode.CUSTOM.getVlanIspName())) || (str2 != null && !str2.equals(EnumVLANMode.CUSTOM.getIptvIspName()))) {
            return null;
        }
        return EnumVLANMode.CUSTOM;
    }

    private void d3() {
        new x2.b(requireContext()).m(R.string.advanced_enable_vlan_conflict_with_iptv_tip).B(R.string.common_change, new b0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private androidx.activity.result.g<Intent> e2() {
        return registerForActivityResult(new b.n(), new o(this));
    }

    private void e3() {
        String string = getString(R.string.advanced_iptv_vlan_error_hint, 2, 4094);
        if (this.f65840m.f81310h.getVisibility() == 0) {
            this.f65840m.f81310h.setError((CharSequence) string);
        }
        u3(string);
    }

    private androidx.activity.result.g<Intent> f2() {
        return registerForActivityResult(new b.n(), new y(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0078, code lost:
        if (r4.f65840m.f81307e.I() != false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0108, code lost:
        if (r4.f65839l.a0() != false) goto L_0x007a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void f3(boolean r5, int r6, int r7, boolean r8, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r9, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r10) {
        /*
            r4 = this;
            r0 = 8
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L_0x0082
            r4.g3(r1, r1)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            boolean r5 = r5.Z(r3)
            java.lang.String r3 = ""
            if (r5 == 0) goto L_0x0023
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81310h
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.setText(r6)
            goto L_0x002a
        L_0x0023:
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81310h
            r5.setText(r3)
        L_0x002a:
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81310h
            android.widget.EditText r5 = r5.getEditText()
            r4.b3(r5)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            boolean r5 = r5.w0(r6)
            if (r5 == 0) goto L_0x004d
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81314k
            java.lang.String r6 = java.lang.String.valueOf(r7)
            r5.setText(r6)
            goto L_0x0054
        L_0x004d:
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81314k
            r5.setText(r3)
        L_0x0054:
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81314k
            android.widget.EditText r5 = r5.getEditText()
            r4.b3(r5)
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81320q
            r5.setActionChecked(r8)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r6 = r4.f65842o
            boolean r5 = r5.o0(r6)
            if (r5 == 0) goto L_0x007c
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81307e
            boolean r5 = r5.I()
            if (r5 == 0) goto L_0x007c
        L_0x007a:
            r5 = r1
            goto L_0x007d
        L_0x007c:
            r5 = r2
        L_0x007d:
            r4.r3(r5, r9)
            goto L_0x010c
        L_0x0082:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            boolean r5 = r5.Z(r8)
            if (r5 == 0) goto L_0x009a
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            boolean r5 = r5.w0(r8)
            if (r5 != 0) goto L_0x00b8
        L_0x009a:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r5 = r4.f65843p
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r8 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.PHILIPPINES_PLDT
            if (r5 == r8) goto L_0x00b8
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            boolean r5 = r5.d0()
            if (r5 == 0) goto L_0x00b1
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r5 = r5.l()
            if (r5 == 0) goto L_0x00b1
            goto L_0x00b8
        L_0x00b1:
            r4.g3(r2, r2)
            r4.r3(r2, r9)
            goto L_0x010c
        L_0x00b8:
            r4.g3(r1, r2)
            r5 = -1
            if (r6 == r5) goto L_0x00d8
            if (r7 != r5) goto L_0x00c1
            goto L_0x00d8
        L_0x00c1:
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81311i
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.setContentText((java.lang.String) r6)
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81315l
            java.lang.String r6 = java.lang.String.valueOf(r7)
            r5.setContentText((java.lang.String) r6)
            goto L_0x00fa
        L_0x00d8:
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r5 = r4.f65843p
            com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode r6 = com.tplink.tpm5.component.more.vlan.repository.bo.EnumVLANMode.PHILIPPINES_PLDT
            if (r5 == r6) goto L_0x00ec
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81311i
            r5.setVisibility(r0)
            gk.de r5 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r5 = r5.f81316m
            r5.setVisibility(r0)
        L_0x00ec:
            gk.de r5 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r5 = r5.f81316m
            r5.setVisibility(r2)
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.f81315l
            r5.setVisibility(r0)
        L_0x00fa:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            boolean r5 = r5.d0()
            if (r5 != 0) goto L_0x007c
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            boolean r5 = r5.a0()
            if (r5 == 0) goto L_0x007c
            goto L_0x007a
        L_0x010c:
            if (r10 == 0) goto L_0x0214
            java.lang.Integer r5 = r10.getVpi()
            r6 = 0
            if (r5 != 0) goto L_0x012d
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81303b1
            android.widget.EditText r5 = r5.getEditText()
            r7 = 2131960742(0x7f1323a6, float:1.9558161E38)
            java.lang.String r7 = r4.getString(r7)
            r4.a3(r5, r7)
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r5 = r4.f65842o
            r5.setVpi(r6)
            goto L_0x0145
        L_0x012d:
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r5 = r4.f65842o
            java.lang.Integer r7 = r10.getVpi()
            r5.setVpi(r7)
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.f81303b1
            java.lang.Integer r7 = r10.getVpi()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r5.setText(r7)
        L_0x0145:
            java.lang.Integer r5 = r10.getVci()
            if (r5 != 0) goto L_0x0163
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.Y
            android.widget.EditText r5 = r5.getEditText()
            r7 = 2131960633(0x7f132339, float:1.955794E38)
            java.lang.String r7 = r4.getString(r7)
            r4.a3(r5, r7)
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r5 = r4.f65842o
            r5.setVci(r6)
            goto L_0x017b
        L_0x0163:
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r5 = r4.f65842o
            java.lang.Integer r6 = r10.getVci()
            r5.setVci(r6)
            gk.de r5 = r4.f65840m
            com.tplink.design.text.TPTextField r5 = r5.Y
            java.lang.Integer r6 = r10.getVci()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.setText(r6)
        L_0x017b:
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r5 = r10.getUserInfo()
            if (r5 == 0) goto L_0x01ad
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r5 = r10.getUserInfo()
            java.lang.String r5 = r5.getUsername()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L_0x019d
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r5 = r10.getUserInfo()
            java.lang.String r5 = r5.getPassword()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x01ad
        L_0x019d:
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean r6 = r10.getUserInfo()
            java.lang.String r6 = r6.getUsername()
            r5.setContentText((java.lang.String) r6)
            goto L_0x01b7
        L_0x01ad:
            gk.de r5 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r5 = r5.W
            r6 = 2131953203(0x7f130633, float:1.954287E38)
            r5.setContentText((int) r6)
        L_0x01b7:
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4
            java.lang.String r6 = "pppoe"
            java.lang.String r7 = r10.getDialType()
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x01e0
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f81307e
            boolean r6 = r6.I()
            if (r6 == 0) goto L_0x0209
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.W
            r6.setVisibility(r2)
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            r6.K(r1)
            goto L_0x0209
        L_0x01e0:
            java.lang.String r6 = "bridge"
            java.lang.String r7 = r10.getDialType()
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x01ee
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.BRIDGE
        L_0x01ee:
            java.lang.String r6 = r10.getDialType()
            if (r6 != 0) goto L_0x01fb
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r6 = r4.f65842o
            java.lang.String r7 = "dynamic_ip"
            r6.setDialType(r7)
        L_0x01fb:
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.W
            r6.setVisibility(r0)
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            r6.K(r2)
        L_0x0209:
            int r5 = com.tplink.tpm5.component.more.wan.b.e(r5)
            gk.de r6 = r4.f65840m
            com.tplink.design.list.TPTwoLineItemView r6 = r6.K
            r6.setContentText((int) r5)
        L_0x0214:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.f3(boolean, int, int, boolean, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean):void");
    }

    private androidx.activity.result.g<Intent> g2() {
        return registerForActivityResult(new b.n(), new z(this));
    }

    private void g3(boolean z10, boolean z11) {
        oi.e eVar;
        if (z10) {
            if (z11) {
                this.f65840m.f81308f.setVisibility(8);
                this.f65840m.f81317n.setVisibility(0);
                this.f65840m.f81306d.setVisibility(0);
                this.f65840m.f81304b2.setVisibility(8);
                this.f65840m.L.setVisibility(8);
                this.f65840m.f81311i.setVisibility(8);
                this.f65840m.f81315l.setVisibility(8);
                i3(this.f65840m.f81307e.I(), false);
            } else {
                this.f65840m.f81308f.setVisibility(0);
                this.f65840m.f81306d.setVisibility(8);
                this.f65840m.f81311i.setVisibility(0);
                this.f65840m.f81310h.setVisibility(8);
                this.f65840m.f81315l.setVisibility(0);
                this.f65840m.f81314k.setVisibility(8);
                this.f65840m.f81320q.setVisibility(8);
                this.f65840m.f81315l.K(false);
                if (this.f65840m.f81304b2.getVisibility() == 0 || this.f65840m.L.getVisibility() == 0 || (this.f65840m.f81321r.getVisibility() == 0 && (eVar = this.f65845r) != null && eVar.getItemCount() > 0)) {
                    this.f65840m.f81317n.setVisibility(0);
                } else {
                    this.f65840m.f81317n.setVisibility(8);
                }
                EnumVLANMode enumVLANMode = this.f65843p;
                if (enumVLANMode == null || enumVLANMode != EnumVLANMode.PHILIPPINES_PLDT) {
                    this.f65840m.f81311i.getTitle().setText(R.string.advanced_iptv_vlan_id);
                } else {
                    this.f65840m.f81308f.setVisibility(8);
                    this.f65840m.f81315l.setVisibility(8);
                    this.f65840m.f81311i.getTitle().setText(R.string.advanced_iptv_mode);
                    this.f65840m.f81311i.setContentText((int) R.string.advanced_bridge_ipv6);
                    this.f65840m.f81317n.setVisibility(0);
                }
                l3();
            }
            this.f65840m.f81316m.setVisibility(0);
            this.f65840m.f81305c.setVisibility(0);
            return;
        }
        this.f65840m.f81308f.setVisibility(8);
        this.f65840m.f81317n.setVisibility(8);
        this.f65840m.f81304b2.setVisibility(8);
        this.f65840m.L.setVisibility(8);
        this.f65840m.f81306d.setVisibility(8);
        this.f65840m.V1.setVisibility(8);
        this.f65840m.J.setVisibility(8);
        this.f65840m.f81318o.setVisibility(8);
        this.f65840m.f81316m.setVisibility(8);
        this.f65840m.f81305c.setVisibility(8);
    }

    private void h2() {
        this.f65849v.clear();
        this.f65849v.add(Integer.valueOf(R.string.advanced_dynamic_ip));
        this.f65849v.add(Integer.valueOf(R.string.advanced_pppoe));
        this.f65849v.add(Integer.valueOf(R.string.advanced_bridge_ipv6));
        Intent intent = new Intent(getActivity(), VlanCommonSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putIntegerArrayList(P, this.f65849v);
        bundle.putBoolean(Q, false);
        if ("pppoe".equals(this.f65842o.getDialType())) {
            bundle.putInt(S, R.string.advanced_pppoe);
        } else if ("bridge".equals(this.f65842o.getDialType())) {
            bundle.putInt(S, R.string.advanced_bridge_ipv6);
        } else {
            bundle.putInt(S, R.string.advanced_dynamic_ip);
        }
        intent.putExtras(bundle);
        this.C.b(intent);
    }

    private void h3() {
        String string = getString(R.string.advanced_iptv_vlan_priority_error_hint, 0, 7);
        if (this.f65840m.f81314k.getVisibility() == 0) {
            this.f65840m.f81314k.setError((CharSequence) string);
        }
        u3(string);
    }

    private void i2(DevicePortItem devicePortItem) {
        Intent intent = new Intent(getActivity(), IPTVPortDeviceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(K, (Serializable) this.f65839l.u(devicePortItem, this.f65844q, this.f65847t));
        bundle.putSerializable(L, devicePortItem);
        intent.putExtras(bundle);
        this.A.b(intent);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i3(boolean r4, boolean r5) {
        /*
            r3 = this;
            r0 = 8
            r1 = 0
            if (r4 == 0) goto L_0x0054
            com.tplink.tpm5.component.more.vlan.viewmodel.i r4 = r3.f65839l
            boolean r4 = r4.d0()
            if (r4 == 0) goto L_0x001f
            r3.m3(r1)
            gk.de r4 = r3.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81319p
            boolean r4 = r4.I()
            if (r4 == 0) goto L_0x001b
            goto L_0x0022
        L_0x001b:
            r3.j3(r0)
            goto L_0x0025
        L_0x001f:
            r3.m3(r0)
        L_0x0022:
            r3.j3(r1)
        L_0x0025:
            gk.de r4 = r3.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81320q
            com.tplink.tpm5.component.more.vlan.viewmodel.i r2 = r3.f65839l
            boolean r2 = r2.p0()
            if (r2 == 0) goto L_0x0032
            r0 = r1
        L_0x0032:
            r4.setVisibility(r0)
            gk.de r4 = r3.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81315l
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r3.f65839l
            boolean r0 = r0.p0()
            r4.K(r0)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r4 = r3.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r0 = r3.f65842o
            boolean r4 = r4.o0(r0)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r0 = r3.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r0 = r0.E()
            r3.r3(r4, r0)
            goto L_0x0086
        L_0x0054:
            if (r5 == 0) goto L_0x0069
            r3.t2()
            gk.de r4 = r3.f65840m
            com.tplink.design.text.TPTextField r4 = r4.f81310h
            java.lang.String r2 = ""
            r4.setText(r2)
            gk.de r4 = r3.f65840m
            com.tplink.design.text.TPTextField r4 = r4.f81314k
            r4.setText(r2)
        L_0x0069:
            r3.s2()
            r3.j3(r0)
            gk.de r4 = r3.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81320q
            r4.setVisibility(r0)
            gk.de r4 = r3.f65840m
            com.tplink.design.list.TPTwoLineItemView r4 = r4.f81315l
            r4.K(r1)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r4 = r3.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r4 = r4.E()
            r3.r3(r1, r4)
        L_0x0086:
            boolean r4 = r3.f65846s
            if (r4 != 0) goto L_0x008f
            if (r5 == 0) goto L_0x008f
            r4 = 1
            r3.f65846s = r4
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.i3(boolean, boolean):void");
    }

    private void j2() {
        this.f65848u.clear();
        this.f65848u.add(Integer.valueOf(R.string.common_adsl));
        this.f65848u.add(Integer.valueOf(R.string.common_vdsl));
        Intent intent = new Intent(getActivity(), VlanCommonSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putIntegerArrayList(P, this.f65848u);
        bundle.putBoolean(Q, true);
        if (DslMode.VDSL.equals(this.f65842o.getXdslMode())) {
            bundle.putInt(S, R.string.common_vdsl);
        } else {
            bundle.putInt(S, R.string.common_adsl);
        }
        intent.putExtras(bundle);
        this.C.b(intent);
    }

    private void j3(int i10) {
        TPConstraintCardView tPConstraintCardView;
        this.f65840m.f81310h.setVisibility(i10);
        this.f65840m.f81314k.setVisibility(i10);
        int i11 = 8;
        if (i10 == 8 && this.f65840m.f81311i.getVisibility() == 8 && this.f65840m.f81315l.getVisibility() == 8) {
            tPConstraintCardView = this.f65840m.f81316m;
        } else {
            tPConstraintCardView = this.f65840m.f81316m;
            i11 = 0;
        }
        tPConstraintCardView.setVisibility(i11);
    }

    private void k2(DevicePortItem devicePortItem) {
        Intent intent = new Intent(requireContext(), IPTVPortActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(L, devicePortItem);
        bundle.putSerializable(M, this.f65839l.C(this.f65839l.o(devicePortItem, this.f65847t)));
        intent.putExtras(bundle);
        this.A.b(intent);
    }

    private void k3(boolean z10, boolean z11) {
        if (z11) {
            j3(z10 ? 0 : 8);
        }
        i.c cVar = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
        if (!z10 && cVar != null) {
            if (cVar.p() != null) {
                cVar.s(-1);
                cVar.t(-1);
            } else if (cVar.k() != null) {
                cVar.k().l(-1);
                cVar.k().m(-1);
            }
            this.f65840m.f81310h.setText("");
            this.f65840m.f81314k.setText("");
        }
        a2();
    }

    private void l2() {
        Intent intent = new Intent(getActivity(), VlanModeSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(VlanSettingActivity.S, this.f65840m.A.getContent().getText().toString());
        bundle.putStringArrayList(VlanSettingActivity.W, this.f65850w);
        bundle.putBoolean(VlanSettingActivity.X, true);
        intent.putExtras(bundle);
        this.f65853z.b(intent);
    }

    private void l3() {
        if (this.f65839l.d0()) {
            this.f65840m.f81318o.setVisibility(8);
            this.f65840m.J.setVisibility(8);
            this.f65840m.V1.setVisibility(8);
            IPTVWanBean l10 = this.f65839l.l();
            if (l10 == null || !DslMode.ADSL.equals(l10.getXdslMode()) || (l10.getVci() == null && l10.getVpi() == null)) {
                this.f65840m.f81312i1.setVisibility(8);
                this.f65840m.Z.setVisibility(8);
            } else {
                this.f65840m.f81312i1.setVisibility(0);
                this.f65840m.Z.setVisibility(0);
            }
            this.f65840m.L.setVisibility(0);
            this.f65840m.f81331y1.setVisibility(0);
            this.f65840m.f81304b2.setVisibility(0);
        }
    }

    private void m2() {
        String str;
        String str2;
        IPTVWanBean iPTVWanBean = this.f65842o;
        if (iPTVWanBean == null || iPTVWanBean.getUserInfo() == null) {
            str2 = "";
            str = str2;
        } else {
            str2 = this.f65842o.getUserInfo().getUsername();
            str = this.f65842o.getUserInfo().getPassword();
        }
        Intent intent = new Intent(getActivity(), PPPoEAccountActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("username", str2);
        bundle.putString(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD, str);
        intent.putExtras(bundle);
        this.B.b(intent);
    }

    private void m3(int i10) {
        if (this.f65842o != null) {
            if (this.f65839l.I() == null) {
                K3();
                this.f65840m.f81329x1.setVisibility(i10);
            } else if (this.f65839l.y() != null) {
                if (this.f65839l.y().getXdslMode() == null) {
                    this.f65840m.f81329x1.setVisibility(8);
                    this.f65842o.setXdslMode(this.f65839l.I());
                } else if (this.f65839l.y().getXdslMode().equals(this.f65839l.I())) {
                    this.f65840m.f81329x1.setVisibility(8);
                } else {
                    this.f65840m.f81329x1.setVisibility(i10);
                    this.f65842o.setXdslMode(DslMode.VDSL);
                    this.f65840m.f81329x1.setContentText((int) R.string.common_vdsl);
                }
            }
            if (DslMode.ADSL.equals(this.f65842o.getXdslMode())) {
                this.f65840m.f81326v1.setVisibility(i10);
                this.f65840m.f81329x1.K(true);
            }
            if (this.f65840m.f81329x1.getVisibility() == 8 && this.f65840m.f81326v1.getVisibility() == 8) {
                this.f65840m.V1.setVisibility(8);
            } else {
                this.f65840m.V1.setVisibility(0);
            }
        }
        this.f65840m.f81318o.setVisibility(i10);
        this.f65840m.J.setVisibility(i10);
        this.f65840m.K.setVisibility(i10);
        IPTVWanBean iPTVWanBean = this.f65842o;
        if (iPTVWanBean == null || !"pppoe".equals(iPTVWanBean.getDialType()) || !this.f65840m.f81307e.I()) {
            this.f65840m.W.setVisibility(8);
            this.f65840m.K.K(false);
        } else {
            this.f65840m.W.setVisibility(0);
            this.f65840m.K.K(true);
        }
        IPTVWanBean iPTVWanBean2 = this.f65842o;
        if (iPTVWanBean2 == null || iPTVWanBean2.getUserInfo() == null || (TextUtils.isEmpty(this.f65842o.getUserInfo().getUsername()) && TextUtils.isEmpty(this.f65842o.getUserInfo().getPassword()))) {
            this.f65840m.W.setContentText((int) R.string.common_optional);
        } else {
            this.f65840m.W.setContentText(this.f65842o.getUserInfo().getUsername());
        }
    }

    private void n2(Intent intent) {
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        IPTVWanBean iPTVWanBean;
        String str;
        int i10;
        int intExtra = intent.getIntExtra(S, -1);
        if (intExtra == R.string.advanced_dynamic_ip || intExtra == R.string.advanced_pppoe || intExtra == R.string.advanced_bridge_ipv6) {
            if (this.f65839l.E() == null || this.f65839l.E().getMaxPort() == null) {
                if (this.f65839l.Q(intExtra)) {
                    i10 = 3;
                    n3(i10);
                }
            } else if (this.f65839l.Q(intExtra)) {
                i10 = this.f65839l.E().getMaxPort().intValue();
                n3(i10);
            }
            i10 = 0;
            n3(i10);
        }
        if (intExtra == R.string.advanced_dynamic_ip) {
            this.f65840m.K.setContentText(com.tplink.tpm5.component.more.wan.b.f(getContext(), EnumWanConnectType.DYNAMIC_IPV4));
            iPTVWanBean = this.f65842o;
            str = "dynamic_ip";
        } else {
            if (intExtra == R.string.advanced_pppoe) {
                this.f65840m.K.setContentText(com.tplink.tpm5.component.more.wan.b.f(getContext(), EnumWanConnectType.PPPOE_V4));
                this.f65842o.setDialType("pppoe");
                this.f65840m.W.setVisibility(0);
                tPTwoLineItemView2 = this.f65840m.K;
            } else if (intExtra == R.string.advanced_bridge_ipv6) {
                this.f65840m.K.setContentText(com.tplink.tpm5.component.more.wan.b.f(getContext(), EnumWanConnectType.BRIDGE));
                iPTVWanBean = this.f65842o;
                str = "bridge";
            } else if (intExtra == R.string.common_adsl) {
                this.f65840m.f81329x1.setContentText((int) R.string.common_adsl);
                this.f65842o.setXdslMode(DslMode.ADSL);
                this.f65840m.f81326v1.setVisibility(0);
                tPTwoLineItemView2 = this.f65840m.f81329x1;
            } else {
                if (intExtra == R.string.common_vdsl) {
                    this.f65840m.f81329x1.setContentText((int) R.string.common_vdsl);
                    this.f65842o.setXdslMode(DslMode.VDSL);
                    this.f65840m.f81326v1.setVisibility(8);
                    tPTwoLineItemView = this.f65840m.f81329x1;
                    tPTwoLineItemView.K(false);
                }
                c3();
            }
            tPTwoLineItemView2.K(true);
            c3();
        }
        iPTVWanBean.setDialType(str);
        this.f65840m.W.setVisibility(8);
        tPTwoLineItemView = this.f65840m.K;
        tPTwoLineItemView.K(false);
        c3();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void n3(int r5) {
        /*
            r4 = this;
            r0 = 8
            r1 = 0
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.f81321r
            if (r5 > 0) goto L_0x0014
            r2.setVisibility(r0)
        L_0x000c:
            gk.de r2 = r4.f65840m
            android.view.View r2 = r2.f81323t
            r2.setVisibility(r0)
            goto L_0x0061
        L_0x0014:
            r2.setVisibility(r1)
            gk.de r2 = r4.f65840m
            android.view.View r2 = r2.f81317n
            r2.setVisibility(r1)
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.J
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x005a
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.V1
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x005a
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.f81306d
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x005a
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.L
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x005a
            gk.de r2 = r4.f65840m
            com.tplink.design.card.TPConstraintCardView r2 = r2.f81304b2
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x005a
            gk.de r2 = r4.f65840m
            com.tplink.design.list.TPListSectionView r2 = r2.f81308f
            int r2 = r2.getVisibility()
            if (r2 != r0) goto L_0x000c
        L_0x005a:
            gk.de r0 = r4.f65840m
            android.view.View r0 = r0.f81323t
            r0.setVisibility(r1)
        L_0x0061:
            if (r5 <= 0) goto L_0x0090
            java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> r0 = r4.f65847t
            r0.clear()
            r0 = r1
        L_0x0069:
            if (r0 >= r5) goto L_0x0089
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r2 = new com.tplink.tpm5.component.more.vlan.bean.DevicePortItem
            r2.<init>(r0)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r3 = r4.f65839l
            com.tplink.apps.network.manager.model.GenericDevice r3 = r3.A()
            if (r3 == 0) goto L_0x0081
            com.tplink.tpm5.component.more.vlan.viewmodel.i r3 = r4.f65839l
            com.tplink.apps.network.manager.model.GenericDevice r3 = r3.A()
            r2.setDevice(r3)
        L_0x0081:
            java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> r3 = r4.f65847t
            r3.add(r2)
            int r0 = r0 + 1
            goto L_0x0069
        L_0x0089:
            oi.e r5 = r4.f65845r
            java.util.List<com.tplink.tpm5.component.more.vlan.bean.DevicePortItem> r0 = r4.f65847t
            r5.h(r0, r1)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.n3(int):void");
    }

    private void o2(Intent intent) {
        DevicePortItem devicePortItem = (DevicePortItem) intent.getSerializableExtra(M);
        if (devicePortItem != null) {
            for (DevicePortItem next : this.f65847t) {
                if (devicePortItem.getIndex() == next.getIndex()) {
                    next.setDevice(devicePortItem.getDevice());
                    next.setPortIds(devicePortItem.getPortIds());
                    next.setPort(devicePortItem.getPort());
                    next.setDevice(devicePortItem.getDevice());
                }
            }
        }
        i iVar = this.f65839l;
        F3(this.f65847t, iVar.S(iVar.q((DevicePortItem) null, this.f65844q, this.f65847t)));
        a2();
    }

    private void o3() {
        new x2.b(requireContext()).m(R.string.advanced_iptv_port_conflict_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void p2(Intent intent) {
        i.c cVar;
        String stringExtra = intent.getStringExtra(VlanSettingActivity.S);
        if (!TextUtils.isEmpty(stringExtra) && (cVar = this.f65851x.get(stringExtra)) != null) {
            I3(cVar);
            a2();
        }
    }

    private void p3() {
        new x2.b(requireContext()).m(R.string.advanced_iptv_port_conflict_with_wan_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void q2(Intent intent) {
        String stringExtra = intent.getStringExtra("username");
        String stringExtra2 = intent.getStringExtra(CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.setUsername(stringExtra);
        userInfoBean.setPassword(stringExtra2);
        if (!TextUtils.isEmpty(stringExtra) || !TextUtils.isEmpty(stringExtra2)) {
            this.f65840m.W.setContentText(stringExtra);
        } else {
            this.f65840m.W.setContentText((int) R.string.common_optional);
        }
        this.f65842o.setUserInfo(userInfoBean);
        c3();
    }

    private void q3(DevicePortItem devicePortItem) {
        if (this.f65839l.X()) {
            k2(devicePortItem);
        } else {
            i2(devicePortItem);
        }
    }

    /* access modifiers changed from: private */
    public void r2(Integer num) {
        int i10;
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            if (getActivity() != null) {
                getActivity().finish();
            }
        } else if (num.intValue() == -3602) {
            com.tplink.design.dialog.b.d();
            w3();
        } else if (num.intValue() == -3603) {
            com.tplink.design.dialog.b.d();
            d3();
        } else {
            if (num.intValue() == -3604) {
                com.tplink.design.dialog.b.d();
                i10 = R.string.common_vpi_vci_conflict_with;
            } else if (num.intValue() == -3605) {
                com.tplink.design.dialog.b.d();
                p3();
                return;
            } else {
                int intValue = num.intValue();
                com.tplink.design.dialog.b.d();
                if (intValue == -3606) {
                    o3();
                    return;
                }
                i10 = R.string.common_save_failed;
            }
            nk.b.D(getString(i10), getView());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0079 A[LOOP:0: B:24:0x0073->B:26:0x0079, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r3(boolean r5, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0007
            r4.n3(r0)
            return
        L_0x0007:
            r5 = 3
            if (r6 == 0) goto L_0x0089
            com.tplink.tpm5.component.more.vlan.viewmodel.i r1 = r4.f65839l
            boolean r1 = r1.X()
            if (r1 == 0) goto L_0x0025
            java.lang.Integer r5 = r6.getMaxPort()
            if (r5 == 0) goto L_0x0021
            java.lang.Integer r5 = r6.getMaxPort()
            int r5 = r5.intValue()
            goto L_0x0025
        L_0x0021:
            r4.n3(r0)
            goto L_0x0028
        L_0x0025:
            r4.n3(r5)
        L_0x0028:
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r5 = r6.getUplinkPort()
            java.util.List r1 = r6.getPorts()
            if (r1 == 0) goto L_0x003c
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.List r2 = r6.getPorts()
            r1.<init>(r2)
            goto L_0x0041
        L_0x003c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0041:
            if (r5 == 0) goto L_0x005e
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port r2 = new com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean$Port
            r2.<init>()
            java.lang.String r3 = r5.getDeviceId()
            r2.setDeviceId(r3)
            int r3 = r5.getPortId()
            if (r3 != 0) goto L_0x0057
            r3 = 1
            goto L_0x0058
        L_0x0057:
            r3 = r0
        L_0x0058:
            r2.setPortId(r3)
            r1.add(r2)
        L_0x005e:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r2 = r4.f65839l
            boolean r1 = r2.l0(r1)
            com.tplink.tpm5.component.more.vlan.viewmodel.i r2 = r4.f65839l
            java.util.List r6 = r6.getPorts()
            android.util.SparseArray r6 = r2.p(r6)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0073:
            int r3 = r6.size()
            if (r0 >= r3) goto L_0x0085
            java.lang.Object r3 = r6.valueAt(r0)
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r3 = (com.tplink.tpm5.component.more.vlan.bean.DevicePortItem) r3
            r2.add(r3)
            int r0 = r0 + 1
            goto L_0x0073
        L_0x0085:
            r4.F3(r2, r1)
            goto L_0x00ad
        L_0x0089:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r6 = r4.f65839l
            boolean r6 = r6.X()
            if (r6 == 0) goto L_0x009f
            com.tplink.tpm5.component.more.vlan.viewmodel.i r6 = r4.f65839l
            com.tplink.tpm5.component.more.vlan.repository.bo.IPTVWanBean r1 = r4.f65842o
            boolean r6 = r6.o0(r1)
            if (r6 != 0) goto L_0x009f
            r4.n3(r0)
            goto L_0x00a2
        L_0x009f:
            r4.n3(r5)
        L_0x00a2:
            com.tplink.tpm5.component.more.vlan.viewmodel.i r5 = r4.f65839l
            r6 = 0
            boolean r5 = r5.l0(r6)
            r4.F3(r6, r5)
            r5 = r6
        L_0x00ad:
            if (r5 == 0) goto L_0x00b7
            com.tplink.tpm5.component.more.vlan.viewmodel.i r6 = r4.f65839l
            com.tplink.tpm5.component.more.vlan.bean.DevicePortItem r5 = r6.t(r5)
            r4.f65844q = r5
        L_0x00b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vlan.view.VlanWithIPTVSettingFragment.r3(boolean, com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean):void");
    }

    private void s2() {
        this.f65840m.V1.setVisibility(8);
        this.f65840m.J.setVisibility(8);
        this.f65840m.f81318o.setVisibility(8);
    }

    private void s3() {
        new x2.b(requireContext()).m(R.string.advanced_vlan_tag_at_least_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void t2() {
        InputMethodManager inputMethodManager;
        if (getActivity() != null && (inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method")) != null && getActivity().getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
        }
    }

    private void t3() {
        c1();
    }

    private void u2() {
        this.f65840m.f81307e.setEnabled(this.f65839l.r0());
        this.f65840m.f81307e.getTitle().setText(this.f65839l.d0() ? R.string.advanced_iptv_title : R.string.advanced_iptv_vlan_hint);
        this.f65840m.f81307e.setActionCheckedChangeListener(new r(this));
        this.f65840m.f81329x1.setEnabled(this.f65839l.r0());
        this.f65840m.f81329x1.setOnClickListener(new s(this));
        this.f65840m.f81303b1.setEnabled(this.f65839l.r0());
        this.f65840m.f81303b1.addTextChangedListener(this.H);
        this.f65840m.Y.setEnabled(this.f65839l.r0());
        this.f65840m.Y.addTextChangedListener(this.I);
        this.f65840m.K.setEnabled(this.f65839l.r0());
        this.f65840m.K.setOnClickListener(new t(this));
        this.f65840m.W.setEnabled(this.f65839l.r0());
        this.f65840m.W.setOnClickListener(new u(this));
        this.f65840m.f81319p.setEnabled(this.f65839l.r0());
        this.f65840m.f81319p.setActionCheckedChangeListener(new v(this));
        this.f65840m.f81310h.setEnabled(this.f65839l.r0());
        a3(this.f65840m.f81310h.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 2, 4094));
        this.f65840m.f81310h.addTextChangedListener(this.F);
        this.f65840m.f81310h.setOnFocusChangeListener(this);
        this.f65840m.f81314k.setEnabled(this.f65839l.r0());
        a3(this.f65840m.f81314k.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 0, 7));
        this.f65840m.f81314k.addTextChangedListener(this.G);
        this.f65840m.f81314k.setOnFocusChangeListener(this);
        this.f65840m.f81320q.setEnabled(this.f65839l.r0());
        this.f65840m.f81320q.setActionCheckedChangeListener(new w(this));
        this.f65845r = new oi.e(getContext(), (List<DevicePortItem>) null, false);
        this.f65840m.f81322s.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f65840m.f81322s.setAdapter(this.f65845r);
        if (this.f65839l.r0()) {
            this.f65845r.g(new x(this));
        } else {
            this.f65845r.g((View.OnClickListener) null);
        }
    }

    private void u3(String str) {
        nk.b.D(str, getView());
    }

    private void v2() {
        if (this.f65839l.U()) {
            boolean I2 = this.f65840m.f81330y.I();
            this.f65840m.f81330y.getActionSwitch().setVisibility(8);
            TPTwoLineItemView tPTwoLineItemView = this.f65840m.f81330y;
            int i10 = R.string.common_on;
            tPTwoLineItemView.setContentText(I2 ? R.string.common_on : R.string.common_off);
            this.f65840m.f81330y.getContent().setVisibility(0);
            boolean I3 = this.f65840m.G.I();
            this.f65840m.G.getActionSwitch().setVisibility(8);
            this.f65840m.G.setContentText(I3 ? R.string.common_on : R.string.common_off);
            this.f65840m.G.getContent().setVisibility(0);
            boolean I4 = this.f65840m.H.I();
            this.f65840m.H.getActionSwitch().setVisibility(8);
            this.f65840m.H.setContentText(I4 ? R.string.common_on : R.string.common_off);
            this.f65840m.H.getContent().setVisibility(0);
            boolean I5 = this.f65840m.f81307e.I();
            this.f65840m.f81307e.getActionSwitch().setVisibility(8);
            this.f65840m.f81307e.setContentText(I5 ? R.string.common_on : R.string.common_off);
            this.f65840m.f81307e.getContent().setVisibility(0);
            boolean I6 = this.f65840m.f81319p.I();
            this.f65840m.f81319p.getActionSwitch().setVisibility(8);
            this.f65840m.f81319p.setContentText(I6 ? R.string.common_on : R.string.common_off);
            this.f65840m.f81319p.getContent().setVisibility(0);
            boolean I7 = this.f65840m.f81320q.I();
            this.f65840m.f81320q.getActionSwitch().setVisibility(8);
            TPTwoLineItemView tPTwoLineItemView2 = this.f65840m.f81320q;
            if (!I7) {
                i10 = R.string.common_off;
            }
            tPTwoLineItemView2.setContentText(i10);
            this.f65840m.f81320q.getContent().setVisibility(0);
            return;
        }
        this.f65840m.f81330y.getActionSwitch().setVisibility(0);
        this.f65840m.f81330y.getContent().setVisibility(8);
        this.f65840m.G.getActionSwitch().setVisibility(0);
        this.f65840m.G.getContent().setVisibility(8);
        this.f65840m.H.getActionSwitch().setVisibility(0);
        this.f65840m.H.getContent().setVisibility(8);
        this.f65840m.f81307e.getActionSwitch().setVisibility(0);
        this.f65840m.f81307e.getContent().setVisibility(8);
        this.f65840m.f81319p.getActionSwitch().setVisibility(0);
        this.f65840m.f81319p.getContent().setVisibility(8);
        this.f65840m.f81320q.getActionSwitch().setVisibility(0);
        this.f65840m.f81320q.getContent().setVisibility(8);
    }

    private void v3(boolean z10, boolean z11) {
        boolean z12;
        EnumVLANMode enumVLANMode;
        if (this.f65851x.size() <= 1) {
            y2();
        }
        i.c cVar = this.f65851x.get(this.f65840m.A.getContent().getText().toString());
        if (cVar != null) {
            this.f65843p = cVar.p();
        }
        int i10 = 8;
        this.f65840m.f81332z.setVisibility(z10 ? 0 : 8);
        if (!z10 || cVar == null || this.f65843p != null) {
            boolean z13 = this.f65843p == EnumVLANMode.CUSTOM;
            boolean z14 = (!z10 || cVar == null || (cVar.k() == null && this.f65843p == null && (this.f65839l.m() == null || this.f65839l.m().getIptvVlanPriority() == null || this.f65839l.m().getVlanId() == -1 || this.f65839l.m().getIptvVlanPriority().intValue() == -1)) || this.f65843p == EnumVLANMode.BRIDGE) ? false : true;
            if (z10 && (enumVLANMode = this.f65843p) != EnumVLANMode.BRIDGE && (z13 || ((enumVLANMode != null && !enumVLANMode.getIptvIspName().isEmpty()) || !(this.f65843p != null || cVar == null || cVar.k() == null || cVar.k().g().intValue() == -1 || cVar.k().f().intValue() == -1)))) {
                g3(true, z13 || this.f65839l.Y());
                if (!z13) {
                    z12 = this.f65839l.a0();
                }
                y3(z14, z13);
            } else {
                g3(false, z13 || this.f65839l.Y());
                z12 = z10 && (this.f65843p == EnumVLANMode.BRIDGE) && this.f65839l.a0();
            }
            r3(z12, this.f65839l.E());
            y3(z14, z13);
        } else {
            I3(cVar);
        }
        TextView textView = this.f65840m.f81305c;
        if (this.f65839l.i0()) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        if (!z10) {
            t2();
        }
        if (!this.f65846s && z11) {
            this.f65846s = true;
        }
        a2();
    }

    private void w2() {
        this.f65840m.X.f22378b.setTitle((int) R.string.advanced_iptv_vlan_title);
        j1(this.f65840m.X.f22378b);
    }

    private void w3() {
        new x2.b(requireContext()).m(R.string.advanced_vlan_vlan_id_conflict_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void x2() {
        int i10;
        TextView textView;
        int i11;
        TextView textView2;
        int i12 = 0;
        if (this.f65839l.x0()) {
            this.f65840m.S.getRoot().setVisibility(0);
        }
        this.f65840m.f81330y.setEnabled(this.f65839l.r0());
        this.f65840m.f81330y.setEnabled(this.f65839l.r0());
        this.f65840m.f81330y.setActionCheckedChangeListener(new e0(this));
        this.f65840m.A.setContentText((int) R.string.onboarding_wan_isp_profile_empty);
        this.f65840m.A.setEnabled(this.f65839l.r0());
        this.f65840m.A.setOnClickListener(new f0(this));
        if (this.f65839l.X() || this.f65839l.b0()) {
            textView = this.f65840m.f81305c;
            i10 = R.string.vlan_iptv_fap_iptv_port_tip;
        } else {
            textView = this.f65840m.f81305c;
            i10 = R.string.vlan_iptv_mode_port_tip;
        }
        textView.setText(i10);
        if (this.f65839l.e0()) {
            this.f65840m.f81302b.setText(com.tplink.tpm5.util.spannable.d.H().p(requireContext(), R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.t(this), nk.b.w(this), new g0(this)));
            this.f65840m.f81302b.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.f65839l.n0()) {
                textView2 = this.f65840m.f81302b;
                i11 = R.string.advanced_feature_disable_hint;
            } else {
                textView2 = this.f65840m.f81302b;
                i11 = R.string.advanced_feature_manager_disable_hint;
            }
            textView2.setText(i11);
        }
        this.f65840m.f81302b.setVisibility((this.f65839l.f0() || this.f65839l.x0()) ? 8 : 0);
        this.f65840m.Q.setOnClickListener(new h0(this));
        z2();
        u2();
        if (this.f65839l.W()) {
            v2();
            boolean U = this.f65839l.U();
            this.f65840m.P.setVisibility(U ? 0 : 8);
            TPUnderlineButton tPUnderlineButton = this.f65840m.Q;
            if (!U) {
                i12 = 8;
            }
            tPUnderlineButton.setVisibility(i12);
        }
    }

    private void x3() {
        String string = getString(R.string.advanced_vlan_error_hint, 1, 4094);
        if (this.f65840m.f81325v.getVisibility() == 0) {
            this.f65840m.f81325v.setError((CharSequence) string);
        }
        u3(string);
    }

    private void y2() {
        Map<String, i.c> map;
        String iptvAlternativeName;
        List<i.c> B2 = this.f65839l.B();
        this.f65850w.clear();
        for (i.c next : B2) {
            String j10 = next.j();
            this.f65850w.add(j10);
            this.f65851x.put(j10, next);
            if (next.p() == null) {
                map = this.f65852y;
                iptvAlternativeName = next.k().a();
            } else {
                if (!TextUtils.isEmpty(next.p().getIptvIspName())) {
                    this.f65852y.put(next.p().getIptvIspName(), next);
                }
                if (!TextUtils.isEmpty(next.p().getIptvAlternativeName())) {
                    map = this.f65852y;
                    iptvAlternativeName = next.p().getIptvAlternativeName();
                }
            }
            map.put(iptvAlternativeName, next);
        }
    }

    private void y3(boolean z10, boolean z11) {
        if (z10) {
            TPListSectionView tPListSectionView = this.f65840m.I;
            if (z11) {
                tPListSectionView.setVisibility(8);
                this.f65840m.F.setVisibility(0);
                this.f65840m.f81327w.setVisibility(8);
                this.f65840m.D.setVisibility(8);
                B3(this.f65840m.G.I(), false);
                return;
            }
            tPListSectionView.setVisibility(0);
            this.f65840m.F.setVisibility(8);
            this.f65840m.f81327w.setVisibility(0);
            this.f65840m.f81325v.setVisibility(8);
            this.f65840m.D.setVisibility(0);
        } else {
            this.f65840m.I.setVisibility(8);
            this.f65840m.F.setVisibility(8);
            this.f65840m.f81327w.setVisibility(8);
            this.f65840m.f81325v.setVisibility(8);
            this.f65840m.D.setVisibility(8);
        }
        this.f65840m.C.setVisibility(8);
        this.f65840m.H.setVisibility(8);
        this.f65840m.D.K(false);
    }

    private void z2() {
        this.f65840m.G.setEnabled(this.f65839l.r0());
        this.f65840m.G.setActionCheckedChangeListener(new c0(this));
        this.f65840m.f81325v.setEnabled(this.f65839l.r0());
        a3(this.f65840m.f81325v.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 1, 4094));
        this.f65840m.f81325v.addTextChangedListener(this.D);
        this.f65840m.f81325v.setOnFocusChangeListener(this);
        this.f65840m.C.setEnabled(this.f65839l.r0());
        a3(this.f65840m.C.getEditText(), getString(R.string.advanced_vlan_error_range_hint_format, 0, 7));
        this.f65840m.C.addTextChangedListener(this.E);
        this.f65840m.C.setOnFocusChangeListener(this);
        this.f65840m.H.setEnabled(this.f65839l.r0());
        this.f65840m.H.setActionCheckedChangeListener(new d0(this));
    }

    private void z3() {
        new x2.b(requireContext()).m(R.string.advanced_vlan_iptv_migrate_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return this.f65839l.u0(this.f65840m.f81330y.I(), this.f65840m.f81307e.I(), this.f65840m.H.I(), this.f65840m.f81320q.I(), this.f65851x.get(this.f65840m.A.getContent().getText().toString()), this.f65839l.x(this.f65847t));
    }

    /* access modifiers changed from: protected */
    /* renamed from: V1 */
    public de q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f65840m = de.d(layoutInflater, viewGroup, false);
        this.f65839l = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(i.class);
        w2();
        y2();
        x2();
        return this.f65840m;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f65839l.J().j(getViewLifecycleOwner(), new p(this));
        this.f65839l.L().j(getViewLifecycleOwner(), new q(this));
    }

    public boolean m() {
        U1();
        return true;
    }

    public void onCreate(Bundle bundle) {
        IPTVWanBean iPTVWanBean;
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        if (bundle != null && (iPTVWanBean = (IPTVWanBean) bundle.getSerializable(W)) != null) {
            this.f65842o = iPTVWanBean;
        }
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f65841n = findItem;
        findItem.setEnabled(false);
        this.f65841n.setVisible(this.f65839l.r0());
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public void onFocusChange(View view, boolean z10) {
        if (z10 && !this.f65846s) {
            this.f65846s = true;
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.f65839l.x0()) {
                e1(this.f65840m.getRoot());
            } else {
                t2();
                Z2();
            }
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        U1();
        return true;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        IPTVWanBean iPTVWanBean = this.f65842o;
        if (iPTVWanBean != null) {
            bundle.putSerializable(W, iPTVWanBean);
        }
    }
}
