package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.signature.e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RequiresApi(29)
public final class f<DataT> implements o<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19208a;

    /* renamed from: b  reason: collision with root package name */
    private final o<File, DataT> f19209b;

    /* renamed from: c  reason: collision with root package name */
    private final o<Uri, DataT> f19210c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<DataT> f19211d;

    private static abstract class a<DataT> implements p<Uri, DataT> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19212a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<DataT> f19213b;

        a(Context context, Class<DataT> cls) {
            this.f19212a = context;
            this.f19213b = cls;
        }

        public final void c() {
        }

        @NonNull
        public final o<Uri, DataT> d(@NonNull s sVar) {
            return new f(this.f19212a, sVar.d(File.class, this.f19213b), sVar.d(Uri.class, this.f19213b), this.f19213b);
        }
    }

    @RequiresApi(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    @RequiresApi(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* renamed from: k  reason: collision with root package name */
        private static final String[] f19214k = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f19215a;

        /* renamed from: b  reason: collision with root package name */
        private final o<File, DataT> f19216b;

        /* renamed from: c  reason: collision with root package name */
        private final o<Uri, DataT> f19217c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f19218d;

        /* renamed from: e  reason: collision with root package name */
        private final int f19219e;

        /* renamed from: f  reason: collision with root package name */
        private final int f19220f;

        /* renamed from: g  reason: collision with root package name */
        private final com.bumptech.glide.load.f f19221g;

        /* renamed from: h  reason: collision with root package name */
        private final Class<DataT> f19222h;

        /* renamed from: i  reason: collision with root package name */
        private volatile boolean f19223i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f19224j;

        d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i10, int i11, com.bumptech.glide.load.f fVar, Class<DataT> cls) {
            this.f19215a = context.getApplicationContext();
            this.f19216b = oVar;
            this.f19217c = oVar2;
            this.f19218d = uri;
            this.f19219e = i10;
            this.f19220f = i11;
            this.f19221g = fVar;
            this.f19222h = cls;
        }

        @Nullable
        private o.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f19216b.b(h(this.f19218d), this.f19219e, this.f19220f, this.f19221g);
            }
            return this.f19217c.b(g() ? MediaStore.setRequireOriginal(this.f19218d) : this.f19218d, this.f19219e, this.f19220f, this.f19221g);
        }

        @Nullable
        private com.bumptech.glide.load.data.d<DataT> d() throws FileNotFoundException {
            o.a c10 = c();
            if (c10 != null) {
                return c10.f19176c;
            }
            return null;
        }

        private boolean g() {
            return this.f19215a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        private File h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                cursor = this.f19215a.getContentResolver().query(uri, f19214k, (String) null, (String[]) null, (String) null);
                if (cursor == null || !cursor.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursor.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }

        @NonNull
        public Class<DataT> a() {
            return this.f19222h;
        }

        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f19224j;
            if (dVar != null) {
                dVar.b();
            }
        }

        public void cancel() {
            this.f19223i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f19224j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @NonNull
        public DataSource e() {
            return DataSource.LOCAL;
        }

        public void f(@NonNull Priority priority, @NonNull d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> d10 = d();
                if (d10 == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f19218d));
                    return;
                }
                this.f19224j = d10;
                if (this.f19223i) {
                    cancel();
                } else {
                    d10.f(priority, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    f(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f19208a = context.getApplicationContext();
        this.f19209b = oVar;
        this.f19210c = oVar2;
        this.f19211d = cls;
    }

    /* renamed from: c */
    public o.a<DataT> b(@NonNull Uri uri, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) {
        return new o.a<>(new e(uri), new d(this.f19208a, this.f19209b, this.f19210c, uri, i10, i11, fVar, this.f19211d));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.data.mediastore.b.b(uri);
    }
}
