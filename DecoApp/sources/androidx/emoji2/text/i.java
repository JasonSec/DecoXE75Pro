package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

@RequiresApi(19)
public abstract class i extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private final Paint.FontMetricsInt f11345a = new Paint.FontMetricsInt();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final EmojiMetadata f11346b;

    /* renamed from: c  reason: collision with root package name */
    private short f11347c = -1;

    /* renamed from: d  reason: collision with root package name */
    private short f11348d = -1;

    /* renamed from: e  reason: collision with root package name */
    private float f11349e = 1.0f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    i(@NonNull EmojiMetadata emojiMetadata) {
        r.m(emojiMetadata, "metadata cannot be null");
        this.f11346b = emojiMetadata;
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public final int a() {
        return this.f11348d;
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public final int b() {
        return c().g();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final EmojiMetadata c() {
        return this.f11346b;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final float d() {
        return this.f11349e;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final int e() {
        return this.f11347c;
    }

    public int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f11345a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f11345a;
        this.f11349e = (((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f) / ((float) this.f11346b.f());
        this.f11348d = (short) ((int) (((float) this.f11346b.f()) * this.f11349e));
        short k10 = (short) ((int) (((float) this.f11346b.k()) * this.f11349e));
        this.f11347c = k10;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f11345a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return k10;
    }
}
