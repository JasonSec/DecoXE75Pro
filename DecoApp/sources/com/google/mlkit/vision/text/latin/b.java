package com.google.mlkit.vision.text.latin;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.text.latin.ModuleDescriptor;
import com.google.mlkit.common.sdkinternal.n;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import com.google.mlkit.vision.text.internal.c;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public class b implements TextRecognizerOptionsInterface {
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public static final b f26791j = new a().a();
    @VisibleForTesting

    /* renamed from: h  reason: collision with root package name */
    final AtomicReference f26792h = new AtomicReference();
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final Executor f26793i;

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Executor f26794a;

        @NonNull
        public b a() {
            return new b(this.f26794a, (c) null);
        }

        @NonNull
        public a b(@NonNull Executor executor) {
            this.f26794a = executor;
            return this;
        }
    }

    /* synthetic */ b(Executor executor, c cVar) {
        this.f26793i = executor;
    }

    @Nullable
    public final Executor a() {
        return this.f26793i;
    }

    @NonNull
    public final String b() {
        return true != d() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    @NonNull
    public final String c() {
        return "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";
    }

    public final boolean d() {
        return c.a(this.f26792h, ModuleDescriptor.MODULE_ID);
    }

    public final int e() {
        return d() ? 24317 : 24306;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return Objects.equal(this.f26793i, ((b) obj).f26793i);
    }

    @NonNull
    public final String f() {
        return true != d() ? n.f26469g : ModuleDescriptor.MODULE_ID;
    }

    @NonNull
    public final String g() {
        return "en";
    }

    @TextRecognizerOptionsInterface.LanguageOption
    public final int h() {
        return 1;
    }

    public int hashCode() {
        return Objects.hashCode(this.f26793i);
    }

    @NonNull
    public final String i() {
        return "optional-module-text-latin";
    }
}
