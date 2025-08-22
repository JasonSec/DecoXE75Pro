package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.appblock;

import android.os.Bundle;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiFilterSelectAppFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.g;
import com.tplink.apps.feature.parentalcontrols.onthego.adapter.h;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import g8.q1;

public class OnTheGoFilterSelectAppFragment extends DpiFilterSelectAppFragment {
    private static final String E4 = "IS_SHOW_ADVANCED";
    private boolean M3 = false;

    public static OnTheGoFilterSelectAppFragment c4(CategoryAndAppBean categoryAndAppBean, ProfileDpiFilterCategory profileDpiFilterCategory, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("DpiBlockListByCategoryBean", categoryAndAppBean);
        bundle.putSerializable("FilterCategoryBean", profileDpiFilterCategory);
        bundle.putBoolean(E4, z10);
        OnTheGoFilterSelectAppFragment onTheGoFilterSelectAppFragment = new OnTheGoFilterSelectAppFragment();
        onTheGoFilterSelectAppFragment.setArguments(bundle);
        return onTheGoFilterSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    public void G3(ProfileAppMetadata profileAppMetadata) {
        if (this.M3) {
            n0.g(requireActivity());
        } else {
            super.G3(profileAppMetadata);
        }
    }

    /* access modifiers changed from: protected */
    public void J3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.M3 = arguments.getBoolean(E4);
        }
        super.J3();
    }

    /* access modifiers changed from: protected */
    public void N3() {
        i2(Boolean.valueOf(this.M3));
        ((q1) this.Y).f47528l.setEmptyActionBtnText((CharSequence) null);
        ((q1) this.Y).f47518b.setVisibility(this.M3 ? 8 : 0);
        this.f36327i2 = new h(this.V1, this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
        this.f36328v2 = new g(this.f36326b2, this.f36330x2.getCategoryList(), this.f36330x2.getAppList(), false);
    }
}
