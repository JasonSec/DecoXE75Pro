package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.adapter.d;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import p9.z;
import sb.c;

@AndroidEntryPoint
public class SmartShortcutNameFragment extends c<z> {
    private SmartShortcutViewModel E3;
    private c M3;
    private ShortcutSceneBean O2;
    private final List<q9.a> V2 = new ArrayList();

    /* renamed from: w3  reason: collision with root package name */
    private d f42738w3;

    /* renamed from: x2  reason: collision with root package name */
    private EnumSceneAvatar f42739x2 = EnumSceneAvatar.DEFAULT;

    /* renamed from: y2  reason: collision with root package name */
    private String f42740y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            SmartShortcutNameFragment.this.h2(Boolean.valueOf(editable != null && !editable.toString().isEmpty() && !editable.toString().equals(SmartShortcutNameFragment.this.G3())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void E3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartShortcutSettingFragment.S4)) {
                this.f42740y2 = getArguments().getString(SmartShortcutSettingFragment.S4);
            }
            if (getArguments().containsKey(SmartShortcutSettingFragment.G6)) {
                ShortcutSceneBean shortcutSceneBean = (ShortcutSceneBean) getArguments().getSerializable(SmartShortcutSettingFragment.G6);
                this.O2 = shortcutSceneBean;
                EnumSceneAvatar avatar = EnumSceneAvatar.OUTLET.equals(shortcutSceneBean.getAvatar()) ? EnumSceneAvatar.PLUG : this.O2.getAvatar();
                this.f42739x2 = avatar;
                if (avatar == null) {
                    this.f42739x2 = EnumSceneAvatar.DEFAULT;
                }
            }
        }
    }

    private void F3() {
        for (EnumSceneAvatar enumSceneAvatar : EnumSceneAvatar.values()) {
            q9.a aVar = new q9.a();
            aVar.c(enumSceneAvatar);
            if (!EnumSceneAvatar.OUTLET.equals(enumSceneAvatar)) {
                if (enumSceneAvatar.equals(this.f42739x2)) {
                    aVar.d(true);
                }
                this.V2.add(aVar);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        r0 = r3.E3.H();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String G3() {
        /*
            r3 = this;
            com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean r0 = r3.O2
            java.lang.String r0 = r0.getScene_id()
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x000b
            return r1
        L_0x000b:
            com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel r0 = r3.E3
            com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean r0 = r0.H()
            if (r0 == 0) goto L_0x0022
            java.lang.String r2 = r0.getScene_name()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0022
            java.lang.String r0 = r0.getScene_name()
            return r0
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutNameFragment.G3():java.lang.String");
    }

    private void H3() {
        InputMethodManager inputMethodManager;
        if (getDialog() != null && (inputMethodManager = (InputMethodManager) requireContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(getDialog().getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    private void I3() {
        E3();
        Boolean bool = Boolean.FALSE;
        U1(bool);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(SmartShortcutSettingFragment.G5.equals(this.f42740y2) ? c.f.mp_svg_nav_arrow_start : c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(SmartShortcutSettingFragment.G5.equals(this.f42740y2) ? c.k.talkback_back : c.f.mp_iot_talkback_close));
        C2(Integer.valueOf(SmartShortcutSettingFragment.G5.equals(this.f42740y2) ? c.f.mp_iot_smart_shortcut_new : c.f.mp_iot_smart_shortcut_name_detail));
        o2(Integer.valueOf(c.k.common_done));
        h2(bool);
        m2(SmartShortcutSettingFragment.M5.equals(this.f42740y2) ? new u(this) : new v(this));
        S1(Integer.valueOf(c.d.mp_iot_sheet_smart_name));
    }

    private void J3() {
        F3();
        ((z) this.Y).f51591d.getEditText().setHint(c.f.mp_iot_m6_shortcut_name_toolbar_title);
        ((z) this.Y).f51591d.setText(G3());
        ((z) this.Y).f51591d.getEditText().setSelection(G3().length());
        ((z) this.Y).f51590c.setLayoutManager(new GridLayoutManager(getContext(), 4));
        d dVar = new d(this.V2);
        this.f42738w3 = dVar;
        dVar.setHasStableIds(true);
        ((z) this.Y).f51590c.setAdapter(this.f42738w3);
        this.f42738w3.o(new s(this));
        ((z) this.Y).f51591d.addTextChangedListener(new a());
        com.tplink.libtputility.platform.a.u(getActivity(), getDialog());
        ((z) this.Y).f51591d.getEditText().setOnEditorActionListener(new t(this));
    }

    private boolean K3() {
        String text = ((z) this.Y).f51591d.getText();
        List<ShortcutSceneBean> x10 = this.E3.x();
        if (x10 == null || x10.isEmpty()) {
            return true;
        }
        for (ShortcutSceneBean next : x10) {
            if ((this.O2.getScene_id() == null || !this.O2.getScene_id().equals(next.getScene_id())) && next.getScene_name() != null && next.getScene_name().equals(text)) {
                TPSnackBar.t(getDialog(), getString(c.f.mp_iot_m6_shortcut_function_describe_input_error_exist_name), W0());
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3() {
        if (K3()) {
            this.O2.setScene_name(((z) this.Y).f51591d.getText());
            this.O2.setAvatar(this.f42738w3.h());
            this.E3.i0(this.O2);
            this.E3.d0();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3() {
        if (K3()) {
            this.O2.setScene_name(((z) this.Y).f51591d.getText());
            this.O2.setAvatar(this.f42738w3.h());
            this.E3.i0(this.O2);
            this.E3.j0(SmartShortcutSettingFragment.G5);
            b.n(requireContext(), (Integer) null, (CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        Boolean bool;
        if (this.M3 == null) {
            this.M3 = new sb.c();
        }
        boolean z10 = true;
        if (!this.M3.b(sb.d.b("com/tplink/apps/feature/smart/smartaction/shortcut/view/SmartShortcutNameFragment", "lambda$initView$2", new Object[]{view}))) {
            q9.a aVar = (q9.a) view.getTag();
            if (((z) this.Y).f51591d.getText().isEmpty()) {
                bool = Boolean.FALSE;
            } else if (this.f42740y2.equals(SmartShortcutSettingFragment.G5)) {
                bool = Boolean.TRUE;
            } else {
                if (aVar.a() == this.O2.getAvatar()) {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            h2(bool);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 5 && i10 != 6) {
            return false;
        }
        H3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(Boolean bool) {
        b.d();
        if (bool.booleanValue()) {
            dismiss();
        } else {
            TPSnackBar.t(getDialog(), getString(c.k.common_failed), W0());
        }
    }

    public static SmartShortcutNameFragment Q3(ShortcutSceneBean shortcutSceneBean, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(SmartShortcutSettingFragment.G6, shortcutSceneBean);
        bundle.putString(SmartShortcutSettingFragment.S4, str);
        SmartShortcutNameFragment smartShortcutNameFragment = new SmartShortcutNameFragment();
        smartShortcutNameFragment.setArguments(bundle);
        return smartShortcutNameFragment;
    }

    private void R3() {
        this.E3.u().j(this, new w(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public z G2(@NonNull View view, @Nullable Bundle bundle) {
        return z.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        I3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.E3 = (SmartShortcutViewModel) new w0(requireActivity()).a(SmartShortcutViewModel.class);
        J3();
        R3();
    }
}
