package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.FileNotFoundException;
import java.io.IOException;

public abstract class l<T> implements d<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f18669d = "LocalUriFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f18670a;

    /* renamed from: b  reason: collision with root package name */
    private final ContentResolver f18671b;

    /* renamed from: c  reason: collision with root package name */
    private T f18672c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f18671b = contentResolver;
        this.f18670a = uri;
    }

    public void b() {
        T t10 = this.f18672c;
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
    public abstract T d(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @NonNull
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public final void f(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            T d10 = d(this.f18670a, this.f18671b);
            this.f18672c = d10;
            aVar.d(d10);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable(f18669d, 3)) {
                Log.d(f18669d, "Failed to open Uri", e10);
            }
            aVar.c(e10);
        }
    }
}
