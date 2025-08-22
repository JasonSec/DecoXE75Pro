package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.f3;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.ge;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class WirelessGuestSettingFragment extends BaseFragment<ge> {
    private boolean A = false;
    private c B;

    /* renamed from: l  reason: collision with root package name */
    private int f71161l = 2;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public String f71162m;

    /* renamed from: n  reason: collision with root package name */
    private String f71163n;

    /* renamed from: o  reason: collision with root package name */
    private String f71164o;

    /* renamed from: p  reason: collision with root package name */
    private Integer f71165p = null;

    /* renamed from: q  reason: collision with root package name */
    private Integer f71166q = null;

    /* renamed from: r  reason: collision with root package name */
    private Integer f71167r = null;

    /* renamed from: s  reason: collision with root package name */
    private Integer f71168s = null;

    /* renamed from: t  reason: collision with root package name */
    private WirelessSettingAdvancedBean f71169t = new WirelessSettingAdvancedBean();

    /* renamed from: u  reason: collision with root package name */
    private MenuItem f71170u = null;

    /* renamed from: v  reason: collision with root package name */
    private boolean f71171v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f71172w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f71173x = false;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public r1 f71174y = null;

    /* renamed from: z  reason: collision with root package name */
    private boolean f71175z = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            WirelessGuestSettingFragment.this.c2(true, false);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            int i10;
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField;
            String obj = editable.toString();
            if (WirelessGuestSettingFragment.this.f71174y.c0() || ((!obj.isEmpty() && !xd.b.j(obj)) || WirelessGuestSettingFragment.this.f71174y.s0(WirelessGuestSettingFragment.this.f71162m))) {
                tPIndicatorInnerErrorTextField = ((ge) WirelessGuestSettingFragment.this.f21616j).f82135n;
                i10 = 63;
            } else {
                tPIndicatorInnerErrorTextField = ((ge) WirelessGuestSettingFragment.this.f21616j).f82135n;
                i10 = 64;
            }
            tPIndicatorInnerErrorTextField.setCounterMaxLength(i10);
            WirelessGuestSettingFragment.this.c2(false, false);
            if (obj.length() < 8) {
                WirelessGuestSettingFragment.this.h3(false);
                return;
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(obj);
            ((ge) WirelessGuestSettingFragment.this.f21616j).f82135n.setPasswordIndicator(WirelessGuestSettingFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            Y2(true);
            WirelessSettingAdvancedBean wirelessSettingAdvancedBean = (WirelessSettingAdvancedBean) b10.getSerializableExtra(WirelessAdvancedSettingActivity.f71132y1);
            if (this.f71174y.O1() && !wirelessSettingAdvancedBean.getBandwidthLimit().isEnable()) {
                wirelessSettingAdvancedBean.getBandwidthLimit().setEnable(false);
            }
            this.f71169t = wirelessSettingAdvancedBean;
            s3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            Integer valueOf = Integer.valueOf(b10.getIntExtra(WirelessDetailSettingActivity.O2, -1));
            boolean z10 = true;
            if (!valueOf.equals(this.f71166q)) {
                Y2(true);
                this.f71165p = valueOf;
                this.f71167r = null;
                z10 = false;
            } else {
                Y2(false);
                this.f71165p = valueOf;
                this.f71167r = this.f71168s;
            }
            n3(this.f71165p, this.f71167r, z10);
            s3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            Y2(true);
            String stringExtra = b10.getStringExtra(WirelessDetailSettingActivity.O2);
            if (stringExtra != null && !stringExtra.equals(this.f71162m)) {
                String str = this.f71162m;
                W2(stringExtra);
                if (!"none".equals(stringExtra) && !"owe".equals(stringExtra) && ("none".equals(str) || "owe".equals(str))) {
                    ((ge) this.f21616j).f82135n.requestFocus();
                }
            }
            f2(Boolean.valueOf(d2()));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0054, code lost:
        if (r2.f71174y.q1() == null) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0091, code lost:
        if (r2.f71174y.q1() == null) goto L_0x0095;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void D2(android.widget.CompoundButton r3, boolean r4, boolean r5) {
        /*
            r2 = this;
            if (r5 == 0) goto L_0x00d4
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r3 = r2.f71174y
            boolean r3 = r3.T()
            if (r3 == 0) goto L_0x0023
            T r3 = r2.f21616j
            gk.ge r3 = (gk.ge) r3
            com.tplink.design.list.TPTwoLineItemView r3 = r3.f82138q
            com.tplink.design.switchmaterial.TPSwitch r3 = r3.getActionSwitch()
            r3.toggle()
            T r3 = r2.f21616j
            gk.ge r3 = (gk.ge) r3
            androidx.core.widget.NestedScrollView r3 = r3.getRoot()
            r2.e1(r3)
            return
        L_0x0023:
            r3 = 1
            r2.Y2(r3)
            int r3 = r2.f71161l
            r5 = 2
            r0 = 0
            if (r3 != r5) goto L_0x0099
            if (r4 == 0) goto L_0x007d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r3 = r2.f71174y
            boolean r3 = r3.T1()
            if (r3 != 0) goto L_0x0057
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r3 = r2.f71174y
            boolean r3 = r3.U1()
            if (r3 == 0) goto L_0x0040
            goto L_0x0057
        L_0x0040:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r3.setEnable2G4(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            r3.setEnable5G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r2.f71174y
            java.lang.Boolean r1 = r1.q1()
            if (r1 != 0) goto L_0x0094
            goto L_0x0095
        L_0x0057:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r5 = r2.f71174y
            boolean r5 = r5.T1()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r3.setEnable2G4(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r5 = r2.f71174y
            java.lang.Boolean r5 = r5.p1()
            r3.setEnable5G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r5 = r2.f71174y
            java.lang.Boolean r5 = r5.q1()
            r3.setEnable5G2(r5)
            goto L_0x00c0
        L_0x007d:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r3.setEnable2G4(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            r3.setEnable5G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r2.f71174y
            java.lang.Boolean r1 = r1.q1()
            if (r1 != 0) goto L_0x0094
            goto L_0x0095
        L_0x0094:
            r0 = r5
        L_0x0095:
            r3.setEnable5G2(r0)
            goto L_0x00c0
        L_0x0099:
            if (r4 == 0) goto L_0x009f
            r2.V2()
            goto L_0x00c0
        L_0x009f:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r5 = r2.f71174y
            java.lang.Boolean r5 = r5.r1()
            if (r5 != 0) goto L_0x00ab
            r5 = r0
            goto L_0x00ad
        L_0x00ab:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L_0x00ad:
            r3.setEnable6G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r3 = r2.f71169t
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r5 = r2.f71174y
            java.lang.Boolean r5 = r5.s1()
            if (r5 != 0) goto L_0x00bb
            goto L_0x00bd
        L_0x00bb:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L_0x00bd:
            r3.setEnable6G2(r0)
        L_0x00c0:
            r2.a3()
            if (r4 == 0) goto L_0x00c9
            r2.s3()
            goto L_0x00d4
        L_0x00c9:
            boolean r3 = r2.d2()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.f2(r3)
        L_0x00d4:
            T r3 = r2.f21616j
            gk.ge r3 = (gk.ge) r3
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f82133l
            if (r4 == 0) goto L_0x00de
            r4 = 0
            goto L_0x00e0
        L_0x00de:
            r4 = 8
        L_0x00e0:
            r3.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.D2(android.widget.CompoundButton, boolean, boolean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$setViewListener$1", new Object[]{view}))) {
            if (this.f71174y.T()) {
                e1(((ge) this.f21616j).getRoot());
            } else {
                m2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            n2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$setViewListener$3", new Object[]{view}))) {
            if (this.f71174y.T()) {
                e1(((ge) this.f21616j).getRoot());
            } else {
                k2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$setViewListener$4", new Object[]{view}))) {
            if (this.f71174y.T()) {
                e1(((ge) this.f21616j).getRoot());
            } else {
                l2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(g gVar, View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$setViewListener$5", new Object[]{view}))) {
            j2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$setViewListener$6", new Object[]{view}))) {
            if (this.f71174y.T()) {
                e1(((ge) this.f21616j).getRoot());
            } else {
                b2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        q3(true);
        Y2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(DialogInterface dialogInterface, int i10) {
        q3(false);
        Y2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        q3(true);
        Y2(false);
    }

    private g<Intent> Q2() {
        return registerForActivityResult(new b.n(), new x7(this));
    }

    private g<Intent> R2() {
        return registerForActivityResult(new b.n(), new m8(this));
    }

    private g<Intent> S2() {
        return registerForActivityResult(new b.n(), new o7(this));
    }

    private void T2() {
        TPInnerErrorTextField tPInnerErrorTextField;
        if (!this.f71175z && ((ge) this.f21616j).f82136o.getEditText() != null) {
            ((ge) this.f21616j).f82136o.getEditText().requestFocus();
            tPInnerErrorTextField = ((ge) this.f21616j).f82136o;
        } else if (!this.A && ((ge) this.f21616j).f82135n.getEditText() != null) {
            ((ge) this.f21616j).f82135n.getEditText().requestFocus();
            tPInnerErrorTextField = ((ge) this.f21616j).f82135n;
        } else {
            return;
        }
        tPInnerErrorTextField.getEditText().sendAccessibilityEvent(8);
    }

    private boolean U2() {
        if (((ge) this.f21616j).f82138q.I()) {
            if (!e2()) {
                f2(Boolean.FALSE);
                T2();
                return true;
            } else if (!"none".equals(this.f71162m) || !this.f71174y.i0()) {
                r3();
            } else {
                e3();
            }
        } else if (this.f71161l == 2) {
            this.f71174y.m1(false);
        } else {
            this.f71174y.n1(false);
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r4.f71174y.s1() == null) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0080, code lost:
        if (r4.f71174y.s1() == null) goto L_0x0048;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V2() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r4.f71174y
            java.lang.Boolean r0 = r0.t1()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r4.f71174y
            java.lang.Boolean r1 = r1.u1()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r2 = r4.f71174y
            boolean r2 = r2.V1()
            r3 = 0
            if (r2 == 0) goto L_0x004a
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0024
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r4.f71174y
            java.lang.Boolean r0 = r0.r1()
            goto L_0x0030
        L_0x0024:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r4.f71174y
            java.lang.Boolean r0 = r0.r1()
            if (r0 != 0) goto L_0x002e
            r0 = r3
            goto L_0x0030
        L_0x002e:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L_0x0030:
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x003d
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r4.f71174y
            java.lang.Boolean r1 = r1.s1()
            goto L_0x0083
        L_0x003d:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r4.f71174y
            java.lang.Boolean r1 = r1.s1()
            if (r1 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L_0x0048:
            r1 = r3
            goto L_0x0083
        L_0x004a:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x005e
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r4.f71174y
            java.lang.Boolean r0 = r0.r1()
            if (r0 != 0) goto L_0x005c
        L_0x005a:
            r0 = r3
            goto L_0x0069
        L_0x005c:
            r0 = r2
            goto L_0x0069
        L_0x005e:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r4.f71174y
            java.lang.Boolean r0 = r0.r1()
            if (r0 != 0) goto L_0x0067
            goto L_0x005a
        L_0x0067:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L_0x0069:
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x007a
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r4.f71174y
            java.lang.Boolean r1 = r1.s1()
            if (r1 != 0) goto L_0x0078
            goto L_0x0048
        L_0x0078:
            r3 = r2
            goto L_0x0048
        L_0x007a:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r4.f71174y
            java.lang.Boolean r1 = r1.s1()
            if (r1 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0083:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r2 = r4.f71169t
            r2.setEnable6G1(r0)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r4.f71169t
            r0.setEnable6G2(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.V2():void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void W2(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "wpa2"
            if (r12 != 0) goto L_0x0005
            r12 = r0
        L_0x0005:
            r11.f71162m = r12
            int r1 = r12.hashCode()
            java.lang.String r2 = "none"
            java.lang.String r3 = "owe"
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 4
            r8 = 1
            r9 = 0
            switch(r1) {
                case -1020489334: goto L_0x004f;
                case 110461: goto L_0x0047;
                case 3387192: goto L_0x003f;
                case 3655818: goto L_0x0037;
                case 3655819: goto L_0x002d;
                case 381799463: goto L_0x0023;
                case 1655064936: goto L_0x0019;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x0059
        L_0x0019:
            java.lang.String r0 = "wpa3_switch"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x0059
            r0 = r4
            goto L_0x005a
        L_0x0023:
            java.lang.String r0 = "wpa2+wpa"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x0059
            r0 = r9
            goto L_0x005a
        L_0x002d:
            java.lang.String r0 = "wpa3"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x0059
            r0 = r8
            goto L_0x005a
        L_0x0037:
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x0059
            r0 = 6
            goto L_0x005a
        L_0x003f:
            boolean r0 = r12.equals(r2)
            if (r0 == 0) goto L_0x0059
            r0 = r7
            goto L_0x005a
        L_0x0047:
            boolean r0 = r12.equals(r3)
            if (r0 == 0) goto L_0x0059
            r0 = r5
            goto L_0x005a
        L_0x004f:
            java.lang.String r0 = "wpa3+wpa2"
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto L_0x0059
            r0 = r6
            goto L_0x005a
        L_0x0059:
            r0 = -1
        L_0x005a:
            r1 = 2131953206(0x7f130636, float:1.9542876E38)
            if (r0 == 0) goto L_0x00a3
            r10 = 2131961173(0x7f132555, float:1.9559035E38)
            if (r0 == r8) goto L_0x007c
            if (r0 == r6) goto L_0x0078
            if (r0 == r5) goto L_0x0074
            if (r0 == r7) goto L_0x0070
            if (r0 == r4) goto L_0x00a6
            r10 = 2131961171(0x7f132553, float:1.9559031E38)
            goto L_0x00a6
        L_0x0070:
            r10 = 2131961166(0x7f13254e, float:1.9559021E38)
            goto L_0x00a6
        L_0x0074:
            r10 = 2131961170(0x7f132552, float:1.955903E38)
            goto L_0x00a6
        L_0x0078:
            r10 = 2131961174(0x7f132556, float:1.9559037E38)
            goto L_0x00a6
        L_0x007c:
            T r0 = r11.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f82135n
            android.widget.EditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x00a6
            T r0 = r11.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f82135n
            android.widget.EditText r0 = r0.getEditText()
            r0.setHint(r1)
            T r0 = r11.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f82135n
            java.lang.String r4 = r11.getString(r1)
            r0.setPlaceholderTextLabel(r4)
            goto L_0x00a6
        L_0x00a3:
            r10 = 2131961172(0x7f132554, float:1.9559033E38)
        L_0x00a6:
            boolean r0 = r2.equals(r12)
            r2 = 8
            if (r0 != 0) goto L_0x00da
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto L_0x00b5
            goto L_0x00da
        L_0x00b5:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82134m
            r12.setVisibility(r2)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r12.setVisibility(r9)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82124c
            r12.setVisibility(r9)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82130i
            r12.setVisibility(r2)
            goto L_0x0125
        L_0x00da:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82134m
            r12.setVisibility(r9)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r12.setVisibility(r7)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82124c
            r12.setVisibility(r2)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r12.setErrorEnabled(r9)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r12 = r11.f71174y
            boolean r12 = r12.H()
            if (r12 == 0) goto L_0x0110
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r12.z0(r9)
            goto L_0x0119
        L_0x0110:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r12.y0(r9)
        L_0x0119:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            android.widget.TextView r12 = r12.f82130i
            r12.setVisibility(r9)
            r11.m3()
        L_0x0125:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.list.TPTwoLineItemView r12 = r12.f82131j
            r12.setContentText((int) r10)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r12 = r11.f71174y
            boolean r12 = r12.c0()
            if (r12 != 0) goto L_0x014a
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r12 = r11.f71174y
            java.lang.String r0 = r11.f71162m
            boolean r12 = r12.s0(r0)
            if (r12 == 0) goto L_0x0141
            goto L_0x014a
        L_0x0141:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r0 = 64
            goto L_0x0152
        L_0x014a:
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            r0 = 63
        L_0x0152:
            r12.setCounterMaxLength(r0)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            android.widget.EditText r12 = r12.getEditText()
            if (r12 == 0) goto L_0x018a
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            android.widget.EditText r12 = r12.getEditText()
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r9] = r2
            r2 = 2131958685(0x7f131b9d, float:1.955399E38)
            java.lang.String r0 = r11.getString(r2, r0)
            r12.setHint(r0)
            T r12 = r11.f21616j
            gk.ge r12 = (gk.ge) r12
            com.tplink.design.text.TPIndicatorInnerErrorTextField r12 = r12.f82135n
            java.lang.String r0 = r11.getString(r1)
            r12.setPlaceholderTextLabel(r0)
        L_0x018a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.W2(java.lang.String):void");
    }

    private void X2() {
        boolean Z = this.f71174y.Z();
        int i10 = R.string.wireless_psw_length_too_short;
        if (Z) {
            String string = getString(R.string.wireless_psw_length_isp_too_short_tip_strong, Integer.valueOf(this.f71174y.w()));
            TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = ((ge) this.f21616j).f82135n;
            if (!this.f71174y.c0()) {
                string = getString(R.string.wireless_psw_length_too_short);
            }
            tPIndicatorInnerErrorTextField.setError((CharSequence) string);
            return;
        }
        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = ((ge) this.f21616j).f82135n;
        if (this.f71174y.c0()) {
            i10 = R.string.wireless_psw_length_isp_too_short_tip;
        }
        tPIndicatorInnerErrorTextField2.setError((CharSequence) getString(i10));
    }

    private void Y1() {
        ((ge) this.f21616j).f82135n.V(new b());
        ((ge) this.f21616j).f82135n.T(new n8(this));
        if (((ge) this.f21616j).f82135n.getEditText() != null) {
            ((ge) this.f21616j).f82135n.getEditText().setImeOptions(6);
            ((ge) this.f21616j).f82135n.getEditText().setOnEditorActionListener(new o8(this));
        }
    }

    private void Y2(boolean z10) {
        this.f71171v = z10;
        this.f71172w = !z10;
    }

    private void Z1() {
        ((ge) this.f21616j).f82136o.V(new a());
        ((ge) this.f21616j).f82136o.T(new h8(this));
        if (((ge) this.f21616j).f82136o.getEditText() != null) {
            ((ge) this.f21616j).f82136o.getEditText().setFilters(new InputFilter[]{new i8()});
            ((ge) this.f21616j).f82136o.getEditText().setOnEditorActionListener(new j8(this));
        }
    }

    private void Z2() {
        ((ge) this.f21616j).f82138q.setActionCheckedChangeListener(new r7(this));
        ((ge) this.f21616j).f82131j.setOnClickListener(new s7(this, S2()));
        ((ge) this.f21616j).f82127f.setOnClickListener(new u7(this, registerForActivityResult(new b.n(), new t7(this))));
        ((ge) this.f21616j).f82129h.setOnClickListener(new v7(this, R2()));
        ((ge) this.f21616j).f82126e.setOnClickListener(new w7(this, Q2()));
        ((ge) this.f21616j).f82134m.setOnClickListener(new y7(this));
        Z1();
        Y1();
        m3();
        p2();
        o2();
    }

    private void a3() {
        if (this.f71161l == 2) {
            Boolean enable2G4 = this.f71169t.getEnable2G4();
            Boolean enable5G1 = this.f71169t.getEnable5G1();
            Boolean enable5G2 = this.f71169t.getEnable5G2();
            ((ge) this.f21616j).f82138q.setContentText(g2(enable2G4, enable5G1, enable5G2));
            ((ge) this.f21616j).f82127f.setContentText(g2(enable2G4, enable5G1, enable5G2));
            return;
        }
        Boolean enable6G1 = this.f71169t.getEnable6G1();
        Boolean enable6G2 = this.f71169t.getEnable6G2();
        ((ge) this.f21616j).f82138q.setContentText(h2(enable6G1, enable6G2));
        ((ge) this.f21616j).f82127f.setContentText(h2(enable6G1, enable6G2));
    }

    private void b2() {
        this.f71162m = "none".equals(this.f71163n) || "owe".equals(this.f71163n) ? this.f71161l == 2 ? this.f71174y.q() : "wpa3" : this.f71163n;
        Y2(true);
        W2(this.f71162m);
        if (((ge) this.f21616j).f82135n.getEditText() != null) {
            ((ge) this.f21616j).f82135n.getEditText().requestFocus();
            com.tplink.libtputility.platform.a.v(requireActivity());
        }
        l3();
    }

    private void b3(boolean z10, WirelessGuestBean wirelessGuestBean) {
        String str;
        String str2;
        if (wirelessGuestBean != null) {
            str2 = wirelessGuestBean.getSsid();
            str = wirelessGuestBean.getPassword();
            this.f71163n = this.f71174y.q0() ? wirelessGuestBean.getEncryptionMode() : (!this.f71174y.t0() || !wirelessGuestBean.isEnableWPA3()) ? TextUtils.isEmpty(str) ? "none" : "wpa2" : f3.f71750x;
            this.f71164o = this.f71163n;
            this.f71165p = wirelessGuestBean.getAccessDuration();
            this.f71166q = wirelessGuestBean.getAccessDuration();
            this.f71167r = wirelessGuestBean.getRemainTime();
            this.f71168s = wirelessGuestBean.getRemainTime();
        } else {
            str2 = "";
            str = str2;
        }
        ((ge) this.f21616j).f82138q.setActionChecked(z10);
        int i10 = 0;
        ((ge) this.f21616j).f82131j.setVisibility(this.f71174y.e0() ? 0 : 8);
        if (this.f71161l == 2) {
            ((ge) this.f21616j).f82129h.setVisibility(this.f71174y.X1() ? 0 : 8);
            TPTwoLineItemView tPTwoLineItemView = ((ge) this.f21616j).f82127f;
            if (!this.f71174y.p0()) {
                i10 = 8;
            }
            tPTwoLineItemView.setVisibility(i10);
            ((ge) this.f21616j).f82131j.K(this.f71174y.p0());
            ((ge) this.f21616j).f82127f.K(this.f71174y.X1());
        } else {
            ((ge) this.f21616j).f82127f.setVisibility(this.f71174y.l0() ? 0 : 8);
            ((ge) this.f21616j).f82131j.K(this.f71174y.l0());
            ((ge) this.f21616j).f82129h.setVisibility(8);
            ((ge) this.f21616j).f82127f.K(false);
        }
        W2(this.f71174y.b0() ? (wirelessGuestBean == null || !wirelessGuestBean.isEnableWPA3()) ? "wpa2+wpa" : "owe" : this.f71163n);
        i3(str2, str);
        n3(this.f71165p, this.f71167r, z10);
        f2(Boolean.valueOf(d2()));
    }

    /* access modifiers changed from: private */
    public void c2(boolean z10, boolean z11) {
        String text = ((ge) this.f21616j).f82136o.getText();
        String text2 = ("none".equals(this.f71162m) || "owe".equals(this.f71162m)) ? null : ((ge) this.f21616j).f82135n.getText();
        boolean l10 = z10 ? this.f71174y.l(text, z11, this.f71161l) : this.f71174y.i(text2, z11, this.f71162m, this.f71161l);
        boolean z12 = false;
        ge geVar = (ge) this.f21616j;
        boolean z13 = !z10 ? !geVar.f82136o.j0() || ((ge) this.f21616j).f82136o.k0() : !geVar.f82135n.j0() || ((ge) this.f21616j).f82135n.k0();
        if (!z10) {
            h3(!TextUtils.isEmpty(text2) && text2.length() >= 8 && !this.f71174y.Z());
        }
        if (l10 && z13 && d2()) {
            z12 = true;
        }
        f2(Boolean.valueOf(z12));
    }

    /* access modifiers changed from: private */
    public void c3(Boolean bool) {
        MenuItem menuItem = this.f71170u;
        if (menuItem != null) {
            boolean z10 = false;
            if (bool != null && this.f71174y.W1() && bool.booleanValue()) {
                z10 = true;
            }
            menuItem.setVisible(z10);
        }
    }

    private boolean d2() {
        boolean I = ((ge) this.f21616j).f82138q.I();
        String text = ((ge) this.f21616j).f82136o.getText();
        String text2 = ("none".equals(this.f71162m) || "owe".equals(this.f71162m)) ? null : ((ge) this.f21616j).f82135n.getText();
        return this.f71161l == 4 ? this.f71174y.I1(I, text, text2, this.f71162m, this.f71165p, this.f71169t) : this.f71174y.H1(I, text, text2, this.f71162m, this.f71165p, this.f71169t);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b9, code lost:
        r6.setErrorEnabled(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c7, code lost:
        r6.setHelperText(getString(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d3(java.lang.Integer r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x000a
            android.content.Context r6 = r5.requireContext()
            com.tplink.design.dialog.b.l(r6)
            return
        L_0x000a:
            int r6 = r6.intValue()
            r0 = -3504(0xfffffffffffff250, float:NaN)
            r1 = 0
            if (r6 == r0) goto L_0x017e
            r0 = -3503(0xfffffffffffff251, float:NaN)
            if (r6 == r0) goto L_0x015f
            r0 = -3501(0xfffffffffffff253, float:NaN)
            if (r6 == r0) goto L_0x0148
            if (r6 == 0) goto L_0x012e
            r0 = -6
            r2 = 1
            r3 = 2
            if (r6 == r0) goto L_0x0102
            r0 = -5
            if (r6 == r0) goto L_0x00f4
            r0 = -4
            if (r6 == r0) goto L_0x00ec
            r0 = -3
            if (r6 == r0) goto L_0x00de
            r0 = -2
            if (r6 == r0) goto L_0x00d0
            switch(r6) {
                case -16: goto L_0x00be;
                case -15: goto L_0x00b3;
                case -14: goto L_0x00ac;
                case -13: goto L_0x00a2;
                default: goto L_0x0031;
            }
        L_0x0031:
            com.tplink.design.dialog.b.d()
            switch(r6) {
                case -11: goto L_0x0097;
                case -10: goto L_0x0092;
                case -9: goto L_0x0087;
                case -8: goto L_0x0040;
                default: goto L_0x0037;
            }
        L_0x0037:
            r6 = 2131961184(0x7f132560, float:1.9559058E38)
            java.lang.String r6 = r5.getString(r6)
            goto L_0x0126
        L_0x0040:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            java.lang.String r0 = r5.f71162m
            boolean r0 = r6.s0(r0)
            T r4 = r5.f21616j
            gk.ge r4 = (gk.ge) r4
            com.tplink.design.text.TPIndicatorInnerErrorTextField r4 = r4.f82135n
            java.lang.String r4 = r4.getText()
            int r6 = r6.B(r0, r4)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.f71174y
            boolean r0 = r0.Z()
            if (r0 == 0) goto L_0x0065
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.f71174y
            int r0 = r0.w()
            goto L_0x0067
        L_0x0065:
            r0 = 8
        L_0x0067:
            T r4 = r5.f21616j
            gk.ge r4 = (gk.ge) r4
            com.tplink.design.text.TPIndicatorInnerErrorTextField r4 = r4.f82135n
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3[r1] = r0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3[r2] = r6
            r6 = 2131958716(0x7f131bbc, float:1.9554052E38)
            java.lang.String r6 = r5.getString(r6, r3)
            r4.setError((java.lang.CharSequence) r6)
            goto L_0x0191
        L_0x0087:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r0 = 2131961222(0x7f132586, float:1.9559135E38)
            goto L_0x018a
        L_0x0092:
            r5.f3()
            goto L_0x0191
        L_0x0097:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r0 = 2131960565(0x7f1322f5, float:1.9557802E38)
            goto L_0x018a
        L_0x00a2:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r0 = 2131961271(0x7f1325b7, float:1.9559234E38)
            goto L_0x00c7
        L_0x00ac:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            goto L_0x00b9
        L_0x00b3:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
        L_0x00b9:
            r6.setErrorEnabled(r1)
            goto L_0x0191
        L_0x00be:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r0 = 2131961242(0x7f13259a, float:1.9559175E38)
        L_0x00c7:
            java.lang.String r0 = r5.getString(r0)
            r6.setHelperText(r0)
            goto L_0x0191
        L_0x00d0:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r0 = 2131961270(0x7f1325b6, float:1.9559232E38)
            goto L_0x018a
        L_0x00de:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r0 = 2131961272(0x7f1325b8, float:1.9559236E38)
            goto L_0x018a
        L_0x00ec:
            com.tplink.design.dialog.b.d()
            r5.X2()
            goto L_0x0191
        L_0x00f4:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r0 = 2131961243(0x7f13259b, float:1.9559177E38)
            goto L_0x018a
        L_0x0102:
            com.tplink.design.dialog.b.d()
            java.lang.Object[] r6 = new java.lang.Object[r3]
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.f71174y
            int r0 = r0.A1()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r1] = r0
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.f71174y
            int r0 = r0.z1()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r2] = r0
            r0 = 2131961278(0x7f1325be, float:1.9559248E38)
            java.lang.String r6 = r5.getString(r0, r6)
        L_0x0126:
            android.view.View r0 = r5.getView()
            nk.b.D(r6, r0)
            goto L_0x0191
        L_0x012e:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            androidx.lifecycle.LiveData r6 = r6.D()
            java.lang.Object r6 = r6.f()
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r6 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean) r6
            r5.o3(r6)
            androidx.fragment.app.FragmentActivity r6 = r5.requireActivity()
            r6.finish()
            goto L_0x0191
        L_0x0148:
            com.tplink.design.dialog.b.d()
            r6 = 2131961277(0x7f1325bd, float:1.9559246E38)
            java.lang.String r6 = r5.getString(r6)
            android.view.View r0 = r5.getView()
            nk.b.D(r6, r0)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            r6.E1()
            goto L_0x0191
        L_0x015f:
            com.tplink.design.dialog.b.d()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.H()
            if (r6 == 0) goto L_0x0174
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r0 = 2131961236(0x7f132594, float:1.9559163E38)
            goto L_0x018a
        L_0x0174:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r0 = 2131961237(0x7f132595, float:1.9559165E38)
            goto L_0x018a
        L_0x017e:
            com.tplink.design.dialog.b.d()
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r0 = 2131961221(0x7f132585, float:1.9559133E38)
        L_0x018a:
            java.lang.String r0 = r5.getString(r0)
            r6.setError((java.lang.CharSequence) r0)
        L_0x0191:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x01a6
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r6.setErrorEnabled(r1)
        L_0x01a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.d3(java.lang.Integer):void");
    }

    private boolean e2() {
        String text = ((ge) this.f21616j).f82136o.getText();
        String text2 = ("none".equals(this.f71162m) || "owe".equals(this.f71162m)) ? null : ((ge) this.f21616j).f82135n.getText();
        this.f71175z = this.f71174y.l(text, false, this.f71161l) && this.f71174y.l(text, true, this.f71161l);
        boolean z10 = this.f71174y.i(text2, false, this.f71162m, this.f71161l) && this.f71174y.i(text2, true, this.f71162m, this.f71161l);
        this.A = z10;
        return this.f71175z && z10;
    }

    private void e3() {
        new x2.b(requireContext()).m(R.string.wireless_encryption_none_onz_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new z7(this)).r(R.string.common_cancel, new a8()).O();
    }

    private void f2(Boolean bool) {
        MenuItem menuItem = this.f71170u;
        if (menuItem != null) {
            menuItem.setEnabled(bool == null ? false : bool.booleanValue());
        }
    }

    private void f3() {
        new x2.b(requireContext()).m(R.string.wireless_wpa3_owe_message).B(R.string.common_got_it_normal, new n7(this)).O();
    }

    private String g2(Boolean bool, Boolean bool2, Boolean bool3) {
        int i10;
        Boolean bool4 = Boolean.TRUE;
        boolean z10 = bool4.equals(bool2) && bool4.equals(bool3);
        if (bool4.equals(bool)) {
            if (z10) {
                i10 = R.string.wireless_band_2_51_52_content;
            } else if (bool4.equals(bool2)) {
                return getString(bool3 == null ? R.string.wireless_band_2_5_content : R.string.wireless_band_2_51_content);
            } else {
                i10 = bool4.equals(bool3) ? R.string.wireless_band_2_52_content : R.string.wireless_select_band_2_4;
            }
        } else if (z10) {
            i10 = R.string.wireless_band_51_52_content;
        } else if (bool4.equals(bool2)) {
            return getString(bool3 == null ? R.string.wireless_select_band_5 : R.string.wireless_band_51_content);
        } else if (!bool4.equals(bool3)) {
            return null;
        } else {
            i10 = R.string.wireless_band_52_content;
        }
        return getString(i10);
    }

    private void g3() {
        new x2.b(requireContext(), 2132017852).m(R.string.parent_control_discard_change_message).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).r(R.string.parent_control_discard, new m7(this)).O();
    }

    private String h2(Boolean bool, Boolean bool2) {
        int i10;
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool) && bool3.equals(bool2)) {
            i10 = R.string.wireless_band_61_62_content;
        } else if (bool3.equals(bool)) {
            return getString(bool2 == null ? R.string.wireless_band_6_content : R.string.wireless_band_61_content);
        } else if (!bool3.equals(bool2)) {
            return null;
        } else {
            i10 = R.string.wireless_band_62_content;
        }
        return getString(i10);
    }

    /* access modifiers changed from: private */
    public void h3(boolean z10) {
        if (!this.f71174y.H()) {
            ((ge) this.f21616j).f82135n.y0(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (r1 != false) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<java.lang.String> i2() {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r6.f71174y
            int r1 = r6.f71161l
            r2 = 1
            r3 = 0
            r4 = 4
            if (r1 != r4) goto L_0x000b
            r1 = r2
            goto L_0x000c
        L_0x000b:
            r1 = r3
        L_0x000c:
            java.util.List r0 = r0.s(r1)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r6.f71174y
            boolean r1 = r1.H()
            if (r1 == 0) goto L_0x003b
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r6.f71174y
            int r5 = r6.f71161l
            if (r5 != r4) goto L_0x001f
            goto L_0x0020
        L_0x001f:
            r2 = r3
        L_0x0020:
            java.lang.String r1 = r1.D1(r2)
            java.lang.String r2 = "none"
            boolean r3 = r2.equals(r1)
            java.lang.String r4 = "owe"
            if (r3 == 0) goto L_0x0032
        L_0x002e:
            r0.remove(r4)
            goto L_0x003b
        L_0x0032:
            boolean r1 = r4.equals(r1)
            r0.remove(r2)
            if (r1 == 0) goto L_0x002e
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.i2():java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x014f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i3(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            T r0 = r5.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f82136o
            java.lang.String r0 = r0.getText()
            boolean r0 = java.util.Objects.equals(r0, r6)
            if (r0 == 0) goto L_0x0021
            T r0 = r5.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPIndicatorInnerErrorTextField r0 = r0.f82135n
            java.lang.String r0 = r0.getText()
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r0 == 0) goto L_0x0021
            return
        L_0x0021:
            T r0 = r5.f21616j
            gk.ge r0 = (gk.ge) r0
            com.tplink.design.text.TPInnerErrorTextField r0 = r0.f82136o
            r0.setText(r6)
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPInnerErrorTextField r6 = r6.f82136o
            r6.setSelectionEnd()
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            if (r6 == 0) goto L_0x0045
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            java.lang.String r0 = ""
            r6.setText(r0)
            goto L_0x004e
        L_0x0045:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r6.setText(r7)
        L_0x004e:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.Z()
            r0 = 8
            r1 = 1
            r2 = 0
            if (r6 != 0) goto L_0x0068
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            if (r6 != 0) goto L_0x0068
            int r6 = r7.length()
            if (r6 < r0) goto L_0x0068
            r6 = r1
            goto L_0x0069
        L_0x0068:
            r6 = r2
        L_0x0069:
            r5.h3(r6)
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r6.setSelectionEnd()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.c0()
            r7 = 2131953206(0x7f130636, float:1.9542876E38)
            r3 = 2131958685(0x7f131b9d, float:1.955399E38)
            if (r6 == 0) goto L_0x00eb
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.Z()
            if (r6 == 0) goto L_0x00de
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.Z()
            if (r6 == 0) goto L_0x0099
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            int r0 = r6.w()
        L_0x0099:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            android.widget.EditText r6 = r6.getEditText()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4[r2] = r0
            java.lang.String r0 = r5.getString(r3, r4)
            r6.setHint(r0)
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            java.lang.String r7 = r5.getString(r7)
            r6.setPlaceholderTextLabel(r7)
            java.lang.Object[] r6 = new java.lang.Object[r1]
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r7 = r5.f71174y
            int r7 = r7.w()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r2] = r7
            r7 = 2131961244(0x7f13259c, float:1.955918E38)
            java.lang.String r6 = r5.getString(r7, r6)
            T r7 = r5.f21616j
            gk.ge r7 = (gk.ge) r7
            android.widget.TextView r7 = r7.f82124c
            r7.setText(r6)
            goto L_0x0133
        L_0x00de:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            android.widget.TextView r6 = r6.f82124c
            r7 = 2131961238(0x7f132596, float:1.9559167E38)
        L_0x00e7:
            r6.setText(r7)
            goto L_0x0133
        L_0x00eb:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            android.widget.EditText r6 = r6.getEditText()
            if (r6 == 0) goto L_0x011d
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            android.widget.EditText r6 = r6.getEditText()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r2] = r0
            java.lang.String r0 = r5.getString(r3, r1)
            r6.setHint(r0)
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            java.lang.String r7 = r5.getString(r7)
            r6.setPlaceholderTextLabel(r7)
        L_0x011d:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            android.widget.TextView r6 = r6.f82124c
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r7 = r5.f71174y
            boolean r7 = r7.H()
            if (r7 == 0) goto L_0x012f
            r7 = 2131961235(0x7f132593, float:1.9559161E38)
            goto L_0x00e7
        L_0x012f:
            r7 = 2131961240(0x7f132598, float:1.9559171E38)
            goto L_0x00e7
        L_0x0133:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            boolean r6 = r6.c0()
            if (r6 != 0) goto L_0x014f
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r6 = r5.f71174y
            java.lang.String r7 = r5.f71162m
            boolean r6 = r6.s0(r7)
            if (r6 == 0) goto L_0x0146
            goto L_0x014f
        L_0x0146:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r7 = 64
            goto L_0x0157
        L_0x014f:
            T r6 = r5.f21616j
            gk.ge r6 = (gk.ge) r6
            com.tplink.design.text.TPIndicatorInnerErrorTextField r6 = r6.f82135n
            r7 = 63
        L_0x0157:
            r6.setCounterMaxLength(r7)
            r5.e2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.i3(java.lang.String, java.lang.String):void");
    }

    private void j2(g<Intent> gVar) {
        sk.c.k().u(a.b.L, a.C0470a.f59139i2);
        Intent intent = new Intent(getContext(), WirelessAdvancedSettingActivity.class);
        intent.putExtra(WirelessAdvancedSettingActivity.f71132y1, this.f71169t);
        gVar.b(intent);
    }

    private void j3() {
        new x2.b(requireContext()).m(R.string.wireless_encryption_wpa3_wpa_confirm_tips).B(R.string.iot_lights_device_not_compatible_continue_text, new p7(this)).r(R.string.common_cancel, new q7()).O();
    }

    private void k2(g<Intent> gVar) {
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Boolean enable2G4 = this.f71169t.getEnable2G4();
        Boolean enable5G1 = this.f71169t.getEnable5G1();
        Boolean enable5G2 = this.f71169t.getEnable5G2();
        Boolean enable6G1 = this.f71169t.getEnable6G1();
        Boolean enable6G2 = this.f71169t.getEnable6G2();
        if (enable2G4 != null) {
            EnumConnectionType enumConnectionType = EnumConnectionType.BAND2_4;
            arrayList.add(enumConnectionType.getConnectionType());
            if (enable2G4.booleanValue()) {
                arrayList2.add(enumConnectionType.getConnectionType());
            }
        }
        if (enable5G1 != null) {
            EnumConnectionType enumConnectionType2 = EnumConnectionType.BAND5_1;
            arrayList.add(enumConnectionType2.getConnectionType());
            if (enable5G1.booleanValue()) {
                arrayList2.add(enumConnectionType2.getConnectionType());
            }
        }
        if (enable5G2 != null) {
            EnumConnectionType enumConnectionType3 = EnumConnectionType.BAND5_2;
            arrayList.add(enumConnectionType3.getConnectionType());
            if (enable5G2.booleanValue()) {
                arrayList2.add(enumConnectionType3.getConnectionType());
            }
        }
        if (enable6G1 != null) {
            EnumConnectionType enumConnectionType4 = EnumConnectionType.BAND6;
            arrayList.add(enumConnectionType4.getConnectionType());
            if (enable6G1.booleanValue()) {
                arrayList2.add(enumConnectionType4.getConnectionType());
            }
        }
        if (enable6G2 != null) {
            EnumConnectionType enumConnectionType5 = EnumConnectionType.BAND6_2;
            arrayList.add(enumConnectionType5.getConnectionType());
            if (enable6G2.booleanValue()) {
                arrayList2.add(enumConnectionType5.getConnectionType());
            }
        }
        Intent intent = new Intent(requireContext(), WirelessBandsActivity.class);
        intent.putStringArrayListExtra(WirelessBandsActivity.Y, new ArrayList(arrayList));
        intent.putStringArrayListExtra(WirelessBandsActivity.Z, new ArrayList(arrayList2));
        if (this.f71161l == 4) {
            Boolean t12 = this.f71174y.t1();
            Boolean u12 = this.f71174y.u1();
            Boolean bool = Boolean.FALSE;
            if (bool.equals(t12)) {
                str = WirelessBandsActivity.Q;
            } else if (bool.equals(u12)) {
                str = WirelessBandsActivity.S;
            }
            intent.putExtra(WirelessBandsActivity.X, str);
        }
        gVar.b(intent);
    }

    private void k3() {
        this.f71174y.D().j(getViewLifecycleOwner(), new e8(this));
        this.f71174y.z().j(getViewLifecycleOwner(), new f8(this));
        this.f71174y.x1().j(getViewLifecycleOwner(), new g8(this));
    }

    private void l2(g<Intent> gVar) {
        Intent intent = new Intent(getContext(), WirelessDetailSettingActivity.class);
        intent.putExtra("mode", 4);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.f71165p);
        gVar.b(intent);
    }

    private void l3() {
        String text = "none".equals(this.f71162m) ? "" : ((ge) this.f21616j).f82135n.getText();
        boolean z10 = false;
        boolean i10 = this.f71174y.i(text, false, this.f71162m, this.f71161l);
        boolean z11 = !((ge) this.f21616j).f82136o.j0() || ((ge) this.f21616j).f82136o.k0();
        h3(!TextUtils.isEmpty(text) && text.length() >= 8 && !this.f71174y.Z());
        if (i10 && z11 && d2()) {
            z10 = true;
        }
        f2(Boolean.valueOf(z10));
    }

    private void m2(g<Intent> gVar) {
        List<String> i22 = i2();
        Intent intent = new Intent(getContext(), WirelessDetailSettingActivity.class);
        intent.putExtra("mode", 2);
        intent.putExtra(WirelessDetailSettingActivity.O2, this.f71162m);
        intent.putStringArrayListExtra(WirelessDetailSettingActivity.V2, (ArrayList) i22);
        gVar.b(intent);
    }

    private void m3() {
        TextView textView;
        int i10;
        if (this.f71174y.H()) {
            ((ge) this.f21616j).f82135n.setPasswordTextIndicator(getString(R.string.common_password_tip, 8), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            ((ge) this.f21616j).f82135n.z0(false);
            textView = ((ge) this.f21616j).f82130i;
            i10 = R.string.wireless_password_biazil_tip;
        } else if (this.f71174y.i0()) {
            textView = ((ge) this.f21616j).f82130i;
            i10 = R.string.wireless_none_password_onz_warning_tip_new;
        } else {
            textView = ((ge) this.f21616j).f82130i;
            i10 = R.string.wireless_none_password_warning_tip;
        }
        textView.setText(i10);
    }

    private void n2(@NonNull Intent intent) {
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(WirelessBandsActivity.Z);
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            if (this.f71169t.getEnable2G4() != null) {
                this.f71169t.setEnable2G4(Boolean.FALSE);
            }
            if (this.f71169t.getEnable5G1() != null) {
                this.f71169t.setEnable5G1(Boolean.FALSE);
            }
            if (this.f71169t.getEnable5G2() != null) {
                this.f71169t.setEnable5G2(Boolean.FALSE);
            }
            if (this.f71169t.getEnable6G1() != null) {
                this.f71169t.setEnable6G1(Boolean.FALSE);
            }
            if (this.f71169t.getEnable6G2() != null) {
                this.f71169t.setEnable6G2(Boolean.FALSE);
            }
            for (String t32 : stringArrayListExtra) {
                t3(t32);
            }
            a3();
            s3();
        }
    }

    private void n3(Integer num, Integer num2, boolean z10) {
        int i10;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        String str;
        String str2 = null;
        if (num == null || num.intValue() < 0) {
            tPTwoLineItemView = ((ge) this.f21616j).f82129h;
            i10 = R.string.client_duration_always;
        } else if (num.intValue() == 0) {
            tPTwoLineItemView = ((ge) this.f21616j).f82129h;
            i10 = R.string.advanced_ipv6_address_type_auto;
        } else {
            if (num2 == null || num2.intValue() <= 0) {
                TPTwoLineItemView tPTwoLineItemView3 = ((ge) this.f21616j).f82129h;
                if (z10) {
                    str2 = getString(R.string.thermostat_fan_time_hours, Integer.valueOf(num.intValue() / 3600));
                }
                tPTwoLineItemView3.setContentText(str2);
                tPTwoLineItemView2 = ((ge) this.f21616j).f82129h;
                str = getString(R.string.thermostat_fan_time_hours, Integer.valueOf(num.intValue() / 3600));
            } else {
                TPTwoLineItemView tPTwoLineItemView4 = ((ge) this.f21616j).f82129h;
                if (z10) {
                    str2 = getString(R.string.client_duration_remain) + ' ' + q7.i(requireContext(), num2.intValue() / 60);
                }
                tPTwoLineItemView4.setContentText(str2);
                tPTwoLineItemView2 = ((ge) this.f21616j).f82129h;
                str = getString(R.string.thermostat_fan_time_hours, Integer.valueOf(num.intValue() / 3600));
            }
            tPTwoLineItemView2.setTagText(str);
            return;
        }
        tPTwoLineItemView.setContentText(i10);
        ((ge) this.f21616j).f82129h.setTagText((String) null);
    }

    private void o2() {
        com.tplink.design.util.accessibility.g.g(((ge) this.f21616j).f82134m).g();
        com.tplink.design.util.accessibility.g.g(((ge) this.f21616j).f82129h).r(new b8(this));
        com.tplink.design.util.accessibility.g.g(((ge) this.f21616j).f82131j).r(new c8(this));
        com.tplink.design.util.accessibility.g.g(((ge) this.f21616j).f82127f).r(new d8(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x018c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean r11) {
        /*
            r10 = this;
            android.content.Context r0 = r10.requireContext()
            android.content.ComponentName r1 = new android.content.ComponentName
            android.content.Context r2 = r10.requireContext()
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.Class<com.tplink.tpm5.component.appwidget.guest.NetworkGuestProvider> r3 = com.tplink.tpm5.component.appwidget.guest.NetworkGuestProvider.class
            r1.<init>(r2, r3)
            com.tplink.tpm5.component.appwidget.i.e(r0, r1)
            boolean r0 = r10.f71173x
            if (r0 == 0) goto L_0x0023
            boolean r0 = r10.f71171v
            if (r0 == 0) goto L_0x0023
            boolean r0 = r10.f71172w
            if (r0 != 0) goto L_0x0023
            return
        L_0x0023:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r10.f71174y
            boolean r0 = r0.W1()
            r10.p3(r0)
            T r0 = r10.f21616j
            gk.ge r0 = (gk.ge) r0
            android.widget.TextView r0 = r0.f82140s
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r1 = r10.f71174y
            boolean r1 = r1.j0()
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L_0x003f
            r1 = r3
            goto L_0x0040
        L_0x003f:
            r1 = r2
        L_0x0040:
            r0.setVisibility(r1)
            if (r11 != 0) goto L_0x0046
            return
        L_0x0046:
            int r0 = r10.f71161l
            r1 = 2
            r4 = 1
            r5 = 0
            if (r0 != r1) goto L_0x00b7
            java.lang.Boolean r0 = r11.getWirelessGuestBand2G4Enable()
            java.lang.Boolean r1 = r11.getWirelessGuestBand5G1Enable()
            java.lang.Boolean r6 = r11.getWirelessGuestBand5G2Enable()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r8 = r7.equals(r0)
            if (r8 != 0) goto L_0x0070
            boolean r8 = r7.equals(r1)
            if (r8 != 0) goto L_0x0070
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r7 = r3
            goto L_0x0071
        L_0x0070:
            r7 = r4
        L_0x0071:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r8 = r11.getAnyWirelessGuest()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r9 = r10.f71174y
            boolean r9 = r9.p0()
            if (r9 == 0) goto L_0x008d
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r9 = r10.f71169t
            r9.setEnable2G4(r0)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable5G1(r1)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable5G2(r6)
            goto L_0x00ac
        L_0x008d:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            r0.setEnable2G4(r1)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            r0.setEnable5G1(r1)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            if (r6 != 0) goto L_0x00a5
            r1 = r5
            goto L_0x00a9
        L_0x00a5:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
        L_0x00a9:
            r0.setEnable5G2(r1)
        L_0x00ac:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable6G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable6G2(r5)
            goto L_0x00ee
        L_0x00b7:
            java.lang.Boolean r0 = r11.getWirelessGuestBand6G1Enable()
            java.lang.Boolean r1 = r11.getWirelessGuestBand6G2Enable()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r7 = r6.equals(r0)
            if (r7 != 0) goto L_0x00d0
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x00ce
            goto L_0x00d0
        L_0x00ce:
            r7 = r3
            goto L_0x00d1
        L_0x00d0:
            r7 = r4
        L_0x00d1:
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean r8 = r11.getWirelessGuest6G()
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r6 = r10.f71169t
            r6.setEnable6G1(r0)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable6G2(r1)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable2G4(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable5G1(r5)
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setEnable5G2(r5)
        L_0x00ee:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            if (r8 == 0) goto L_0x0111
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean$BandwidthLimit r1 = r8.getBandwidthLimit()
            r0.setBandwidthLimit(r1)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r10.f71174y
            boolean r0 = r0.Z1()
            if (r0 == 0) goto L_0x0114
            boolean r0 = r8.isNeedSetVlan()
            if (r0 == 0) goto L_0x0114
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            java.lang.Integer r1 = r8.getVlanId()
            r0.setVlanID(r1)
            goto L_0x0119
        L_0x0111:
            r0.setBandwidthLimit(r5)
        L_0x0114:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setVlanID(r5)
        L_0x0119:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r10.f71174y
            boolean r0 = r0.Y1()
            if (r0 == 0) goto L_0x0137
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r10.f71174y
            boolean r0 = r0.n0()
            if (r0 != 0) goto L_0x0137
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            boolean r1 = r11.isWirelessGuestIsolation()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setIsolation(r1)
            goto L_0x013c
        L_0x0137:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            r0.setIsolation(r5)
        L_0x013c:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r0 = r10.f71169t
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setGuestNetwork(r1)
            r10.b3(r7, r8)
            r10.a3()
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r10.f71174y
            boolean r0 = r0.o0()
            if (r0 == 0) goto L_0x016b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r0 = r11.getWirelessHost6G()
            if (r0 == 0) goto L_0x016b
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r11 = r11.getWirelessHost6G()
            boolean r11 = r11.isEnable()
            if (r11 == 0) goto L_0x016b
        L_0x0161:
            T r11 = r10.f21616j
            gk.ge r11 = (gk.ge) r11
            com.tplink.design.card.TPConstraintCardView r11 = r11.f82125d
            r11.setVisibility(r2)
            goto L_0x0195
        L_0x016b:
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r11 = r10.f71169t
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean$BandwidthLimit r11 = r11.getBandwidthLimit()
            if (r11 != 0) goto L_0x018c
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r11 = r10.f71169t
            java.lang.Integer r11 = r11.getVlanID()
            if (r11 != 0) goto L_0x018c
            com.tplink.tpm5.component.more.wireless.bean.WirelessSettingAdvancedBean r11 = r10.f71169t
            java.lang.Boolean r11 = r11.getIsolation()
            if (r11 != 0) goto L_0x018c
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r11 = r10.f71174y
            boolean r11 = r11.S1()
            if (r11 != 0) goto L_0x018c
            goto L_0x0161
        L_0x018c:
            T r11 = r10.f21616j
            gk.ge r11 = (gk.ge) r11
            com.tplink.design.card.TPConstraintCardView r11 = r11.f82125d
            r11.setVisibility(r3)
        L_0x0195:
            r10.f71173x = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.WirelessGuestSettingFragment.o3(com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean):void");
    }

    private void p2() {
        ((ge) this.f21616j).f82123b.getRoot().setVisibility(this.f71174y.T() ? 0 : 8);
        if (((ge) this.f21616j).f82136o.getEditText() != null) {
            ((ge) this.f21616j).f82136o.getEditText().setFocusableInTouchMode(!this.f71174y.T());
        }
        if (((ge) this.f21616j).f82135n.getEditText() != null) {
            ((ge) this.f21616j).f82135n.getEditText().setFocusableInTouchMode(!this.f71174y.T());
        }
        if (this.f71174y.T()) {
            ((ge) this.f21616j).f82136o.setOnClickListener(new k8(this));
            ((ge) this.f21616j).f82135n.setOnClickListener(new l8(this));
        }
    }

    private void p3(boolean z10) {
        boolean z11 = true;
        if (i2().size() <= 1) {
            z11 = false;
        }
        ((ge) this.f21616j).f82131j.setEnabled(z11);
        ((ge) this.f21616j).f82131j.getTitle().setEnabled(z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view, boolean z10) {
        if (!z10) {
            c2(false, true);
        }
        if (this.f71174y.H() && ((ge) this.f21616j).f82135n.getVisibility() == 0) {
            ((ge) this.f21616j).f82135n.z0(z10);
        }
    }

    private void q3(boolean z10) {
        String text = ((ge) this.f21616j).f82136o.getText();
        String str = (this.f71174y.q0() || this.f71174y.t0()) ? this.f71162m : null;
        String text2 = "none".equals(str) || "owe".equals(str) ? null : ((ge) this.f21616j).f82135n.getText();
        if (this.f71161l == 4) {
            this.f71174y.M2(text, text2, this.f71169t, str, this.f71165p, z10);
        } else {
            this.f71174y.R2(text, text2, this.f71169t, str, this.f71165p, z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean r2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((ge) this.f21616j).f82135n.getEditText().clearFocus();
        return true;
    }

    private void r3() {
        if (!"wpa2+wpa".equals(this.f71162m) || !this.f71174y.I()) {
            q3(true);
            Y2(false);
            return;
        }
        j3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view, boolean z10) {
        if (!z10) {
            c2(true, true);
        } else {
            ((ge) this.f21616j).f82136o.setSelectionEnd();
        }
    }

    private void s3() {
        f2(Boolean.valueOf(e2() && d2()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharSequence t2(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        SpannableString spannableString = new SpannableString(charSequence.toString().replace("\n", ""));
        if (charSequence instanceof Spanned) {
            TextUtils.copySpansFrom((Spanned) charSequence, i10, Math.min(i11, spannableString.length()), (Class) null, spannableString, 0);
        }
        return spannableString;
    }

    private void t3(String str) {
        if (EnumConnectionType.BAND2_4.getConnectionType().equals(str)) {
            this.f71169t.setEnable2G4(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_1.getConnectionType().equals(str)) {
            this.f71169t.setEnable5G1(Boolean.TRUE);
        } else if (EnumConnectionType.BAND5_2.getConnectionType().equals(str)) {
            this.f71169t.setEnable5G2(Boolean.TRUE);
        } else if (EnumConnectionType.BAND6.getConnectionType().equals(str)) {
            this.f71169t.setEnable6G1(Boolean.TRUE);
        } else if (EnumConnectionType.BAND6_2.getConnectionType().equals(str)) {
            this.f71169t.setEnable6G2(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean u2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
        ((ge) this.f21616j).f82136o.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String v2() {
        return com.tplink.design.util.accessibility.g.s(((ge) this.f21616j).f82129h.getTitle().getText().toString(), ((ge) this.f21616j).f82129h.getTag().getText().toString(), ((ge) this.f21616j).f82129h.getContent().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2() {
        String charSequence = ((ge) this.f21616j).f82131j.getContent().getText().toString();
        return com.tplink.design.util.accessibility.g.s(((ge) this.f21616j).f82131j.getTitle().getText().toString(), charSequence.replace(com.tplink.tpm5.component.more.wan.b.K, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.m6_automation_add_new_task_trigger_complete_or) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2() {
        return com.tplink.design.util.accessibility.g.s(((ge) this.f21616j).f82127f.getTitle().getText().toString(), q7.s(requireContext(), ((ge) this.f21616j).f82127f.getContent().getText().toString()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$initManagerFeature$10", new Object[]{view}))) {
            e1(((ge) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.B == null) {
            this.B = new c();
        }
        if (!this.B.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessGuestSettingFragment", "lambda$initManagerFeature$11", new Object[]{view}))) {
            e1(((ge) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: a2 */
    public ge q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ge.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f71174y = (r1) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(r1.class);
        Z2();
        k3();
    }

    public boolean m() {
        com.tplink.libtputility.platform.a.m(getActivity());
        if (this.f71170u == null || !d2()) {
            return super.m();
        }
        g3();
        return true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        if (getArguments() != null) {
            this.f71161l = getArguments().getInt("mode", 2);
        }
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        MenuItem item = menu.getItem(0);
        this.f71170u = item;
        item.setEnabled(false);
        this.f71170u.setVisible(this.f71174y.W1());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71174y.L2(arguments.getBoolean("isShowMenu", true));
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        return menuItem.getItemId() == R.id.common_save ? U2() : super.onOptionsItemSelected(menuItem);
    }
}
