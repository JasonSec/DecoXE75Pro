package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.IOException;

public abstract class b<T> implements d<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f18638d = "AssetPathFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final String f18639a;

    /* renamed from: b  reason: collision with root package name */
    private final AssetManager f18640b;

    /* renamed from: c  reason: collision with root package name */
    private T f18641c;

    public b(AssetManager assetManager, String str) {
        this.f18640b = assetManager;
        this.f18639a = str;
    }

    public void b() {
        T t10 = this.f18641c;
        if (t10 != null) {
            try {
                c(t10);
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void c(T t10) throws IOException;

    public void cancel() {
    }

    /* access modifiers changed from: protected */
    public abstract T d(AssetManager assetManager, String str) throws IOException;

    @NonNull
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public void f(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            T d10 = d(this.f18640b, this.f18639a);
            this.f18641c = d10;
            aVar.d(d10);
        } catch (IOException e10) {
            if (Log.isLoggable(f18638d, 3)) {
                Log.d(f18638d, "Failed to load data from asset manager", e10);
            }
            aVar.c(e10);
        }
    }
}
