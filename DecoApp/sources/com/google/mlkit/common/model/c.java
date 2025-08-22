package com.google.mlkit.common.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;

public class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f26327a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f26328b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Uri f26329c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f26330d;

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private String f26331a = null;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f26332b = null;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Uri f26333c = null;

        /* renamed from: d  reason: collision with root package name */
        private boolean f26334d = false;

        @NonNull
        public c a() {
            String str = this.f26331a;
            boolean z10 = true;
            if (!((str != null && this.f26332b == null && this.f26333c == null) || ((str == null && this.f26332b != null && this.f26333c == null) || (str == null && this.f26332b == null && this.f26333c != null)))) {
                z10 = false;
            }
            Preconditions.checkArgument(z10, "Set one of filePath, assetFilePath and URI.");
            return new c(this.f26331a, this.f26332b, this.f26333c, this.f26334d, (i) null);
        }

        @NonNull
        public a b(@NonNull String str) {
            Preconditions.checkNotEmpty(str, "Model Source file path can not be empty");
            boolean z10 = false;
            if (this.f26332b == null && this.f26333c == null && !this.f26334d) {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.f26331a = str;
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            Preconditions.checkNotEmpty(str, "Manifest file path can not be empty");
            boolean z10 = false;
            if (this.f26332b == null && this.f26333c == null && (this.f26331a == null || this.f26334d)) {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.f26331a = str;
            this.f26334d = true;
            return this;
        }

        @NonNull
        public a d(@NonNull String str) {
            Preconditions.checkNotEmpty(str, "Model Source file path can not be empty");
            boolean z10 = false;
            if (this.f26331a == null && this.f26333c == null && !this.f26334d) {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.f26332b = str;
            return this;
        }

        @NonNull
        public a e(@NonNull String str) {
            Preconditions.checkNotEmpty(str, "Manifest file path can not be empty");
            boolean z10 = false;
            if (this.f26331a == null && this.f26333c == null && (this.f26332b == null || this.f26334d)) {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.f26332b = str;
            this.f26334d = true;
            return this;
        }

        @NonNull
        public a f(@NonNull Uri uri) {
            boolean z10 = false;
            if (this.f26331a == null && this.f26332b == null) {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.f26333c = uri;
            return this;
        }
    }

    /* synthetic */ c(String str, String str2, Uri uri, boolean z10, i iVar) {
        this.f26327a = str;
        this.f26328b = str2;
        this.f26329c = uri;
        this.f26330d = z10;
    }

    @KeepForSdk
    @Nullable
    public String a() {
        return this.f26327a;
    }

    @KeepForSdk
    @Nullable
    public String b() {
        return this.f26328b;
    }

    @KeepForSdk
    @Nullable
    public Uri c() {
        return this.f26329c;
    }

    @KeepForSdk
    public boolean d() {
        return this.f26330d;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equal(this.f26327a, cVar.f26327a) && Objects.equal(this.f26328b, cVar.f26328b) && Objects.equal(this.f26329c, cVar.f26329c) && this.f26330d == cVar.f26330d;
    }

    public int hashCode() {
        return Objects.hashCode(this.f26327a, this.f26328b, this.f26329c, Boolean.valueOf(this.f26330d));
    }

    @NonNull
    public String toString() {
        zzz zza = zzaa.zza(this);
        zza.zza("absoluteFilePath", this.f26327a);
        zza.zza("assetFilePath", this.f26328b);
        zza.zza("uri", this.f26329c);
        zza.zzb("isManifestFile", this.f26330d);
        return zza.toString();
    }
}
