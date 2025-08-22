package com.tplink.apps.feature.security.homeshield.view;

import a7.f;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class CommonAddWebsiteFragment extends BaseMvvmModalSheet<f> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f39303v2 = "existWebList";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f39304w2 = "maxCount";
    private final List<String> V1 = new ArrayList();

    /* renamed from: b2  reason: collision with root package name */
    private int f39305b2;

    /* renamed from: i2  reason: collision with root package name */
    private b f39306i2 = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            CommonAddWebsiteFragment.this.h2(Boolean.valueOf(editable != null && editable.length() > 0));
            ((f) CommonAddWebsiteFragment.this.Y).f22376b.setError((CharSequence) null);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(String str);
    }

    private void A3() {
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.common_close));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        o2(Integer.valueOf(c.k.common_done));
        D2(getString(c.f.parent_control_add_website_app, getString(c.k.parent_control_website_single)));
        h2(bool);
        S1(Integer.valueOf(c.h.mp_sheet_single_text_field));
        V1(new h4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        z3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        z3();
        return false;
    }

    public static CommonAddWebsiteFragment F3(ArrayList<String> arrayList, int i10) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(f39303v2, arrayList);
        bundle.putInt(f39304w2, i10);
        CommonAddWebsiteFragment commonAddWebsiteFragment = new CommonAddWebsiteFragment();
        commonAddWebsiteFragment.setArguments(bundle);
        return commonAddWebsiteFragment;
    }

    private String x3() {
        return ((f) this.Y).f22376b.getText().trim();
    }

    private void z3() {
        if (this.V1.size() >= this.f39305b2) {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.f.parent_control_block_website_up_to_limit, Integer.toString(this.f39305b2), getString(c.k.parent_control_filter_website)));
        } else if (!E3(x3())) {
            h2(Boolean.FALSE);
        } else if (this.V1.contains(x3())) {
            new x2.b(requireContext()).J(c.f.kid_shield_web_filter_allowed_websites_exist).n(x3()).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
        } else {
            b bVar = this.f39306i2;
            if (bVar != null) {
                bVar.a(x3());
                dismiss();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void B3() {
        ((f) this.Y).f22376b.getEditText().setFilters(new InputFilter[0]);
        ((f) this.Y).f22376b.getEditText().setHint(c.f.parent_control_website_title);
        ((f) this.Y).f22376b.addTextChangedListener(new a());
        ((f) this.Y).f22376b.getEditText().setOnEditorActionListener(new g4(this));
        com.tplink.libtputility.platform.a.u(getActivity(), requireDialog());
    }

    /* access modifiers changed from: protected */
    public boolean E3(String str) {
        if (Pattern.compile("^(https?:\\/\\/)?(www\\.)?[a-z0-9-]{1,62}(\\.[a-z]{2,6})+(:[0-9]{1,5})?(\\/.*)?$").matcher(str).matches()) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return true;
        } else if (TextUtils.isEmpty(str)) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return false;
        } else {
            ((f) this.Y).f22376b.setError((CharSequence) getString(c.k.common_invalid_format));
            return false;
        }
    }

    public void G3(b bVar) {
        this.f39306i2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        y3();
        A3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        B3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public f G2(@NonNull View view, @Nullable Bundle bundle) {
        return f.a(view);
    }

    /* access modifiers changed from: protected */
    public void y3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f39303v2)) {
                this.V1.clear();
                this.V1.addAll(getArguments().getStringArrayList(f39303v2));
            }
            if (getArguments().containsKey(f39304w2)) {
                this.f39305b2 = getArguments().getInt(f39304w2);
            }
        }
    }
}
