package com.tplink.tpm5.component.network.qos.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.viewmodel.q;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumBandwidthMode;
import com.tplink.tpm5.component.network.qos.viewmodel.y;
import com.tplink.tpm5.util.spannable.d;
import gk.ur;
import gm.l;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.d1;

public class QosBandwidthFragment extends BaseMvvmModalSheet<ur> {
    private static final String G5 = "extras_download_speed";
    private static final String G6 = "extras_network_priority_support";
    private static final String M5 = "extras_upload_speed";
    private static final String P7 = "extras_network_acceleration_selected";
    private static final int P9 = 1024;
    private static final String S4 = "extras_bandwidth_guide_show";
    private static final String S7 = "extras_client_acceleration_selected";

    /* renamed from: cc  reason: collision with root package name */
    public static final int f74398cc = 10240000;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f74399dc = 307200;

    /* renamed from: sa  reason: collision with root package name */
    public static final int f74400sa = 1048576000;
    private boolean E3 = false;
    private q E4;
    private y M3;
    private sb.c M4;
    private boolean O2 = true;
    private c V1;
    private boolean V2 = false;

    /* renamed from: b2  reason: collision with root package name */
    private int f74401b2 = -1;

    /* renamed from: i2  reason: collision with root package name */
    private int f74402i2 = -1;

    /* renamed from: v2  reason: collision with root package name */
    private long f74403v2 = 5120;

