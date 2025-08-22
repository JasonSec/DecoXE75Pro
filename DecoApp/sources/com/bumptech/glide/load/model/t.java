package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.InputStream;

public class t<Data> implements o<Integer, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f19226c = "ResourceLoader";

    /* renamed from: a  reason: collision with root package name */
    private final o<Uri, Data> f19227a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f19228b;

    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f19229a;

        public a(Resources resources) {
            this.f19229a = resources;
        }

        public void c() {
        }

        public o<Integer, AssetFileDescriptor> d(s sVar) {
            return new t(this.f19229a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    @Deprecated
    public static class b implements p<Integer, ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f19230a;

        public b(Resources resources) {
            this.f19230a = resources;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, ParcelFileDescriptor> d(s sVar) {
            return new t(this.f19230a, sVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements p<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f19231a;

        public c(Resources resources) {
            this.f19231a = resources;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, InputStream> d(s sVar) {
            return new t(this.f19231a, sVar.d(Uri.class, InputStream.class));
        }
    }

    public static class d implements p<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f19232a;

        public d(Resources resources) {
            this.f19232a = resources;
        }

        public void c() {
        }

        @NonNull
        public o<Integer, Uri> d(s sVar) {
            return new t(this.f19232a, x.c());
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f19228b = resources;
        this.f19227a = oVar;
    }

    @Nullable
    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f19228b.getResourcePackageName(num.intValue()) + i.c.f16177b + this.f19228b.getResourceTypeName(num.intValue()) + i.c.f16177b + this.f19228b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable(f19226c, 5)) {
                return null;
            }
            Log.w(f19226c, "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull Integer num, int i10, int i11, @NonNull f fVar) {
        Uri d10 = d(num);
        if (d10 == null) {
            return null;
        }
        return this.f19227a.b(d10, i10, i11, fVar);
    }

    /* renamed from: e */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
