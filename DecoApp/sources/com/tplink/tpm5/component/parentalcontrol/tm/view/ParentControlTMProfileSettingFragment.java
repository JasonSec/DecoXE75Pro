package com.tplink.tpm5.component.parentalcontrol.tm.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.media.c;
import com.tplink.apps.design.media.l;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b1;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlRandomMacGuideFragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.extentions.f;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.client.ParentControlTMClientListFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import com.zyyoona7.wheel.WheelView;
import g8.y1;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sb.c;
import sb.d;

public class ParentControlTMProfileSettingFragment extends BaseMvvmModalSheet<y1> implements TextWatcher {
    public static final String G5 = "8-12";
    public static final String G6 = "18+";
    public static final String M4 = "tm_owner_bean";
    public static final String M5 = "13-17";
    private static final String P7 = "client_mac";
    public static final String S4 = "0-7";
    private Dialog E3;
    private c E4;
    private boolean M3;
    private OwnerBean O2;
    private f0 V1;
    private ProfileBasicInfoBean V2 = new ProfileBasicInfoBean();

    /* renamed from: b2  reason: collision with root package name */
    private b f75893b2;

    /* renamed from: i2  reason: collision with root package name */
    private a f75894i2;

    /* renamed from: v2  reason: collision with root package name */
    private File f75895v2 = null;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f75896w2 = false;

    /* renamed from: w3  reason: collision with root package name */
    private ProfileBasicInfoBean f75897w3 = new ProfileBasicInfoBean();

    /* renamed from: x2  reason: collision with root package name */
    private int f75898x2;

    /* renamed from: y2  reason: collision with root package name */
    private b1 f75899y2;

    public interface a {
        void onDestroy();
    }

    public interface b {
        void a(String str);
    }

    private void A4() {
        new c.a(requireActivity()).f(new g0(this)).a();
    }

    private void B4() {
        g.g(((y1) this.Y).f47747g).h(new x(this));
    }

    private void E4(int i10) {
        ((y1) this.Y).f47747g.setTitleText(getString(R.string.common_placeholder_within_blank, R3().get(i10), getString(R.string.parent_control_age_picker_right_text_multi)));
    }

