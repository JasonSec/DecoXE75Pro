package com.tplink.tpm5.component.onboarding.template;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageFragment;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.util.List;
import sj.a;

public interface c<T extends PagerPageViewModel<R>, R extends ParcelableViewModel> {
    List<T> a(Context context);

    List<T> b();

    Fragment c(Context context, String str);

    @NonNull
    PagerPageFragment<R> d(FragmentManager fragmentManager, T t10);

    a<T, R> e(Fragment fragment, FragmentManager fragmentManager, g gVar);
}
