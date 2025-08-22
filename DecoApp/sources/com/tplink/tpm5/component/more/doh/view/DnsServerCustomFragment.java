package com.tplink.tpm5.component.more.doh.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import gk.bo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import xd.b;

public class DnsServerCustomFragment extends BaseMvvmModalSheet<bo> {
    private static final String O2 = "DOH_URL_SUPPORT";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f62560v2 = "^[0-9.]+$";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f62561w2 = "^(http|https)://([\\w-]+\\.)+[\\w-]+(:[0-9]{1,5})?(/[a-zA-Z0-9.~!$&'()*+,;=:@%_-]*?)?$";

    /* renamed from: x2  reason: collision with root package name */
    private static final Pattern f62562x2 = Pattern.compile(f62561w2);

    /* renamed from: y2  reason: collision with root package name */
    private static final String f62563y2 = "EXTRA_DNS_SERVER_LIST";
    private c0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private List<String> f62564b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f62565i2 = false;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((bo) DnsServerCustomFragment.this.Y).f80810d.setError((CharSequence) null);
            DnsServerCustomFragment dnsServerCustomFragment = DnsServerCustomFragment.this;
            dnsServerCustomFragment.h2(Boolean.valueOf(!b.i(((bo) dnsServerCustomFragment.Y).f80810d.getText())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3() {
        S1(Integer.valueOf(R.layout.sheet_custom_dns_server));
        C2(Integer.valueOf(R.string.advanced_enter_dns_server_address));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_add));
        V1(new c(this));
        h2(Boolean.FALSE);
    }

    private void B3() {
        ((bo) this.Y).f80810d.addTextChangedListener(new a());
        if (((bo) this.Y).f80810d.getEditText() != null) {
            ((bo) this.Y).f80810d.getEditText().setOnEditorActionListener(new d(this));
            ((bo) this.Y).f80810d.getEditText().requestFocus();
            nk.b.A(getActivity(), getDialog(), ((bo) this.Y).f80810d.getEditText());
        }
    }

    private boolean C3(String str) {
        return Pattern.compile(f62560v2).matcher(str).matches() ? vd.b.j(str) && vd.b.i(str) && vd.b.e(str) : this.f62565i2 ? f62562x2.matcher(str).matches() || vd.b.g(str) : vd.b.g(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(TPModalBottomSheet tPModalBottomSheet) {
        y3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        y3();
        return false;
    }

    @NonNull
    public static DnsServerCustomFragment F3(List<String> list, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(f62563y2, (ArrayList) list);
        bundle.putBoolean(O2, z10);
        DnsServerCustomFragment dnsServerCustomFragment = new DnsServerCustomFragment();
        dnsServerCustomFragment.setArguments(bundle);
        return dnsServerCustomFragment;
    }

    private void y3() {
        TPTextField tPTextField;
        int i10;
        String text = ((bo) this.Y).f80810d.getText();
        if (!C3(text)) {
            tPTextField = ((bo) this.Y).f80810d;
            i10 = R.string.doh_invalid_ip_address_or_url;
        } else if (this.f62564b2.contains(text)) {
            tPTextField = ((bo) this.Y).f80810d;
            i10 = R.string.advanced_enter_dns_server_address_repeat_error;
        } else {
            c0 c0Var = this.V1;
            if (c0Var != null) {
                c0Var.a(Collections.singletonList(text));
            }
            dismiss();
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
        h2(Boolean.FALSE);
        ((bo) this.Y).f80810d.requestAccessibilityFocus();
    }

    private void z3() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(f62563y2)) {
            this.f62564b2 = (List) arguments.getSerializable(f62563y2);
        }
        if (this.f62564b2 == null) {
            this.f62564b2 = new ArrayList();
        }
        if (arguments != null && arguments.containsKey(O2)) {
            this.f62565i2 = arguments.getBoolean(O2, false);
        }
    }

    public void G3(c0 c0Var) {
        this.V1 = c0Var;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        A3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
        B3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public bo G2(@NonNull View view, @Nullable Bundle bundle) {
        return bo.a(view);
    }
}
