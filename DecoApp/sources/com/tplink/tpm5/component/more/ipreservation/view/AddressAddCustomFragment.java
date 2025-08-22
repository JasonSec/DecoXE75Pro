package com.tplink.tpm5.component.more.ipreservation.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ipreservation.bean.IpReservationItem;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gk.ao;
import java.util.ArrayList;
import java.util.Objects;
import jh.f0;

public class AddressAddCustomFragment extends BaseMvvmModalSheet<ao> {
    /* access modifiers changed from: private */
    public ao V1;

    /* renamed from: b2  reason: collision with root package name */
    private f0 f63463b2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(AddressAddCustomFragment.this.V1.f80574c.getError())) {
                AddressAddCustomFragment.this.V1.f80574c.setError((CharSequence) null);
            }
            AddressAddCustomFragment.this.B3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private class b extends mk.b {
        b(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            if (!TextUtils.isEmpty(AddressAddCustomFragment.this.V1.f80575d.getError())) {
                AddressAddCustomFragment.this.V1.f80575d.setError((CharSequence) null);
            }
            AddressAddCustomFragment.this.B3();
        }
    }

    /* access modifiers changed from: private */
    public void B3() {
        h2(Boolean.valueOf(G3()));
    }

    private boolean C3() {
        TPTextField tPTextField;
        String str;
        String text = this.V1.f80574c.getText();
        if (text.isEmpty()) {
            this.V1.f80574c.setError((CharSequence) null);
        } else {
            if (!vd.b.j(text)) {
                tPTextField = this.V1.f80574c;
                str = getString(R.string.advanced_ip_invalid) + ". " + getString(R.string.address_detail_ip_address_range, this.f63463b2.l(), this.f63463b2.k());
            } else if (!this.f63463b2.q(text)) {
                tPTextField = this.V1.f80574c;
                str = getString(R.string.address_detail_ip_address_range, this.f63463b2.l(), this.f63463b2.k());
            } else if (this.f63463b2.r(text)) {
                tPTextField = this.V1.f80574c;
                str = getString(R.string.address_detail_ip_address_occupied_tip);
            } else {
                this.V1.f80574c.setError((CharSequence) null);
                return true;
            }
            tPTextField.setError((CharSequence) str);
        }
        h2(Boolean.FALSE);
        return false;
    }

    private boolean D3() {
        TPTextField tPTextField;
        int i10;
        String text = this.V1.f80575d.getText();
        if (text.isEmpty()) {
            this.V1.f80575d.setError((CharSequence) null);
        } else {
            if (this.f63463b2.s(text)) {
                tPTextField = this.V1.f80575d;
                i10 = R.string.address_reservation_mac_address_already_exists;
            } else if (vd.b.n(text)) {
                this.V1.f80575d.setError((CharSequence) null);
                return true;
            } else {
                tPTextField = this.V1.f80575d;
                i10 = R.string.quicksetup_ip_setting_mac_invalid;
            }
            tPTextField.setError((CharSequence) getString(i10));
        }
        h2(Boolean.FALSE);
        return false;
    }

    private boolean E3() {
        TPTextField tPTextField;
        boolean D3 = D3();
        boolean C3 = C3();
        if (!D3) {
            tPTextField = ((ao) this.Y).f80575d;
        } else {
            if (!C3) {
                tPTextField = ((ao) this.Y).f80574c;
            }
            return !D3 && C3;
        }
        tPTextField.requestAccessibilityFocus();
        if (!D3) {
        }
    }

    private void F3() {
        if (E3()) {
            IpReservationItem ipReservationItem = new IpReservationItem(new ReservationBean(this.V1.f80574c.getText(), this.V1.f80575d.getText()), (ClientBean) null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ipReservationItem);
            this.f63463b2.j(arrayList);
            return;
        }
        h2(Boolean.FALSE);
    }

    private boolean G3() {
        return !TextUtils.isEmpty(this.V1.f80575d.getText()) && !TextUtils.isEmpty(this.V1.f80574c.getText()) && TextUtils.isEmpty(this.V1.f80575d.getError()) && TextUtils.isEmpty(this.V1.f80574c.getError());
    }

    private void H3() {
        EditText editText = this.V1.f80575d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new b(this));
        TPTextField tPTextField = this.V1.f80575d;
        tPTextField.addTextChangedListener(new b(tPTextField.getEditText()));
        nk.b.A(requireActivity(), requireDialog(), this.V1.f80575d.getEditText());
        EditText editText2 = this.V1.f80574c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new c(this));
        this.V1.f80574c.addTextChangedListener(new a());
        this.V1.f80574c.getEditText().setImeOptions(6);
        this.V1.f80574c.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = this.V1.f80574c.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(TPModalBottomSheet tPModalBottomSheet) {
        F3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view, boolean z10) {
        if (!z10) {
            D3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(View view, boolean z10) {
        if (!z10) {
            C3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !G3()) {
            return false;
        }
        F3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Boolean bool) {
        P3();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0049, code lost:
        if (W0() != null) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004b, code lost:
        r0 = W0().getMeasuredHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        nk.b.B(r5, r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a1, code lost:
        r0 = getString(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a5, code lost:
        r5.setError((java.lang.CharSequence) r0);
        h2(java.lang.Boolean.FALSE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002f, code lost:
        if (W0() != null) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N3(java.lang.Integer r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0013
            android.content.Context r5 = r4.requireContext()
            r0 = 2131690472(0x7f0f03e8, float:1.9009989E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 0
            com.tplink.design.dialog.b.o(r5, r1, r1, r0)
            goto L_0x00b1
        L_0x0013:
            com.tplink.design.dialog.b.d()
            int r5 = r5.intValue()
            if (r5 == 0) goto L_0x00ae
            r0 = 0
            switch(r5) {
                case -2406: goto L_0x009a;
                case -2405: goto L_0x0092;
                case -2404: goto L_0x00b1;
                case -2403: goto L_0x0057;
                case -2402: goto L_0x003a;
                case -2401: goto L_0x0032;
                default: goto L_0x0020;
            }
        L_0x0020:
            android.app.Dialog r5 = r4.getDialog()
            r1 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r1 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r4.W0()
            if (r2 == 0) goto L_0x0053
            goto L_0x004b
        L_0x0032:
            gk.ao r5 = r4.V1
            com.tplink.design.text.TPTextField r5 = r5.f80574c
            r0 = 2131951804(0x7f1300bc, float:1.9540033E38)
            goto L_0x00a1
        L_0x003a:
            android.app.Dialog r5 = r4.getDialog()
            r1 = 2131958385(0x7f131a71, float:1.955338E38)
            java.lang.String r1 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r2 = r4.W0()
            if (r2 == 0) goto L_0x0053
        L_0x004b:
            com.tplink.design.topbar.TPTopBar r0 = r4.W0()
            int r0 = r0.getMeasuredHeight()
        L_0x0053:
            nk.b.B(r5, r1, r0)
            goto L_0x00b1
        L_0x0057:
            gk.ao r5 = r4.V1
            com.tplink.design.text.TPTextField r5 = r5.f80574c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 2131951981(0x7f13016d, float:1.9540392E38)
            java.lang.String r2 = r4.getString(r2)
            r1.append(r2)
            java.lang.String r2 = ". "
            r1.append(r2)
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            jh.f0 r3 = r4.f63463b2
            java.lang.String r3 = r3.l()
            r2[r0] = r3
            jh.f0 r0 = r4.f63463b2
            java.lang.String r0 = r0.k()
            r3 = 1
            r2[r3] = r0
            r0 = 2131951805(0x7f1300bd, float:1.9540035E38)
            java.lang.String r0 = r4.getString(r0, r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L_0x00a5
        L_0x0092:
            gk.ao r5 = r4.V1
            com.tplink.design.text.TPTextField r5 = r5.f80574c
            r0 = 2131958749(0x7f131bdd, float:1.9554119E38)
            goto L_0x00a1
        L_0x009a:
            gk.ao r5 = r4.V1
            com.tplink.design.text.TPTextField r5 = r5.f80574c
            r0 = 2131951810(0x7f1300c2, float:1.9540045E38)
        L_0x00a1:
            java.lang.String r0 = r4.getString(r0)
        L_0x00a5:
            r5.setError((java.lang.CharSequence) r0)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.h2(r5)
            goto L_0x00b1
        L_0x00ae:
            r4.dismiss()
        L_0x00b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ipreservation.view.AddressAddCustomFragment.N3(java.lang.Integer):void");
    }

    private void O3() {
        this.f63463b2.m().j(getViewLifecycleOwner(), new e(this));
        this.f63463b2.n().j(getViewLifecycleOwner(), new f(this));
    }

    private void P3() {
        this.V1.f80574c.setHelperText(getString(R.string.address_detail_ip_address_range, this.f63463b2.l(), this.f63463b2.k()));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public ao G2(@NonNull View view, @Nullable Bundle bundle) {
        ao a10 = ao.a(view);
        this.V1 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.advanced_mac_clone_client_custom_mac_address));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new a(this));
        S1(Integer.valueOf(R.layout.sheet_custom_address_select));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63463b2 = (f0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f0.class);
        H3();
        O3();
    }
}
