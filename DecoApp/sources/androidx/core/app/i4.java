package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class i4 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8498a;

    /* renamed from: b  reason: collision with root package name */
    private final Configuration f8499b;

    public i4(boolean z10) {
        this.f8498a = z10;
        this.f8499b = null;
    }

    @RequiresApi(26)
    public i4(boolean z10, @NonNull Configuration configuration) {
        this.f8498a = z10;
        this.f8499b = configuration;
    }

    @RequiresApi(26)
    @NonNull
    public Configuration a() {
        Configuration configuration = this.f8499b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to call getNewConfig(). Are you running on an API 26 or higher device that makes this information available?");
    }

    public boolean b() {
        return this.f8498a;
    }
}
