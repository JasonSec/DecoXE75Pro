package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.w0;

@Deprecated
public class y0 {

    @Deprecated
    public static class a extends w0.a {
        @Deprecated
        public a(@NonNull Application application) {
            super(application);
        }
    }

    @MainThread
    @NonNull
    @Deprecated
    public static w0 a(@NonNull Fragment fragment) {
        return new w0(fragment);
    }

    @MainThread
    @NonNull
    @Deprecated
    public static w0 b(@NonNull Fragment fragment, @Nullable w0.b bVar) {
        if (bVar == null) {
            bVar = fragment.getDefaultViewModelProviderFactory();
        }
        return new w0(fragment.getViewModelStore(), bVar);
    }

    @MainThread
    @NonNull
    @Deprecated
    public static w0 c(@NonNull FragmentActivity fragmentActivity) {
        return new w0(fragmentActivity);
    }

    @MainThread
    @NonNull
    @Deprecated
    public static w0 d(@NonNull FragmentActivity fragmentActivity, @Nullable w0.b bVar) {
        if (bVar == null) {
            bVar = fragmentActivity.getDefaultViewModelProviderFactory();
        }
        return new w0(fragmentActivity.getViewModelStore(), bVar);
    }
}
