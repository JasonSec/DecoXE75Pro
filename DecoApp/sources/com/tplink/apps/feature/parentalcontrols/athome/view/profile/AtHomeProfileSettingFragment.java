package com.tplink.apps.feature.parentalcontrols.athome.view.profile;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.design.media.c;
import com.tplink.apps.design.media.l;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b1;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.client.AtHomeClientListFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.extentions.f;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.y1;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;

@AndroidEntryPoint
public class AtHomeProfileSettingFragment extends e2<y1, AtHomeProfileDetailViewModel> implements TextWatcher {
    private static final String P9 = "client_mac";
    private static final int S7 = 8;
    private File E3 = null;
    private boolean E4;
    private com.tplink.apps.data.parentalcontrols.athome.model.a G5;
    protected ProfileBasicInfoBean G6 = new ProfileBasicInfoBean();
    private boolean M3 = false;
    protected int M4;
    protected ProfileBasicInfoBean M5 = new ProfileBasicInfoBean();
    protected y1 O2;
    private c P7;
    protected b1 S4;
    protected b V2;

    /* renamed from: w3  reason: collision with root package name */
    private a f36991w3;

    public interface a {
        void onDestroy();
    }

    public interface b {
        void a(String str);
    }

    public static AtHomeProfileSettingFragment A4(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeProfileSettingFragment atHomeProfileSettingFragment = new AtHomeProfileSettingFragment();
        atHomeProfileSettingFragment.setArguments(bundle);
        return atHomeProfileSettingFragment;
    }

    public static AtHomeProfileSettingFragment B4(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        if (str2 != null) {
            bundle.putString("client_mac", str2);
        }
        AtHomeProfileSettingFragment atHomeProfileSettingFragment = new AtHomeProfileSettingFragment();
        atHomeProfileSettingFragment.setArguments(bundle);
        return atHomeProfileSettingFragment;
    }

    /* access modifiers changed from: private */
    public void C4(Uri uri) {
        this.M3 = true;
        this.S4.p(uri);
        X3();
        if (Environment.getExternalStorageState().equals("mounted")) {
            File externalFilesDir = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            this.E3 = new File(externalFilesDir, System.currentTimeMillis() + ".jpg");
            ((AtHomeProfileDetailViewModel) this.V1).T3(requireContext(), uri, this.E3);
        }
    }

    private void E4() {
        g.g(this.O2.f47747g).h(new v1(this));
    }

