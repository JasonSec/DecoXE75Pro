package com.tplink.tpm5.component.network.device.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkType;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.RadioFrequencyResult;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity;
import com.tplink.tpm5.component.more.hybridmesh.view.HybridMeshDataSettingActivity;
import com.tplink.tpm5.component.more.pin.repository.bo.SimStatus;
import com.tplink.tpm5.component.more.workingmode.view.BackupDataSettingActivity;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.component.network.device.viewmodel.r4;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.k9;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ld.b;
import org.libpag.PAGComposition;
import sb.c;

public class DeviceTopologyCardFragment extends CardViewFragment<k9> {

    /* renamed from: m  reason: collision with root package name */
    private r4 f73460m;

    /* renamed from: n  reason: collision with root package name */
    private int f73461n = 0;

    /* renamed from: o  reason: collision with root package name */
    private boolean f73462o = false;

    /* renamed from: p  reason: collision with root package name */
    private int f73463p = 0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f73464q;

    /* renamed from: r  reason: collision with root package name */
    private String f73465r = null;

    /* renamed from: s  reason: collision with root package name */
    private boolean f73466s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f73467t = false;

    /* renamed from: u  reason: collision with root package name */
    private c f73468u;

    private void E1(float f10) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.H(((k9) this.f74768l).f83151c);
        cVar.f1(((k9) this.f74768l).f83153e.getId(), f10);
        cVar.f1(((k9) this.f74768l).f83154f.getId(), f10);
        cVar.r(((k9) this.f74768l).f83151c);
        cVar.H(((k9) this.f74768l).f83155g);
        cVar.f1(((k9) this.f74768l).f83157i.getId(), f10);
        cVar.f1(((k9) this.f74768l).f83158j.getId(), f10);
        cVar.r(((k9) this.f74768l).f83155g);
        cVar.H(((k9) this.f74768l).f83159k);
        cVar.f1(((k9) this.f74768l).f83162n.getId(), f10);
        cVar.f1(((k9) this.f74768l).f83160l.getId(), f10);
        cVar.f1(((k9) this.f74768l).f83161m.getId(), f10);
        cVar.r(((k9) this.f74768l).f83159k);
    }

    private int F1() {
        int i10 = this.f73461n;
        return (i10 == 0 || i10 == 1 || i10 == 4) ? R.drawable.shape_circle_network_normal : i10 != 5 ? R.drawable.shape_circle_network_error : R.drawable.shape_circle_network_warning;
    }

    private String G1(String str) {
        return getString(NetworkType.GSM.equals(str) ? R.string.internet_network_type_gsm : NetworkType.WCDMA.equals(str) ? R.string.internet_network_type_wcdma : "lte".equals(str) ? R.string.internet_network_type_lte : NetworkType.LTE_PLUS.equals(str) ? R.string.internet_network_type_lte_plus : "nr".equals(str) ? R.string.internet_network_type_nr : R.string.wireless_encryption_none);
    }

    private int H1(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? R.drawable.svg_network_signal_strong : R.drawable.svg_network_signal_medium_strong : R.drawable.svg_network_signal_medium : R.drawable.svg_network_signal_weak_medium : R.drawable.svg_network_signal_weak : R.drawable.svg_network_signal_error;
    }

    private int I1(boolean z10, boolean z11) {
        return z11 ? z10 ? OnboardingDeviceModel.fromCloudModelOrDefault(this.f73460m.J()).isNrLightColorPurple(this.f73460m.A()) ? R.drawable.shape_circle_network_normal_purple : R.drawable.svg_network_online_surface : R.drawable.shape_circle_network_normal : R.drawable.shape_circle_network_error;
    }

    private SpannableString J1(int i10) {
        return d.H().k(getContext(), FlowUnitUtils.o(i10), FlowUnitUtils.n((double) i10), "sans-serif-medium", -1);
    }

    private SpannableString K1(String str) {
        return d.H().k(getContext(), R.string.common_placeholder_format, str, "sans-serif-medium", -1);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String L1() {
        /*
            r13 = this;
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.C
            int r0 = r0.getVisibility()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x001e
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.C
        L_0x0015:
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            goto L_0x0064
        L_0x001e:
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83169u
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0031
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83169u
            goto L_0x0015
        L_0x0031:
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            androidx.constraintlayout.widget.Group r0 = r0.f83174z
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x005d
            T r0 = r13.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.A
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            java.lang.String[] r1 = new java.lang.String[r1]
            r1[r3] = r0
            r0 = 2131959737(0x7f131fb9, float:1.9556123E38)
            java.lang.String r0 = r13.getString(r0)
            r1[r2] = r0
            java.lang.String r0 = com.tplink.design.util.accessibility.g.s(r1)
            return r0
        L_0x005d:
            r0 = 2131957959(0x7f1318c7, float:1.9552517E38)
            java.lang.String r0 = r13.getString(r0)
        L_0x0064:
            r4 = 2131953269(0x7f130675, float:1.9543004E38)
            java.lang.String r4 = r13.getString(r4)
            T r5 = r13.f74768l
            gk.k9 r5 = (gk.k9) r5
            android.widget.LinearLayout r5 = r5.f83150b
            int r5 = r5.getVisibility()
            r6 = 2131953704(0x7f130828, float:1.9543887E38)
            r7 = 2131953698(0x7f130822, float:1.9543874E38)
            java.lang.String r8 = ""
            java.lang.String r9 = ", "
            if (r5 != 0) goto L_0x0116
            T r5 = r13.f74768l
            gk.k9 r5 = (gk.k9) r5
            android.widget.TextView r5 = r5.f83153e
            java.lang.CharSequence r5 = r5.getText()
            boolean r5 = r4.contentEquals(r5)
            if (r5 != 0) goto L_0x00b3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r9)
            java.lang.Object[] r10 = new java.lang.Object[r2]
            T r11 = r13.f74768l
            gk.k9 r11 = (gk.k9) r11
            android.widget.TextView r11 = r11.f83153e
            java.lang.CharSequence r11 = r11.getText()
            r10[r3] = r11
            java.lang.String r7 = r13.getString(r7, r10)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            goto L_0x00b4
        L_0x00b3:
            r5 = r8
        L_0x00b4:
            T r7 = r13.f74768l
            gk.k9 r7 = (gk.k9) r7
            android.widget.TextView r7 = r7.f83157i
            java.lang.CharSequence r7 = r7.getText()
            boolean r4 = r4.contentEquals(r7)
            if (r4 != 0) goto L_0x00e6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r9)
            java.lang.Object[] r7 = new java.lang.Object[r2]
            T r9 = r13.f74768l
            gk.k9 r9 = (gk.k9) r9
            android.widget.TextView r9 = r9.f83157i
            java.lang.CharSequence r9 = r9.getText()
            r7[r3] = r9
            java.lang.String r6 = r13.getString(r6, r7)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            goto L_0x00e7
        L_0x00e6:
            r4 = r8
        L_0x00e7:
            T r6 = r13.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83161m
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L_0x0112
            java.lang.String[] r1 = new java.lang.String[r1]
            r6 = 2131957956(0x7f1318c4, float:1.955251E38)
            java.lang.String r6 = r13.getString(r6)
            r1[r3] = r6
            T r3 = r13.f74768l
            gk.k9 r3 = (gk.k9) r3
            android.widget.TextView r3 = r3.f83162n
            java.lang.CharSequence r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            r1[r2] = r3
            java.lang.String r8 = com.tplink.design.util.accessibility.g.s(r1)
        L_0x0112:
            r1 = r8
            r8 = r5
            goto L_0x0191
        L_0x0116:
            T r1 = r13.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.LinearLayout r1 = r1.f83163o
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L_0x018f
            T r1 = r13.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83167s
            java.lang.CharSequence r1 = r1.getText()
            boolean r1 = r4.contentEquals(r1)
            if (r1 != 0) goto L_0x0154
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r9)
            java.lang.Object[] r5 = new java.lang.Object[r2]
            T r10 = r13.f74768l
            gk.k9 r10 = (gk.k9) r10
            android.widget.TextView r10 = r10.f83167s
            java.lang.CharSequence r10 = r10.getText()
            r5[r3] = r10
            java.lang.String r5 = r13.getString(r7, r5)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            goto L_0x0155
        L_0x0154:
            r1 = r8
        L_0x0155:
            T r5 = r13.f74768l
            gk.k9 r5 = (gk.k9) r5
            android.widget.TextView r5 = r5.E
            java.lang.CharSequence r5 = r5.getText()
            boolean r4 = r4.contentEquals(r5)
            if (r4 != 0) goto L_0x018b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r9)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            T r5 = r13.f74768l
            gk.k9 r5 = (gk.k9) r5
            android.widget.TextView r5 = r5.E
            java.lang.CharSequence r5 = r5.getText()
            r2[r3] = r5
            java.lang.String r2 = r13.getString(r6, r2)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r4 = r2
            r12 = r8
            r8 = r1
            r1 = r12
            goto L_0x0191
        L_0x018b:
            r4 = r8
            r8 = r1
            r1 = r4
            goto L_0x0191
        L_0x018f:
            r1 = r8
            r4 = r1
        L_0x0191:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r8)
            r2.append(r4)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyCardFragment.L1():java.lang.String");
    }

    private SpannableString M1(double d10) {
        return d.H().k(getContext(), FlowUnitUtils.g(d10), FlowUnitUtils.r(d10), "sans-serif-medium", -1);
    }

    private SpannableString N1(Double d10) {
        return M1(d10 != null ? d10.doubleValue() : 0.0d);
    }

    private void O1() {
        O0(this.f73460m.W() ? HybridMeshDataSettingActivity.class : this.f73460m.X() ? BackupDataSettingActivity.class : DataSettingActivity.class);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004f, code lost:
        if (r6.equals(com.tplink.tpm5.component.network.device.viewmodel.r4.f73936u) == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e6, code lost:
        ((gk.k9) r5.f74768l).f83169u.setVisibility(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0138, code lost:
        if (((gk.k9) r5.f74768l).f83169u.getVisibility() != 0) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0182, code lost:
        if (((gk.k9) r5.f74768l).f83169u.getVisibility() != 0) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0184, code lost:
        ((gk.k9) r5.f74768l).f83169u.setVisibility(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x018d, code lost:
        ((gk.k9) r5.f74768l).f83150b.setVisibility(8);
        ((gk.k9) r5.f74768l).f83163o.setVisibility(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P1(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            boolean r0 = r5.f73466s
            java.lang.String r1 = "network_fetch_loading"
            if (r0 == 0) goto L_0x0019
            boolean r0 = r1.equals(r6)
            if (r0 == 0) goto L_0x0019
            boolean r0 = r5.a2()
            if (r0 == 0) goto L_0x0019
            r5.b2()
            return
        L_0x0019:
            T r0 = r5.f74768l
            gk.k9 r0 = (gk.k9) r0
            com.tplink.tpm5.component.network.device.view.DeviceTopologyView r0 = r0.f83165q
            boolean r2 = r1.equals(r6)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x0032
            java.lang.String r2 = "network_fetch_done"
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = r4
            goto L_0x0033
        L_0x0032:
            r2 = r3
        L_0x0033:
            r0.A(r2)
            int r0 = r6.hashCode()
            r2 = -1
            switch(r0) {
                case -1748353794: goto L_0x0052;
                case -1421590515: goto L_0x0049;
                case 133625958: goto L_0x0040;
                default: goto L_0x003e;
            }
        L_0x003e:
            r3 = r2
            goto L_0x005c
        L_0x0040:
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0047
            goto L_0x003e
        L_0x0047:
            r3 = 2
            goto L_0x005c
        L_0x0049:
            java.lang.String r0 = "network_fetch_gateway_disconnect"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x005c
            goto L_0x003e
        L_0x0052:
            java.lang.String r0 = "network_fetch_unreachable"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x005b
            goto L_0x003e
        L_0x005b:
            r3 = r4
        L_0x005c:
            r6 = 2131233067(0x7f08092b, float:1.8082261E38)
            r0 = 8
            r1 = 4
            switch(r3) {
                case 0: goto L_0x013b;
                case 1: goto L_0x00f1;
                case 2: goto L_0x00a4;
                default: goto L_0x0065;
            }
        L_0x0065:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            androidx.constraintlayout.widget.Group r6 = r6.f83174z
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x0082
            r5.b2()
            g7.b r6 = r5.J0()
            com.tplink.tpm5.component.network.device.view.z5 r0 = new com.tplink.tpm5.component.network.device.view.z5
            r0.<init>(r5)
            r2 = 500(0x1f4, double:2.47E-321)
            r6.postDelayed(r0, r2)
        L_0x0082:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x0097
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            r6.setVisibility(r4)
        L_0x0097:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x019f
            goto L_0x00e6
        L_0x00a4:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            androidx.constraintlayout.widget.Group r6 = r6.f83174z
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x00c5
            r5.S1()
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.getRoot()
            r0 = 2131958027(0x7f13190b, float:1.9552655E38)
            java.lang.String r0 = r5.getString(r0)
            r6.announceForAccessibility(r0)
        L_0x00c5:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x00da
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            r6.setVisibility(r1)
        L_0x00da:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x019f
        L_0x00e6:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            r6.setVisibility(r1)
            goto L_0x019f
        L_0x00f1:
            T r2 = r5.f74768l
            gk.k9 r2 = (gk.k9) r2
            android.widget.TextView r2 = r2.f83169u
            r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r6, r4, r4, r4)
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            r2 = 2131953540(0x7f130784, float:1.9543554E38)
            java.lang.String r2 = r5.getString(r2)
            r6.setText(r2)
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            androidx.constraintlayout.widget.Group r6 = r6.f83174z
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x0119
            r5.b2()
        L_0x0119:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x012e
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            r6.setVisibility(r1)
        L_0x012e:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x018d
            goto L_0x0184
        L_0x013b:
            T r2 = r5.f74768l
            gk.k9 r2 = (gk.k9) r2
            android.widget.TextView r2 = r2.f83169u
            r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r6, r4, r4, r4)
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            r2 = 2131953532(0x7f13077c, float:1.9543538E38)
            java.lang.String r2 = r5.getString(r2)
            r6.setText(r2)
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            androidx.constraintlayout.widget.Group r6 = r6.f83174z
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x0163
            r5.b2()
        L_0x0163:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            int r6 = r6.getVisibility()
            if (r6 == r1) goto L_0x0178
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.C
            r6.setVisibility(r1)
        L_0x0178:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L_0x018d
        L_0x0184:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.TextView r6 = r6.f83169u
            r6.setVisibility(r4)
        L_0x018d:
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.LinearLayout r6 = r6.f83150b
            r6.setVisibility(r0)
            T r6 = r5.f74768l
            gk.k9 r6 = (gk.k9) r6
            android.widget.LinearLayout r6 = r6.f83163o
            r6.setVisibility(r0)
        L_0x019f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyCardFragment.P1(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public void Q1(RadioFrequencyResult radioFrequencyResult) {
        boolean z10;
        LiveData<CpeInternetBriefInfoBean> E;
        if (radioFrequencyResult != null && radioFrequencyResult.getQengList() != null && !radioFrequencyResult.getQengList().isEmpty()) {
            Iterator<String> it2 = radioFrequencyResult.getQengList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                String next = it2.next();
                if (next == null || (!next.contains("SA") && !next.contains("NSA"))) {
                }
            }
            z10 = false;
            this.f73467t = z10;
            if (z10) {
                if (this.f73460m.Z()) {
                    E = this.f73460m.w();
                } else if (this.f73460m.V()) {
                    E = this.f73460m.E();
                } else {
                    return;
                }
                e2(E.f());
            }
        }
    }

    private void R1(GenericNetwork genericNetwork) {
        String str;
        GenericDevice p10 = genericNetwork.p();
        this.f73462o = b.G0(genericNetwork);
        if (this.f73460m.U()) {
            str = getString(R.string.internet_backup_internet_access_by_hotspot);
            if (R0() && 5 != this.f73461n) {
                this.f73460m.v0(true);
            }
            this.f73461n = 5;
        } else {
            int i10 = 0;
            if (!b.s0(p10) || b.F0(p10)) {
                String string = getString(R.string.no_internet_connection);
                this.f73461n = 3;
                if (R0()) {
                    this.f73460m.v0(false);
                }
                i2(string);
                return;
            }
            List<GenericDevice> z10 = b.z(genericNetwork);
            if (!z10.isEmpty()) {
                if (z10.size() > 1) {
                    str = getString(b.V(genericNetwork) ? R.string.network_easy_mesh_device_status_offline_plural : R.string.network_device_status_offline_plural, Integer.valueOf(z10.size()));
                } else {
                    str = getString(R.string.network_device_status_offline_singular, "\"" + z10.get(0).getDeviceNickname() + "\"");
                }
                i10 = 2;
            } else {
                str = getString(R.string.network_device_status_looks_well);
            }
            if (R0() && i10 != this.f73461n) {
                this.f73460m.v0(true);
            }
            this.f73461n = i10;
        }
        i2(str);
    }

    private void S1() {
        ((k9) this.f74768l).f83174z.setVisibility(0);
        ((k9) this.f74768l).f83173y.setComposition(ExtensionsKt.R(requireContext(), "pag/mesh/device_topology_loading.pag"));
        ((k9) this.f74768l).f83173y.setRepeatCount(0);
        ((k9) this.f74768l).f83173y.play();
        this.f21617k.postDelayed(new x5(this), 8000);
    }

    private void T1() {
        int i10;
        ((k9) this.f74768l).f83153e.setText(R.string.common_speed_no_info);
        ((k9) this.f74768l).f83157i.setText(R.string.common_speed_no_info);
        ((k9) this.f74768l).f83164p.setOnClickListener(new g6(this));
        ((k9) this.f74768l).f83159k.setOnClickListener(new h6(this));
        S1();
        if (g.E(requireContext())) {
            i10 = 1;
            ((k9) this.f74768l).f83150b.setOrientation(1);
            E1(0.0f);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
            T t10 = this.f74768l;
            ((k9) t10).f83150b.setPaddingRelative(dimensionPixelOffset, ((k9) t10).f83150b.getPaddingTop(), dimensionPixelOffset, ((k9) this.f74768l).f83150b.getPaddingBottom());
        } else {
            i10 = 0;
            ((k9) this.f74768l).f83150b.setOrientation(0);
            E1(0.5f);
            T t11 = this.f74768l;
            ((k9) t11).f83150b.setPaddingRelative(0, ((k9) t11).f83150b.getPaddingTop(), 0, ((k9) this.f74768l).f83150b.getPaddingBottom());
        }
        ((k9) this.f74768l).f83163o.setOrientation(i10);
        g.g(((k9) this.f74768l).f83164p).g().r(new i6(this)).h(new y5(this));
    }

    private static boolean U1() {
        String country = Locale.getDefault().getCountry();
        return RegionCode.AU.getRegionCode().equals(country) || RegionCode.NZ.getRegionCode().equals(country);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1() {
        ((k9) this.f74768l).getRoot().announceForAccessibility(getString(R.string.network_scaffold_refreshed_announce));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1() {
        if (((k9) this.f74768l).f83174z.getVisibility() == 0) {
            P1(this.f73460m.H());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f73468u == null) {
            this.f73468u = new c();
        }
        if (!this.f73468u.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceTopologyCardFragment", "lambda$initView$0", new Object[]{view}))) {
            sk.c.k().v("CategoryNetwork", "ActionClick", a.c.f59408n);
            int i10 = this.f73463p;
            if (i10 > 1) {
                O0(DeviceListActivity.class);
            } else if (i10 == 1) {
                Intent intent = new Intent(requireContext(), DeviceDetailActivity.class);
                intent.putExtra("device_id", this.f73465r);
                startActivity(intent);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f73468u == null) {
            this.f73468u = new c();
        }
        if (!this.f73468u.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceTopologyCardFragment", "lambda$initView$1", new Object[]{view}))) {
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z1() {
        return getString(R.string.device_topology_hint);
    }

    private boolean a2() {
        return (((k9) this.f74768l).f83169u.getVisibility() == 0) || (((k9) this.f74768l).C.getVisibility() == 0);
    }

    private void b2() {
        ((k9) this.f74768l).f83174z.setVisibility(4);
        ((k9) this.f74768l).f83173y.stop();
        ((k9) this.f74768l).f83173y.setComposition((PAGComposition) null);
        ((k9) this.f74768l).f83173y.flush();
        this.f73466s = true;
    }

    private void c2(DataSettingBean dataSettingBean) {
        ((k9) this.f74768l).f83160l.setVisibility(0);
        int doubleValue = (int) ((dataSettingBean.getDataUsage().doubleValue() * 100.0d) / dataSettingBean.getDataAllowance().doubleValue());
        if (doubleValue < 80) {
            ((k9) this.f74768l).f83160l.setIndicatorColor(getResources().getColor(R.color.tpds_green));
        } else if (doubleValue >= 90) {
            ((k9) this.f74768l).f83160l.setIndicatorColor(getResources().getColor(R.color.tpds_red));
        } else {
            ((k9) this.f74768l).f83160l.setIndicatorColor(getResources().getColor(R.color.tpds_orange));
        }
        ((k9) this.f74768l).f83160l.setProgress(doubleValue);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x016c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d2(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean> r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x000a
            java.lang.Object r7 = r7.c()
            com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean r7 = (com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean) r7
            goto L_0x000b
        L_0x000a:
            r7 = r0
        L_0x000b:
            if (r7 != 0) goto L_0x000e
            return
        L_0x000e:
            com.tplink.tpm5.component.network.device.viewmodel.r4 r1 = r6.f73460m
            boolean r1 = r1.O()
            if (r1 == 0) goto L_0x018b
            java.lang.Integer r1 = r7.getDownlinkRate()
            if (r1 == 0) goto L_0x0056
            java.lang.Integer r1 = r7.getUplinkRate()
            if (r1 == 0) goto L_0x0056
            boolean r1 = r6.f73464q
            if (r1 != 0) goto L_0x0056
            com.tplink.tpm5.component.network.device.viewmodel.r4 r1 = r6.f73460m
            boolean r1 = r1.Q()
            if (r1 == 0) goto L_0x0056
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83153e
            java.lang.Integer r2 = r7.getDownlinkRate()
            int r2 = r2.intValue()
            android.text.SpannableString r2 = r6.J1(r2)
            r1.setText(r2)
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83157i
            java.lang.Integer r2 = r7.getUplinkRate()
            int r2 = r2.intValue()
            android.text.SpannableString r2 = r6.J1(r2)
            goto L_0x0080
        L_0x0056:
            com.tplink.tpm5.component.network.device.viewmodel.r4 r1 = r6.f73460m
            boolean r1 = r1.Q()
            if (r1 != 0) goto L_0x0084
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83153e
            r2 = 2131953184(0x7f130620, float:1.9542832E38)
            java.lang.String r3 = r6.getString(r2)
            android.text.SpannableString r3 = r6.K1(r3)
            r1.setText(r3)
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83157i
            java.lang.String r2 = r6.getString(r2)
            android.text.SpannableString r2 = r6.K1(r2)
        L_0x0080:
            r1.setText(r2)
            goto L_0x0099
        L_0x0084:
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83153e
            r2 = 2131953269(0x7f130675, float:1.9543004E38)
            r1.setText(r2)
            T r1 = r6.f74768l
            gk.k9 r1 = (gk.k9) r1
            android.widget.TextView r1 = r1.f83157i
            r1.setText(r2)
        L_0x0099:
            java.lang.Double r1 = r7.getDataUsage()
            r2 = 0
            r3 = 8
            if (r1 == 0) goto L_0x016c
            java.lang.Double r0 = r7.getDataAllowance()
            if (r0 == 0) goto L_0x013d
            java.lang.Boolean r0 = r7.getEnable()
            if (r0 == 0) goto L_0x00b8
            java.lang.Boolean r0 = r7.getEnable()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x013d
        L_0x00b8:
            java.lang.Double r0 = r7.getDataAllowance()
            if (r0 == 0) goto L_0x00cd
            java.lang.Double r0 = r7.getDataAllowance()
            double r0 = r0.doubleValue()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x00cd
            goto L_0x013d
        L_0x00cd:
            r6.c2(r7)
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83161m
            r1 = 4
            r0.setVisibility(r1)
            android.content.Context r0 = r6.getContext()
            java.lang.Double r1 = r7.getDataUsage()
            java.lang.String r0 = com.tplink.tpm5.component.more.datasetting.FlowUnitUtils.h(r0, r1)
            android.content.Context r1 = r6.getContext()
            java.lang.Double r2 = r7.getDataAllowance()
            java.lang.String r1 = com.tplink.tpm5.component.more.datasetting.FlowUnitUtils.h(r1, r2)
            int r0 = r0.length()
            int r2 = r1.length()
            int r0 = r0 + r2
            r2 = 14
            if (r0 <= r2) goto L_0x0100
            goto L_0x0107
        L_0x0100:
            r3 = 10
            if (r0 <= r3) goto L_0x0105
            goto L_0x0107
        L_0x0105:
            r3 = 12
        L_0x0107:
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83162n
            float r2 = (float) r3
            r0.setTextSize(r2)
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83162n
            java.lang.Double r7 = r7.getDataUsage()
            android.text.SpannableString r7 = r6.N1(r7)
            r0.setText(r7)
            T r7 = r6.f74768l
            gk.k9 r7 = (gk.k9) r7
            android.widget.TextView r7 = r7.f83162n
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "/"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.append(r0)
            goto L_0x018b
        L_0x013d:
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            com.google.android.material.progressindicator.LinearProgressIndicator r0 = r0.f83160l
            r0.setVisibility(r3)
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83161m
            r0.setVisibility(r2)
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83162n
            r1 = 1096810496(0x41600000, float:14.0)
            r0.setTextSize(r1)
            T r0 = r6.f74768l
            gk.k9 r0 = (gk.k9) r0
            android.widget.TextView r0 = r0.f83162n
            java.lang.Double r7 = r7.getDataUsage()
            android.text.SpannableString r7 = r6.N1(r7)
            r0.setText(r7)
            goto L_0x018b
        L_0x016c:
            T r7 = r6.f74768l
            gk.k9 r7 = (gk.k9) r7
            com.google.android.material.progressindicator.LinearProgressIndicator r7 = r7.f83160l
            r7.setVisibility(r3)
            T r7 = r6.f74768l
            gk.k9 r7 = (gk.k9) r7
            android.widget.TextView r7 = r7.f83161m
            r7.setVisibility(r2)
            T r7 = r6.f74768l
            gk.k9 r7 = (gk.k9) r7
            android.widget.TextView r7 = r7.f83162n
            android.text.SpannableString r0 = r6.N1(r0)
            r7.setText(r0)
        L_0x018b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyCardFragment.d2(com.tplink.apps.extensions.resource.k):void");
    }

    /* access modifiers changed from: private */
    public void e2(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        int i10;
        String str;
        int i11;
        if (cpeInternetBriefInfoBean != null && this.f73460m.O()) {
            ((k9) this.f74768l).f83165q.w(cpeInternetBriefInfoBean.isCpeSignalWeak());
            boolean z10 = true;
            if (SimStatus.NO_SIM.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PIN_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || SimStatus.PUK_LOCK.equals(cpeInternetBriefInfoBean.getSimStatus()) || "blocked".equals(cpeInternetBriefInfoBean.getSimStatus()) || 3 == this.f73461n) {
                str = getString(R.string.no_internet_connection);
                ((k9) this.f74768l).f83171w.setVisibility(8);
                ((k9) this.f74768l).f83170v.setVisibility(8);
                this.f73464q = true;
                i10 = R.drawable.shape_circle_network_error;
            } else {
                this.f73464q = false;
                str = (cpeInternetBriefInfoBean.getOperator() == null || cpeInternetBriefInfoBean.getOperator().getAlphaShort() == null) ? getString(R.string.common_no_info) : getString(R.string.common_brackets_placeholder_format, cpeInternetBriefInfoBean.getOperator().getAlphaShort(), G1(cpeInternetBriefInfoBean.getNetworkType()));
                if (!SimStatus.PIN_VERIFIED.equals(cpeInternetBriefInfoBean.getSimStatus()) && !SimStatus.READY.equals(cpeInternetBriefInfoBean.getSimStatus())) {
                    z10 = false;
                }
                i10 = I1("nr".equals(cpeInternetBriefInfoBean.getNetworkType()), z10);
                ((k9) this.f74768l).f83171w.setVisibility(0);
                if (cpeInternetBriefInfoBean.getSignalStrengthLte() == null && cpeInternetBriefInfoBean.getSignalStrengthNr() == null) {
                    ((k9) this.f74768l).f83170v.setVisibility(8);
                    ((k9) this.f74768l).f83171w.setText((CharSequence) null);
                    l2(cpeInternetBriefInfoBean.getSignalStrength(), z10);
                } else {
                    ((k9) this.f74768l).f83170v.setVisibility(0);
                    ((k9) this.f74768l).f83171w.setText(R.string.internet_network_type_lte);
                    if (!this.f73467t || !this.f73460m.a0() || cpeInternetBriefInfoBean.getSignalStrengthLte() != null || cpeInternetBriefInfoBean.getSignalStrengthNr() == null) {
                        j2(cpeInternetBriefInfoBean.getSignalStrengthLte());
                        i11 = cpeInternetBriefInfoBean.getSignalStrengthNr();
                    } else {
                        j2(Integer.valueOf(cpeInternetBriefInfoBean.getSignalStrengthNr().intValue() == -1 ? 0 : cpeInternetBriefInfoBean.getSignalStrengthNr().intValue()));
                        i11 = -1;
                    }
                    k2(i11);
                }
            }
            ((k9) this.f74768l).C.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
            ((k9) this.f74768l).C.setText(str);
        }
    }

    private void f2() {
        int i10 = 0;
        ((k9) this.f74768l).f83150b.setVisibility((!this.f73460m.O() || this.f73460m.T() || this.f73461n == 3 || this.f73460m.R()) ? 8 : 0);
        LinearLayout linearLayout = ((k9) this.f74768l).f83163o;
        if (!this.f73460m.S() || this.f73460m.O() || this.f73460m.T() || this.f73461n == 3 || this.f73460m.R()) {
            i10 = 8;
        }
        linearLayout.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void g2(GenericNetwork genericNetwork) {
        if (genericNetwork == null) {
            if (this.f73460m.I() != null) {
                genericNetwork = this.f73460m.I();
            } else {
                return;
            }
        }
        List<DeviceInfoItem> C = this.f73460m.C(genericNetwork.j());
        if (C.isEmpty()) {
            ((k9) this.f74768l).f83165q.setVisibility(8);
            ((k9) this.f74768l).f83168t.setVisibility(0);
        } else {
            ((k9) this.f74768l).f83165q.setVisibility(0);
            ((k9) this.f74768l).f83168t.setVisibility(8);
            HashMap hashMap = new HashMap();
            hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.f73460m.S()));
            hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.f73460m.Y()));
            hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.f73460m.b0()));
            ((k9) this.f74768l).f83165q.x(C, this.f73460m.P(), this.f73462o, hashMap);
            this.f73463p = C.size();
            this.f73465r = genericNetwork.u();
        }
        f2();
        R1(genericNetwork);
    }

    /* access modifiers changed from: private */
    public void h2(k<DeviceSpeedBean> kVar) {
        if (kVar == null || kVar.c() == null) {
            ((k9) this.f74768l).f83167s.setText(R.string.common_speed_no_info);
            ((k9) this.f74768l).E.setText(R.string.common_speed_no_info);
            return;
        }
        DeviceSpeedBean c10 = kVar.c();
        ((k9) this.f74768l).f83167s.setText(c10.getDownloadSpeed() < 0 ? getString(R.string.common_speed_no_info) : J1(c10.getDownloadSpeed()));
        ((k9) this.f74768l).E.setText(c10.getUploadSpeed() < 0 ? getString(R.string.common_speed_no_info) : J1(c10.getUploadSpeed()));
    }

    private void i2(String str) {
        View view;
        int F1 = F1();
        if (this.f73462o) {
            str = getString(R.string.wifi_schedule_device_title);
            F1 = R.drawable.svg_wifi_off_grey_24;
        }
        if (this.f73460m.O()) {
            ((k9) this.f74768l).f83150b.setVisibility((this.f73460m.T() || this.f73460m.R()) ? 8 : 0);
        } else {
            ((k9) this.f74768l).C.setCompoundDrawablesRelativeWithIntrinsicBounds(F1, 0, 0, 0);
            ((k9) this.f74768l).C.setText(str);
            ((k9) this.f74768l).f83170v.setVisibility(8);
            ((k9) this.f74768l).f83171w.setVisibility(8);
            ((k9) this.f74768l).f83150b.setVisibility(8);
        }
        if (3 == this.f73461n || this.f73460m.R()) {
            ((k9) this.f74768l).f83163o.setVisibility(8);
            ((k9) this.f74768l).f83170v.setVisibility(8);
            view = ((k9) this.f74768l).f83171w;
        } else if (this.f73460m.O() || this.f73460m.T() || !this.f73460m.S() || this.f73460m.T()) {
            view = ((k9) this.f74768l).f83163o;
        } else {
            ((k9) this.f74768l).f83163o.setVisibility(0);
            return;
        }
        view.setVisibility(8);
    }

    private void j2(Integer num) {
        TextView textView;
        int i10;
        if (num == null) {
            ((k9) this.f74768l).f83171w.setVisibility(8);
            return;
        }
        if (num.intValue() == -1) {
            textView = ((k9) this.f74768l).f83171w;
            i10 = H1(-1);
        } else if (num.intValue() == 0) {
            textView = ((k9) this.f74768l).f83171w;
            i10 = R.mipmap.ic_network_signal_weak;
        } else {
            ((k9) this.f74768l).f83171w.setCompoundDrawablesRelativeWithIntrinsicBounds(H1((num.intValue() - 1) / 20), 0, 0, 0);
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
    }

    private void k2(Integer num) {
        TextView textView;
        int i10;
        if (num == null) {
            ((k9) this.f74768l).f83170v.setVisibility(8);
            return;
        }
        if (num.intValue() == -1) {
            textView = ((k9) this.f74768l).f83170v;
            i10 = H1(-1);
        } else if (num.intValue() == 0) {
            textView = ((k9) this.f74768l).f83170v;
            i10 = R.mipmap.ic_network_signal_weak;
        } else {
            ((k9) this.f74768l).f83170v.setCompoundDrawablesRelativeWithIntrinsicBounds(H1((num.intValue() - 1) / 20), 0, 0, 0);
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
    }

    private void l2(Integer num, boolean z10) {
        if (num == null) {
            ((k9) this.f74768l).f83171w.setCompoundDrawablesRelativeWithIntrinsicBounds(H1(-1), 0, 0, 0);
        } else {
            ((k9) this.f74768l).f83171w.setCompoundDrawablesRelativeWithIntrinsicBounds(H1((num.intValue() - 1) / 20), 0, 0, 0);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public k9 o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return k9.d(layoutInflater, viewGroup, true);
    }

    public void f1() {
        super.f1();
        this.f73460m.w0();
    }

    public void g1() {
        super.g1();
        this.f73460m.v();
        this.f73460m.u0(this.f73461n != 3);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        T1();
        r4 r4Var = (r4) new w0((a1) this, (w0.b) new i((Fragment) this)).a(r4.class);
        this.f73460m = r4Var;
        r4Var.D().j(getViewLifecycleOwner(), new a6(this));
        this.f73460m.x().j(getViewLifecycleOwner(), new b6(this));
        this.f73460m.y().j(getViewLifecycleOwner(), new c6(this));
        this.f73460m.F().j(getViewLifecycleOwner(), new c6(this));
        this.f73460m.w().j(getViewLifecycleOwner(), new d6(this));
        this.f73460m.E().j(getViewLifecycleOwner(), new d6(this));
        this.f73460m.K().j(getViewLifecycleOwner(), new e6(this));
        this.f73460m.L().j(getViewLifecycleOwner(), new f6(this));
        this.f73460m.G().j(getViewLifecycleOwner(), new f6(this));
    }

    /* access modifiers changed from: protected */
    public void q1() {
        this.f73460m.B();
        this.f73460m.u0(this.f73461n != 3);
    }
}
