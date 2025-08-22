package com.tplink.tpm5.component.more.voip.calllog.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallLogBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallNumberType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.CallType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import gk.qm;
import java.util.Map;
import jk.a;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;
import ui.g;
import x2.b;

public class CallLogInfoFragment extends BaseMvvmModalSheet<qm> {

    /* renamed from: w2  reason: collision with root package name */
    private static final String f68680w2 = "callLogInfo";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f68681x2 = "fromCallLog";
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private CallLogBean f68682b2;

    /* renamed from: i2  reason: collision with root package name */
    private g f68683i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f68684v2;

    private String A3(Map<String, String> map) {
        if (map == null || map.get(this.f68682b2.getNumber()) == null) {
            return null;
        }
        return map.get(this.f68682b2.getNumber());
    }

    private void B3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(f68681x2);
            this.f68682b2 = (CallLogBean) getArguments().getSerializable(f68680w2);
        }
    }

    private String C3(String str) {
        int i10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1073880421:
                if (str.equals(CallType.MISSED)) {
                    c10 = 0;
                    break;
                }
                break;
            case -677145915:
                if (str.equals(CallType.FORWARD)) {
                    c10 = 1;
                    break;
                }
                break;
            case 61682540:
                if (str.equals("outgoing")) {
                    c10 = 2;
                    break;
                }
                break;
            case 92796966:
                if (str.equals("incoming")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 3:
                i10 = R.string.voip_call_log_call_type_incoming;
                break;
            case 1:
                i10 = R.string.voip_call_log_call_type_forwarding;
                break;
            case 2:
                i10 = R.string.voip_call_log_call_type_outgoing;
                break;
            default:
                return "";
        }
        return getString(i10);
    }

    private void D3() {
        M3();
        ((qm) this.Y).f84798i.setOnClickListener(new o(this));
        ((qm) this.Y).f84797h.setOnClickListener(new p(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f68684v2 == null) {
            this.f68684v2 = new c();
        }
        if (!this.f68684v2.b(d.b("com/tplink/tpm5/component/more/voip/calllog/view/CallLogInfoFragment", "lambda$initView$1", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f68684v2 == null) {
            this.f68684v2 = new c();
        }
        if (!this.f68684v2.b(d.b("com/tplink/tpm5/component/more/voip/calllog/view/CallLogInfoFragment", "lambda$initView$2", new Object[]{view}))) {
            P3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G3(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3(String str) {
        String str2;
        String str3;
        CallLogBean callLogBean = this.f68682b2;
        if (callLogBean != null) {
            if (CallType.FORWARD.equals(callLogBean.getCallType())) {
                str3 = com.tplink.design.util.accessibility.g.t(new String[]{z3(this.f68682b2.getCallType()), this.f68682b2.getForwardNumber()}, Boolean.TRUE);
            } else {
                str3 = z3(this.f68682b2.getCallType());
            }
            str2 = com.tplink.design.util.accessibility.g.t(new String[]{getString(R.string.voip_lasting), L3(this.f68682b2.getDuration())}, Boolean.TRUE);
        } else {
            str3 = "";
            str2 = str3;
        }
        return com.tplink.design.util.accessibility.g.s(((qm) this.Y).f84801l.getText().toString(), str, str3, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(ContactBean contactBean, DialogInterface dialogInterface, int i10) {
        if (i10 == 0) {
            contactBean.setSpeedDialType("private");
            contactBean.setPrivateNumber(this.f68682b2.getNumber());
        } else if (i10 == 1) {
            contactBean.setSpeedDialType("public");
            contactBean.setPublicNumber(this.f68682b2.getNumber());
        } else if (i10 == 2) {
            contactBean.setSpeedDialType("mobile");
            contactBean.setMobileNumber(this.f68682b2.getNumber());
        } else {
            return;
        }
        N3(contactBean);
        dialogInterface.dismiss();
    }

    public static CallLogInfoFragment J3(boolean z10, CallLogBean callLogBean) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f68681x2, z10);
        bundle.putSerializable(f68680w2, callLogBean);
        CallLogInfoFragment callLogInfoFragment = new CallLogInfoFragment();
        callLogInfoFragment.setArguments(bundle);
        return callLogInfoFragment;
    }

    private int K3(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1616620449:
                if (str.equals(CallNumberType.LANDLINE)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1068855134:
                if (str.equals("mobile")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1337295448:
                if (str.equals(CallNumberType.LONG_DISTANCE)) {
                    c10 = 2;
                    break;
                }
                break;
            case 2064805518:
                if (str.equals(CallNumberType.INTERNATIONAL)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return R.string.voip_call_number_type_landline;
            case 1:
                return R.string.voip_call_number_type_mobile;
            case 2:
                return R.string.voip_call_number_type_long_distance;
            case 3:
                return R.string.voip_call_number_type_international;
            default:
                return R.string.client_type_other;
        }
    }

    private String L3(long j10) {
        return a.E(getContext(), j10);
    }

    private void M3() {
        if (this.f68682b2 != null) {
            R3(this.f68683i2.m().f());
            if (CallType.FORWARD.equals(this.f68682b2.getCallType())) {
                ((qm) this.Y).f84802m.setVisibility(0);
                ((qm) this.Y).f84802m.setText(((qm) this.Y).f84802m.getContext().getString(R.string.voip_call_log_forward_number, new Object[]{this.f68682b2.getForwardNumber()}));
            } else {
                ((qm) this.Y).f84802m.setVisibility(8);
            }
            String g10 = a.g(getContext(), this.f68682b2.getDate().longValue() * 1000);
            ((qm) this.Y).f84800k.setText(g10);
            ((qm) this.Y).f84800k.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            ((qm) this.Y).f84800k.append(C3(this.f68682b2.getCallType()));
            ((qm) this.Y).f84794e.setText(L3(this.f68682b2.getDuration()));
            ((qm) this.Y).f84793d.setContentText(K3(this.f68682b2.getType()));
            ((qm) this.Y).f84796g.setContentText(this.f68682b2.getDeviceNumber());
            ((qm) this.Y).f84795f.setContentText(this.f68682b2.getDevice());
            com.tplink.design.util.accessibility.g.g(((qm) this.Y).f84799j).r(new n(this, g10));
        }
    }

    private void N3(ContactBean contactBean) {
        ContactFragment.l4(contactBean, ContactFragment.f68926y2, false).show(getChildFragmentManager(), ContactFragment.class.getName());
    }

    private void O3() {
        ContactBean contactBean = new ContactBean();
        new b(requireContext()).J(R.string.voip_call_log_save_tip).l(new String[]{getString(R.string.voip_private_number), getString(R.string.voip_work_number), getString(R.string.voip_mobile_number)}, new m(this, contactBean)).O();
    }

    private void P3() {
        CallLogExistContactsFragment.B3(this.f68682b2.getNumber()).show(getChildFragmentManager(), CallLogExistContactsFragment.class.getName());
    }

    private void Q3() {
        this.f68683i2.m().j(getViewLifecycleOwner(), new r(this));
    }

    /* access modifiers changed from: private */
    public void R3(Map<String, String> map) {
        String A3 = A3(map);
        if (A3 != null) {
            ((qm) this.Y).f84801l.setText(A3);
            ((qm) this.Y).f84791b.setContentText(this.f68682b2.getNumber());
            ((qm) this.Y).f84791b.setVisibility(0);
            ((qm) this.Y).f84791b.setVisibility(0);
            ((qm) this.Y).f84798i.setVisibility(8);
            ((qm) this.Y).f84797h.setVisibility(8);
            return;
        }
        ((qm) this.Y).f84801l.setText(this.f68682b2.getNumber());
        ((qm) this.Y).f84791b.setContentText(this.f68682b2.getNumber());
        ((qm) this.Y).f84791b.setVisibility(8);
        ((qm) this.Y).f84798i.setVisibility(0);
        ((qm) this.Y).f84797h.setVisibility(0);
    }

    private String z3(String str) {
        int i10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1073880421:
                if (str.equals(CallType.MISSED)) {
                    c10 = 0;
                    break;
                }
                break;
            case -677145915:
                if (str.equals(CallType.FORWARD)) {
                    c10 = 1;
                    break;
                }
                break;
            case 61682540:
                if (str.equals("outgoing")) {
                    c10 = 2;
                    break;
                }
                break;
            case 92796966:
                if (str.equals("incoming")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = R.string.telephony_call_log_missed_call;
                break;
            case 1:
                i10 = R.string.voip_call_forwarding;
                break;
            case 2:
                i10 = R.string.voip_call_log_call_type_outgoing;
                break;
            case 3:
                i10 = R.string.voip_call_log_call_type_incoming;
                break;
            default:
                return "";
        }
        return getString(i10);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        B3();
        Y1(this.V1 ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(this.V1 ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(this.V1 ? R.string.talkback_back : R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_call_log));
        U1(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_call_log_info));
    }

    @NotNull
    public Dialog onCreateDialog(@org.jetbrains.annotations.Nullable Bundle bundle) {
        if (!this.V1) {
            return super.onCreateDialog(bundle);
        }
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(requireContext(), getTheme());
        aVar.setOnKeyListener(new q(this));
        return aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f68683i2 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        D3();
        Q3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public qm G2(@NonNull View view, @Nullable Bundle bundle) {
        return qm.a(view);
    }
}