    /* renamed from: w2  reason: collision with root package name */
    private long f74404w2 = 10240;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f74405w3 = false;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f74406x2 = false;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f74407y2 = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            QosBandwidthFragment qosBandwidthFragment = QosBandwidthFragment.this;
            qosBandwidthFragment.O4(editable, ((ur) qosBandwidthFragment.Y).f85794i);
            ((ur) QosBandwidthFragment.this.Y).f85794i.setError((CharSequence) null);
            QosBandwidthFragment.this.b4();
            ((ur) QosBandwidthFragment.this.Y).f85804s.setVisibility(8);
            QosBandwidthFragment.this.L4();
            QosBandwidthFragment.this.M4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QosBandwidthFragment qosBandwidthFragment = QosBandwidthFragment.this;
            qosBandwidthFragment.O4(charSequence, ((ur) qosBandwidthFragment.Y).f85794i);
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            QosBandwidthFragment qosBandwidthFragment = QosBandwidthFragment.this;
            qosBandwidthFragment.O4(editable, ((ur) qosBandwidthFragment.Y).f85793h);
            ((ur) QosBandwidthFragment.this.Y).f85793h.setError((CharSequence) null);
            ((ur) QosBandwidthFragment.this.Y).f85789d.setVisibility(8);
            QosBandwidthFragment.this.b4();
            QosBandwidthFragment.this.I4();
            QosBandwidthFragment.this.J4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QosBandwidthFragment qosBandwidthFragment = QosBandwidthFragment.this;
            qosBandwidthFragment.O4(charSequence, ((ur) qosBandwidthFragment.Y).f85793h);
        }
    }

    public interface c {
        void e();

        void f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(DialogInterface dialogInterface, int i10) {
        this.E4.p();
        W4();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(Boolean bool) {
        this.f74407y2 = bool != null && bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C4(k kVar) {
        if (kVar != null) {
            c5((BandWidthBean) kVar.c());
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D4(SpeedTestBean speedTestBean) {
        if (speedTestBean != null) {
            d5(speedTestBean);
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E4(Boolean bool) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (Boolean.TRUE.equals(bool)) {
            c cVar = this.V1;
            if (cVar != null) {
                cVar.e();
            }
            dismiss();
            return;
        }
        nk.b.B(getDialog(), getString(R.string.qos_bandwidth_set_fail_alert), W0() != null ? W0().getMeasuredHeight() : 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String G4() {
        return ((ur) this.Y).f85800o.getText().toString();
    }

    private void H4() {
        TPTextField tPTextField;
        String string;
        long e42 = e4(((ur) this.Y).f85793h.getText().trim());
        if (!((ur) this.Y).f85793h.getText().trim().isEmpty()) {
            if (e42 < 1024) {
                tPTextField = ((ur) this.Y).f85793h;
                string = getString(R.string.network_qos_bandwidth_at_least, 1);
            } else {
                int i10 = this.f74402i2;
                if (i10 == -1 && e42 > 1048576000) {
                    tPTextField = ((ur) this.Y).f85793h;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, mj.a.f87195d + getString(R.string.common_unit_mbps_title));
                } else if (i10 != -1 && e42 > ((long) i10)) {
                    tPTextField = ((ur) this.Y).f85793h;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, (this.f74402i2 / 1024) + getString(R.string.common_unit_mbps_title));
                } else {
                    return;
                }
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    /* access modifiers changed from: private */
    public void I4() {
        String str;
        TPTextField tPTextField;
        long e42 = e4(((ur) this.Y).f85793h.getText().trim());
        if (!((ur) this.Y).f85793h.getText().trim().isEmpty() && e42 > 1024) {
            int i10 = this.f74402i2;
            if (i10 == -1 && e42 > 1048576000) {
                tPTextField = ((ur) this.Y).f85793h;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, mj.a.f87195d + getString(R.string.common_unit_mbps_title));
            } else if (i10 == -1 || e42 <= ((long) i10)) {
                tPTextField = ((ur) this.Y).f85793h;
                str = null;
            } else {
                tPTextField = ((ur) this.Y).f85793h;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, (this.f74402i2 / 1024) + getString(R.string.common_unit_mbps_title));
            }
            tPTextField.setError((CharSequence) str);
        }
        if (this.O2 && ((ur) this.Y).f85793h.getError() == null && e42 > 307200 && this.M3.x()) {
            ((ur) this.Y).f85790e.setText(R.string.network_qos_bandwidth_m4_poland_tip);
            ((ur) this.Y).f85789d.setVisibility(0);
            ((ur) this.Y).getRoot().announceForAccessibility(((ur) this.Y).f85790e.getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public void J4() {
        int i10;
        TextView textView;
        if (((ur) this.Y).f85793h.getError() == null) {
            long e42 = e4(((ur) this.Y).f85793h.getText().trim());
            if (this.O2 && e42 > 307200 && this.M3.x()) {
                textView = ((ur) this.Y).f85790e;
                i10 = R.string.network_qos_bandwidth_m4_poland_tip;
            } else if (e42 > this.f74404w2 || e42 < 1024) {
                ((ur) this.Y).f85789d.setVisibility(8);
                return;
            } else {
                textView = ((ur) this.Y).f85790e;
                i10 = R.string.network_qos_min_bandwidth;
            }
            textView.setText(i10);
            ((ur) this.Y).f85789d.setVisibility(0);
            ((ur) this.Y).getRoot().announceForAccessibility(((ur) this.Y).f85790e.getText().toString());
        }
    }

    private void K4() {
        TPTextField tPTextField;
        String string;
        long e42 = e4(((ur) this.Y).f85794i.getText().trim());
        if (!((ur) this.Y).f85794i.getText().trim().isEmpty()) {
            if (e42 < 1024) {
                tPTextField = ((ur) this.Y).f85794i;
                string = getString(R.string.network_qos_bandwidth_at_least, 1);
            } else {
                int i10 = this.f74401b2;
                if (i10 == -1 && e42 > 1048576000) {
                    tPTextField = ((ur) this.Y).f85794i;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, mj.a.f87195d + getString(R.string.common_unit_mbps_title));
                } else if (i10 != -1 && e42 > ((long) i10)) {
                    tPTextField = ((ur) this.Y).f85794i;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, (this.f74401b2 / 1024) + getString(R.string.common_unit_mbps_title));
                } else {
                    return;
                }
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    /* access modifiers changed from: private */
    public void L4() {
        String str;
        TPTextField tPTextField;
        long e42 = e4(((ur) this.Y).f85794i.getText().trim());
        if (!((ur) this.Y).f85794i.getText().trim().isEmpty() && e42 > 1024) {
            int i10 = this.f74401b2;
            if (i10 == -1 && e42 > 1048576000) {
                tPTextField = ((ur) this.Y).f85794i;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, mj.a.f87195d + getString(R.string.common_unit_mbps_title));
            } else if (i10 == -1 || e42 <= ((long) i10)) {
                tPTextField = ((ur) this.Y).f85794i;
                str = null;
            } else {
                tPTextField = ((ur) this.Y).f85794i;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, (this.f74401b2 / 1024) + getString(R.string.common_unit_mbps_title));
            }
            tPTextField.setError((CharSequence) str);
        }
        if (this.O2 && ((ur) this.Y).f85794i.getError() == null && e42 > 307200 && this.M3.x()) {
            ((ur) this.Y).f85805t.setText(R.string.network_qos_bandwidth_m4_poland_tip);
            ((ur) this.Y).f85804s.setVisibility(0);
            ((ur) this.Y).getRoot().announceForAccessibility(((ur) this.Y).f85805t.getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public void M4() {
        int i10;
        TextView textView;
        if (((ur) this.Y).f85794i.getError() == null) {
            long e42 = e4(((ur) this.Y).f85794i.getText().trim());
            if (this.O2 && e42 > 307200 && this.M3.x()) {
                textView = ((ur) this.Y).f85805t;
                i10 = R.string.network_qos_bandwidth_m4_poland_tip;
            } else if (e42 > this.f74403v2 || e42 < 1024) {
                ((ur) this.Y).f85804s.setVisibility(8);
                return;
            } else {
                textView = ((ur) this.Y).f85805t;
                i10 = R.string.network_qos_min_bandwidth;
            }
            textView.setText(i10);
            ((ur) this.Y).f85804s.setVisibility(0);
            ((ur) this.Y).getRoot().announceForAccessibility(((ur) this.Y).f85805t.getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public void O4(CharSequence charSequence, TPTextField tPTextField) {
        if (charSequence != null && charSequence.length() != 0) {
            if (charSequence.toString().contains(com.alibaba.android.arouter.utils.b.f17338h) && charSequence.length() - charSequence.toString().indexOf(46) > 3) {
                charSequence = charSequence.toString().subSequence(0, charSequence.toString().indexOf(46) + 3);
                tPTextField.getEditText().setText(charSequence);
                tPTextField.getEditText().setSelection(tPTextField.getText().length());
            }
            if (com.alibaba.android.arouter.utils.b.f17338h.equals(charSequence.toString().trim())) {
                charSequence = "0" + charSequence;
                tPTextField.getEditText().setText(charSequence);
                tPTextField.getEditText().setSelection(2);
            }
            if (charSequence.toString().startsWith("0") && charSequence.toString().trim().length() > 1 && charSequence.toString().charAt(1) != '.') {
                tPTextField.getEditText().setText(charSequence.subSequence(0, 1));
                tPTextField.getEditText().setSelection(1);
            }
        }
    }

    private void P4(int i10, int i11) {
        com.tplink.libtputility.platform.a.m(getActivity());
        if (getContext() != null) {
            BandWidthBean bandWidthBean = new BandWidthBean();
            bandWidthBean.setEnable(true);
            bandWidthBean.setHasSetBandwidth(true);
            bandWidthBean.setBandwidthMode(EnumBandwidthMode.CUSTOM);
            bandWidthBean.setUpstreamBandwidth(i10);
            bandWidthBean.setDownstreamBandwidth(i11);
            if (this.V2 && this.f74405w3) {
                QosNetworkServiceFragment.R3(bandWidthBean, this.E3, false).show(getParentFragmentManager(), QosNetworkServiceFragment.class.getName());
            } else if (this.O2) {
                Bundle bundle = new Bundle();
                bundle.putSerializable(QosModeGuideFragment.f74433y2, bandWidthBean);
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Class<QosClientSelectGuideFragment> cls = QosClientSelectGuideFragment.class;
                QosClientSelectGuideFragment qosClientSelectGuideFragment = (QosClientSelectGuideFragment) parentFragmentManager.G0().a(requireContext().getClassLoader(), cls.getName());
                qosClientSelectGuideFragment.setCancelable(false);
                qosClientSelectGuideFragment.setArguments(bundle);
                qosClientSelectGuideFragment.show(parentFragmentManager, cls.getName());
            } else {
                if (this.M3.v()) {
                    this.M3.O(requireContext(), i10, i11);
                } else {
                    this.M3.P(bandWidthBean);
                }
                com.tplink.design.dialog.b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            }
        }
    }

    public static QosBandwidthFragment Q4(Context context, FragmentManager fragmentManager, boolean z10) {
        Class<QosBandwidthFragment> cls = QosBandwidthFragment.class;
        QosBandwidthFragment qosBandwidthFragment = (QosBandwidthFragment) fragmentManager.G0().a(context.getClassLoader(), cls.getName());
        Bundle bundle = new Bundle();
        bundle.putBoolean(S4, z10);
        qosBandwidthFragment.setArguments(bundle);
        qosBandwidthFragment.setCancelable(false);
        qosBandwidthFragment.show(fragmentManager, cls.getName());
        return qosBandwidthFragment;
    }

    public static QosBandwidthFragment R4(Context context, FragmentManager fragmentManager, boolean z10, Long l10, Long l11) {
        Class<QosBandwidthFragment> cls = QosBandwidthFragment.class;
        QosBandwidthFragment qosBandwidthFragment = (QosBandwidthFragment) fragmentManager.G0().a(context.getClassLoader(), cls.getName());
        Bundle bundle = new Bundle();
        bundle.putBoolean(S4, z10);
        bundle.putLong(G5, l10.longValue());
        bundle.putLong(M5, l11.longValue());
        qosBandwidthFragment.setArguments(bundle);
        qosBandwidthFragment.setCancelable(false);
        qosBandwidthFragment.show(fragmentManager, cls.getName());
        return qosBandwidthFragment;
    }

    public static QosBandwidthFragment S4(Context context, FragmentManager fragmentManager, boolean z10, boolean z11, boolean z12) {
        Class<QosBandwidthFragment> cls = QosBandwidthFragment.class;
        QosBandwidthFragment qosBandwidthFragment = (QosBandwidthFragment) fragmentManager.G0().a(context.getClassLoader(), cls.getName());
        Bundle bundle = new Bundle();
        bundle.putBoolean(G6, z10);
        bundle.putBoolean(P7, z11);
        bundle.putBoolean(S7, z12);
        qosBandwidthFragment.setArguments(bundle);
        qosBandwidthFragment.setCancelable(false);
        qosBandwidthFragment.show(fragmentManager, cls.getName());
        return qosBandwidthFragment;
    }

    private void T4(int i10, int i11) {
        new x2.b(requireContext()).m(R.string.network_qos_set_lower_bandwidth_tip).B(R.string.common_continue_anyway, new z2(this, i10, i11)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void U4() {
        if (getDialog() != null) {
            TPSnackBar.p(getDialog().getWindow().getDecorView(), getString(R.string.qos_bandwidth_no_internet_message), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    private void V4() {
        new x2.b(requireContext()).B(R.string.common_leave, new c3(this)).r(R.string.common_stay, (DialogInterface.OnClickListener) null).m(R.string.dashboard_leave_message).O();
    }

    private void W4() {
        if (getContext() != null) {
            this.f74406x2 = true;
            startActivity(new Intent(requireContext(), QoSSpeedTestContainerActivity.class));
        }
    }

    private void X4() {
        androidx.appcompat.app.c a10 = new x2.b(requireContext()).J(R.string.m6_speed_test_privacy_title).n(d.H().p(requireContext(), R.string.m6_speed_test_privacy_message_v2, getString(R.string.about_item_title_privacy), true, nk.b.t(this), nk.b.w(this), new m2(this))).B(R.string.iot_lights_device_not_compatible_continue_text, new n2(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(d.H().I());
        }
    }

    private void Y4() {
        if (getContext() != null) {
            if (!this.f74407y2) {
                U4();
            } else if (!this.E4.K()) {
                X4();
            } else {
                W4();
            }
        }
    }

    private void Z3() {
        for (SpeedTestBean next : this.M3.s()) {
            if (this.f74403v2 < next.getUploadSpeed()) {
                this.f74403v2 = next.getUploadSpeed();
            }
            if (this.f74404w2 < next.getDownloadSpeed()) {
                this.f74404w2 = next.getDownloadSpeed();
            }
        }
    }

    private void Z4() {
        g0 g0Var;
        x xVar;
        LiveData<Boolean> liveData;
        this.M3.n().j(getViewLifecycleOwner(), new o2(this));
        this.M3.p().j(getViewLifecycleOwner(), new p2(this));
        this.E4.D().j(getViewLifecycleOwner(), new q2(this));
        if (this.O2 || this.V2) {
            liveData = this.M3.l();
            xVar = getViewLifecycleOwner();
            g0Var = new r2(this);
        } else {
            liveData = this.M3.q();
            xVar = getViewLifecycleOwner();
            g0Var = new s2(this);
        }
        liveData.j(xVar, g0Var);
    }

    /* access modifiers changed from: private */
    public void a4() {
        if (!p4() || this.V2) {
            c cVar = this.V1;
            if (cVar != null) {
                cVar.f();
            }
            if (isAdded()) {
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        V4();
    }

    private void a5(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null && bandWidthBean.isHasSetBandwidth()) {
            ((ur) this.Y).f85794i.setText(f4(bandWidthBean));
            ((ur) this.Y).f85793h.setText(d4(bandWidthBean));
            ((ur) this.Y).f85794i.getEditText().setSelection(((ur) this.Y).f85794i.getText().length());
            ((ur) this.Y).f85793h.getEditText().setSelection(((ur) this.Y).f85793h.getText().length());
        }
    }

    /* access modifiers changed from: private */
    public void b4() {
        boolean z10 = true;
        if (this.O2) {
            Button button = ((ur) this.Y).f85787b;
            if (!p4() || !n4()) {
                z10 = false;
            }
            button.setEnabled(z10);
            return;
        }
        if (!p4() || !n4()) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    private void b5(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            if (this.M3.v()) {
                bandWidthBean.setUpstreamBandwidthMax(10240000);
                bandWidthBean.setDownstreamBandwidthMax(10240000);
            }
            this.f74401b2 = bandWidthBean.getUpstreamBandwidthMax() == 0 ? -1 : bandWidthBean.getUpstreamBandwidthMax();
            int downstreamBandwidthMax = bandWidthBean.getDownstreamBandwidthMax() == 0 ? -1 : bandWidthBean.getDownstreamBandwidthMax();
            this.f74402i2 = downstreamBandwidthMax;
            if (this.f74401b2 != -1 && downstreamBandwidthMax != -1) {
                ((ur) this.Y).f85794i.setPlaceholderText(getString(R.string.advanced_vlan_error_range_hint_format, 1, Integer.valueOf(this.f74401b2 / 1024)));
                ((ur) this.Y).f85793h.setPlaceholderText(getString(R.string.advanced_vlan_error_range_hint_format, 1, Integer.valueOf(this.f74402i2 / 1024)));
            }
        }
    }

    private void c4() {
        if (getArguments() != null) {
            this.O2 = getArguments().getBoolean(S4, true);
            this.V2 = getArguments().getBoolean(G6, false);
            this.f74405w3 = getArguments().getBoolean(P7, false);
            this.E3 = getArguments().getBoolean(S7, false);
        }
    }

    private void c5(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            a5(bandWidthBean);
        }
        b5(bandWidthBean);
    }

    private void d5(SpeedTestBean speedTestBean) {
        if (this.M3.B(speedTestBean) && this.f74406x2) {
            ((ur) this.Y).f85794i.getEditText().setText(this.M3.t(speedTestBean));
            ((ur) this.Y).f85793h.getEditText().setText(this.M3.r(speedTestBean));
        }
    }

    private long e4(String str) {
        float f10;
        try {
            f10 = Float.parseFloat(str);
        } catch (Exception unused) {
            f10 = 0.0f;
        }
        return (long) (f10 * 1024.0f);
    }

    /* access modifiers changed from: private */
    public void g4() {
        long e42 = e4(((ur) this.Y).f85794i.getText().trim());
        long e43 = e4(((ur) this.Y).f85793h.getText().trim());
        H4();
        J4();
        K4();
        M4();
        if (q4() && o4()) {
            if (e43 <= this.f74404w2 || e42 <= this.f74403v2) {
                T4((int) e42, (int) e43);
            } else {
                P4((int) e42, (int) e43);
            }
        }
    }

    private void h4() {
        com.tplink.libtputility.platform.a.p(requireContext(), "http://www.speedtest.net/privacy");
    }

    private void i4() {
        c5(this.M3.o());
        if (this.M3.E()) {
            Z3();
            this.E4.G();
        }
        if (getArguments() != null) {
            long j10 = getArguments().getLong(G5);
            long j11 = getArguments().getLong(M5);
            if (j10 != 0 && j11 != 0) {
                ((ur) this.Y).f85792g.setVisibility(0);
                ((ur) this.Y).f85807v.setVisibility(0);
                String string = getString(R.string.speed_test_auto_fill_in);
                DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
                DecimalFormat decimalFormat2 = decimalFormat;
                ((ur) this.Y).f85792g.setText(d.H().u(requireContext(), R.string.qos_speed_current_tips, decimalFormat.format((double) (((float) j10) / 1024.0f)), string, true, nk.b.t(this), nk.b.w(this), nk.b.t(this), nk.b.w(this), 0, 0, (d.s) null, new a3(this, decimalFormat, j10)));
                ((ur) this.Y).f85792g.setMovementMethod(LinkMovementMethod.getInstance());
                ((ur) this.Y).f85807v.setText(d.H().u(requireContext(), R.string.qos_speed_current_tips, decimalFormat2.format((double) (((float) j11) / 1024.0f)), string, true, nk.b.t(this), nk.b.w(this), nk.b.t(this), nk.b.w(this), 0, 0, (d.s) null, new b3(this, decimalFormat2, j11)));
                ((ur) this.Y).f85807v.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
    }

    private void j4() {
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        r2(Boolean.TRUE);
        w2(new y2(this));
    }

    private void k4() {
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        r2(Boolean.TRUE);
        w2(new y2(this));
    }

    private void l4() {
        h2(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        w2(new y2(this));
        m2(new t2(this));
    }

    private void m4() {
        int i10;
        TextView textView;
        if (this.O2 || this.V2) {
            ((ur) this.Y).f85787b.setVisibility(0);
        } else {
            ((ur) this.Y).f85787b.setVisibility(8);
        }
        if (this.M3.E()) {
            ((ur) this.Y).f85799n.setText(this.M3.u() ? R.string.qos_connectivity_check_tips : R.string.speed_test_empty_tip);
            ((ur) this.Y).f85802q.setText(this.M3.u() ? R.string.qos_bandwidth_connectivity_check_total_tip : R.string.qos_bandwidth_speed_test_total_tip);
            textView = ((ur) this.Y).f85800o;
            i10 = this.M3.u() ? R.string.connectivity_check_title : R.string.m6_setting_setting_speedtest;
        } else {
            textView = ((ur) this.Y).f85802q;
            i10 = R.string.network_qos_before_bandwidth_set_tip;
        }
        textView.setText(i10);
        ((ur) this.Y).f85787b.setOnClickListener(new u2(this));
        ((ur) this.Y).f85797l.setOnClickListener(new v2(this));
        if (this.M3.A()) {
            ((ur) this.Y).f85798m.setVisibility(0);
        } else {
            ((ur) this.Y).f85798m.setVisibility(8);
        }
        ((ur) this.Y).f85794i.addTextChangedListener(new a());
        ((ur) this.Y).f85794i.getEditText().setOnFocusChangeListener(new w2(this));
        ((ur) this.Y).f85793h.addTextChangedListener(new b());
        ((ur) this.Y).f85793h.getEditText().setOnFocusChangeListener(new x2(this));
        com.tplink.libtputility.platform.a.u(getActivity(), getDialog());
    }

    private boolean n4() {
        return !((ur) this.Y).f85794i.getText().trim().isEmpty() && !((ur) this.Y).f85793h.getText().trim().isEmpty();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001f, code lost:
        r2 = r4.f74402i2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean o4() {
        /*
            r4 = this;
            T r0 = r4.Y
            gk.ur r0 = (gk.ur) r0
            com.tplink.design.text.TPTextField r0 = r0.f85793h
            java.lang.String r0 = r0.getText()
            java.lang.String r0 = r0.trim()
            long r0 = r4.e4(r0)
            r2 = 1024(0x400, double:5.06E-321)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x002b
            r2 = 1048576000(0x3e800000, double:5.180653787E-315)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x002b
            int r2 = r4.f74402i2
            r3 = -1
            if (r2 == r3) goto L_0x0029
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x002b
        L_0x0029:
            r0 = 1
            goto L_0x002c
        L_0x002b:
            r0 = 0
        L_0x002c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment.o4():boolean");
    }

    private boolean p4() {
        return this.M3.z((int) e4(((ur) this.Y).f85794i.getText().trim()), (int) e4(((ur) this.Y).f85793h.getText().trim())) || this.O2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001f, code lost:
        r2 = r4.f74401b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean q4() {
        /*
            r4 = this;
            T r0 = r4.Y
            gk.ur r0 = (gk.ur) r0
            com.tplink.design.text.TPTextField r0 = r0.f85794i
            java.lang.String r0 = r0.getText()
            java.lang.String r0 = r0.trim()
            long r0 = r4.e4(r0)
            r2 = 1024(0x400, double:5.06E-321)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x002b
            r2 = 1048576000(0x3e800000, double:5.180653787E-315)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x002b
            int r2 = r4.f74401b2
            r3 = -1
            if (r2 == r3) goto L_0x0029
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x002b
        L_0x0029:
            r0 = 1
            goto L_0x002c
        L_0x002b:
            r0 = 0
        L_0x002c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment.q4():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(DecimalFormat decimalFormat, long j10, View view) {
        ((ur) this.Y).f85793h.setText(decimalFormat.format((double) (((float) j10) / 1024.0f)));
        ((ur) this.Y).f85793h.getEditText().setSelection(((ur) this.Y).f85793h.getText().length());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(DecimalFormat decimalFormat, long j10, View view) {
        ((ur) this.Y).f85794i.setText(decimalFormat.format((double) (((float) j10) / 1024.0f)));
        ((ur) this.Y).f85794i.getEditText().setSelection(((ur) this.Y).f85794i.getText().length());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QosBandwidthFragment", "lambda$initView$3", new Object[]{view}))) {
            g4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(sb.d.b("com/tplink/tpm5/component/network/qos/view/QosBandwidthFragment", "lambda$initView$4", new Object[]{view}))) {
            Y4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(View view, boolean z10) {
        if (!z10) {
            K4();
            M4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(View view, boolean z10) {
        if (!z10) {
            H4();
            J4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(int i10, int i11, DialogInterface dialogInterface, int i12) {
        P4(i10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(DialogInterface dialogInterface, int i10) {
        c cVar = this.V1;
        if (cVar != null) {
            cVar.f();
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4(View view) {
        h4();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        c4();
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        if (this.V2) {
            k4();
        } else if (this.O2) {
            j4();
        } else {
            l4();
        }
        S1(Integer.valueOf(R.layout.sheet_qos_bandwidth));
    }

    public void N4(c cVar) {
        this.V1 = cVar;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: Y3 */
    public ur G2(@NonNull View view, @Nullable Bundle bundle) {
        return ur.a(view);
    }

    public String d4(BandWidthBean bandWidthBean) {
        return bandWidthBean != null ? new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format((double) (((float) bandWidthBean.getDownstreamBandwidth()) / 1024.0f)) : "";
    }

    public String f4(BandWidthBean bandWidthBean) {
        return bandWidthBean != null ? new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format((double) (((float) bandWidthBean.getUpstreamBandwidth()) / 1024.0f)) : "";
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        a4();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.M3 = (y) new w0((a1) this, (w0.b) new i((Fragment) this)).a(y.class);
        this.E4 = (q) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(q.class);
        m4();
        i4();
        Z4();
        g.g(((ur) this.Y).f85797l).g().r(new l2(this));
    }
}
