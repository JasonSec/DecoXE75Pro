package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

@KeepForSdk
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final URL f26455a;

    @KeepForSdk
    public l(@NonNull String str) throws MalformedURLException {
        this.f26455a = new URL(str);
    }

    @NonNull
    @KeepForSdk
    public URLConnection a() throws IOException {
        return this.f26455a.openConnection();
    }
}
