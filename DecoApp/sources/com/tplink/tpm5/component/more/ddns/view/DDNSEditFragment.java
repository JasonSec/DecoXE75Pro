package com.tplink.tpm5.component.more.ddns.view;

import android.os.Bundle;
import android.text.Editable;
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
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.b;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ddns.viewmodel.g;
import gk.d9;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class DDNSEditFragment extends BaseMvvmModalSheet<d9> {

    /* renamed from: w2  reason: collision with root package name */
    public static final String f62408w2 = "is_from_ap_changed_click";

    /* renamed from: x2  reason: collision with root package name */
    public static final String f62409x2 = "domain_name";
    /* access modifiers changed from: private */
    public String V1 = "";
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public boolean f62410b2 = false;

    /* renamed from: i2  reason: collision with root package name */
    private TPTopBar f62411i2;

    /* renamed from: v2  reason: collision with root package name */
    private g f62412v2 = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((d9) DDNSEditFragment.this.Y).f81266c.setError((CharSequence) null);
            String text = ((d9) DDNSEditFragment.this.Y).f81266c.getText();
            if (text.length() <= 0 || text.matches("^[0-9a-zA-Z][0-9a-zA-Z-]*$")) {
                boolean z10 = false;
                if (text.length() > ((d9) DDNSEditFragment.this.Y).f81266c.getCounterMaxLength()) {
                    ((d9) DDNSEditFragment.this.Y).f81266c.setError((CharSequence) DDNSEditFragment.this.getString(R.string.common_input_length_limit, 1, Integer.valueOf(((d9) DDNSEditFragment.this.Y).f81266c.getCounterMaxLength())));
                    DDNSEditFragment.this.h2(Boolean.FALSE);
                    return;
                }
                ((d9) DDNSEditFragment.this.Y).f81266c.setError((CharSequence) null);
                DDNSEditFragment dDNSEditFragment = DDNSEditFragment.this;
                if (!dDNSEditFragment.V1.equals(editable.toString()) || DDNSEditFragment.this.f62410b2) {
                    z10 = true;
                }
                dDNSEditFragment.h2(Boolean.valueOf(z10));
                return;
            }
            ((d9) DDNSEditFragment.this.Y).f81266c.setError((CharSequence) DDNSEditFragment.this.getString(R.string.ddns_domain_name_invalid_error));
            DDNSEditFragment.this.h2(Boolean.FALSE);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void K3() {
        com.tplink.libtputility.platform.a.m(getActivity());
        g gVar = this.f62412v2;
        gVar.q(((d9) this.Y).f81266c.getText() + b.f21610u);
    }

    private void L3() {
        if (getArguments() != null) {
            this.f62410b2 = getArguments().getBoolean(f62408w2);
            this.V1 = getArguments().getString(f62409x2);
        }
    }

    private void M3() {
        ((d9) this.Y).f81268e.setText(String.format(getString(R.string.ddns_register_tip), new Object[]{getString(R.string.ddns_register_tip_one), getString(R.string.ddns_register_tip_two), getString(R.string.ddns_register_tip_three), getString(R.string.ddns_register_tip_four)}));
        String str = this.V1;
        if (str != null) {
            ((d9) this.Y).f81266c.setText(str);
            if (((d9) this.Y).f81266c.getEditText() != null) {
                ((d9) this.Y).f81266c.getEditText().setSelection(this.V1.length());
            }
        }
        ((d9) this.Y).f81266c.setSuffixText(String.format("%s%s", new Object[]{"‎", b.f21610u}));
        EditText editText = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new c(this));
        ((d9) this.Y).f81266c.addTextChangedListener(new a());
        nk.b.A(requireActivity(), requireDialog(), ((d9) this.Y).f81266c.getEditText());
        EditText editText2 = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_done), 6);
        EditText editText4 = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            String text = ((d9) this.Y).f81266c.getText();
            if (text.length() <= 0 || text.matches("^[0-9a-zA-Z][0-9a-zA-Z-]*$")) {
                tPTextField = ((d9) this.Y).f81266c;
                str = null;
            } else {
                tPTextField = ((d9) this.Y).f81266c;
                str = getString(R.string.ddns_domain_name_invalid_error);
            }
            tPTextField.setError((CharSequence) str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        K3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(String str) {
        this.V1 = str;
        if (str != null) {
            ((d9) this.Y).f81266c.setText(str);
            if (((d9) this.Y).f81266c.getEditText() != null) {
                ((d9) this.Y).f81266c.getEditText().setSelection(this.V1.length());
            }
        }
    }

    public static DDNSEditFragment Q3(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f62408w2, z10);
        DDNSEditFragment dDNSEditFragment = new DDNSEditFragment();
        dDNSEditFragment.setArguments(bundle);
        return dDNSEditFragment;
    }

    private void R3(boolean z10) {
        EditText editText = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText);
        editText.setFocusable(z10);
        EditText editText2 = ((d9) this.Y).f81266c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setFocusableInTouchMode(z10);
    }

    /* access modifiers changed from: private */
    public void S3(Integer num) {
        TPTextField tPTextField;
        int i10;
        if (num == null) {
            this.f62411i2.setEndOptionLoadingIndicatorVisible(true);
            R3(false);
            return;
        }
        this.f62411i2.setEndOptionLoadingIndicatorVisible(false);
        R3(true);
        int intValue = num.intValue();
        if (intValue == -2202) {
            tPTextField = ((d9) this.Y).f81266c;
            i10 = R.string.ddns_domain_name_occupied;
        } else if (intValue == -2201 || intValue == 1 || intValue == 10 || intValue == 11) {
            tPTextField = ((d9) this.Y).f81266c;
            i10 = R.string.ddns_domain_name_valid_common;
        } else {
            dismiss();
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
    }

    private void T3() {
        this.f62412v2.i().j(getViewLifecycleOwner(), new e(this));
        this.f62412v2.j().j(getViewLifecycleOwner(), new f(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public d9 G2(@NonNull View view, @Nullable Bundle bundle) {
        return d9.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f62411i2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.valueOf(this.f62410b2));
        C2(Integer.valueOf(R.string.ddns_domain_name));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_done));
        w2(new a(this));
        m2(new b(this));
        S1(Integer.valueOf(R.layout.fragment_ddns_edit));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f62412v2 = (g) new w0((a1) this, (w0.b) new i((Fragment) this)).a(g.class);
        T3();
        L3();
        M3();
    }
}
