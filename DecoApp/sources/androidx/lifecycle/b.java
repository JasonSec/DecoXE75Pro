package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;

public class b extends u0 {
    @SuppressLint({"StaticFieldLeak"})
    private Application mApplication;

    public b(@NonNull Application application) {
        this.mApplication = application;
    }

    @NonNull
    public <T extends Application> T getApplication() {
        return this.mApplication;
    }
}
