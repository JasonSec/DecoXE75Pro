package dagger.hilt.android.internal.modules;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ActivityContext;

@InstallIn({yk.a.class})
@Module
abstract class a {
    private a() {
    }

    @Reusable
    @Provides
    static FragmentActivity b(Activity activity) {
        try {
            return (FragmentActivity) activity;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Expected activity to be a FragmentActivity: " + activity, e10);
        }
    }

    /* access modifiers changed from: package-private */
    @Binds
    @ActivityContext
    public abstract Context a(Activity activity);
}
