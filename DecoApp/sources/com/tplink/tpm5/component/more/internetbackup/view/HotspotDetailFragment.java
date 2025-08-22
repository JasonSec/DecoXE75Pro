package com.tplink.tpm5.component.more.internetbackup.view;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.ep;

public class HotspotDetailFragment extends BaseMvvmModalSheet<ep> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f63223v2 = "EXTRA_ADD_HOTSPOT";
    /* access modifiers changed from: private */
    public String V1 = "";

    /* renamed from: b2  reason: collision with root package name */
    private k0 f63224b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f63225i2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (HotspotDetailFragment.this.V1.isEmpty()) {
                HotspotDetailFragment hotspotDetailFragment = HotspotDetailFragment.this;
                hotspotDetailFragment.h2(Boolean.valueOf(!xd.b.i(((ep) hotspotDetailFragment.Y).f81708g.getText())));
            }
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
            if (HotspotDetailFragment.this.V1.isEmpty()) {
                HotspotDetailFragment hotspotDetailFragment = HotspotDetailFragment.this;
                hotspotDetailFragment.h2(Boolean.valueOf(!xd.b.i(((ep) hotspotDetailFragment.Y).f81708g.getText())));
                return;
            }
            HotspotDetailFragment hotspotDetailFragment2 = HotspotDetailFragment.this;
            hotspotDetailFragment2.h2(Boolean.valueOf(!xd.b.i(((ep) hotspotDetailFragment2.Y).f81705d.getText())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a();
    }

    private void C3() {
        String str;
        k0 k0Var;
        if (this.V1.isEmpty()) {
            k0Var = this.f63224b2;
            str = ((ep) this.Y).f81708g.getText();
        } else {
            k0Var = this.f63224b2;
            str = this.V1;
        }
        k0Var.J(str, ((ep) this.Y).f81705d.getText());
    }

    private void E3() {
        this.f63224b2.d1(this.V1.isEmpty());
        c cVar = this.f63225i2;
        if (cVar != null) {
            cVar.a();
        }
        dismiss();
    }

    private void F3() {
        TPTextField tPTextField;
        Dialog dialog;
        FragmentActivity fragmentActivity;
        if (this.V1.isEmpty()) {
            if (((ep) this.Y).f81708g.getEditText() != null) {
                ((ep) this.Y).f81708g.getEditText().requestFocus();
                fragmentActivity = getActivity();
                dialog = getDialog();
                tPTextField = ((ep) this.Y).f81708g;
            } else {
                return;
            }
        } else if (((ep) this.Y).f81705d.getEditText() != null) {
            ((ep) this.Y).f81705d.getEditText().requestFocus();
            fragmentActivity = getActivity();
            dialog = getDialog();
            tPTextField = ((ep) this.Y).f81705d;
        } else {
            return;
        }
        nk.b.A(fragmentActivity, dialog, tPTextField.getEditText());
    }

    private void G3() {
        ((ep) this.Y).f81708g.addTextChangedListener(new a());
        ((ep) this.Y).f81705d.addTextChangedListener(new b());
        if (((ep) this.Y).f81705d.getEditText() != null) {
            ((ep) this.Y).f81705d.getEditText().setOnEditorActionListener(new e(this));
        }
    }

    private void H3() {
        TextView textView;
        if (getArguments() != null) {
            this.V1 = getArguments().getString(f63223v2, "");
        }
        int i10 = 8;
        if (this.V1.isEmpty()) {
            C2(Integer.valueOf(R.string.internet_backup_add_hotspot));
            ((ep) this.Y).f81706e.setVisibility(8);
            textView = ((ep) this.Y).f81703b;
            i10 = 0;
        } else {
            C2(Integer.valueOf(R.string.internet_backup_hotspot_enter_password));
            ((ep) this.Y).f81707f.setContentText(this.V1);
            ((ep) this.Y).f81709h.setVisibility(8);
            textView = ((ep) this.Y).f81703b;
        }
        textView.setVisibility(i10);
        G3();
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(getActivity());
        C3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean J3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        C3();
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0026, code lost:
        if (W0() == null) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004a, code lost:
        if (W0() == null) goto L_0x0055;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void K3(java.lang.Integer r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L_0x0006
            r2 = r0
            goto L_0x0007
        L_0x0006:
            r2 = r1
        L_0x0007:
            r3.N3(r2)
            if (r4 != 0) goto L_0x000d
            return
        L_0x000d:
            int r4 = r4.intValue()
            r2 = -6201(0xffffffffffffe7c7, float:NaN)
            if (r4 == r2) goto L_0x002d
            if (r4 == 0) goto L_0x0029
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 != 0) goto L_0x004d
            goto L_0x0055
        L_0x0029:
            r3.E3()
            goto L_0x0058
        L_0x002d:
            android.app.Dialog r4 = r3.getDialog()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.tplink.tpm5.component.more.internetbackup.viewmodel.k0 r2 = r3.f63224b2
            int r2 = r2.c0()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0[r1] = r2
            r2 = 2131954329(0x7f130a99, float:1.9545154E38)
            java.lang.String r0 = r3.getString(r2, r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 != 0) goto L_0x004d
            goto L_0x0055
        L_0x004d:
            com.tplink.design.topbar.TPTopBar r1 = r3.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x0055:
            nk.b.B(r4, r0, r1)
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.internetbackup.view.HotspotDetailFragment.K3(java.lang.Integer):void");
    }

    @NonNull
    public static HotspotDetailFragment L3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f63223v2, str);
        HotspotDetailFragment hotspotDetailFragment = new HotspotDetailFragment();
        hotspotDetailFragment.setArguments(bundle);
        return hotspotDetailFragment;
    }

    private void N3(boolean z10) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(z10);
        }
        ((ep) this.Y).f81708g.setEnabled(!z10);
        ((ep) this.Y).f81705d.setEnabled(!z10);
    }

    private void O3() {
        this.f63224b2.T().j(getViewLifecycleOwner(), new f(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public ep G2(@NonNull View view, @Nullable Bundle bundle) {
        return ep.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_hotspot_detail));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_next));
        V1(new d(this));
        h2(Boolean.FALSE);
    }

    public void M3(c cVar) {
        this.f63225i2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63224b2 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        H3();
        O3();
    }
}
