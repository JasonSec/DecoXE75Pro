package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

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
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommonAddWebsiteFragment extends BaseMvvmModalSheet<f> {
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private final int f36636b2 = 64;

    /* renamed from: i2  reason: collision with root package name */
    private final List<String> f36637i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private b f36638v2 = null;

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
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        Boolean bool = Boolean.FALSE;
        U1(bool);
        o2(Integer.valueOf(c.k.common_done));
        D2(getString(c.h.parent_control_add_website_app, getString(c.k.parent_control_website_single)));
        h2(bool);
        S1(Integer.valueOf(c.h.mp_sheet_single_text_field));
        V1(new h0(this));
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
        bundle.putStringArrayList("existWebList", arrayList);
        bundle.putInt("maxCount", i10);
        CommonAddWebsiteFragment commonAddWebsiteFragment = new CommonAddWebsiteFragment();
        commonAddWebsiteFragment.setArguments(bundle);
        return commonAddWebsiteFragment;
    }

    private String x3() {
        return ((f) this.Y).f22376b.getText().trim();
    }

    private void z3() {
        if (this.f36637i2.size() >= this.V1) {
            com.tplink.design.dialog.b.k(requireContext(), (Integer) null, getString(c.h.parent_control_block_website_up_to_limit, Integer.toString(this.V1), getString(c.k.parent_control_filter_website)));
        } else if (!E3(x3())) {
            h2(Boolean.FALSE);
        } else if (this.f36637i2.contains(x3())) {
            new x2.b(requireContext()).J(c.h.kid_shield_web_filter_allowed_websites_exist).n(x3()).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
        } else {
            b bVar = this.f36638v2;
            if (bVar != null) {
                bVar.a(x3());
                dismiss();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void B3() {
        ((f) this.Y).f22376b.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(64)});
        ((f) this.Y).f22376b.getEditText().setHint(c.h.mp_hs_parent_control_enter_keyword_website);
        ((f) this.Y).f22376b.addTextChangedListener(new a());
        ((f) this.Y).f22376b.getEditText().setOnEditorActionListener(new g0(this));
        com.tplink.libtputility.platform.a.u(getActivity(), getDialog());
    }

    /* access modifiers changed from: protected */
    public boolean E3(String str) {
        Matcher matcher = Pattern.compile("^\\S+$").matcher(str);
        if (!str.contains(AppInfo.f17638o) && matcher.matches()) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return true;
        } else if (TextUtils.isEmpty(str)) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return false;
        } else {
            ((f) this.Y).f22376b.setError((CharSequence) getString(c.k.common_invalid_format));
            ((f) this.Y).f22376b.requestAccessibilityFocus();
            return false;
        }
    }

    public void G3(b bVar) {
        this.f36638v2 = bVar;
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
            if (getArguments().containsKey("existWebList")) {
                this.f36637i2.clear();
                this.f36637i2.addAll(getArguments().getStringArrayList("existWebList"));
            }
            if (getArguments().containsKey("maxCount")) {
                this.V1 = getArguments().getInt("maxCount");
            }
        }
    }
}
