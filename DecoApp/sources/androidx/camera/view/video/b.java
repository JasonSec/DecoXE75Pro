package androidx.camera.view.video;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.video.e;
import java.io.File;

final class b extends e {

    /* renamed from: b  reason: collision with root package name */
    private final File f5355b;

    /* renamed from: c  reason: collision with root package name */
    private final ParcelFileDescriptor f5356c;

    /* renamed from: d  reason: collision with root package name */
    private final ContentResolver f5357d;

    /* renamed from: e  reason: collision with root package name */
    private final Uri f5358e;

    /* renamed from: f  reason: collision with root package name */
    private final ContentValues f5359f;

    /* renamed from: g  reason: collision with root package name */
    private final d f5360g;

    /* renamed from: androidx.camera.view.video.b$b  reason: collision with other inner class name */
    static final class C0040b extends e.a {

        /* renamed from: a  reason: collision with root package name */
        private File f5361a;

        /* renamed from: b  reason: collision with root package name */
        private ParcelFileDescriptor f5362b;

        /* renamed from: c  reason: collision with root package name */
        private ContentResolver f5363c;

        /* renamed from: d  reason: collision with root package name */
        private Uri f5364d;

        /* renamed from: e  reason: collision with root package name */
        private ContentValues f5365e;

        /* renamed from: f  reason: collision with root package name */
        private d f5366f;

        C0040b() {
        }

        public e a() {
            String str = "";
            if (this.f5366f == null) {
                str = str + " metadata";
            }
            if (str.isEmpty()) {
                return new b(this.f5361a, this.f5362b, this.f5363c, this.f5364d, this.f5365e, this.f5366f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public e.a b(@Nullable ContentResolver contentResolver) {
            this.f5363c = contentResolver;
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a c(@Nullable ContentValues contentValues) {
            this.f5365e = contentValues;
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a d(@Nullable File file) {
            this.f5361a = file;
            return this;
        }

        /* access modifiers changed from: package-private */
        public e.a e(@Nullable ParcelFileDescriptor parcelFileDescriptor) {
            this.f5362b = parcelFileDescriptor;
            return this;
        }

        public e.a f(d dVar) {
            if (dVar != null) {
                this.f5366f = dVar;
                return this;
            }
            throw new NullPointerException("Null metadata");
        }

        /* access modifiers changed from: package-private */
        public e.a g(@Nullable Uri uri) {
            this.f5364d = uri;
            return this;
        }
    }

    private b(@Nullable File file, @Nullable ParcelFileDescriptor parcelFileDescriptor, @Nullable ContentResolver contentResolver, @Nullable Uri uri, @Nullable ContentValues contentValues, d dVar) {
        this.f5355b = file;
        this.f5356c = parcelFileDescriptor;
        this.f5357d = contentResolver;
        this.f5358e = uri;
        this.f5359f = contentValues;
        this.f5360g = dVar;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ContentResolver d() {
        return this.f5357d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ContentValues e() {
        return this.f5359f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        File file = this.f5355b;
        if (file != null ? file.equals(eVar.f()) : eVar.f() == null) {
            ParcelFileDescriptor parcelFileDescriptor = this.f5356c;
            if (parcelFileDescriptor != null ? parcelFileDescriptor.equals(eVar.g()) : eVar.g() == null) {
                ContentResolver contentResolver = this.f5357d;
                if (contentResolver != null ? contentResolver.equals(eVar.d()) : eVar.d() == null) {
                    Uri uri = this.f5358e;
                    if (uri != null ? uri.equals(eVar.i()) : eVar.i() == null) {
                        ContentValues contentValues = this.f5359f;
                        if (contentValues != null ? contentValues.equals(eVar.e()) : eVar.e() == null) {
                            if (this.f5360g.equals(eVar.h())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public File f() {
        return this.f5355b;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ParcelFileDescriptor g() {
        return this.f5356c;
    }

    @NonNull
    public d h() {
        return this.f5360g;
    }

    public int hashCode() {
        File file = this.f5355b;
        int i10 = 0;
        int hashCode = ((file == null ? 0 : file.hashCode()) ^ 1000003) * 1000003;
        ParcelFileDescriptor parcelFileDescriptor = this.f5356c;
        int hashCode2 = (hashCode ^ (parcelFileDescriptor == null ? 0 : parcelFileDescriptor.hashCode())) * 1000003;
        ContentResolver contentResolver = this.f5357d;
        int hashCode3 = (hashCode2 ^ (contentResolver == null ? 0 : contentResolver.hashCode())) * 1000003;
        Uri uri = this.f5358e;
        int hashCode4 = (hashCode3 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        ContentValues contentValues = this.f5359f;
        if (contentValues != null) {
            i10 = contentValues.hashCode();
        }
        return ((hashCode4 ^ i10) * 1000003) ^ this.f5360g.hashCode();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Uri i() {
        return this.f5358e;
    }

    public String toString() {
        return "OutputFileOptions{file=" + this.f5355b + ", fileDescriptor=" + this.f5356c + ", contentResolver=" + this.f5357d + ", saveCollection=" + this.f5358e + ", contentValues=" + this.f5359f + ", metadata=" + this.f5360g + "}";
    }
}
