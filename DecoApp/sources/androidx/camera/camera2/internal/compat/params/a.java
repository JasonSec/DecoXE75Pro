package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Objects;

@RequiresApi(21)
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final d f3039a;

    @RequiresApi(23)
    /* renamed from: androidx.camera.camera2.internal.compat.params.a$a  reason: collision with other inner class name */
    private static class C0031a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final InputConfiguration f3040a;

        C0031a(int i10, int i11, int i12) {
            this(new InputConfiguration(i10, i11, i12));
        }

        C0031a(@NonNull Object obj) {
            this.f3040a = (InputConfiguration) obj;
        }

        @Nullable
        public Object c() {
            return this.f3040a;
        }

        public boolean d() {
            return false;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            return Objects.equals(this.f3040a, ((d) obj).c());
        }

        public int getFormat() {
            return this.f3040a.getFormat();
        }

        public int getHeight() {
            return this.f3040a.getHeight();
        }

        public int getWidth() {
            return this.f3040a.getWidth();
        }

        public int hashCode() {
            return this.f3040a.hashCode();
        }

        @NonNull
        public String toString() {
            return this.f3040a.toString();
        }
    }

    @RequiresApi(31)
    private static final class b extends C0031a {
        b(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }

        b(@NonNull Object obj) {
            super(obj);
        }

        public boolean d() {
            return ((InputConfiguration) c()).isMultiResolution();
        }
    }

    @VisibleForTesting
    static final class c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final int f3041a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3042b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3043c;

        c(int i10, int i11, int i12) {
            this.f3041a = i10;
            this.f3042b = i11;
            this.f3043c = i12;
        }

        public Object c() {
            return null;
        }

        public boolean d() {
            return false;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.getWidth() == this.f3041a && cVar.getHeight() == this.f3042b && cVar.getFormat() == this.f3043c;
        }

        public int getFormat() {
            return this.f3043c;
        }

        public int getHeight() {
            return this.f3042b;
        }

        public int getWidth() {
            return this.f3041a;
        }

        public int hashCode() {
            int i10 = 31 ^ this.f3041a;
            int i11 = this.f3042b ^ ((i10 << 5) - i10);
            return this.f3043c ^ ((i11 << 5) - i11);
        }

        @SuppressLint({"DefaultLocale"})
        @NonNull
        public String toString() {
            return String.format("InputConfiguration(w:%d, h:%d, format:%d)", new Object[]{Integer.valueOf(this.f3041a), Integer.valueOf(this.f3042b), Integer.valueOf(this.f3043c)});
        }
    }

    private interface d {
        @Nullable
        Object c();

        boolean d();

        int getFormat();

        int getHeight();

        int getWidth();
    }

    public a(int i10, int i11, int i12) {
        this.f3039a = Build.VERSION.SDK_INT >= 31 ? new b(i10, i11, i12) : new C0031a(i10, i11, i12);
    }

    private a(@NonNull d dVar) {
        this.f3039a = dVar;
    }

    @Nullable
    public static a f(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new a(new b(obj)) : new a(new C0031a(obj));
    }

    public int a() {
        return this.f3039a.getFormat();
    }

    public int b() {
        return this.f3039a.getHeight();
    }

    public int c() {
        return this.f3039a.getWidth();
    }

    public boolean d() {
        return this.f3039a.d();
    }

    @Nullable
    public Object e() {
        return this.f3039a.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f3039a.equals(((a) obj).f3039a);
    }

    public int hashCode() {
        return this.f3039a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f3039a.toString();
    }
}
