package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import a7.f;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import b7.a;
import com.alibaba.android.arouter.utils.b;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.CommonAddWebsiteFragment;
import java.util.ArrayList;

public class OnTheGoWebsiteFragment extends CommonAddWebsiteFragment {

    /* renamed from: x2  reason: collision with root package name */
    private static final int f37752x2 = 128;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f37753w2 = true;

    public static OnTheGoWebsiteFragment H3(ArrayList<String> arrayList, int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("existWebList", arrayList);
        bundle.putInt("maxCount", i10);
        bundle.putBoolean("isBlockList", z10);
        OnTheGoWebsiteFragment onTheGoWebsiteFragment = new OnTheGoWebsiteFragment();
        onTheGoWebsiteFragment.setArguments(bundle);
        return onTheGoWebsiteFragment;
    }

    /* access modifiers changed from: protected */
    public void B3() {
        super.B3();
        if (((f) this.Y).f22376b.getEditText() != null) {
            ((f) this.Y).f22376b.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
            ((f) this.Y).f22376b.getEditText().setHint(c.h.parent_control_website_title);
        }
    }

    /* access modifiers changed from: protected */
    public boolean E3(String str) {
        if (TextUtils.isEmpty(str)) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return false;
        } else if (!str.contains(b.f17338h)) {
            ((f) this.Y).f22376b.setError((CharSequence) getString(c.k.common_invalid_format));
            return false;
        } else if (!this.f37753w2 || !a.i(str)) {
            ((f) this.Y).f22376b.setError((CharSequence) null);
            return true;
        } else {
            ((f) this.Y).f22376b.setError((CharSequence) getString(c.k.common_invalid_format));
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void y3() {
        super.y3();
        if (getArguments() != null && getArguments().containsKey("isBlockList")) {
            this.f37753w2 = getArguments().getBoolean("isBlockList");
        }
    }
}
