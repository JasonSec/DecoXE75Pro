package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8601a;

    /* renamed from: b  reason: collision with root package name */
    private final Configuration f8602b;

    public x(boolean z10) {
        this.f8601a = z10;
        this.f8602b = null;
    }

    @RequiresApi(26)
    public x(boolean z10, @NonNull Configuration configuration) {
        this.f8601a = z10;
        this.f8602b = configuration;
    }

    @RequiresApi(26)
    @NonNull
    public Configuration a() {
        Configuration configuration = this.f8602b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("MultiWindowModeChangedInfo must be constructed with the constructor that takes a Configuration to call getNewConfig(). Are you running on an API 26 or higher device that makes this information available?");
    }

    public boolean b() {
        return this.f8601a;
    }
}