    private void F4() {
        new x2.b(getContext(), 2132017852).d(true).m(R.string.parent_control_discard_change_message).r(R.string.parent_control_discard, new b0(this)).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    private void G4() {
        f.o(new x2.b(requireContext()).d(true).L(R.layout.mp_dialog_avatar_change), new k0(this));
    }

    private void H4() {
        this.V1.I().j(getViewLifecycleOwner(), new h0(this));
        this.V1.W().j(getViewLifecycleOwner(), new i0(this));
        this.V1.D();
        this.V1.Q().j(getViewLifecycleOwner(), new j0(this));
    }

    private void I4() {
        new l.a(requireActivity()).b(this.V1.isFirstTimeApplyCameraPermission()).d(new s(this)).a(getString(R.string.account_upload_avatar_failed)).f(new d0(this)).h();
    }

    private void J4(File file) {
        if (file != null) {
            this.f75899y2.o(file, (String) null);
            P3();
        }
    }

    private boolean O3() {
        String obj = ((y1) this.Y).f47748h.getEditText().getText().toString();
        return !TextUtils.isEmpty(obj) && obj.length() <= 64;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        if (r5.f75896w2 != false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001c, code lost:
        if (((g8.y1) r5.Y).f47747g.getTitle().isActivated() != false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void P3() {
        /*
            r5 = this;
            boolean r0 = r5.c4()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001f
            boolean r0 = r5.O3()
            if (r0 == 0) goto L_0x0045
            T r0 = r5.Y
            g8.y1 r0 = (g8.y1) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f47747g
            android.widget.TextView r0 = r0.getTitle()
            boolean r0 = r0.isActivated()
            if (r0 == 0) goto L_0x0045
            goto L_0x0046
        L_0x001f:
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r0 = r5.f75897w3
            T r3 = r5.Y
            g8.y1 r3 = (g8.y1) r3
            com.tplink.design.text.TPTextField r3 = r3.f47748h
            java.lang.String r3 = r3.getText()
            r0.setProfileName(r3)
            boolean r0 = r5.O3()
            if (r0 == 0) goto L_0x0045
            com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0 r0 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r3 = r5.V2
            com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean r4 = r5.f75897w3
            boolean r0 = r0.X(r3, r4)
            if (r0 != 0) goto L_0x0046
            boolean r0 = r5.f75896w2
            if (r0 == 0) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r1 = r2
        L_0x0046:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r5.h2(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment.P3():void");
    }

    private void Q3() {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean(((y1) this.Y).f47748h.getText(), Integer.valueOf(this.f75898x2), this.f75899y2.i());
        File file = this.f75895v2;
        if (file != null) {
            profileBasicInfoBean.setCustomPath(file.getAbsolutePath());
        }
        if (this.M3) {
            ParentControlRandomMacGuideFragment parentControlRandomMacGuideFragment = new ParentControlRandomMacGuideFragment();
            parentControlRandomMacGuideFragment.I3(new l0(this, profileBasicInfoBean));
            parentControlRandomMacGuideFragment.show(getChildFragmentManager(), ParentControlRandomMacGuideFragment.class.getName());
            this.M3 = false;
            this.V1.x0();
            return;
        }
        U3(profileBasicInfoBean);
    }

    private List<String> R3() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("0-7");
        arrayList.add("8-12");
        arrayList.add("13-17");
        arrayList.add("18+");
        return arrayList;
    }

    private void S3() {
        if (getArguments() != null && getArguments().containsKey(M4)) {
            this.O2 = (OwnerBean) getArguments().getSerializable(M4);
        }
    }

    private String T3() {
        if (getArguments() == null || !getArguments().containsKey("client_mac")) {
            return null;
        }
        return getArguments().getString("client_mac");
    }

    private void U3(ProfileBasicInfoBean profileBasicInfoBean) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (!childFragmentManager.d1()) {
            if (T3() != null) {
                profileBasicInfoBean.setSelectList(Collections.singletonList(T3()));
            }
            ParentControlTMClientListFragment p42 = ParentControlTMClientListFragment.p4(new OwnerBean(), profileBasicInfoBean);
            p42.q4(new a0(this));
            p42.show(childFragmentManager, ParentControlTMClientListFragment.class.getName());
        }
    }

    private void V3() {
        if (((y1) this.Y).f47742b.getVisibility() == 0) {
            ((y1) this.Y).f47742b.setVisibility(8);
            ((y1) this.Y).f47747g.getItemViewHelper().R(false);
        } else {
            if (c4()) {
                int size = R3().size() - 1;
                ((y1) this.Y).f47742b.setSelectedPosition(size);
                E4(size);
                this.f75898x2 = size;
                ((y1) this.Y).f47747g.getTitle().setActivated(true);
            }
            ((y1) this.Y).f47742b.setVisibility(0);
            ((y1) this.Y).f47747g.getItemViewHelper().R(true);
        }
        P3();
    }

    private void W3() {
        if (this.V1.X(this.V2, this.f75897w3) || this.f75896w2) {
            F4();
        } else {
            dismiss();
        }
    }

    private void X3() {
        File file = this.f75895v2;
        if (file != null) {
            this.V1.w0(this.O2.getOwnerId(), file.getAbsolutePath());
        }
        this.V1.u0(this.O2.getOwnerId(), this.f75899y2.i());
        this.V1.v0(this.O2.getOwnerId(), this.f75898x2);
    }

    private void Y3() {
        InputMethodManager inputMethodManager;
        if (this.E3 != null && (inputMethodManager = (InputMethodManager) requireContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(this.E3.getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    private void Z3() {
        if (!c4() && this.O2.getOwnerId() != null) {
            String ownerId = this.O2.getOwnerId();
            if (this.O2.getName() != null) {
                this.V2.setProfileName(this.O2.getName());
                this.f75897w3.setProfileName(this.O2.getName());
                ((y1) this.Y).f47748h.getEditText().setText(this.O2.getName());
            }
            int z10 = this.V1.z(ownerId);
            if (z10 >= 0) {
                ((y1) this.Y).f47742b.setSelectedPosition(this.V1.z(ownerId));
                E4(z10);
                this.f75898x2 = z10;
            } else {
                int size = R3().size() - 1;
                ((y1) this.Y).f47747g.getTitle().setText(R3().get(size));
                ((y1) this.Y).f47742b.setSelectedPosition(size);
                this.f75898x2 = size;
            }
            this.V2.setAgeWheelPosition(Integer.valueOf(z10 >= 0 ? z10 : R3().size() - 1));
            ProfileBasicInfoBean profileBasicInfoBean = this.f75897w3;
            if (z10 < 0) {
                z10 = R3().size() - 1;
            }
            profileBasicInfoBean.setAgeWheelPosition(Integer.valueOf(z10));
            String C = this.V1.C(ownerId);
            if (!TextUtils.isEmpty(C)) {
                J4(new File(C));
            }
            String x10 = this.V1.x(ownerId);
            this.V2.setAvatarType(x10 == null ? "default" : x10);
            this.f75897w3.setAvatarType(x10 == null ? "default" : x10);
            if (TextUtils.isEmpty(x10)) {
                return;
            }
            if ("custom".equals(x10)) {
                this.f75899y2.s("default");
            } else {
                this.f75899y2.s(x10);
            }
        }
    }

    private void a4() {
        Y1(!c4() ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        C2(Integer.valueOf(c4() ? R.string.cpe_profile_add_profile_title : R.string.parent_control_edit_owner));
        o2(Integer.valueOf(c4() ? R.string.common_next : R.string.common_save));
        h2(bool);
        u2(Integer.valueOf(c4() ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c4() ? R.string.talkback_close : R.string.talkback_back));
        V1(new y(this));
        w2(new z(this));
        S1(Integer.valueOf(R.layout.sheet_parent_control_profile_setting));
    }

    private void b4() {
        ((y1) this.Y).f47747g.setTitleText((int) R.string.parent_control_select_age_range);
        ((y1) this.Y).f47744d.setLayoutManager(new GridLayoutManager(getContext(), 4));
        b1 b1Var = new b1();
        this.f75899y2 = b1Var;
        b1Var.q(new t(this));
        this.f75899y2.setHasStableIds(true);
        ((y1) this.Y).f47744d.setAdapter(this.f75899y2);
        ((y1) this.Y).f47744d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((y1) this.Y).f47742b.setData(R3());
        ((y1) this.Y).f47742b.setRightText("");
        this.f75898x2 = R3().size() - 1;
        ((y1) this.Y).f47742b.setOnItemSelectedListener(new u(this));
        ((y1) this.Y).f47747g.getTitle().setActivated(true ^ c4());
        ((y1) this.Y).f47747g.setOnClickListener(new v(this));
        ((y1) this.Y).f47748h.addTextChangedListener(this);
        ((y1) this.Y).f47748h.getEditText().setOnEditorActionListener(new w(this));
    }

    private boolean c4() {
        return this.O2.getOwnerId() == null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(ProfileBasicInfoBean profileBasicInfoBean, DialogInterface dialogInterface) {
        U3(profileBasicInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(List list) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4() {
        com.tplink.design.dialog.b.d();
        this.f75893b2.a(((y1) this.Y).f47748h.getText());
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(TPModalBottomSheet tPModalBottomSheet) {
        if (c4()) {
            Q3();
            return;
        }
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        if (!(this.O2.getName() == null ? "" : this.O2.getName()).equals(((y1) this.Y).f47748h.getText())) {
            this.V1.r0(this.O2.getOwnerId(), ((y1) this.Y).f47748h.getText());
            return;
        }
        X3();
        ((y1) this.Y).getRoot().postDelayed(new m0(this), 2000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4() {
        if (c4()) {
            dismiss();
        } else {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileSettingFragment", "lambda$initView$10", new Object[]{view}))) {
            String str = (String) view.getTag();
            if ("custom".equals(str)) {
                G4();
            } else {
                this.f75899y2.s(str);
                this.f75897w3.setAvatarType(str);
            }
            P3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(WheelView wheelView, com.zyyoona7.wheel.adapter.a aVar, int i10) {
        this.f75898x2 = i10;
        this.f75897w3.setAgeWheelPosition(Integer.valueOf(i10));
        E4(i10);
        ((y1) this.Y).f47742b.announceForAccessibility(g.t(new String[]{R3().get(i10), getString(R.string.parent_control_age_picker_right_text_multi)}, Boolean.TRUE));
        P3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileSettingFragment", "lambda$initView$12", new Object[]{view}))) {
            V3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean l4(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 5 && i10 != 6) {
            return false;
        }
        Y3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean m4(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1 || ((y1) this.Y).f47748h.hasFocus()) {
            return false;
        }
        W3();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(Uri uri) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            File externalFilesDir = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            File file = new File(externalFilesDir, System.currentTimeMillis() + ".jpg");
            this.f75895v2 = file;
            this.V1.B0(uri, file);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o4() {
        if (((y1) this.Y).f47742b.getVisibility() == 0) {
            return g.s(getString(R.string.mp_hs_parent_control_insights_website_expanded_value), getString(R.string.mp_hs_parent_control_insights_age_expanded_hint));
        }
        return g.s(getString(R.string.mp_hs_parent_control_insights_website_collapsed_value), getString(R.string.mp_hs_parent_control_insights_age_collapsed_hint));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(androidx.appcompat.app.c cVar, View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileSettingFragment", "lambda$showChangeIconDialog$15", new Object[]{view}))) {
            I4();
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(androidx.appcompat.app.c cVar, View view) {
        if (this.E4 == null) {
            this.E4 = new sb.c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/ParentControlTMProfileSettingFragment", "lambda$showChangeIconDialog$16", new Object[]{view}))) {
            A4();
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(R.id.dlg_take_photo);
        TextView textView2 = (TextView) cVar.findViewById(R.id.dlg_chose_album);
        if (textView != null && textView2 != null) {
            textView.setText(getString(R.string.parent_control_profile_setting_take_photo));
            textView2.setText(getString(R.string.device_select_album));
            textView.setOnClickListener(new c0(this, cVar));
            textView2.setOnClickListener(new e0(this, cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                X3();
                b bVar = this.f75893b2;
                if (bVar != null) {
                    bVar.a(((y1) this.Y).f47748h.getText());
                }
                dismiss();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.cpe_profile_profile_name)), ((y1) this.Y).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u4(Void voidR) {
        this.f75896w2 = true;
        J4(this.f75895v2);
        this.f75899y2.s("default");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v4(Boolean bool) {
        this.M3 = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w4(File file) {
        this.f75895v2 = file;
        this.V1.C0(file);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4() {
        this.V1.setCameraPermissionApply();
    }

    public static ParentControlTMProfileSettingFragment y4(OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(M4, ownerBean);
        ParentControlTMProfileSettingFragment parentControlTMProfileSettingFragment = new ParentControlTMProfileSettingFragment();
        parentControlTMProfileSettingFragment.setArguments(bundle);
        return parentControlTMProfileSettingFragment;
    }

    public static ParentControlTMProfileSettingFragment z4(OwnerBean ownerBean, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(M4, ownerBean);
        if (str != null) {
            bundle.putString("client_mac", str);
        }
        ParentControlTMProfileSettingFragment parentControlTMProfileSettingFragment = new ParentControlTMProfileSettingFragment();
        parentControlTMProfileSettingFragment.setArguments(bundle);
        return parentControlTMProfileSettingFragment;
    }

    public void C4(a aVar) {
        this.f75894i2 = aVar;
    }

    public void D4(b bVar) {
        this.f75893b2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S3();
        a4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public y1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return y1.a(view);
    }

    public void afterTextChanged(Editable editable) {
        TPTextField tPTextField;
        String str;
        if (((y1) this.Y).f47748h.getText().length() <= 64) {
            tPTextField = ((y1) this.Y).f47748h;
            str = null;
        } else {
            tPTextField = ((y1) this.Y).f47748h;
            str = getString(R.string.please_enter_from_to_characters, 1, 64);
        }
        tPTextField.setError((CharSequence) str);
        P3();
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog aVar = !c4() ? new com.google.android.material.bottomsheet.a(getContext(), getTheme()) : super.onCreateDialog(bundle);
        this.E3 = aVar;
        aVar.setOnKeyListener(new f0(this));
        return this.E3;
    }

    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f75894i2;
        if (aVar != null) {
            aVar.onDestroy();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (f0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(f0.class);
        b4();
        Z3();
        H4();
        B4();
    }
}
