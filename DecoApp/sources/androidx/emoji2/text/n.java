package androidx.emoji2.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.b0;
import androidx.core.util.r;
import androidx.emoji2.text.flatbuffer.o;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

@RequiresApi(19)
@AnyThread
public final class n {

    /* renamed from: e  reason: collision with root package name */
    private static final int f11380e = 1024;

    /* renamed from: f  reason: collision with root package name */
    private static final String f11381f = "EmojiCompat.MetadataRepo.create";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final o f11382a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final char[] f11383b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final a f11384c = new a(1024);
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f11385d;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f11386a;

        /* renamed from: b  reason: collision with root package name */
        private EmojiMetadata f11387b;

        private a() {
            this(1);
        }

        a(int i10) {
            this.f11386a = new SparseArray<>(i10);
        }

        /* access modifiers changed from: package-private */
        public a a(int i10) {
            SparseArray<a> sparseArray = this.f11386a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* access modifiers changed from: package-private */
        public final EmojiMetadata b() {
            return this.f11387b;
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull EmojiMetadata emojiMetadata, int i10, int i11) {
            a a10 = a(emojiMetadata.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f11386a.put(emojiMetadata.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(emojiMetadata, i10 + 1, i11);
            } else {
                a10.f11387b = emojiMetadata;
            }
        }
    }

    private n(@NonNull Typeface typeface, @NonNull o oVar) {
        this.f11385d = typeface;
        this.f11382a = oVar;
        this.f11383b = new char[(oVar.K() * 2)];
        a(oVar);
    }

    private void a(o oVar) {
        int K = oVar.K();
        for (int i10 = 0; i10 < K; i10++) {
            EmojiMetadata emojiMetadata = new EmojiMetadata(this, i10);
            Character.toChars(emojiMetadata.g(), this.f11383b, i10 * 2);
            k(emojiMetadata);
        }
    }

    @NonNull
    public static n b(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        try {
            b0.b(f11381f);
            return new n(Typeface.createFromAsset(assetManager, str), m.b(assetManager, str));
        } finally {
            b0.d();
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.TESTS})
    public static n c(@NonNull Typeface typeface) {
        try {
            b0.b(f11381f);
            return new n(typeface, new o());
        } finally {
            b0.d();
        }
    }

    @NonNull
    public static n d(@NonNull Typeface typeface, @NonNull InputStream inputStream) throws IOException {
        try {
            b0.b(f11381f);
            return new n(typeface, m.c(inputStream));
        } finally {
            b0.d();
        }
    }

    @NonNull
    public static n e(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        try {
            b0.b(f11381f);
            return new n(typeface, m.d(byteBuffer));
        } finally {
            b0.d();
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public char[] f() {
        return this.f11383b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o g() {
        return this.f11382a;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int h() {
        return this.f11382a.S();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public a i() {
        return this.f11384c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface j() {
        return this.f11385d;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void k(@NonNull EmojiMetadata emojiMetadata) {
        r.m(emojiMetadata, "emoji metadata cannot be null");
        r.b(emojiMetadata.c() > 0, "invalid metadata codepoint length");
        this.f11384c.c(emojiMetadata, 0, emojiMetadata.c() - 1);
    }
}
