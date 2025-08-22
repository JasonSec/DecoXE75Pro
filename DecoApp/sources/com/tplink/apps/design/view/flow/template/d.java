package com.tplink.apps.design.view.flow.template;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.design.view.flow.template.page.PagerPageFragment;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import d7.a;
import java.util.List;

public interface d<T extends PagerPageViewModel<R>, R extends ParcelableViewModel> {
    List<T> a(Context context);

    List<T> b();

    Fragment c(Context context, String str);

    a<T, R> d(Fragment fragment, FragmentManager fragmentManager, h hVar);

    @NonNull
    PagerPageFragment<R> e(FragmentManager fragmentManager, T t10);
}
