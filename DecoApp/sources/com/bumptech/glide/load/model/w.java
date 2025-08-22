package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.o;
import java.io.File;
import java.io.InputStream;

public class w<Data> implements o<String, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final o<Uri, Data> f19241a;

    public static final class a implements p<String, AssetFileDescriptor> {
        public void c() {
        }

        public o<String, AssetFileDescriptor> d(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements p<String, ParcelFileDescriptor> {
        public void c() {
        }

        @NonNull
        public o<String, ParcelFileDescriptor> d(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements p<String, InputStream> {
        public void c() {
        }

        @NonNull
        public o<String, InputStream> d(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, InputStream.class));
        }
    }

    public w(o<Uri, Data> oVar) {
        this.f19241a = oVar;
    }

    @Nullable
    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                return parse;
            }
        }
        return f(str);
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    /* renamed from: c */
    public o.a<Data> b(@NonNull String str, int i10, int i11, @NonNull f fVar) {
        Uri e10 = e(str);
        if (e10 == null || !this.f19241a.a(e10)) {
            return null;
        }
        return this.f19241a.b(e10, i10, i11, fVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull String str) {
        return true;
    }
}
