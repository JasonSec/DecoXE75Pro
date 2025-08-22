package com.tplink.tpm5.component.more.routestatic.view;

import android.content.DialogInterface;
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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import ei.l;
import gk.ds;
import gk.es;
import gk.fs;
import java.util.Objects;

public class RouteStaticAddFragment extends BaseMvvmModalSheet<ds> {
    /* access modifiers changed from: private */
    public ds V1;

    /* renamed from: b2  reason: collision with root package name */
    private l f64663b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f64664i2 = "wan";

    /* renamed from: v2  reason: collision with root package name */
    private sb.c f64665v2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(RouteStaticAddFragment.this.V1.f81419d.getError())) {
                RouteStaticAddFragment.this.V1.f81419d.setError((CharSequence) null);
            }
            RouteStaticAddFragment.this.M3();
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
            if (!TextUtils.isEmpty(RouteStaticAddFragment.this.V1.f81423h.getError())) {
                RouteStaticAddFragment.this.V1.f81423h.setError((CharSequence) null);
            }
            RouteStaticAddFragment.this.M3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(RouteStaticAddFragment.this.V1.f81426k.getError())) {
                RouteStaticAddFragment.this.V1.f81426k.setError((CharSequence) null);
            }
            RouteStaticAddFragment.this.M3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            RouteStaticAddFragment.this.V1.f81417b.setError((CharSequence) null);
            RouteStaticAddFragment.this.M3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void M3() {
        h2(Boolean.valueOf(S3()));
    }

    private boolean N3() {
        if (this.f64663b2.z(this.V1.f81417b.getText())) {
            this.V1.f81417b.setError((CharSequence) null);
            return true;
        }
        this.V1.f81417b.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private boolean O3() {
        if (this.f64663b2.B(this.V1.f81423h.getText())) {
            this.V1.f81423h.setError((CharSequence) null);
            return true;
        }
        this.V1.f81423h.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private boolean P3() {
        TPTextField tPTextField;
        boolean O3 = O3();
        boolean Q3 = Q3();
        boolean N3 = N3();
        if (!O3) {
            tPTextField = ((ds) this.Y).f81423h;
        } else if (!Q3) {
            tPTextField = ((ds) this.Y).f81426k;
        } else {
            if (!N3) {
                tPTextField = ((ds) this.Y).f81417b;
            }
            return !O3 && Q3 && N3;
        }
        tPTextField.requestAccessibilityFocus();
        if (!O3) {
        }
    }

    private boolean Q3() {
        if (this.f64663b2.A(this.V1.f81426k.getText())) {
            this.V1.f81426k.setError((CharSequence) null);
            return true;
        }
        this.V1.f81426k.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private void R3() {
        if (!P3() || this.f64663b2.E((String) null, this.V1.f81419d.getText(), this.V1.f81423h.getText(), this.V1.f81426k.getText())) {
            h2(Boolean.FALSE);
            return;
        }
        RouteStaticBean routeStaticBean = new RouteStaticBean();
        routeStaticBean.setEnable(true);
        this.V1.f81419d.getText();
        routeStaticBean.setName(TextUtils.isEmpty(this.V1.f81419d.getText()) ? this.f64663b2.p() : this.V1.f81419d.getText());
        routeStaticBean.setIp(this.V1.f81423h.getText());
        routeStaticBean.setMask(this.V1.f81426k.getText());
        routeStaticBean.setGateway(TextUtils.isEmpty(this.V1.f81417b.getText()) ? getString(R.string.route_static_empty_gateway) : this.V1.f81417b.getText());
        routeStaticBean.setInterfaceType(this.f64664i2);
        this.f64663b2.n(routeStaticBean);
    }

    private boolean S3() {
        return !TextUtils.isEmpty(this.V1.f81423h.getText()) && !TextUtils.isEmpty(this.V1.f81426k.getText()) && TextUtils.isEmpty(this.V1.f81423h.getError()) && TextUtils.isEmpty(this.V1.f81426k.getError()) && TextUtils.isEmpty(this.V1.f81417b.getError());
    }

    private void T3() {
        this.f64664i2 = this.f64663b2.t().get(0);
        this.V1.f81419d.setText(this.f64663b2.p());
        if (this.V1.f81419d.getEditText() != null) {
            this.V1.f81419d.getEditText().setSelection(this.V1.f81419d.getEditText().length());
        }
        this.V1.f81421f.setContentText(di.a.a(this.f64664i2));
        EditText editText = this.V1.f81419d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new w(this));
        this.V1.f81419d.addTextChangedListener(new a());
        EditText editText2 = this.V1.f81423h.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new x(this));
        this.V1.f81423h.addTextChangedListener(new b());
        EditText editText3 = this.V1.f81426k.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new y(this));
        this.V1.f81426k.addTextChangedListener(new c());
        EditText editText4 = this.V1.f81417b.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new z(this));
        this.V1.f81417b.addTextChangedListener(new d());
        EditText editText5 = this.V1.f81417b.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setImeOptions(6);
        EditText editText6 = this.V1.f81417b.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText7 = this.V1.f81417b.getEditText();
        Objects.requireNonNull(editText7);
        editText7.setOnEditorActionListener(new a0(this));
        this.V1.f81421f.setOnClickListener(new l(this));
        this.V1.f81424i.setOnClickListener(new m(this));
        g.g(this.V1.f81425j).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(TPModalBottomSheet tPModalBottomSheet) {
        R3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view, boolean z10) {
        if (!z10) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view, boolean z10) {
        if (!z10) {
            O3();
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(View view, boolean z10) {
        if (!z10) {
            Q3();
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(View view, boolean z10) {
        if (!z10) {
            N3();
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Z3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.V1.f81417b.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.f64665v2 == null) {
            this.f64665v2 = new sb.c();
        }
        if (!this.f64665v2.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticAddFragment", "lambda$initView$6", new Object[]{view}))) {
            m4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(View view) {
        if (this.f64665v2 == null) {
            this.f64665v2 = new sb.c();
        }
        if (!this.f64665v2.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticAddFragment", "lambda$initView$7", new Object[]{view}))) {
            p4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view) {
        if (this.f64665v2 == null) {
            this.f64665v2 = new sb.c();
        }
        if (!this.f64665v2.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticAddFragment", "lambda$showInterfaceTypeFragment$15", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.f64664i2 = str;
            this.V1.f81421f.setContentText(di.a.a(str));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(TPModalBottomSheet tPModalBottomSheet, View view) {
        fs a10 = fs.a(view);
        com.tplink.tpm5.component.more.routestatic.adapter.d dVar = new com.tplink.tpm5.component.more.routestatic.adapter.d(this.f64663b2.t(), this.f64664i2);
        dVar.l(new k(this));
        dVar.setHasStableIds(true);
        a10.f81968b.setAdapter(dVar);
        a10.f81968b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i4(TPModalBottomSheet tPModalBottomSheet, View view) {
        es a10 = es.a(view);
        g.g(a10.f81721b).r(new n(a10));
        g.g(a10.f81724e).r(new o(a10));
        g.g(a10.f81733n).r(new p(a10));
        g.g(a10.f81727h).r(new q(a10));
        g.g(a10.f81730k).r(new r(a10));
        tPModalBottomSheet.C0(a10.f81736q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            dismiss();
        } else if (num.intValue() == -5302) {
            com.tplink.design.dialog.b.d();
            l4();
        } else if (num.intValue() == 22) {
            com.tplink.design.dialog.b.d();
            o4();
        } else {
            int intValue = num.intValue();
            com.tplink.design.dialog.b.d();
            if (intValue == -5301) {
                n4();
            } else {
                nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
            }
        }
    }

    private void l4() {
        new x2.b(requireContext()).J(R.string.route_static_already_exists_title).m(R.string.route_static_already_exists_content).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void m4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(R.drawable.mp_svg_nav_cross).x(R.string.talkback_close).G(R.string.route_static_interface_title).f(R.layout.sheet_route_static_interface).g(new v(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void n4() {
        new x2.b(requireContext()).n(getString(R.string.route_static_static_route_exceed_maximum_value, Integer.valueOf(this.f64663b2.v()))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void o4() {
        new x2.b(requireContext()).J(R.string.route_static_name_already_exists_title).m(R.string.route_static_already_exists_content).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void p4() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.svg_nav_help_highlight).K(true).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_route_static_help).g(new t()).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void q4() {
        this.f64663b2.w().j(getViewLifecycleOwner(), new u(this));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.route_static_add_static_route));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new s(this));
        S1(Integer.valueOf(R.layout.sheet_route_static_add));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public ds G2(@NonNull View view, @Nullable Bundle bundle) {
        ds a10 = ds.a(view);
        this.V1 = a10;
        return a10;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f64663b2 = (l) new w0((a1) this, (w0.b) new i((Fragment) this)).a(l.class);
        T3();
        q4();
    }
}
