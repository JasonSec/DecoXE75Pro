package androidx.camera.view.video;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.VideoCapture;
import androidx.camera.view.video.b;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.io.File;

@RequiresApi(21)
@AutoValue
@ExperimentalVideo
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private static final d f5368a = d.a().a();

    @AutoValue.Builder
    public static abstract class a {
        a() {
        }

        @NonNull
        public abstract e a();

        /* access modifiers changed from: package-private */
        public abstract a b(@Nullable ContentResolver contentResolver);

        /* access modifiers changed from: package-private */
        public abstract a c(@Nullable ContentValues contentValues);

        /* access modifiers changed from: package-private */
        public abstract a d(@Nullable File file);

        /* access modifiers changed from: package-private */
        public abstract a e(@Nullable ParcelFileDescriptor parcelFileDescriptor);

        @NonNull
        public abstract a f(@NonNull d dVar);

        /* access modifiers changed from: package-private */
        public abstract a g(@Nullable Uri uri);
    }

    e() {
    }

    @NonNull
    public static a a(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull ContentValues contentValues) {
        return new b.C0040b().f(f5368a).b(contentResolver).g(uri).c(contentValues);
    }

    @NonNull
    public static a b(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        r.b(Build.VERSION.SDK_INT >= 26, "Using a ParcelFileDescriptor to record a video is only supported for Android 8.0 or above.");
        return new b.C0040b().f(f5368a).e(parcelFileDescriptor);
    }

    @NonNull
    public static a c(@NonNull File file) {
        return new b.C0040b().f(f5368a).d(file);
    }

    private boolean j() {
        return f() != null;
    }

    private boolean k() {
        return g() != null;
    }

    private boolean l() {
        return (i() == null || d() == null || e() == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ContentResolver d();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ContentValues e();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract File f();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract ParcelFileDescriptor g();

    @NonNull
    public abstract d h();

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract Uri i();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public VideoCapture.h m() {
        VideoCapture.h.a aVar;
        if (j()) {
            aVar = new VideoCapture.h.a((File) r.l(f()));
        } else if (k()) {
            aVar = new VideoCapture.h.a(((ParcelFileDescriptor) r.l(g())).getFileDescriptor());
        } else {
            r.n(l());
            aVar = new VideoCapture.h.a((ContentResolver) r.l(d()), (Uri) r.l(i()), (ContentValues) r.l(e()));
        }
        VideoCapture.f fVar = new VideoCapture.f();
        fVar.f3850a = h().b();
        aVar.b(fVar);
        return aVar.a();
    }
}
