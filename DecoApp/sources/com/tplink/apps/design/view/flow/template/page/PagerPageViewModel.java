package com.tplink.apps.design.view.flow.template.page;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import java.util.Map;

public interface PagerPageViewModel<T extends ParcelableViewModel> extends Parcelable {
    public static final String C0 = "EXTRA_PAGE_VIEW_MODEL";

    Integer a();

    T e();

    @Nullable
    String h();

    Map<Integer, PageNavigationAction> j();
}
