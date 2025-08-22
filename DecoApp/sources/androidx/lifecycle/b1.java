package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

@Deprecated
public class b1 {
    private b1() {
    }

    @MainThread
    @NonNull
    @Deprecated
    public static z0 a(@NonNull Fragment fragment) {
        return fragment.getViewModelStore();
    }

    @MainThread
    @NonNull
    @Deprecated
    public static z0 b(@NonNull FragmentActivity fragmentActivity) {
        return fragmentActivity.getViewModelStore();
    }
}
