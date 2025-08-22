package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.qos.adpater.g;
import com.tplink.tpm5.component.network.qos.bean.QoSModeBean;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.viewmodel.w0;
import gk.xr;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class QosModeGuideFragment extends BaseMvvmModalSheet<xr> {

    /* renamed from: y2  reason: collision with root package name */
    public static final String f74433y2 = "bandWidthBean";
    private w0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private g f74434b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f74435i2;

    /* renamed from: v2  reason: collision with root package name */
    private BandWidthBean f74436v2 = null;

    /* renamed from: w2  reason: collision with root package name */
    private List<ClientBean> f74437w2 = null;

    /* renamed from: x2  reason: collision with root package name */
    private c f74438x2;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74439a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode[] r0 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74439a = r0
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STANDARD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.GAMING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SURFING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CHATING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STEAMING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STREAMING_MEDIA     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.ONLINE_CONFERENCE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SOCIAL     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74439a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosModeGuideFragment.a.<clinit>():void");
        }
    }

    public interface b {
        void a();
    }

    private List<QoSModeBean> A3(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (EnumQosMode qoSModeBean : z10 ? EnumQosMode.getHomeCareEnumQosModeList() : EnumQosMode.getTMEnumQosModeList()) {
            arrayList.add(new QoSModeBean(qoSModeBean, false));
        }
        return arrayList;
    }

    private void B3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f74436v2 = (BandWidthBean) arguments.get(f74433y2);
            this.f74437w2 = (List) arguments.get(v6.a.f35153u);
        }
    }

    private void C3() {
        g gVar = new g(getContext(), A3(this.V1.N()), false, this.V1.N());
        this.f74434b2 = gVar;
        gVar.setHasStableIds(true);
        this.f74434b2.r(new u4(this));
        ((xr) this.Y).f86497e.setLayoutManager(new GridLayoutManager(getContext(), 3));
        ((xr) this.Y).f86497e.setAdapter(this.f74434b2);
        ((xr) this.Y).f86497e.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((xr) this.Y).f86494b.setOnClickListener(new v4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        QoSModeBean qoSModeBean = (QoSModeBean) view.getTag();
        J3(qoSModeBean);
        this.f74434b2.s(qoSModeBean.getQosMode());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f74438x2 == null) {
            this.f74438x2 = new c();
        }
        if (!this.f74438x2.b(d.b("com/tplink/tpm5/component/network/qos/view/QosModeGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            com.tplink.design.dialog.b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            this.V1.k0(this.f74436v2, this.f74437w2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(QosBean qosBean) {
        if (qosBean != null) {
            this.V1.j0(qosBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(Integer num) {
        com.tplink.design.dialog.b.d();
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            b bVar = this.f74435i2;
            if (bVar != null) {
                bVar.a();
            }
            dismiss();
        } else if (num.intValue() == -3601) {
            K3();
        } else {
            nk.b.B(getDialog(), getString(R.string.common_save_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            b bVar = this.f74435i2;
            if (bVar != null) {
                bVar.a();
            }
            dismiss();
            return;
        }
        nk.b.B(getDialog(), getString(R.string.qos_bandwidth_set_fail_alert), W0() != null ? W0().getMeasuredHeight() : 0);
    }

    private void J3(QoSModeBean qoSModeBean) {
        if (qoSModeBean != null) {
            QosBean qosBean = new QosBean(qoSModeBean.getQosMode());
            ((xr) this.Y).f86498f.setText(z3(qoSModeBean.getQosMode()));
            if (EnumQosMode.CUSTOM == qosBean.getQosMode()) {
                if (this.V1.u() != null) {
                    qosBean.setCustomDetail(this.V1.u().getCustomDetail());
                }
                L3(qosBean);
                return;
            }
            this.V1.j0(qosBean);
        }
    }

    private void K3() {
        new x2.b(getContext()).n(getString(R.string.qos_client_priority_count_max, Integer.valueOf(this.V1.w()))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void L3(QosBean qosBean) {
        QoSModeFragment t42 = QoSModeFragment.t4(qosBean);
        t42.show(getChildFragmentManager(), QoSModeFragment.class.getName());
        t42.x4(new t4(this));
    }

    private void M3() {
        this.V1.D().j(getViewLifecycleOwner(), new q4(this));
        this.V1.I().j(getViewLifecycleOwner(), new r4(this));
        this.V1.H().j(getViewLifecycleOwner(), new s4(this));
    }

    /* access modifiers changed from: private */
    public void N3(QosBean qosBean) {
        if (qosBean != null) {
            this.f74434b2.s(qosBean.getQosMode());
            ((xr) this.Y).f86498f.setText(z3(qosBean.getQosMode()));
        }
    }

    private int z3(EnumQosMode enumQosMode) {
        switch (a.f74439a[enumQosMode.ordinal()]) {
            case 1:
                return R.string.network_qos_standard_mode_tip;
            case 2:
                return R.string.network_qos_game_mode_tip;
            case 3:
                return R.string.network_qos_read_mode_tip;
            case 4:
                return R.string.network_qos_chat_mode_tip;
            case 5:
            case 6:
                return R.string.network_qos_video_mode_tip;
            case 7:
                return R.string.network_qos_conference_mode_tip;
            case 8:
                return R.string.network_qos_social_mode_tip;
            default:
                return R.string.network_qos_custom_mode_tip;
        }
    }

    public void I3(b bVar) {
        this.f74435i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        w2(new p4(this));
        S1(Integer.valueOf(R.layout.sheet_qos_mode_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (w0) new androidx.lifecycle.w0((a1) this, (w0.b) new i((Fragment) this)).a(com.tplink.tpm5.component.network.qos.viewmodel.w0.class);
        M3();
        C3();
        B3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public xr G2(@NonNull View view, @Nullable Bundle bundle) {
        return xr.a(view);
    }
}
