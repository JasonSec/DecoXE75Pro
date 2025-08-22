package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CellLockBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkNrModeType;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import com.tplink.tpm5.component.more.cpe.repository.bo.SignalIndicator;
import com.tplink.tpm5.component.more.cpe.viewmodel.p0;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.l3;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class InternetSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public static final List<String> Y = Arrays.asList(new String[]{"auto", NetworkNrModeType.NSA_ONLY, NetworkNrModeType.SA_ONLY});
    /* access modifiers changed from: private */
    public p0 Q;
    private l3 S;
    private List<String> W;
    private c X;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            InternetSettingActivity.this.Q.a0((String) InternetSettingActivity.Y.get(i10));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x026f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A3(com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L_0x0279
            com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean r0 = r7.getOperator()
            if (r0 == 0) goto L_0x0018
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83375r
            com.tplink.tpm5.component.more.cpe.repository.bo.OperatorBean r1 = r7.getOperator()
            java.lang.String r1 = r1.getAlphaShort()
        L_0x0014:
            r0.setContentText((java.lang.String) r1)
            goto L_0x002b
        L_0x0018:
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r0 = r7.getCpeProfile()
            if (r0 == 0) goto L_0x002b
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83375r
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r1 = r7.getCpeProfile()
            java.lang.String r1 = r1.getName()
            goto L_0x0014
        L_0x002b:
            java.util.List r0 = r7.getNetworkModeList()
            if (r0 == 0) goto L_0x0037
            java.util.List r0 = r7.getNetworkModeList()
            r6.W = r0
        L_0x0037:
            java.lang.Boolean r0 = r7.getMobileData()
            if (r0 == 0) goto L_0x0050
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f83390y2
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            java.lang.Boolean r1 = r7.getMobileData()
            boolean r1 = r1.booleanValue()
            r0.setChecked(r1)
        L_0x0050:
            java.lang.Boolean r0 = r7.getDataRoaming()
            if (r0 == 0) goto L_0x0069
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f83359d
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            java.lang.Boolean r1 = r7.getDataRoaming()
            boolean r1 = r1.booleanValue()
            r0.setChecked(r1)
        L_0x0069:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83379v
            java.lang.String r1 = r7.getNetworkMode()
            int r1 = r6.K2(r1)
            r0.setContentText((int) r1)
            java.lang.String r0 = r7.getNetworkMode()
            java.lang.String r1 = r7.getNetworkNrModeType()
            r6.F3(r0, r1)
            java.lang.String r0 = r7.getVoiceStatus()
            r6.M3(r0)
            r6.N3(r7)
            r6.B3(r7)
            r6.s3(r7)
            r6.E3(r7)
            com.tplink.tpm5.component.more.cpe.viewmodel.p0 r0 = r6.Q
            boolean r0 = r0.A()
            if (r0 == 0) goto L_0x00aa
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPListSectionView r0 = r0.f83386x1
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131952073(0x7f1301c9, float:1.9540578E38)
            goto L_0x00b5
        L_0x00aa:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPListSectionView r0 = r0.f83386x1
            android.widget.TextView r0 = r0.getTitle()
            r1 = 2131951979(0x7f13016b, float:1.9540388E38)
        L_0x00b5:
            r0.setText(r1)
            com.tplink.tpm5.component.more.cpe.viewmodel.p0 r0 = r6.Q
            boolean r0 = r0.z()
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L_0x00cb
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f83358c
            r0.setVisibility(r1)
            goto L_0x00d2
        L_0x00cb:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f83358c
            r0.setVisibility(r2)
        L_0x00d2:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83378u
            java.lang.String r3 = r7.getLocalPhoneNumber()
            r4 = 2131953185(0x7f130621, float:1.9542834E38)
            if (r3 != 0) goto L_0x00e4
            java.lang.String r3 = r6.getString(r4)
            goto L_0x00e8
        L_0x00e4:
            java.lang.String r3 = r7.getLocalPhoneNumber()
        L_0x00e8:
            r0.setContentText((java.lang.String) r3)
            java.lang.String r0 = r7.getImsi()
            if (r0 == 0) goto L_0x0113
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83360e
            r0.setVisibility(r1)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83360e
            java.lang.String r3 = r7.getImsi()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x010b
            java.lang.String r3 = r6.getString(r4)
            goto L_0x010f
        L_0x010b:
            java.lang.String r3 = r7.getImsi()
        L_0x010f:
            r0.setContentText((java.lang.String) r3)
            goto L_0x011a
        L_0x0113:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83360e
            r0.setVisibility(r2)
        L_0x011a:
            java.lang.String r0 = r7.getImei()
            if (r0 == 0) goto L_0x0144
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83373p
            java.lang.String r3 = r7.getImei()
            java.lang.String r5 = ""
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0135
            java.lang.String r3 = r6.getString(r4)
            goto L_0x0139
        L_0x0135:
            java.lang.String r3 = r7.getImei()
        L_0x0139:
            r0.setContentText((java.lang.String) r3)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83373p
            r0.setVisibility(r1)
            goto L_0x014b
        L_0x0144:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83373p
            r0.setVisibility(r2)
        L_0x014b:
            java.lang.String r0 = r7.getIccid()
            if (r0 == 0) goto L_0x0164
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.P
            r0.setVisibility(r1)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.P
            java.lang.String r3 = r7.getIccid()
            r0.setContentText((java.lang.String) r3)
            goto L_0x016b
        L_0x0164:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.P
            r0.setVisibility(r2)
        L_0x016b:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.Q
            java.lang.String r3 = r7.getSimStatus()
            java.lang.String r3 = r6.N2(r3)
            r0.setContentText((java.lang.String) r3)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83385x
            java.lang.String r3 = r7.getNetworkType()
            java.lang.String r3 = r6.L2(r3)
            r0.setContentText((java.lang.String) r3)
            java.lang.Integer r0 = r7.getUpperLayerIndicator5G()
            if (r0 == 0) goto L_0x01b6
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E3
            r0.setVisibility(r1)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E3
            java.lang.Integer r3 = r7.getUpperLayerIndicator5G()
            int r3 = r3.intValue()
            r5 = -1
            if (r3 == r5) goto L_0x01ae
            java.lang.Integer r3 = r7.getUpperLayerIndicator5G()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto L_0x01b2
        L_0x01ae:
            java.lang.String r3 = r6.getString(r4)
        L_0x01b2:
            r0.setContentText((java.lang.String) r3)
            goto L_0x01bd
        L_0x01b6:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.E3
            r0.setVisibility(r2)
        L_0x01bd:
            java.lang.String r0 = r7.getMcc()
            if (r0 == 0) goto L_0x01e5
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83383w2
            r0.setVisibility(r1)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83383w2
            java.lang.String r3 = r7.getMcc()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x01dd
            java.lang.String r3 = r6.getString(r4)
            goto L_0x01e1
        L_0x01dd:
            java.lang.String r3 = r7.getMcc()
        L_0x01e1:
            r0.setContentText((java.lang.String) r3)
            goto L_0x01ec
        L_0x01e5:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83383w2
            r0.setVisibility(r2)
        L_0x01ec:
            java.lang.String r0 = r7.getMnc()
            if (r0 == 0) goto L_0x0214
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83387x2
            r0.setVisibility(r1)
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83387x2
            java.lang.String r3 = r7.getMnc()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x020c
            java.lang.String r3 = r6.getString(r4)
            goto L_0x0210
        L_0x020c:
            java.lang.String r3 = r7.getMnc()
        L_0x0210:
            r0.setContentText((java.lang.String) r3)
            goto L_0x021b
        L_0x0214:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83387x2
            r0.setVisibility(r2)
        L_0x021b:
            java.lang.String r0 = "none"
            java.lang.String r3 = r7.getNetworkType()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0249
            java.lang.Boolean r0 = r7.getRoamingStatus()
            if (r0 != 0) goto L_0x022e
            goto L_0x0249
        L_0x022e:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83367j
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r4 = r7.getRoamingStatus()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0242
            r3 = 2131953199(0x7f13062f, float:1.9542862E38)
            goto L_0x0245
        L_0x0242:
            r3 = 2131953196(0x7f13062c, float:1.9542856E38)
        L_0x0245:
            r0.setContentText((int) r3)
            goto L_0x0250
        L_0x0249:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83367j
            r0.setContentText((int) r4)
        L_0x0250:
            gk.l3 r0 = r6.S
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83362g
            java.util.List r3 = r7.getBandList()
            java.lang.String r3 = r6.I2(r3)
            r0.setContentText((java.lang.String) r3)
            r6.H3(r7)
            gk.l3 r0 = r6.S
            com.tplink.design.button.TPUnderlineButton r0 = r0.f83361f
            com.tplink.tpm5.component.more.cpe.viewmodel.p0 r3 = r6.Q
            boolean r3 = r3.E()
            if (r3 == 0) goto L_0x026f
            goto L_0x0270
        L_0x026f:
            r1 = r2
        L_0x0270:
            r0.setVisibility(r1)
            r6.L3(r7)
            r6.C3(r7)
        L_0x0279:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity.A3(com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean):void");
    }

    private void B3(CpeInternetInfoBean cpeInternetInfoBean) {
        int i10 = 8;
        if (cpeInternetInfoBean.getEnablePing() != null) {
            this.S.f83372o.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView = this.S.f83366i2;
            tPTwoLineItemView.K(tPTwoLineItemView.getVisibility() == 0);
            this.S.f83372o.getActionSwitch().setChecked(Boolean.TRUE.equals(cpeInternetInfoBean.getEnablePing()));
        } else {
            this.S.f83372o.setVisibility(8);
            this.S.f83366i2.K(false);
        }
        l3 l3Var = this.S;
        TPConstraintCardView tPConstraintCardView = l3Var.M3;
        if (l3Var.f83366i2.getVisibility() == 0 || this.S.f83372o.getVisibility() == 0) {
            i10 = 0;
        }
        tPConstraintCardView.setVisibility(i10);
    }

    private void C3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean.getLanMac() == null) {
            this.S.f83371n.setVisibility(8);
            return;
        }
        this.S.f83371n.setVisibility(0);
        this.S.f83377t.setContentText(cpeInternetInfoBean.getLanMac());
    }

    private void D3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            this.S.f83369l.setVisibility(8);
            this.S.f83375r.setEnabled(true);
            this.S.f83375r.getTitle().setEnabled(true);
            this.S.f83375r.getContent().setEnabled(true);
            this.S.f83390y2.setEnabled(true);
            this.S.f83390y2.getTitle().setEnabled(true);
            this.S.f83359d.setEnabled(true);
            this.S.f83359d.getTitle().setEnabled(true);
            this.S.f83372o.setEnabled(true);
            this.S.f83372o.getTitle().setEnabled(true);
            this.S.f83379v.setEnabled(true);
            this.S.f83379v.getTitle().setEnabled(true);
            this.S.f83379v.getContent().setEnabled(true);
            this.S.f83388y.setEnabled(true);
            this.S.f83388y.getTitle().setEnabled(true);
            this.S.f83388y.getContent().setEnabled(true);
            this.S.f83388y.setEndIcon((int) R.drawable.svg_led_control_mode_select);
            this.S.f83363h.setEnabled(true);
            this.S.f83363h.getTitle().setEnabled(true);
            this.S.f83363h.getContent().setEnabled(true);
            this.S.f83382w.setEnabled(true);
            this.S.f83382w.getTitle().setEnabled(true);
            this.S.f83382w.getContent().setEnabled(true);
            this.S.f83361f.setEnabled(true);
            this.S.f83358c.setEnabled(true);
            this.S.f83358c.getTitle().setEnabled(true);
            this.S.f83358c.setEndIcon((int) R.drawable.mp_svg_arrow_end);
            return;
        }
        this.S.f83369l.setVisibility(0);
        this.S.f83375r.setEnabled(false);
        this.S.f83375r.getTitle().setEnabled(false);
        this.S.f83375r.getContent().setEnabled(false);
        this.S.f83390y2.setEnabled(false);
        this.S.f83390y2.getTitle().setEnabled(false);
        this.S.f83359d.setEnabled(false);
        this.S.f83359d.getTitle().setEnabled(false);
        this.S.f83372o.setEnabled(false);
        this.S.f83372o.getTitle().setEnabled(false);
        this.S.f83379v.setEnabled(false);
        this.S.f83379v.getTitle().setEnabled(false);
        this.S.f83379v.getContent().setEnabled(false);
        this.S.f83388y.setEnabled(false);
        this.S.f83388y.getTitle().setEnabled(false);
        this.S.f83388y.getContent().setEnabled(false);
        this.S.f83388y.setEndIcon((Drawable) null);
        this.S.f83363h.setEnabled(false);
        this.S.f83363h.getTitle().setEnabled(false);
        this.S.f83363h.getContent().setEnabled(false);
        this.S.f83382w.setEnabled(false);
        this.S.f83382w.getTitle().setEnabled(false);
        this.S.f83382w.getContent().setEnabled(false);
        this.S.f83361f.setEnabled(false);
        this.S.f83358c.setEnabled(false);
        this.S.f83358c.getTitle().setEnabled(false);
        this.S.f83358c.setEndIcon((Drawable) null);
    }

    private void E3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (this.Q.D()) {
            this.S.f83382w.setVisibility(0);
            this.S.f83363h.K(true);
            if (cpeInternetInfoBean.getNetworkSelection() != null) {
                NetworkSelection networkSelection = cpeInternetInfoBean.getNetworkSelection();
                if (networkSelection.isAuto()) {
                    this.S.f83382w.setContentText((int) R.string.advanced_ipv6_address_type_auto);
                } else if (networkSelection.getOperator() != null) {
                    this.S.f83382w.setContentText(networkSelection.getOperator().getAlphaShort());
                }
            }
        } else {
            this.S.f83382w.setVisibility(8);
            this.S.f83363h.K(false);
        }
    }

    private void F3(String str, String str2) {
        if (str2 == null || (!CpeInternetInfoBean.NetworkMode.PREFER_5G.equals(str) && !CpeInternetInfoBean.NetworkMode.ONLY_5G.equals(str))) {
            this.S.f83388y.setVisibility(8);
            return;
        }
        this.S.f83388y.setVisibility(0);
        this.S.f83388y.setContentText(M2(str2));
    }

    private void G3(Integer num) {
        this.S.J.setVisibility(8);
        this.S.O2.setVisibility(8);
        this.S.M.K(true);
        this.S.O2.K(true);
        this.S.K.setVisibility(8);
        this.S.L.setVisibility(8);
        this.S.I.setVisibility(0);
        this.S.I.setContentText(H2(R.string.common_unit_dbm, num));
    }

    private String H2(int i10, Integer num) {
        if (num == null) {
            return getString(R.string.common_no_info);
        }
        return getString(i10, new Object[]{num});
    }

    private void H3(CpeInternetInfoBean cpeInternetInfoBean) {
        HashMap hashMap = new HashMap(2);
        if (cpeInternetInfoBean.getSignalIndicatorList() != null) {
            for (SignalIndicator next : cpeInternetInfoBean.getSignalIndicatorList()) {
                if (!hashMap.containsKey("nr") && "nr".equals(next.getNetworkType())) {
                    hashMap.put("nr", next);
                }
                if (!hashMap.containsKey("lte") && "lte".equals(next.getNetworkType())) {
                    hashMap.put("lte", next);
                }
            }
        }
        SignalIndicator signalIndicator = (SignalIndicator) hashMap.get("nr");
        SignalIndicator signalIndicator2 = (SignalIndicator) hashMap.get("lte");
        if (signalIndicator != null || signalIndicator2 != null) {
            this.S.J.setVisibility(8);
            this.S.O2.setVisibility(8);
            this.S.I.setVisibility(8);
            this.S.M.K(false);
            w3(cpeInternetInfoBean.getCellInfoLte(), cpeInternetInfoBean.getCellInfoNr());
            K3(signalIndicator);
            J3(signalIndicator2);
        } else if (NetworkType.WCDMA.equals(cpeInternetInfoBean.getNetworkType())) {
            G3(cpeInternetInfoBean.getRssi());
            u3(cpeInternetInfoBean.getCellInfoLte(), cpeInternetInfoBean.getCellInfoNr());
        } else {
            I3(cpeInternetInfoBean.getNetworkType(), cpeInternetInfoBean.getRsrp(), cpeInternetInfoBean.getRsrq(), cpeInternetInfoBean.getSnr(), cpeInternetInfoBean.getTxPower());
            v3(cpeInternetInfoBean.getCellInfoLte(), cpeInternetInfoBean.getCellInfoNr(), cpeInternetInfoBean.getTxPower());
        }
    }

    private String I2(List<String> list) {
        String str;
        if (list == null || list.isEmpty()) {
            return getString(R.string.m6_iot_space_detail_display_none);
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 < list.size() - 1) {
                sb2.append(list.get(i10));
                str = AppInfo.f17638o;
            } else {
                str = list.get(i10);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private void I3(String str, Integer num, Integer num2, Float f10, Integer num3) {
        this.S.J.setVisibility(0);
        this.S.O2.setVisibility(num3 == null ? 8 : 0);
        this.S.M.K(true);
        this.S.K.setVisibility(8);
        this.S.L.setVisibility(8);
        this.S.I.setVisibility(8);
        this.S.W.K(num3 != null);
        if ("none".equals(str)) {
            this.S.C.setContentText((int) R.string.common_no_info);
            this.S.F.setContentText((int) R.string.common_no_info);
            this.S.W.setContentText((int) R.string.common_no_info);
            this.S.O2.setContentText((int) R.string.common_no_info);
            return;
        }
        this.S.C.setContentText(H2(R.string.common_unit_dbm, num));
        this.S.F.setContentText(H2(R.string.common_unit_db, num2));
        this.S.W.setContentText(f10 != null ? getString(R.string.common_unit_db, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(f10)}) : getString(R.string.common_no_info));
        this.S.O2.setContentText((num3 == null || num3.intValue() == -1) ? getString(R.string.common_no_info) : H2(R.string.common_unit_dbm, num3));
    }

    @NonNull
    private List<TPSimplePopupMenuItem> J2() {
        TPSimplePopupMenuItem tPSimplePopupMenuItem;
        String x10 = this.Q.x();
        ArrayList arrayList = new ArrayList();
        for (String next : Y) {
            if (x10.equals(next)) {
                tPSimplePopupMenuItem = new TPSimplePopupMenuItem(M2(next), (int) R.drawable.svg_hook);
                tPSimplePopupMenuItem.q(true);
            } else {
                tPSimplePopupMenuItem = new TPSimplePopupMenuItem(M2(next));
            }
            arrayList.add(tPSimplePopupMenuItem);
        }
        return arrayList;
    }

    private void J3(SignalIndicator signalIndicator) {
        if (signalIndicator == null) {
            this.S.K.setVisibility(8);
            return;
        }
        this.S.K.setVisibility(0);
        this.S.D.setContentText(H2(R.string.common_unit_dbm, signalIndicator.getRsrp()));
        this.S.G.setContentText(H2(R.string.common_unit_db, signalIndicator.getRsrq()));
        this.S.X.setContentText(signalIndicator.getSnr() != null ? getString(R.string.common_unit_db, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(signalIndicator.getSnr())}) : getString(R.string.common_no_info));
        if (signalIndicator.getTxPower() != null) {
            this.S.X.K(true);
            this.S.V2.setContentText(signalIndicator.getTxPower().intValue() == -1 ? getString(R.string.common_no_info) : H2(R.string.common_unit_dbm, signalIndicator.getTxPower()));
            this.S.V2.setVisibility(0);
            return;
        }
        this.S.X.K(false);
        this.S.V2.setVisibility(8);
    }

    private int K2(String str) {
        return CpeInternetInfoBean.NetworkMode.PREFER_5G.equals(str) ? R.string.advanced_data_setting_network_mode_prefer_5g : CpeInternetInfoBean.NetworkMode.ONLY_5G.equals(str) ? R.string.advanced_data_setting_network_mode_only_5g : CpeInternetInfoBean.NetworkMode.PREFER_LTE.equals(str) ? R.string.advanced_internet_network_mode_prefer_lte : CpeInternetInfoBean.NetworkMode.ONLY_LTE.equals(str) ? R.string.advanced_data_setting_network_mode_only_lte : CpeInternetInfoBean.NetworkMode.ONLY_WCDMA.equals(str) ? R.string.advanced_internet_network_mode_only_3g : R.string.wireless_encryption_none;
    }

    private void K3(SignalIndicator signalIndicator) {
        if (signalIndicator == null) {
            this.S.L.setVisibility(8);
            return;
        }
        this.S.L.setVisibility(0);
        this.S.E.setContentText(H2(R.string.common_unit_dbm, signalIndicator.getRsrp()));
        this.S.H.setContentText(H2(R.string.common_unit_db, signalIndicator.getRsrq()));
        this.S.S.setContentText(signalIndicator.getSnr() != null ? getString(R.string.common_unit_db, new Object[]{new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US)).format(signalIndicator.getSnr())}) : getString(R.string.common_no_info));
        if (signalIndicator.getTxPower() != null) {
            this.S.S.K(true);
            this.S.f83384w3.setVisibility(0);
            this.S.f83384w3.setContentText(signalIndicator.getTxPower().intValue() == -1 ? getString(R.string.common_no_info) : H2(R.string.common_unit_dbm, signalIndicator.getTxPower()));
            return;
        }
        this.S.S.K(false);
        this.S.f83384w3.setVisibility(8);
    }

    private String L2(String str) {
        return getString(NetworkType.GSM.equals(str) ? R.string.internet_network_type_gsm : NetworkType.WCDMA.equals(str) ? R.string.internet_network_type_wcdma : "lte".equals(str) ? R.string.internet_network_type_lte : NetworkType.LTE_PLUS.equals(str) ? R.string.internet_network_type_lte_plus : "nr".equals(str) ? R.string.internet_network_type_nr : R.string.wireless_encryption_none);
    }

    private void L3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean.getSignalStrength() == null) {
            this.S.M.setVisibility(8);
            return;
        }
        int intValue = cpeInternetInfoBean.getSignalStrength().intValue();
        int i10 = intValue <= 0 ? R.drawable.svg_network_signal_error : intValue <= 20 ? R.drawable.svg_network_signal_weak : intValue <= 40 ? R.drawable.svg_network_signal_weak_medium : intValue <= 60 ? R.drawable.svg_network_signal_medium : intValue <= 80 ? R.drawable.svg_network_signal_medium_strong : R.drawable.svg_network_signal_strong;
        this.S.M.setVisibility(0);
        this.S.M.setEndIcon(i10);
    }

    private int M2(String str) {
        return NetworkNrModeType.NSA_ONLY.equals(str) ? R.string.advanced_data_setting_nr_mode_nsa_only : NetworkNrModeType.SA_ONLY.equals(str) ? R.string.advanced_data_setting_nr_mode_sa_only : R.string.advanced_data_setting_nr_mode_auto;
    }

    private void M3(String str) {
        this.S.f83389y1.setActionMode(0);
        this.S.V1.setVisibility(0);
        this.S.f83357b2.setVisibility(8);
        if ("lte".equals(str) || "nr".equals(str)) {
            this.S.f83389y1.setEndIcon((int) R.drawable.svg_hook_circle_green_24dp);
            this.S.f83389y1.getContent().setTextColor(ContextCompat.getColor(this, R.color.led_green));
            this.S.f83389y1.setContentText((int) R.string.cpe_profile_sim_voice_status_registered);
        } else if ("none".equals(str)) {
            this.S.f83389y1.setEndIcon((int) R.drawable.svg_attention_yellow);
            ViewGroup.LayoutParams layoutParams = this.S.f83389y1.getEndIcon().getLayoutParams();
            layoutParams.width = com.tplink.libtputility.platform.a.b(this, 20.0f);
            layoutParams.height = com.tplink.libtputility.platform.a.b(this, 20.0f);
            this.S.f83389y1.getEndIcon().setLayoutParams(layoutParams);
            this.S.f83357b2.setVisibility(0);
            this.S.f83389y1.getContent().setTextColor(ContextCompat.getColor(this, R.color.kid_shield_locked_text_color));
            this.S.f83389y1.setContentText((int) R.string.cpe_profile_sim_voice_status_unregistered);
        } else {
            this.S.V1.setVisibility(8);
        }
    }

    private String N2(String str) {
        return getString(SimStatus.READY.equals(str) ? R.string.cpe_profile_sim_status_pin_free : SimStatus.PIN_VERIFIED.equals(str) ? R.string.cpe_profile_sim_status_pin_verified : SimStatus.PIN_LOCK.equals(str) ? R.string.cpe_profile_sim_status_pin_lock : SimStatus.PUK_LOCK.equals(str) ? R.string.cpe_profile_sim_status_puk_lock : "blocked".equals(str) ? R.string.quicksetup_sim_blocked_title : R.string.cpe_profile_sim_status_no_sim);
    }

    private void N3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean.getWanConfig() != null) {
            this.S.f83366i2.setVisibility(0);
            this.S.f83366i2.getEndIcon().setVisibility(0);
            this.S.f83366i2.setEnabled(true);
            this.S.f83366i2.setOnClickListener(new g1(this));
            return;
        }
        this.S.f83366i2.setEnabled(false);
        if (cpeInternetInfoBean.getWanIp() != null) {
            this.S.f83366i2.setVisibility(0);
            this.S.f83366i2.getEndIcon().setVisibility(8);
            this.S.f83366i2.setContentText(cpeInternetInfoBean.getWanIp());
            return;
        }
        this.S.f83366i2.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void V2(Boolean bool) {
        if (bool == null) {
            o3();
            return;
        }
        if (this.Q.t().f() != null) {
            M3(this.Q.t().f().getVoiceStatus());
        }
        if (!bool.booleanValue()) {
            b.D(getString(R.string.common_failed), this.S.getRoot());
        }
    }

    private void W2() {
        l2(this.Q.A() ? R.string.cpe_cellular_wan : R.string.common_internet);
        if (this.Q.B()) {
            this.S.f83381v2.getRoot().setVisibility(0);
        }
        this.S.f83390y2.getActionSwitch().setOnUserCheckedChangeListener(new l1(this));
        this.S.f83359d.getActionSwitch().setOnUserCheckedChangeListener(new m1(this));
        this.S.f83375r.setOnClickListener(new w0(this));
        this.S.f83379v.setOnClickListener(new x0(this));
        this.S.f83363h.setOnClickListener(new y0(this));
        this.S.f83382w.setOnClickListener(new z0(this));
        this.S.f83361f.setOnClickListener(new a1(this));
        this.S.f83366i2.getContent().setSingleLine(false);
        this.S.f83372o.getActionSwitch().setOnUserCheckedChangeListener(new b1(this));
        this.S.f83358c.setOnClickListener(new c1(this));
        this.S.f83388y.setOnClickListener(new d1(this));
        X2();
    }

    private void X2() {
        if (this.Q.G()) {
            this.S.V1.setVisibility(0);
            o3();
            return;
        }
        this.S.V1.setVisibility(8);
        this.S.f83357b2.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.Q.B()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f83390y2.setActionChecked(!z10);
            return;
        }
        this.Q.X(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.Q.B()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f83359d.setActionChecked(!z10);
            return;
        }
        this.Q.V(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            R2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                p3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                P2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                S2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                T2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.Q.B()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f83372o.setActionChecked(!z10);
            return;
        }
        this.Q.W(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$8", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                Q2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$initView$9", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                q3(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i3(int[] iArr, DialogInterface dialogInterface, int i10) {
        iArr[0] = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(int[] iArr, DialogInterface dialogInterface, int i10) {
        this.Q.Y(this.W.get(iArr[0]));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(Boolean bool) {
        D3(Boolean.valueOf(bool != null && bool.booleanValue()));
        z3(Boolean.valueOf(this.Q.F()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        ExtensionsKt.w(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/cpe/view/InternetSettingActivity", "lambda$updateWanIpView$14", new Object[]{view}))) {
            if (this.Q.B()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                U2();
            }
        }
    }

    private void o3() {
        this.S.f83389y1.setContentText((int) R.string.cpe_profile_sim_voice_status_detecting);
        this.S.f83389y1.getContent().setTextColor(ContextCompat.getColor(this, R.color.tpds_color_text_color_primary));
        this.S.f83389y1.setEndIcon((Drawable) null);
        this.S.f83389y1.setActionMode(4);
    }

    private void p3() {
        List<String> list = this.W;
        if (list != null && !list.isEmpty()) {
            String[] strArr = new String[this.W.size()];
            int[] iArr = {0};
            for (int i10 = 0; i10 < this.W.size(); i10++) {
                String string = getString(K2(this.W.get(i10)));
                strArr[i10] = string;
                if (string.contentEquals(this.S.f83379v.getContent().getText())) {
                    iArr[0] = i10;
                }
            }
            new x2.b(this).J(R.string.advanced_data_setting_network_mode).I(strArr, iArr[0], new h1(iArr)).B(R.string.common_ok, new i1(this, iArr)).r(R.string.common_cancel, new j1()).O();
        }
    }

    private void q3(View view) {
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, J2())).l(d0.f9815c).o(new a()).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).s();
    }

    private void r3() {
        this.Q.t().j(this, new v0(this));
        this.Q.u().j(this, new e1(this));
        this.Q.v().j(this, new f1(this));
    }

    private void s3(CpeInternetInfoBean cpeInternetInfoBean) {
        if (!this.Q.y() || CpeInternetInfoBean.NetworkMode.ONLY_WCDMA.equals(cpeInternetInfoBean.getNetworkMode())) {
            this.S.f83363h.setVisibility(8);
            return;
        }
        this.S.f83363h.setVisibility(0);
        if (cpeInternetInfoBean.getBandSelection() == null) {
            return;
        }
        if (Boolean.TRUE.equals(cpeInternetInfoBean.getBandSelection().getAuto())) {
            this.S.f83363h.setContentText((int) R.string.advanced_ipv6_address_type_auto);
        } else {
            this.S.f83363h.setContentText(I2(cpeInternetInfoBean.getBandSelection().getSelectedList()));
        }
    }

    private void t3(CellLockBean cellLockBean, CellLockBean cellLockBean2) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        if (cellLockBean != null && cellLockBean2 != null) {
            this.S.A.setTitleText((int) R.string.internet_setting_pci_lte);
            this.S.B.setTitleText((int) R.string.internet_setting_pci_nr);
            this.S.f83364i.setVisibility(0);
            this.S.A.setVisibility(0);
            this.S.f83370m.setVisibility(0);
            this.S.B.setVisibility(0);
            this.S.f83391z.setVisibility(0);
            if (!TextUtils.isEmpty(cellLockBean.getCellId()) || !TextUtils.isEmpty(cellLockBean2.getCellId())) {
                if (!TextUtils.isEmpty(cellLockBean.getCellId())) {
                    tPTwoLineItemView = this.S.f83364i;
                    str = cellLockBean.getCellId();
                } else {
                    tPTwoLineItemView = this.S.f83364i;
                    str = cellLockBean2.getCellId();
                }
                tPTwoLineItemView.setContentText(str);
            } else {
                this.S.f83364i.setContentText((int) R.string.common_no_info);
            }
            x3(cellLockBean);
        } else if (cellLockBean == null && cellLockBean2 == null) {
            this.S.f83364i.setVisibility(8);
            this.S.A.setVisibility(8);
            this.S.B.setVisibility(8);
            this.S.f83370m.setVisibility(8);
            this.S.f83391z.setVisibility(8);
            return;
        } else if (cellLockBean != null) {
            this.S.A.setTitleText((int) R.string.common_pci);
            this.S.B.setVisibility(8);
            this.S.f83391z.setVisibility(8);
            this.S.f83364i.setVisibility(0);
            this.S.A.setVisibility(0);
            this.S.f83370m.setVisibility(0);
            this.S.f83364i.setContentText(TextUtils.isEmpty(cellLockBean.getCellId()) ? getString(R.string.common_no_info) : cellLockBean.getCellId());
            x3(cellLockBean);
            return;
        } else {
            this.S.B.setTitleText((int) R.string.common_pci);
            this.S.A.setVisibility(8);
            this.S.f83370m.setVisibility(8);
            this.S.f83364i.setVisibility(0);
            this.S.B.setVisibility(0);
            this.S.f83391z.setVisibility(0);
            this.S.f83364i.setContentText(TextUtils.isEmpty(cellLockBean2.getCellId()) ? getString(R.string.common_no_info) : cellLockBean2.getCellId());
        }
        y3(cellLockBean2);
    }

    private void u3(CellLockBean cellLockBean, CellLockBean cellLockBean2) {
        this.S.I.K(true);
        t3(cellLockBean, cellLockBean2);
    }

    private void v3(CellLockBean cellLockBean, CellLockBean cellLockBean2, Integer num) {
        (num == null ? this.S.W : this.S.O2).K(true);
        t3(cellLockBean, cellLockBean2);
    }

    private void w3(CellLockBean cellLockBean, CellLockBean cellLockBean2) {
        this.S.M.K(true);
        t3(cellLockBean, cellLockBean2);
    }

    private void x3(CellLockBean cellLockBean) {
        this.S.A.setContentText(cellLockBean.getPci().intValue() == -1 ? getString(R.string.common_no_info) : cellLockBean.getPci().toString());
        this.S.f83370m.setContentText(cellLockBean.getEarfcn().intValue() == -1 ? getString(R.string.common_no_info) : cellLockBean.getEarfcn().toString());
    }

    private void y3(CellLockBean cellLockBean) {
        this.S.B.setContentText(cellLockBean.getPci().intValue() == -1 ? getString(R.string.common_no_info) : cellLockBean.getPci().toString());
        this.S.f83391z.setContentText(cellLockBean.getNrarfcn().intValue() == -1 ? getString(R.string.common_no_info) : cellLockBean.getNrarfcn().toString());
    }

    private void z3(Boolean bool) {
        TextView textView;
        int i10;
        if (this.Q.C()) {
            this.S.f83369l.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new k1(this)));
            this.S.f83369l.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            return;
        }
        if (Boolean.TRUE.equals(bool)) {
            textView = this.S.f83369l;
            i10 = R.string.advanced_feature_disable_hint;
        } else {
            textView = this.S.f83369l;
            i10 = R.string.advanced_feature_manager_disable_hint;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: protected */
    public Class<? extends p0> O2() {
        return p0.class;
    }

    /* access modifiers changed from: protected */
    public void P2() {
        K1(BandSearchActivity.class);
    }

    /* access modifiers changed from: protected */
    public void Q2() {
        K1(CellLockActivity.class);
    }

    /* access modifiers changed from: protected */
    public void R2() {
        new CpeProfileListFragment().show(B0(), CpeProfileListFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void S2() {
        K1(NetworkSearchActivity.class);
    }

    /* access modifiers changed from: protected */
    public void T2() {
        K1(RadioFrequencyActivity.class);
    }

    /* access modifiers changed from: protected */
    public void U2() {
        K1(WanIpActivity.class);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (p0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(O2());
        W2();
        r3();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        p0 p0Var = this.Q;
        if (p0Var != null) {
            p0Var.d0();
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        p0 p0Var = this.Q;
        if (p0Var != null) {
            p0Var.c0();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        p0 p0Var = this.Q;
        if (p0Var != null) {
            p0Var.b0();
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        l3 c10 = l3.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
