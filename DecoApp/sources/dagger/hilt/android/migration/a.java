package dagger.hilt.android.migration;

import android.app.Application;
import androidx.annotation.NonNull;
import dl.d;

public final class a {
    private a() {
    }

    public static void a(@NonNull Application application) {
        d.b(application);
        d.a(application instanceof bl.a, "'%s' is not a custom inject application. Check that you have annotated the application with both @HiltAndroidApp and @CustomInject.", application.getClass());
        ((bl.a) application).a();
    }
}
