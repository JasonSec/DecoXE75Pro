package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class c implements d<InputStream> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f18675d = "MediaStoreThumbFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f18676a;

    /* renamed from: b  reason: collision with root package name */
    private final e f18677b;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f18678c;

    static class a implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f18679b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f18680c = "kind = 1 AND image_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f18681a;

        a(ContentResolver contentResolver) {
            this.f18681a = contentResolver;
        }

        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f18681a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f18679b, f18680c, new String[]{lastPathSegment}, (String) null);
        }
    }

    static class b implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f18682b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f18683c = "kind = 1 AND video_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f18684a;

        b(ContentResolver contentResolver) {
            this.f18684a = contentResolver;
        }

        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f18684a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f18682b, f18683c, new String[]{lastPathSegment}, (String) null);
        }
    }

    @VisibleForTesting
    c(Uri uri, e eVar) {
        this.f18676a = uri;
        this.f18677b = eVar;
    }

    private static c c(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.c.e(context).n().g(), dVar, com.bumptech.glide.c.e(context).g(), context.getContentResolver()));
    }

    public static c d(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws FileNotFoundException {
        InputStream d10 = this.f18677b.d(this.f18676a);
        int a10 = d10 != null ? this.f18677b.a(this.f18676a) : -1;
        return a10 != -1 ? new g(d10, a10) : d10;
    }

    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        InputStream inputStream = this.f18678c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public void cancel() {
    }

    @NonNull
    public DataSource e() {
        return DataSource.LOCAL;
    }

    public void f(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        try {
            InputStream h10 = h();
            this.f18678c = h10;
            aVar.d(h10);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable(f18675d, 3)) {
                Log.d(f18675d, "Failed to find thumbnail file", e10);
            }
            aVar.c(e10);
        }
    }
}
