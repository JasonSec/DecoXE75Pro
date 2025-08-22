package com.tplink.tpm5.component.more.wps.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.button.TPCountdownButton;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.wps.adapter.f;
import com.tplink.tpm5.component.more.wps.repository.bo.EnumWPSStatus;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoListBean;
import com.tplink.tpm5.component.more.wps.viewmodel.j;
import com.tplink.tpm5.util.talkback.b;
import gk.d8;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class WPSListActivity extends BaseActivity<d8> {
    private final List<WPSInfoBean> Q = new ArrayList();
    private f S;
    private boolean W = true;
    private boolean X = false;
    private d8 Y;
    private j Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f72141b1;

    private boolean A2() {
        WirelessHostBean f10 = this.Z.p().f();
        return f10 != null && "wpa3".equals(f10.getEncryptionMode());
    }

    private boolean B2(int i10) {
        if (this.Q.get(i10).getStatus() == 0) {
            return true;
        }
        if (1 == this.Q.get(i10).getStatus()) {
            return i10 == x2();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view, boolean z10) {
        if (b.a(this) && z10) {
            this.Y.getRoot().announceForAccessibility(getString(R.string.ada_wps_success));
        }
        for (WPSInfoBean next : this.Q) {
            if (next.getStatus() != 4 && z10) {
                next.resetStatus();
            }
        }
        this.Z.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f72141b1 == null) {
            this.f72141b1 = new c();
        }
        if (!this.f72141b1.b(d.b("com/tplink/tpm5/component/more/wps/view/WPSListActivity", "lambda$initView$1", new Object[]{view}))) {
            TPCountdownButton tPCountdownButton = (TPCountdownButton) view;
            if (this.Z.w()) {
                tPCountdownButton.T();
                onPageReadOnly(this.Y.getRoot());
                return;
            }
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue >= 0 && intValue < this.Q.size() && B2(intValue)) {
                if (A2()) {
                    tPCountdownButton.T();
                    M2();
                    return;
                }
                J2(intValue);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Y.f81258f.getActionSwitch().setStateLoading(true);
            this.Z.G(z10);
            this.Y.f81262j.setVisibility(z10 ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 F2(TPSnackBar.a aVar) {
        aVar.Q(0);
        aVar.U(true);
        aVar.L(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(WPSInfoListBean wPSInfoListBean) {
        if (wPSInfoListBean == null) {
            return;
        }
        if (!this.X) {
            Q2(wPSInfoListBean);
        } else {
            P2(wPSInfoListBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(k kVar) {
        if (kVar != null && ((Integer) kVar.c()).intValue() != 0) {
            if (!this.X) {
                O2();
            } else {
                P2((WPSInfoListBean) null);
            }
            L2(((Integer) kVar.c()).intValue() == -5101 ? R.string.wireless_encryption_wpa3_not_support_wps_tips : R.string.wps_setting_failed_hint);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.W = true;
        }
    }

    private void J2(int i10) {
        WPSInfoBean wPSInfoBean;
        EnumWPSStatus enumWPSStatus;
        WPSBean wPSBean;
        this.W = false;
        int x22 = x2();
        if (x22 < 0) {
            wPSInfoBean = this.Q.get(i10);
            if (wPSInfoBean != null) {
                this.Y.f81258f.setEnabled(false);
                for (WPSInfoBean next : this.Q) {
                    if (next.getStatus() != 4) {
                        next.setStatus(5);
                    }
                }
                wPSInfoBean.setStatus(1);
                wPSBean = wPSInfoBean.getWpsBean();
                enumWPSStatus = EnumWPSStatus.SCANNING;
            } else {
                return;
            }
        } else if (i10 == x22 && (wPSInfoBean = this.Q.get(i10)) != null) {
            wPSInfoBean.setStatus(3);
            wPSBean = wPSInfoBean.getWpsBean();
            enumWPSStatus = EnumWPSStatus.IDLE;
        } else {
            return;
        }
        wPSBean.setWpsState(enumWPSStatus);
        wPSInfoBean.getWpsBean().setRemaingTime(wPSInfoBean.getMaxScanningTime());
        this.S.w(this.Q);
        this.Z.H(wPSInfoBean.getWpsBean());
    }

    /* access modifiers changed from: private */
    public void K2(WirelessHostBean wirelessHostBean) {
        if (wirelessHostBean != null) {
            boolean isEnableHideSSID = wirelessHostBean.isEnableHideSSID();
            this.X = isEnableHideSSID;
            if (isEnableHideSSID) {
                P2((WPSInfoListBean) null);
            }
        }
    }

    private void L2(int i10) {
        TPSnackBar.p(this.Y.getRoot(), getString(i10), new e());
    }

    private void M2() {
        new x2.b(this).m(R.string.wireless_encryption_wpa3_conflict_tips).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void N2() {
        this.Z.r().j(this, new a(this));
        this.Z.s().j(this, new b(this));
        this.Z.m().j(this, new c(this));
        this.Z.p().j(this, new d(this));
    }

    private void O2() {
        int i10 = 0;
        this.Y.f81263k.setLoading(false);
        if (this.Z.v()) {
            this.Y.f81257e.setVisibility(0);
            boolean I = this.Y.f81258f.I();
            this.Y.f81262j.setVisibility(I ? 0 : 8);
            TextView textView = this.Y.f81260h;
            if (!this.Z.t() || !I) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        } else {
            this.Y.f81255c.setVisibility(0);
            this.Y.f81262j.setVisibility(0);
            TextView textView2 = this.Y.f81260h;
            if (!this.Z.t()) {
                i10 = 8;
            }
            textView2.setVisibility(i10);
        }
        this.Y.f81260h.setText(R.string.wps_setting_note_title);
        for (WPSInfoBean next : this.Q) {
            if (next.getStatus() != 4) {
                if (next.getStatus() == 1) {
                    next.setStatus(3);
                } else if (next.getStatus() != 3) {
                    next.resetStatus();
                }
            }
        }
        f fVar = this.S;
        if (fVar != null) {
            fVar.w(this.Q);
        }
    }

    private void P2(WPSInfoListBean wPSInfoListBean) {
        int i10 = 0;
        this.Y.f81263k.setLoading(false);
        if (this.Z.v()) {
            this.Y.f81256d.setVisibility(0);
            this.Y.f81258f.getActionSwitch().setStateLoading(false);
            boolean I = this.Y.f81258f.I();
            this.Y.f81262j.setVisibility(I ? 0 : 8);
            TextView textView = this.Y.f81260h;
            if (!I) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        } else {
            this.Y.f81255c.setVisibility(0);
            this.Y.f81262j.setVisibility(0);
            this.Y.f81260h.setVisibility(0);
            this.Y.f81260h.setText(R.string.wps_unavailable_since_ssid_hided);
        }
        if (wPSInfoListBean != null) {
            this.Q.clear();
            this.Q.addAll(wPSInfoListBean.getWpsInfoBeans());
        }
        for (WPSInfoBean next : this.Q) {
            if (next.getStatus() != 4) {
                next.setStatus(5);
            }
        }
        f fVar = this.S;
        if (fVar != null) {
            fVar.w(this.Q);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0071, code lost:
        if (r4.Z.t() != false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004f, code lost:
        if (r5.isEnable() != false) goto L_0x0073;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Q2(com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoListBean r5) {
        /*
            r4 = this;
            gk.d8 r0 = r4.Y
            com.tplink.design.blank.TPBlankView r0 = r0.f81263k
            r1 = 0
            r0.setLoading(r1)
            com.tplink.tpm5.component.more.wps.viewmodel.j r0 = r4.Z
            boolean r0 = r0.v()
            r2 = 8
            if (r0 == 0) goto L_0x0052
            gk.d8 r0 = r4.Y
            androidx.constraintlayout.widget.Group r0 = r0.f81257e
            r0.setVisibility(r1)
            gk.d8 r0 = r4.Y
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f81258f
            boolean r3 = r5.isEnable()
            r0.setActionChecked(r3)
            gk.d8 r0 = r4.Y
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f81258f
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            r0.setStateLoading(r1)
            gk.d8 r0 = r4.Y
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81262j
            boolean r3 = r5.isEnable()
            if (r3 == 0) goto L_0x003b
            r3 = r1
            goto L_0x003c
        L_0x003b:
            r3 = r2
        L_0x003c:
            r0.setVisibility(r3)
            gk.d8 r0 = r4.Y
            android.widget.TextView r0 = r0.f81260h
            com.tplink.tpm5.component.more.wps.viewmodel.j r3 = r4.Z
            boolean r3 = r3.t()
            if (r3 == 0) goto L_0x0074
            boolean r3 = r5.isEnable()
            if (r3 == 0) goto L_0x0074
            goto L_0x0073
        L_0x0052:
            gk.d8 r0 = r4.Y
            android.widget.TextView r0 = r0.f81255c
            r0.setVisibility(r1)
            gk.d8 r0 = r4.Y
            androidx.constraintlayout.widget.Group r0 = r0.f81257e
            r0.setVisibility(r2)
            gk.d8 r0 = r4.Y
            com.tplink.design.card.TPConstraintCardView r0 = r0.f81262j
            r0.setVisibility(r1)
            gk.d8 r0 = r4.Y
            android.widget.TextView r0 = r0.f81260h
            com.tplink.tpm5.component.more.wps.viewmodel.j r3 = r4.Z
            boolean r3 = r3.t()
            if (r3 == 0) goto L_0x0074
        L_0x0073:
            r2 = r1
        L_0x0074:
            r0.setVisibility(r2)
            gk.d8 r0 = r4.Y
            android.widget.TextView r0 = r0.f81260h
            r2 = 2131961310(0x7f1325de, float:1.9559313E38)
            r0.setText(r2)
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r0 = r4.Q
            r0.clear()
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r0 = r4.Q
            java.util.List r5 = r5.getWpsInfoBeans()
            r0.addAll(r5)
            int r5 = r4.x2()
            if (r5 >= 0) goto L_0x00a7
            com.tplink.tpm5.component.more.wps.adapter.f r5 = r4.S
            if (r5 == 0) goto L_0x009e
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r0 = r4.Q
            r5.w(r0)
        L_0x009e:
            gk.d8 r5 = r4.Y
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f81258f
            r0 = 1
            r5.setEnabled(r0)
            goto L_0x00e5
        L_0x00a7:
            gk.d8 r5 = r4.Y
            com.tplink.design.list.TPSingleLineItemView r5 = r5.f81258f
            r5.setEnabled(r1)
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r5 = r4.Q
            java.util.Iterator r5 = r5.iterator()
        L_0x00b4:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x00d8
            java.lang.Object r0 = r5.next()
            com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean r0 = (com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean) r0
            int r2 = r0.getStatus()
            r3 = 4
            if (r2 == r3) goto L_0x00b4
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r2 = r4.Q
            int r2 = r2.indexOf(r0)
            int r3 = r4.x2()
            if (r2 == r3) goto L_0x00b4
            r2 = 5
            r0.setStatus(r2)
            goto L_0x00b4
        L_0x00d8:
            boolean r5 = r4.W
            if (r5 == 0) goto L_0x00e5
            com.tplink.tpm5.component.more.wps.adapter.f r5 = r4.S
            if (r5 == 0) goto L_0x00e5
            java.util.List<com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean> r0 = r4.Q
            r5.w(r0)
        L_0x00e5:
            boolean r5 = r4.W
            if (r5 == 0) goto L_0x00eb
            r4.W = r1
        L_0x00eb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wps.view.WPSListActivity.Q2(com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoListBean):void");
    }

    private void w2() {
        if (this.Z.u()) {
            this.Z.l();
        }
        finish();
    }

    private int x2() {
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            if (1 == this.Q.get(i10).getStatus()) {
                return i10;
            }
        }
        return -1;
    }

    private void y2() {
        this.Z.n();
        this.Z.q();
    }

    private void z2() {
        l2(R.string.m6_setting_setting_wps);
        this.Y.f81263k.setLoading(true);
        this.Y.f81254b.getRoot().setVisibility(this.Z.w() ? 0 : 8);
        f fVar = new f(this, this.Q);
        this.S = fVar;
        fVar.setHasStableIds(true);
        this.Y.f81261i.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.Y.f81261i.setAdapter(this.S);
        this.S.t(new f(this));
        this.S.u(new g(this));
        if (this.Z.v()) {
            this.Y.f81257e.setVisibility(0);
            this.Y.f81258f.getActionSwitch().setOnUserCheckedChangeListener(new h(this));
            this.Y.f81255c.setVisibility(8);
            return;
        }
        this.Y.f81257e.setVisibility(8);
        this.Y.f81255c.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Z = (j) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(j.class);
        z2();
        N2();
        y2();
    }

    public void onBackPressed() {
        w2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: v2 */
    public d8 t1(@androidx.annotation.Nullable Bundle bundle) {
        d8 c10 = d8.c(getLayoutInflater());
        this.Y = c10;
        return c10;
    }
}