    private void I4(boolean z10) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(z10);
        }
        if (this.O2.f47748h.getEditText() != null) {
            this.O2.f47748h.getEditText().setEnabled(!z10);
            this.O2.f47748h.setEndIconActivated(!z10);
        }
        this.O2.f47747g.setClickable(!z10);
        this.O2.f47742b.setEnabled(!z10);
        this.S4.r(z10);
    }

    private void M4() {
        f.o(new x2.b(requireContext()).d(true).L(c.h.mp_dialog_avatar_change), new y1(this));
    }

    private void N4() {
        new c.a(requireActivity()).f(new n1(this)).a();
    }

    private void O4() {
        new l.a(requireActivity()).b(((AtHomeProfileDetailViewModel) this.V1).isFirstTimeApplyCameraPermission()).d(new p1(this)).a(getString(c.h.account_upload_avatar_failed)).f(new q1(this)).h();
    }

    private void P4() {
        String W = ((AtHomeProfileDetailViewModel) this.V1).W(this.f36482b2);
        String X = ((AtHomeProfileDetailViewModel) this.V1).X(this.f36482b2);
        if (!TextUtils.isEmpty(W)) {
            this.S4.o((File) null, W);
        } else if (!TextUtils.isEmpty(X)) {
            this.S4.o(new File(X), (String) null);
        } else {
            return;
        }
        X3();
    }

    private void Y3() {
        String str;
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean(this.O2.f47748h.getText(), Integer.valueOf(this.M4), this.S4.i());
        if (this.E3 == null || !"custom".equals(this.S4.i())) {
            str = null;
        } else {
            str = this.E3.getAbsolutePath();
            profileBasicInfoBean.setAvatarType("custom");
        }
        if (this.E4) {
            ParentControlRandomMacGuideFragment parentControlRandomMacGuideFragment = new ParentControlRandomMacGuideFragment();
            parentControlRandomMacGuideFragment.I3(new s1(this, profileBasicInfoBean, str));
            parentControlRandomMacGuideFragment.show(getChildFragmentManager(), ParentControlRandomMacGuideFragment.class.getName());
            this.E4 = false;
            ((AtHomeProfileDetailViewModel) this.V1).N3();
            return;
        }
        b4(profileBasicInfoBean, str);
    }

    private String a4() {
        if (getArguments() == null || !getArguments().containsKey("client_mac")) {
            return null;
        }
        return getArguments().getString("client_mac");
    }

    private void b4(ProfileBasicInfoBean profileBasicInfoBean, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (!childFragmentManager.d1()) {
            if (a4() != null) {
                profileBasicInfoBean.setSelectList(Collections.singletonList(a4()));
            }
            AtHomeClientListFragment z42 = AtHomeClientListFragment.z4((String) null, profileBasicInfoBean, str);
            z42.A4(new o1(this));
            z42.show(childFragmentManager, AtHomeClientListFragment.class.getName());
        }
    }

    private void c4() {
        if (this.O2.f47742b.getVisibility() == 0) {
            this.O2.f47742b.setVisibility(8);
            this.O2.f47747g.getItemViewHelper().R(false);
        } else {
            if (j4()) {
                this.O2.f47742b.setSelectedPosition(8);
                J4(8);
                this.M4 = 8;
                this.O2.f47747g.getTitle().setActivated(true);
            }
            this.O2.f47742b.setVisibility(0);
            this.O2.f47747g.getItemViewHelper().R(true);
            TPWheelView tPWheelView = this.O2.f47742b;
            tPWheelView.setContentDescription(Z3().get(this.O2.f47742b.getSelectedPosition()) + this.O2.f47742b.getRightText());
        }
        X3();
        E4();
    }

    private void d4() {
        if (Boolean.TRUE.equals(a1())) {
            L4();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public void e4(Integer num) {
        Dialog dialog;
        int i10;
        I4(false);
        if (num.intValue() == 0) {
            h2(Boolean.TRUE);
            d.v(getDialog(), getString(c.k.common_failed_to_save_changes, getString(c.h.home_shield_menu_title)));
            return;
        }
        if (1 == num.intValue()) {
            dialog = getDialog();
            i10 = c.h.profile_avatar_upload_failed_toast;
        } else if (2 == num.intValue()) {
            dialog = getDialog();
            i10 = c.h.profile_avatar_upload_no_network_toast;
        } else if (3 == num.intValue()) {
            b bVar = this.V2;
            if (bVar != null) {
                bVar.a(this.O2.f47748h.getText());
            }
            dismiss();
            return;
        } else {
            return;
        }
        d.v(dialog, getString(i10));
        this.M3 = true;
        h2(Boolean.TRUE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void f4() {
        /*
            r10 = this;
            r0 = 1
            r10.I4(r0)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r10.h2(r1)
            R r1 = r10.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            java.lang.String r2 = r10.f36482b2
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r1.h0(r2)
            int r2 = r10.M4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.setAgeWheelPosition(r2)
            R r2 = r10.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r2 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r2
            java.lang.String r3 = r10.f36482b2
            r2.i1(r3, r1)
            java.io.File r1 = r10.E3
            if (r1 == 0) goto L_0x003e
            com.tplink.apps.feature.parentalcontrols.athome.adapter.b1 r1 = r10.S4
            java.lang.String r1 = r1.i()
            java.lang.String r2 = "custom"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x003e
            java.io.File r1 = r10.E3
            java.lang.String r1 = r1.getAbsolutePath()
            goto L_0x0045
        L_0x003e:
            com.tplink.apps.feature.parentalcontrols.athome.adapter.b1 r1 = r10.S4
            java.lang.String r2 = r1.i()
            r1 = 0
        L_0x0045:
            r8 = r1
            r7 = r2
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r10.M5
            java.lang.String r1 = r1.getProfileName()
            g8.y1 r2 = r10.O2
            com.tplink.design.text.TPTextField r2 = r2.f47748h
            java.lang.String r2 = r2.getText()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x006f
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r10.M5
            java.lang.Integer r1 = r1.getAgeWheelPosition()
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r2 = r10.G6
            java.lang.Integer r2 = r2.getAgeWheelPosition()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r0 = 0
        L_0x006f:
            if (r0 == 0) goto L_0x008e
            boolean r1 = r10.M3
            if (r1 == 0) goto L_0x008e
            R r0 = r10.V1
            r3 = r0
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r3 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r3
            java.lang.String r4 = r10.f36482b2
            g8.y1 r0 = r10.O2
            com.tplink.design.text.TPTextField r0 = r0.f47748h
            java.lang.String r5 = r0.getText()
            int r6 = r10.M4
            android.content.Context r9 = r10.requireContext()
            r3.I3(r4, r5, r6, r7, r8, r9)
            goto L_0x00c8
        L_0x008e:
            if (r0 == 0) goto L_0x00a4
            R r0 = r10.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.lang.String r1 = r10.f36482b2
            g8.y1 r2 = r10.O2
            com.tplink.design.text.TPTextField r2 = r2.f47748h
            java.lang.String r2 = r2.getText()
            int r3 = r10.M4
            r0.J3(r1, r2, r3)
            goto L_0x00c8
        L_0x00a4:
            boolean r0 = r10.M3
            if (r0 == 0) goto L_0x00b6
            R r0 = r10.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            java.lang.String r1 = r10.f36482b2
            android.content.Context r2 = r10.requireContext()
            r0.a4(r1, r7, r8, r2)
            goto L_0x00c8
        L_0x00b6:
            com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment$b r0 = r10.V2
            if (r0 == 0) goto L_0x00c5
            g8.y1 r1 = r10.O2
            com.tplink.design.text.TPTextField r1 = r1.f47748h
            java.lang.String r1 = r1.getText()
            r0.a(r1)
        L_0x00c5:
            r10.dismiss()
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment.f4():void");
    }

    private void g4() {
        InputMethodManager inputMethodManager;
        if (getDialog() != null && (inputMethodManager = (InputMethodManager) requireContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(getDialog().getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    private void h4() {
        if (!j4()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2);
            this.G5 = c02;
            if (!(c02 == null || c02.getName() == null)) {
                this.M5.setProfileName(this.G5.getName());
                this.G6.setProfileName(this.G5.getName());
                this.O2.f47748h.getEditText().setText(this.G5.getName());
                this.O2.f47748h.getEditText().setSelection(this.G5.getName().length());
            }
            int S = ((AtHomeProfileDetailViewModel) this.V1).S(this.f36482b2);
            if (S >= 0) {
                J4(S);
                this.O2.f47742b.setSelectedPosition(S);
                this.M4 = S;
            } else {
                int size = Z3().size() - 1;
                this.O2.f47747g.getTitle().setText(Z3().get(size));
                this.O2.f47742b.setSelectedPosition(size);
                this.M4 = size;
            }
            this.M5.setAgeWheelPosition(Integer.valueOf(S >= 0 ? S : Z3().size() - 1));
            ProfileBasicInfoBean profileBasicInfoBean = this.G6;
            if (S < 0) {
                S = Z3().size() - 1;
            }
            profileBasicInfoBean.setAgeWheelPosition(Integer.valueOf(S));
            F4();
        }
    }

    private void i4() {
        Y1(!j4() ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        D2(getString(j4() ? c.h.cpe_profile_add_profile_title : c.h.parent_control_edit_owner));
        o2(Integer.valueOf(j4() ? c.k.common_next : c.k.common_save));
        h2(bool);
        u2(Integer.valueOf(j4() ? c.f.mp_svg_nav_cross : c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(j4() ? c.k.common_close : c.k.talkback_back));
        K4();
        S1(Integer.valueOf(c.e.sheet_parent_control_profile_setting));
    }

    private boolean j4() {
        return this.f36482b2 == null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(ProfileBasicInfoBean profileBasicInfoBean, String str, DialogInterface dialogInterface) {
        b4(profileBasicInfoBean, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(List list) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileSettingFragment", "lambda$initView$0", new Object[]{view}))) {
            c4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean n4(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 5 && i10 != 6) {
            return false;
        }
        g4();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        TPWheelView tPWheelView;
        int i11;
        String str;
        this.M4 = i10;
        this.G6.setAgeWheelPosition(Integer.valueOf(i10));
        J4(i10);
        if (i10 == 0) {
            tPWheelView = this.O2.f47742b;
            i11 = c.h.parent_control_age_picker_right_text_single;
        } else if (i10 >= aVar.b() - 1) {
            tPWheelView = this.O2.f47742b;
            str = "";
            tPWheelView.setRightText(str);
            X3();
        } else {
            tPWheelView = this.O2.f47742b;
            i11 = c.h.parent_control_age_picker_right_text_multi;
        }
        str = getString(i11);
        tPWheelView.setRightText(str);
        X3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        boolean z10 = true;
        if (!this.P7.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileSettingFragment", "lambda$setAdapterClickListener$9", new Object[]{view}))) {
            String str = (String) view.getTag();
            if ("custom".equals(str)) {
                M4();
            } else {
                this.S4.s(str);
                this.G6.setAvatarType(this.S4.i());
            }
            if (!"custom".equals(this.M5.getAvatarType()) || !"custom".equals(this.S4.i())) {
                this.M3 = !this.S4.i().equals(this.M5.getAvatarType());
            } else {
                if (this.E3 == null) {
                    z10 = false;
                }
                this.M3 = z10;
            }
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q4() {
        if (this.O2.f47742b.getVisibility() == 0) {
            return g.s(getString(c.h.mp_hs_parent_control_insights_website_expanded_value), getString(c.h.mp_hs_parent_control_insights_age_expanded_hint));
        }
        return g.s(getString(c.h.mp_hs_parent_control_insights_website_collapsed_value), getString(c.h.mp_hs_parent_control_insights_age_collapsed_hint));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(TPModalBottomSheet tPModalBottomSheet) {
        if (j4()) {
            Y3();
        } else {
            f4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(TPModalBottomSheet tPModalBottomSheet) {
        if (j4()) {
            dismiss();
        } else {
            d4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(Boolean bool) {
        this.E4 = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(androidx.appcompat.app.c cVar, View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileSettingFragment", "lambda$showChangeIconDialog$11", new Object[]{view}))) {
            O4();
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(androidx.appcompat.app.c cVar, View view) {
        if (this.P7 == null) {
            this.P7 = new sb.c();
        }
        if (!this.P7.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/profile/AtHomeProfileSettingFragment", "lambda$showChangeIconDialog$12", new Object[]{view}))) {
            N4();
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(c.g.dlg_take_photo);
        TextView textView2 = (TextView) cVar.findViewById(c.g.dlg_chose_album);
        if (textView != null && textView2 != null) {
            textView.setText(getString(c.h.parent_control_profile_setting_take_photo));
            textView2.setText(getString(c.k.device_select_album));
            textView.setOnClickListener(new l1(this, cVar));
            textView2.setOnClickListener(new m1(this, cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(File file) {
        Context requireContext = requireContext();
        Uri f10 = FileProvider.f(requireContext, requireActivity().getPackageName() + ".provider", file);
        this.E3 = file;
        this.M3 = true;
        this.S4.p(f10);
        X3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4() {
        ((AtHomeProfileDetailViewModel) this.V1).setCameraPermissionApply();
    }

    /* access modifiers changed from: protected */
    public void D4() {
        b1 b1Var = new b1();
        this.S4 = b1Var;
        b1Var.setHasStableIds(true);
        this.S4.q(new t1(this));
        this.O2.f47742b.setOnItemSelectedListener(new u1(this));
    }

    /* access modifiers changed from: protected */
    public void F4() {
        P4();
        String Q = ((AtHomeProfileDetailViewModel) this.V1).Q(this.f36482b2);
        this.M5.setAvatarType(Q == null ? "default" : Q);
        this.G6.setAvatarType(Q == null ? "default" : Q);
        if (TextUtils.isEmpty(Q)) {
            return;
        }
        if ("custom".equals(Q)) {
            this.S4.s("default");
        } else {
            this.S4.s(Q);
        }
    }

    public void G4(a aVar) {
        this.f36991w3 = aVar;
    }

    public void H4(b bVar) {
        this.V2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void J4(int i10) {
        String str = Z3().get(i10);
        if (i10 == 0) {
            str = getString(c.k.common_placeholder_within_blank, str, getString(c.h.parent_control_age_picker_right_text_single));
        } else if (i10 < Z3().size() - 2) {
            str = getString(c.k.common_placeholder_within_blank, str, getString(c.h.parent_control_age_picker_right_text_multi));
        }
        this.O2.f47747g.getTitle().setText(str);
    }

    /* access modifiers changed from: protected */
    public void K4() {
        V1(new i1(this));
        b2(new r1(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        t3();
        i4();
    }

    /* access modifiers changed from: protected */
    public void L4() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).d(true).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new z1(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: W3 */
    public y1 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        y1 a10 = y1.a(view);
        this.O2 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002f, code lost:
        if (r5.O2.f47747g.getTitle().isActivated() != false) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
        if (r5.M3 != false) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void X3() {
        /*
            r5 = this;
            g8.y1 r0 = r5.O2
            com.tplink.design.text.TPTextField r0 = r0.f47748h
            java.lang.String r0 = r0.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x001a
            int r1 = r0.length()
            r4 = 64
            if (r1 > r4) goto L_0x001a
            r1 = r2
            goto L_0x001b
        L_0x001a:
            r1 = r3
        L_0x001b:
            boolean r4 = r5.j4()
            if (r4 == 0) goto L_0x003b
            if (r1 == 0) goto L_0x0032
            g8.y1 r0 = r5.O2
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47747g
            android.widget.TextView r0 = r0.getTitle()
            boolean r0 = r0.isActivated()
            if (r0 == 0) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r2 = r3
        L_0x0033:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r5.h2(r0)
            goto L_0x0057
        L_0x003b:
            if (r1 == 0) goto L_0x0042
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r4 = r5.G6
            r4.setProfileName(r0)
        L_0x0042:
            if (r1 == 0) goto L_0x0032
            R r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r0 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r0
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r1 = r5.M5
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r4 = r5.G6
            boolean r0 = r0.O2(r1, r4)
            if (r0 != 0) goto L_0x0033
            boolean r0 = r5.M3
            if (r0 == 0) goto L_0x0032
            goto L_0x0033
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment.X3():void");
    }

    /* access modifiers changed from: protected */
    public List<String> Z3() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < 18; i10++) {
            arrayList.add(Integer.toString(i10));
        }
        arrayList.add("18+");
        arrayList.add(getString(c.h.parent_control_not_to_say));
        return arrayList;
    }

    public void afterTextChanged(Editable editable) {
        TPTextField tPTextField;
        String str;
        if (this.O2.f47748h.getText().length() <= 64) {
            tPTextField = this.O2.f47748h;
            str = null;
        } else {
            tPTextField = this.O2.f47748h;
            str = getString(c.k.please_enter_from_to_characters, 1, 64);
        }
        tPTextField.setError((CharSequence) str);
        X3();
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (this.O2.f47748h.hasFocus()) {
            return true;
        }
        d4();
        return true;
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f36991w3;
        if (aVar != null) {
            aVar.onDestroy();
        }
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void t3() {
        if (getArguments() != null && getArguments().containsKey(AtHomeBaseActivity.S)) {
            this.f36482b2 = getArguments().getString(AtHomeBaseActivity.S);
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void x3() {
        this.O2.f47744d.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        this.O2.f47742b.setData(Z3());
        this.M4 = Z3().size() - 1;
        D4();
        this.O2.f47744d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.O2.f47744d.setAdapter(this.S4);
        this.O2.f47747g.getTitle().setActivated(!j4());
        this.O2.f47747g.setOnClickListener(new w1(this));
        this.O2.f47748h.addTextChangedListener(this);
        this.O2.f47748h.getEditText().setOnEditorActionListener(new x1(this));
        h4();
        g.g(this.O2.f47745e).t();
        E4();
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).w2();
        ((AtHomeProfileDetailViewModel) this.V1).G2().j(getViewLifecycleOwner(), new j1(this));
        ((AtHomeProfileDetailViewModel) this.V1).C2().j(getViewLifecycleOwner(), new k1(this));
    }
}
