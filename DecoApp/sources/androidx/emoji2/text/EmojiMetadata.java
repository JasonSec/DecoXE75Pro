package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.n;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(19)
@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class EmojiMetadata {

    /* renamed from: d  reason: collision with root package name */
    public static final int f11187d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f11188e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f11189f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final ThreadLocal<n> f11190g = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f11191a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final n f11192b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f11193c = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HasGlyph {
    }

    EmojiMetadata(@NonNull n nVar, @IntRange(from = 0) int i10) {
        this.f11192b = nVar;
        this.f11191a = i10;
    }

    private n h() {
        ThreadLocal<n> threadLocal = f11190g;
        n nVar = threadLocal.get();
        if (nVar == null) {
            nVar = new n();
            threadLocal.set(nVar);
        }
        this.f11192b.g().J(nVar, this.f11191a);
        return nVar;
    }

    public void a(@NonNull Canvas canvas, float f10, float f11, @NonNull Paint paint) {
        Typeface j10 = this.f11192b.j();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(j10);
        Canvas canvas2 = canvas;
        canvas2.drawText(this.f11192b.f(), this.f11191a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return h().F(i10);
    }

    public int c() {
        return h().I();
    }

    public short d() {
        return h().L();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int e() {
        return this.f11193c;
    }

    public short f() {
        return h().S();
    }

    public int g() {
        return h().T();
    }

    public short i() {
        return h().U();
    }

    @NonNull
    public Typeface j() {
        return this.f11192b.j();
    }

    public short k() {
        return h().X();
    }

    public boolean l() {
        return h().O();
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public void m() {
        this.f11193c = 0;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void n(boolean z10) {
        this.f11193c = z10 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(g()));
        sb2.append(", codepoints:");
        int c10 = c();
        for (int i10 = 0; i10 < c10; i10++) {
            sb2.append(Integer.toHexString(b(i10)));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return sb2.toString();
    }
}
