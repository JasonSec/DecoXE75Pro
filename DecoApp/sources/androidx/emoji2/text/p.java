package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class p extends i {
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private static Paint f11392f;

    public p(@NonNull EmojiMetadata emojiMetadata) {
        super(emojiMetadata);
    }

    @NonNull
    private static Paint f() {
        if (f11392f == null) {
            TextPaint textPaint = new TextPaint();
            f11392f = textPaint;
            textPaint.setColor(EmojiCompat.b().e());
            f11392f.setStyle(Paint.Style.FILL);
        }
        return f11392f;
    }

    public void draw(@NonNull Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        if (EmojiCompat.b().o()) {
            canvas.drawRect(f10, (float) i12, f10 + ((float) e()), (float) i14, f());
        }
        c().a(canvas, f10, (float) i13, paint);
    }
}
