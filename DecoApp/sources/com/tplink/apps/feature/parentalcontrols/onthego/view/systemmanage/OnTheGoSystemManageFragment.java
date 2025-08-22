package com.tplink.apps.feature.parentalcontrols.onthego.view.systemmanage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.w;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean;
import dagger.hilt.android.AndroidEntryPoint;
import h8.b;
import i8.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pb.b;

@AndroidEntryPoint
public class OnTheGoSystemManageFragment extends a<m> {
    private static final String A = "timeChanges";
    private static final String B = "adTracking";
    private static final String C = "factoryReset";
    private static final String D = "passcodeChange";
    private static final String E = "siri";
    private static final String F = "airDrop";
    private static final String G = "inAppPurchases";
    private static final String H = "deviceSetting";
    private static final String I = "blueTooth";

    /* renamed from: y  reason: collision with root package name */
    private static final String f38073y = "appInstallment";

    /* renamed from: z  reason: collision with root package name */
    private static final String f38074z = "appRemoval";

    /* renamed from: u  reason: collision with root package name */
    private final Map<String, Boolean> f38075u = new HashMap();

    /* renamed from: v  reason: collision with root package name */
    private final List<b> f38076v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private final List<b> f38077w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private final List<b> f38078x = new ArrayList();

    private void Q1() {
        this.f38076v.clear();
        this.f38077w.clear();
        this.f38078x.clear();
        this.f38075u.clear();
        ProfileSystemPermissionBean systemPermission = this.f37728l.getProfileDetailBean().getSystemPermission();
        if (systemPermission == null) {
            r1();
            return;
        }
        boolean equals = "Android".equals(this.f37728l.getTerminalPlatform());
        this.f38076v.add(new b(equals ? c.b.svg_app_installment_android : c.b.svg_app_installment_ios, getString(c.f.system_permission_app_installation_title), getString(c.f.system_permission_app_installation_tip), systemPermission.isAppInstallment(), f38073y));
        this.f38075u.put(f38073y, Boolean.valueOf(systemPermission.isAppInstallment()));
        this.f38076v.add(new b(c.b.svg_app_removal, getString(c.f.system_permission_app_removal_title), getString(c.f.system_permission_app_removal_tip), systemPermission.isAppRemoval(), f38074z));
        this.f38075u.put(f38074z, Boolean.valueOf(systemPermission.isAppRemoval()));
        if (systemPermission.getInAppPurchases() != null && !equals) {
            this.f38076v.add(new b(c.b.svg_in_app_purchase, getString(c.f.system_permission_app_in_purchase_title), getString(c.f.system_permission_app_in_purchase_tip), systemPermission.getInAppPurchases().booleanValue(), G));
            this.f38075u.put(G, systemPermission.getInAppPurchases());
        }
        if (systemPermission.getDeviceSetting() != null && equals) {
            this.f38077w.add(new b(c.b.svg_factory_reset, getString(c.f.system_permission_device_setting_title), getString(c.f.system_permission_device_setting_tip), systemPermission.getDeviceSetting().booleanValue(), H));
            this.f38075u.put(H, systemPermission.getDeviceSetting());
        }
        this.f38077w.add(new b(c.b.svg_time, getString(c.f.system_permission_time_change_title), getString(c.f.system_permission_time_change_tip), systemPermission.isTimeChanges(), A));
        this.f38075u.put(A, Boolean.valueOf(systemPermission.isTimeChanges()));
        if (systemPermission.getPasscodeChange() != null && !equals) {
            this.f38077w.add(new b(c.b.svg_passcode_changes, getString(c.f.system_permission_passcode_change_title), getString(c.f.system_permission_passcode_change_tip), systemPermission.getPasscodeChange().booleanValue(), D));
            this.f38075u.put(D, systemPermission.getPasscodeChange());
        }
        if (!equals) {
            this.f38077w.add(new b(c.b.svg_ad_tracking, getString(c.f.system_permission_ad_track_title), getString(c.f.system_permission_ad_track_tip), systemPermission.isAdTracking(), B));
            this.f38075u.put(B, Boolean.valueOf(systemPermission.isAdTracking()));
        }
        if (systemPermission.getFactoryReset() != null && !equals) {
            this.f38077w.add(new b(c.b.svg_factory_reset, getString(c.f.system_permission_reset_title), getString(c.f.system_permission_reset_tip), systemPermission.getFactoryReset().booleanValue(), C));
            this.f38075u.put(C, systemPermission.getFactoryReset());
        }
        if (systemPermission.getBluetooth() != null && !equals) {
            this.f38078x.add(new b(c.b.svg_bluetooth, getString(c.f.system_permission_bluetooth_title), getString(c.f.system_permission_bluetooth_note), systemPermission.getBluetooth().booleanValue(), I));
            this.f38075u.put(I, systemPermission.getBluetooth());
        }
        if (systemPermission.getSiri() != null && !equals) {
            this.f38078x.add(new b(c.b.svg_siri, getString(c.f.system_permission_app_siri_title), getString(c.f.system_permission_app_siri_tip), systemPermission.getSiri().booleanValue(), E));
            this.f38075u.put(E, systemPermission.getSiri());
        }
        if (systemPermission.getAirDrop() != null && !equals) {
            this.f38078x.add(new b(c.b.svg_airdrop, getString(c.f.system_permission_airdrop_title), getString(c.f.system_permission_airdrop_tip), systemPermission.getAirDrop().booleanValue(), F));
            this.f38075u.put(F, systemPermission.getAirDrop());
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0031, code lost:
        if (r7.equals(f38073y) == false) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean R1() {
        /*
            r9 = this;
            com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean r0 = new com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean
            r0.<init>()
            java.util.List<h8.b> r1 = r9.f38076v
            java.util.Iterator r1 = r1.iterator()
        L_0x000b:
            boolean r2 = r1.hasNext()
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = -1
            if (r2 == 0) goto L_0x0069
            java.lang.Object r2 = r1.next()
            h8.b r2 = (h8.b) r2
            java.lang.String r7 = r2.d()
            r7.hashCode()
            int r8 = r7.hashCode()
            switch(r8) {
                case -2070626677: goto L_0x003f;
                case 624486454: goto L_0x0034;
                case 793588888: goto L_0x002b;
                default: goto L_0x0029;
            }
        L_0x0029:
            r3 = r6
            goto L_0x0049
        L_0x002b:
            java.lang.String r4 = "appInstallment"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L_0x0049
            goto L_0x0029
        L_0x0034:
            java.lang.String r3 = "inAppPurchases"
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x003d
            goto L_0x0029
        L_0x003d:
            r3 = r4
            goto L_0x0049
        L_0x003f:
            java.lang.String r3 = "appRemoval"
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x0048
            goto L_0x0029
        L_0x0048:
            r3 = r5
        L_0x0049:
            switch(r3) {
                case 0: goto L_0x0061;
                case 1: goto L_0x0055;
                case 2: goto L_0x004d;
                default: goto L_0x004c;
            }
        L_0x004c:
            goto L_0x000b
        L_0x004d:
            boolean r2 = r2.c()
            r0.setAppInstallment(r2)
            goto L_0x000b
        L_0x0055:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setInAppPurchases(r2)
            goto L_0x000b
        L_0x0061:
            boolean r2 = r2.c()
            r0.setAppRemoval(r2)
            goto L_0x000b
        L_0x0069:
            java.util.List<h8.b> r1 = r9.f38077w
            java.util.Iterator r1 = r1.iterator()
        L_0x006f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00fa
            java.lang.Object r2 = r1.next()
            h8.b r2 = (h8.b) r2
            java.lang.String r7 = r2.d()
            r7.hashCode()
            int r8 = r7.hashCode()
            switch(r8) {
                case -1892740507: goto L_0x00b7;
                case -903627782: goto L_0x00ac;
                case 867425050: goto L_0x00a1;
                case 894503630: goto L_0x0096;
                case 1442731830: goto L_0x008b;
                default: goto L_0x0089;
            }
        L_0x0089:
            r7 = r6
            goto L_0x00c1
        L_0x008b:
            java.lang.String r8 = "timeChanges"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0094
            goto L_0x0089
        L_0x0094:
            r7 = 4
            goto L_0x00c1
        L_0x0096:
            java.lang.String r8 = "passcodeChange"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x009f
            goto L_0x0089
        L_0x009f:
            r7 = 3
            goto L_0x00c1
        L_0x00a1:
            java.lang.String r8 = "deviceSetting"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x00aa
            goto L_0x0089
        L_0x00aa:
            r7 = r3
            goto L_0x00c1
        L_0x00ac:
            java.lang.String r8 = "adTracking"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x00b5
            goto L_0x0089
        L_0x00b5:
            r7 = r4
            goto L_0x00c1
        L_0x00b7:
            java.lang.String r8 = "factoryReset"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x00c0
            goto L_0x0089
        L_0x00c0:
            r7 = r5
        L_0x00c1:
            switch(r7) {
                case 0: goto L_0x00ed;
                case 1: goto L_0x00e5;
                case 2: goto L_0x00d9;
                case 3: goto L_0x00cd;
                case 4: goto L_0x00c5;
                default: goto L_0x00c4;
            }
        L_0x00c4:
            goto L_0x006f
        L_0x00c5:
            boolean r2 = r2.c()
            r0.setTimeChanges(r2)
            goto L_0x006f
        L_0x00cd:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setPasscodeChange(r2)
            goto L_0x006f
        L_0x00d9:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setDeviceSetting(r2)
            goto L_0x006f
        L_0x00e5:
            boolean r2 = r2.c()
            r0.setAdTracking(r2)
            goto L_0x006f
        L_0x00ed:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setFactoryReset(r2)
            goto L_0x006f
        L_0x00fa:
            java.util.List<h8.b> r1 = r9.f38078x
            java.util.Iterator r1 = r1.iterator()
        L_0x0100:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0164
            java.lang.Object r2 = r1.next()
            h8.b r2 = (h8.b) r2
            java.lang.String r7 = r2.d()
            r7.hashCode()
            int r8 = r7.hashCode()
            switch(r8) {
                case -992975015: goto L_0x0132;
                case 3530509: goto L_0x0127;
                case 1939329678: goto L_0x011c;
                default: goto L_0x011a;
            }
        L_0x011a:
            r7 = r6
            goto L_0x013c
        L_0x011c:
            java.lang.String r8 = "blueTooth"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0125
            goto L_0x011a
        L_0x0125:
            r7 = r3
            goto L_0x013c
        L_0x0127:
            java.lang.String r8 = "siri"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0130
            goto L_0x011a
        L_0x0130:
            r7 = r4
            goto L_0x013c
        L_0x0132:
            java.lang.String r8 = "airDrop"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x013b
            goto L_0x011a
        L_0x013b:
            r7 = r5
        L_0x013c:
            switch(r7) {
                case 0: goto L_0x0158;
                case 1: goto L_0x014c;
                case 2: goto L_0x0140;
                default: goto L_0x013f;
            }
        L_0x013f:
            goto L_0x0100
        L_0x0140:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setBluetooth(r2)
            goto L_0x0100
        L_0x014c:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setSiri(r2)
            goto L_0x0100
        L_0x0158:
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setAirDrop(r2)
            goto L_0x0100
        L_0x0164:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.systemmanage.OnTheGoSystemManageFragment.R1():com.tplink.nbu.bean.kidshield.ProfileSystemPermissionBean");
    }

    /* access modifiers changed from: private */
    public void S1(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r1();
            return;
        }
        d.w(getString(c.k.common_failed_to_save_changes, getString(c.f.kid_shield_system_manage_title)), ((m) this.f28066b).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(List list) {
        this.f38076v.clear();
        this.f38076v.addAll(list);
        q1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(List list) {
        this.f38077w.clear();
        this.f38077w.addAll(list);
        q1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(List list) {
        this.f38078x.clear();
        this.f38078x.addAll(list);
        q1();
    }

    public static OnTheGoSystemManageFragment W1(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoSystemManageFragment onTheGoSystemManageFragment = new OnTheGoSystemManageFragment();
        onTheGoSystemManageFragment.setArguments(bundle);
        return onTheGoSystemManageFragment;
    }

    /* access modifiers changed from: protected */
    public void E1() {
        this.f37729m.a0().j(getViewLifecycleOwner(), new b(this));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_SYSTEM_MANAGEMENT;
    }

    /* access modifiers changed from: protected */
    /* renamed from: P1 */
    public m q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        return m.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        if (this.f37728l.isShowAdvanced()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f38076v.size(); i10++) {
            b bVar = this.f38076v.get(i10);
            Boolean bool = this.f38075u.get(bVar.d());
            if (bool != null && bool.booleanValue() != bVar.c()) {
                return true;
            }
        }
        for (int i11 = 0; i11 < this.f38077w.size(); i11++) {
            b bVar2 = this.f38077w.get(i11);
            Boolean bool2 = this.f38075u.get(bVar2.d());
            if (bool2 != null && bool2.booleanValue() != bVar2.c()) {
                return true;
            }
        }
        for (int i12 = 0; i12 < this.f38078x.size(); i12++) {
            b bVar3 = this.f38078x.get(i12);
            Boolean bool3 = this.f38075u.get(bVar3.d());
            if (bool3 != null && bool3.booleanValue() != bVar3.c()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        MenuItem menuItem = this.f37730n;
        if (menuItem != null) {
            menuItem.setEnabled(Q0());
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        Q1();
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return c.i.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return c.g.common_save;
    }

    /* access modifiers changed from: protected */
    public void x1() {
        if (Q0()) {
            com.tplink.design.dialog.b.l(requireContext());
            this.f37729m.O5(R1());
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void y1() {
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((m) this.f28066b).f48101k.f22378b.setTitle(c.f.kid_shield_system_manage_title);
        a H2 = a.H();
        Context requireContext = requireContext();
        String string = getString(c.f.kid_shield_system_management_restricted);
        int i10 = c.b.svg_lock_tiny;
        int i11 = b.e.tpds_text_color_secondary;
        SpannableStringBuilder y10 = H2.y(requireContext, string, i10, i11, true);
        SpannableStringBuilder y11 = a.H().y(requireContext(), getString(c.f.parent_control_allowed), c.b.svg_unlock_tiny, i11, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y10);
        spannableStringBuilder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(y11);
        ((m) this.f28066b).f48095e.setText(spannableStringBuilder);
        q1();
        ((m) this.f28066b).f48094d.getTitle().setText(c.f.kid_shield_app_management);
        w wVar = new w();
        ((m) this.f28066b).f48093c.setAdapter(wVar);
        wVar.o(this.f38076v);
        wVar.n(new c(this));
        ((m) this.f28066b).f48097g.getTitle().setText(c.f.kid_shield_system_permissions);
        w wVar2 = new w();
        ((m) this.f28066b).f48096f.setAdapter(wVar2);
        wVar2.o(this.f38077w);
        wVar2.n(new d(this));
        ((m) this.f28066b).f48099i.getTitle().setText(c.f.kid_shield_system_tools);
        w wVar3 = new w();
        ((m) this.f28066b).f48098h.setAdapter(wVar3);
        wVar3.o(this.f38078x);
        ((m) this.f28066b).f48099i.setVisibility(this.f38078x.isEmpty() ? 8 : 0);
        wVar3.n(new e(this));
        if (this.f37728l.isShowAdvanced()) {
            ((m) this.f28066b).f48092b.setVisibility(0);
            this.f37729m.a5(getChildFragmentManager(), this.f37728l.getAdvancedStatus());
            return;
        }
        ((m) this.f28066b).f48092b.setVisibility(8);
    }
}
