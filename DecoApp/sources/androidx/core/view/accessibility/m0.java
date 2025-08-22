package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

public interface m0 {

    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        Bundle f9761a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public void a(@Nullable Bundle bundle) {
            this.f9761a = bundle;
        }
    }

    public static final class b extends a {
        public boolean b() {
            return this.f9761a.getBoolean(f0.R);
        }

        public int c() {
            return this.f9761a.getInt(f0.P);
        }
    }

    public static final class c extends a {
        @Nullable
        public String b() {
            return this.f9761a.getString(f0.Q);
        }
    }

    public static final class d extends a {
        public int b() {
            return this.f9761a.getInt(f0.Y);
        }

        public int c() {
            return this.f9761a.getInt(f0.Z);
        }
    }

    public static final class e extends a {
        public int b() {
            return this.f9761a.getInt(f0.W);
        }

        public int c() {
            return this.f9761a.getInt(f0.V);
        }
    }

    public static final class f extends a {
        public float b() {
            return this.f9761a.getFloat(f0.X);
        }
    }

    public static final class g extends a {
        public int b() {
            return this.f9761a.getInt(f0.T);
        }

        public int c() {
            return this.f9761a.getInt(f0.S);
        }
    }

    public static final class h extends a {
        @Nullable
        public CharSequence b() {
            return this.f9761a.getCharSequence(f0.U);
        }
    }

    boolean perform(@NonNull View view, @Nullable a aVar);
}
