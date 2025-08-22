package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.resource.drawable.g;
import com.bumptech.glide.load.resource.drawable.k;
import java.io.IOException;
import java.io.InputStream;

public final class f<DataT> implements o<Integer, DataT> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f19127a;

    /* renamed from: b  reason: collision with root package name */
    private final e<DataT> f19128b;

    private static final class a implements p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19129a;

        a(Context context) {
            this.f19129a = context;
        }

        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, AssetFileDescriptor> d(@NonNull s sVar) {
            return new f(this.f19129a, this);
        }

        /* renamed from: e */
        public void close(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        /* renamed from: f */
        public AssetFileDescriptor b(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }
    }

    private static final class b implements p<Integer, Drawable>, e<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19130a;

        b(Context context) {
            this.f19130a = context;
        }

        public Class<Drawable> a() {
            return Drawable.class;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, Drawable> d(@NonNull s sVar) {
            return new f(this.f19130a, this);
        }

        /* renamed from: e */
        public void close(Drawable drawable) throws IOException {
        }

        /* renamed from: f */
        public Drawable b(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return g.a(this.f19130a, i10, theme);
        }
    }

    private static final class c implements p<Integer, InputStream>, e<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f19131a;

        c(Context context) {
            this.f19131a = context;
        }

        public Class<InputStream> a() {
            return InputStream.class;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, InputStream> d(@NonNull s sVar) {
            return new f(this.f19131a, this);
        }

        /* renamed from: e */
        public void close(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        /* renamed from: f */
        public InputStream b(@Nullable Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }
    }

    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Resources.Theme f19132a;

        /* renamed from: b  reason: collision with root package name */
        private final Resources f19133b;

        /* renamed from: c  reason: collision with root package name */
        private final e<DataT> f19134c;

        /* renamed from: d  reason: collision with root package name */
        private final int f19135d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private DataT f19136e;

        d(@Nullable Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f19132a = theme;
            this.f19133b = resources;
            this.f19134c = eVar;
            this.f19135d = i10;
        }

        @NonNull
        public Class<DataT> a() {
            return this.f19134c.a();
        }

        public void b() {
            DataT datat = this.f19136e;
            if (datat != null) {
                try {
                    this.f19134c.close(datat);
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

        public void f(@NonNull Priority priority, @NonNull d.a<? super DataT> aVar) {
            try {
                DataT b10 = this.f19134c.b(this.f19132a, this.f19133b, this.f19135d);
                this.f19136e = b10;
                aVar.d(b10);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    private interface e<DataT> {
        Class<DataT> a();

        DataT b(@Nullable Resources.Theme theme, Resources resources, int i10);

        void close(DataT datat) throws IOException;
    }

    f(Context context, e<DataT> eVar) {
        this.f19127a = context.getApplicationContext();
        this.f19128b = eVar;
    }

    public static p<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static p<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static p<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    /* renamed from: d */
    public o.a<DataT> b(@NonNull Integer num, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) {
        Resources.Theme theme = (Resources.Theme) fVar.c(k.f19440b);
        return new o.a<>(new com.bumptech.glide.signature.e(num), new d(theme, theme != null ? theme.getResources() : this.f19127a.getResources(), this.f19128b, num.intValue()));
    }

    /* renamed from: f */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
