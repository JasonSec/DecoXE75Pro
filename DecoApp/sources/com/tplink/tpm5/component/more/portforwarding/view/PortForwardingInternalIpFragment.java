package com.tplink.tpm5.component.more.portforwarding.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import gk.kr;
import wh.s;

public class PortForwardingInternalIpFragment extends BaseFragment<kr> {

    /* renamed from: l  reason: collision with root package name */
    private s f64286l;

    /* renamed from: m  reason: collision with root package name */
    private d f64287m;

    /* renamed from: n  reason: collision with root package name */
    private c f64288n;

    /* renamed from: o  reason: collision with root package name */
    private View.OnClickListener f64289o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f64290p = true;

    /* renamed from: q  reason: collision with root package name */
    private String f64291q = null;

    /* renamed from: r  reason: collision with root package name */
    private String f64292r = null;

    /* renamed from: s  reason: collision with root package name */
    private sb.c f64293s;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((kr) PortForwardingInternalIpFragment.this.f21616j).f83283c.setError((CharSequence) null);
            PortForwardingInternalIpFragment.this.B1();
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
            ((kr) PortForwardingInternalIpFragment.this.f21616j).f83284d.setError((CharSequence) null);
            PortForwardingInternalIpFragment.this.B1();
        }
    }

    public interface c {
        void setEnabled(boolean z10);
    }

    public interface d {
        void a(boolean z10, boolean z11, String str, String str2);
    }

    /* access modifiers changed from: private */
    public void B1() {
        boolean z10 = true;
        if (((kr) this.f21616j).f83287g.I()) {
            S1(!getString(R.string.advanced_ipv6_firewall_select_client).equals(((kr) this.f21616j).f83282b.getContent().getText().toString()));
            return;
        }
        if (TextUtils.isEmpty(((kr) this.f21616j).f83283c.getText()) || TextUtils.isEmpty(((kr) this.f21616j).f83284d.getText()) || !TextUtils.isEmpty(((kr) this.f21616j).f83283c.getError()) || !TextUtils.isEmpty(((kr) this.f21616j).f83284d.getError())) {
            z10 = false;
        }
        S1(z10);
    }

    private void C1() {
        boolean z10 = true;
        if (((kr) this.f21616j).f83288h.I()) {
            this.f64291q = ((kr) this.f21616j).f83283c.getText();
            this.f64292r = ((kr) this.f21616j).f83284d.getText();
            s sVar = this.f64286l;
            if (!vd.b.j(this.f64291q) || !vd.b.n(this.f64292r)) {
                z10 = false;
            }
            sVar.m(z10);
        } else {
            String charSequence = ((kr) this.f21616j).f83282b.getContent().getText().toString();
            this.f64291q = charSequence;
            this.f64286l.m(!charSequence.isEmpty());
        }
        this.f64286l.o(this.f64291q);
        this.f64286l.p(this.f64292r);
    }

    private void D1() {
        this.f64290p = this.f64286l.k();
        this.f64291q = this.f64286l.e();
        this.f64292r = this.f64286l.g();
    }

    private void E1() {
        ((kr) this.f21616j).f83287g.setActionCheckedChangeListener(new y0(this));
        ((kr) this.f21616j).f83287g.setOnClickListener(new z0(this));
        ((kr) this.f21616j).f83282b.setOnClickListener(new a1(this));
        ((kr) this.f21616j).f83288h.setActionCheckedChangeListener(new b1(this));
        ((kr) this.f21616j).f83288h.setOnClickListener(new c1(this));
        ((kr) this.f21616j).f83283c.addTextChangedListener(new a());
        T t10 = this.f21616j;
        ((kr) t10).f83284d.addTextChangedListener(new b(((kr) t10).f83284d.getEditText()));
        if (((kr) this.f21616j).f83283c.getEditText() != null) {
            ((kr) this.f21616j).f83283c.getEditText().setOnFocusChangeListener(new d1(this));
        }
        if (((kr) this.f21616j).f83284d.getEditText() != null) {
            ((kr) this.f21616j).f83284d.getEditText().setOnFocusChangeListener(new e1(this));
            ((kr) this.f21616j).f83284d.getEditText().setImeOptions(6);
            ((kr) this.f21616j).f83284d.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            ((kr) this.f21616j).f83284d.getEditText().setOnEditorActionListener(new f1(this));
        }
        U1();
    }

    private boolean F1(String str) {
        int a10 = vd.b.a(str);
        return a10 < vd.b.a(this.f64286l.i()) || a10 > vd.b.a(this.f64286l.d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.f64290p = z10;
        ((kr) this.f21616j).f83288h.setActionChecked(!z10);
        int i10 = 0;
        ((kr) this.f21616j).f83282b.setVisibility(z10 ? 0 : 8);
        ((kr) this.f21616j).f83283c.setVisibility(!z10 ? 0 : 8);
        TPTextField tPTextField = ((kr) this.f21616j).f83284d;
        if (z10) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
        B1();
        if (z10) {
            ((kr) this.f21616j).f83287g.requestFocus();
            nk.b.y(requireActivity(), ((kr) this.f21616j).f83287g);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f64293s == null) {
            this.f64293s = new sb.c();
        }
        if (!this.f64293s.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingInternalIpFragment", "lambda$initView$2", new Object[]{view}))) {
            ((kr) this.f21616j).f83287g.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f64293s == null) {
            this.f64293s = new sb.c();
        }
        if (!this.f64293s.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingInternalIpFragment", "lambda$initView$3", new Object[]{view}))) {
            this.f64286l.q(((kr) this.f21616j).f83282b.getContent().getText().toString());
            View.OnClickListener onClickListener = this.f64289o;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((kr) this.f21616j).f83287g.setActionChecked(!z10);
        int i10 = 0;
        ((kr) this.f21616j).f83282b.setVisibility(!z10 ? 0 : 8);
        ((kr) this.f21616j).f83283c.setVisibility(z10 ? 0 : 8);
        TPTextField tPTextField = ((kr) this.f21616j).f83284d;
        if (!z10) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
        if (z10 && ((kr) this.f21616j).f83283c.getEditText() != null) {
            ((kr) this.f21616j).f83283c.getEditText().requestFocus();
            ((kr) this.f21616j).f83283c.getEditText().setSelection(((kr) this.f21616j).f83283c.getEditText().length());
            com.tplink.libtputility.platform.a.v(requireActivity());
        }
        B1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f64293s == null) {
            this.f64293s = new sb.c();
        }
        if (!this.f64293s.b(sb.d.b("com/tplink/tpm5/component/more/portforwarding/view/PortForwardingInternalIpFragment", "lambda$initView$5", new Object[]{view}))) {
            ((kr) this.f21616j).f83288h.setActionChecked(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view, boolean z10) {
        TPTextField tPTextField;
        if (!z10) {
            String str = null;
            if (!TextUtils.isEmpty(((kr) this.f21616j).f83283c.getText())) {
                if (!vd.b.j(((kr) this.f21616j).f83283c.getText())) {
                    tPTextField = ((kr) this.f21616j).f83283c;
                    str = String.format("%s, %s", new Object[]{getString(R.string.advanced_ip_invalid), getString(R.string.address_detail_ip_address_range, this.f64286l.i(), this.f64286l.d())});
                } else if (F1(((kr) this.f21616j).f83283c.getText())) {
                    tPTextField = ((kr) this.f21616j).f83283c;
                    str = String.format("%s", new Object[]{getString(R.string.address_detail_ip_address_range, this.f64286l.i(), this.f64286l.d())});
                }
                tPTextField.setError((CharSequence) str);
                B1();
            }
            tPTextField = ((kr) this.f21616j).f83283c;
            tPTextField.setError((CharSequence) str);
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (TextUtils.isEmpty(((kr) this.f21616j).f83284d.getText()) || vd.b.n(((kr) this.f21616j).f83284d.getText())) {
                tPTextField = ((kr) this.f21616j).f83284d;
                str = null;
            } else {
                tPTextField = ((kr) this.f21616j).f83284d;
                str = getString(R.string.quicksetup_ip_setting_mac_invalid);
            }
            tPTextField.setError((CharSequence) str);
            B1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean N1(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        P1();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(Boolean bool) {
        if (!this.f64286l.i().isEmpty() && !this.f64286l.d().isEmpty()) {
            ((kr) this.f21616j).f83283c.setHelperText(getString(R.string.address_detail_ip_address_range, this.f64286l.i(), this.f64286l.d()));
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A1 */
    public kr q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kr.d(layoutInflater, viewGroup, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00ba  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P1() {
        /*
            r8 = this;
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f83288h
            boolean r0 = r0.I()
            if (r0 == 0) goto L_0x00be
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83283c
            java.lang.String r0 = r0.getText()
            T r1 = r8.f21616j
            gk.kr r1 = (gk.kr) r1
            com.tplink.design.text.TPTextField r1 = r1.f83284d
            java.lang.String r1 = r1.getText()
            boolean r2 = vd.b.j(r0)
            r3 = 2131951805(0x7f1300bd, float:1.9540035E38)
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 != 0) goto L_0x0069
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83283c
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r7 = 2131951981(0x7f13016d, float:1.9540392E38)
            java.lang.String r7 = r8.getString(r7)
            r2[r5] = r7
            java.lang.Object[] r4 = new java.lang.Object[r4]
            wh.s r7 = r8.f64286l
            java.lang.String r7 = r7.i()
            r4[r5] = r7
            wh.s r7 = r8.f64286l
            java.lang.String r7 = r7.d()
            r4[r6] = r7
            java.lang.String r3 = r8.getString(r3, r4)
            r2[r6] = r3
            java.lang.String r3 = "%s, %s"
            java.lang.String r2 = java.lang.String.format(r3, r2)
        L_0x005b:
            r0.setError((java.lang.CharSequence) r2)
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83283c
            r0.requestAccessibilityFocus()
            r0 = r6
            goto L_0x0097
        L_0x0069:
            boolean r0 = r8.F1(r0)
            if (r0 == 0) goto L_0x0096
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83283c
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.Object[] r4 = new java.lang.Object[r4]
            wh.s r7 = r8.f64286l
            java.lang.String r7 = r7.i()
            r4[r5] = r7
            wh.s r7 = r8.f64286l
            java.lang.String r7 = r7.d()
            r4[r6] = r7
            java.lang.String r3 = r8.getString(r3, r4)
            r2[r5] = r3
            java.lang.String r3 = "%s"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            goto L_0x005b
        L_0x0096:
            r0 = r5
        L_0x0097:
            boolean r1 = vd.b.n(r1)
            if (r1 != 0) goto L_0x00b7
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83284d
            r1 = 2131959093(0x7f131d35, float:1.9554817E38)
            java.lang.String r1 = r8.getString(r1)
            r0.setError((java.lang.CharSequence) r1)
            T r0 = r8.f21616j
            gk.kr r0 = (gk.kr) r0
            com.tplink.design.text.TPTextField r0 = r0.f83284d
            r0.requestAccessibilityFocus()
            goto L_0x00b8
        L_0x00b7:
            r6 = r0
        L_0x00b8:
            if (r6 == 0) goto L_0x00be
            r8.S1(r5)
            return
        L_0x00be:
            com.tplink.tpm5.component.more.portforwarding.view.PortForwardingInternalIpFragment$d r0 = r8.f64287m
            if (r0 == 0) goto L_0x00fb
            r8.C1()
            wh.s r0 = r8.f64286l
            T r1 = r8.f21616j
            gk.kr r1 = (gk.kr) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f83287g
            boolean r1 = r1.I()
            r0.n(r1)
            wh.s r0 = r8.f64286l
            java.lang.String r1 = r8.f64291q
            r0.o(r1)
            wh.s r0 = r8.f64286l
            java.lang.String r1 = r8.f64292r
            r0.p(r1)
            com.tplink.tpm5.component.more.portforwarding.view.PortForwardingInternalIpFragment$d r0 = r8.f64287m
            T r1 = r8.f21616j
            gk.kr r1 = (gk.kr) r1
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f83287g
            boolean r1 = r1.I()
            wh.s r2 = r8.f64286l
            boolean r2 = r2.j()
            java.lang.String r3 = r8.f64291q
            java.lang.String r4 = r8.f64292r
            r0.a(r1, r2, r3, r4)
        L_0x00fb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.portforwarding.view.PortForwardingInternalIpFragment.P1():void");
    }

    public void Q1(d dVar) {
        this.f64287m = dVar;
    }

    public void R1(View.OnClickListener onClickListener) {
        this.f64289o = onClickListener;
    }

    public void S1(boolean z10) {
        c cVar = this.f64288n;
        if (cVar != null) {
            cVar.setEnabled(z10);
        }
    }

    public void T1(c cVar) {
        this.f64288n = cVar;
    }

    public void U1() {
        this.f64291q = this.f64286l.e();
        this.f64292r = this.f64286l.g();
        if (this.f64290p) {
            ((kr) this.f21616j).f83287g.setActionChecked(true);
            if (TextUtils.isEmpty(this.f64291q)) {
                ((kr) this.f21616j).f83282b.setContentText((int) R.string.advanced_ipv6_firewall_select_client);
            } else {
                ((kr) this.f21616j).f83282b.setContentText(this.f64291q);
            }
        } else {
            ((kr) this.f21616j).f83288h.setActionChecked(true);
            ((kr) this.f21616j).f83283c.setText(this.f64291q);
            if (((kr) this.f21616j).f83283c.getEditText() != null) {
                ((kr) this.f21616j).f83283c.getEditText().setSelection(((kr) this.f21616j).f83283c.getEditText().getText().length());
            }
            ((kr) this.f21616j).f83284d.setText(this.f64292r);
            if (((kr) this.f21616j).f83284d.getEditText() != null) {
                ((kr) this.f21616j).f83284d.getEditText().setSelection(((kr) this.f21616j).f83284d.getEditText().getText().length());
            }
        }
        B1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f64286l = (s) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(s.class);
        D1();
        E1();
        this.f64286l.f().j(getViewLifecycleOwner(), new x0(this));
    }
}
