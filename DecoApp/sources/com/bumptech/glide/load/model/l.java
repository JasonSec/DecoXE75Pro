package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.signature.e;
import java.io.File;
import java.io.FileNotFoundException;

public final class l implements o<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19162a;

    public static final class a implements p<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19163a;

        public a(Context context) {
            this.f19163a = context;
        }

        public void c() {
        }

        @NonNull
        public o<Uri, File> d(s sVar) {
            return new l(this.f19163a);
        }
    }

    private static class b implements d<File> {

        /* renamed from: c  reason: collision with root package name */
        private static final String[] f19164c = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f19165a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f19166b;

        b(Context context, Uri uri) {
            this.f19165a = context;
            this.f19166b = uri;
        }

        @NonNull
        public Class<File> a() {
            return File.class;
        }

        public void b() {
        }

        public void cancel() {
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super File> aVar) {
            Cursor query = this.f19165a.getContentResolver().query(this.f19166b, f19164c, (String) null, (String[]) null, (String) null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f19166b));
                return;
            }
            aVar.d(new File(str));
        }
    }

    public l(Context context) {
        this.f19162a = context;
    }

    /* renamed from: c */
    public o.a<File> b(@NonNull Uri uri, int i10, int i11, @NonNull f fVar) {
        return new o.a<>(new e(uri), new b(this.f19162a, uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return com.bumptech.glide.load.data.mediastore.b.b(uri);
    }
}
