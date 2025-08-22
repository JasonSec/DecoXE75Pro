package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.x1;
import androidx.emoji2.text.EmojiCompat;

@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY})
class e implements EmojiCompat.d {

    /* renamed from: b  reason: collision with root package name */
    private static final int f11201b = 10;

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadLocal<StringBuilder> f11202c = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final TextPaint f11203a;

    e() {
        TextPaint textPaint = new TextPaint();
        this.f11203a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal<StringBuilder> threadLocal = f11202c;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    public boolean a(@NonNull CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder b10 = b();
        b10.setLength(0);
        while (i10 < i11) {
            b10.append(charSequence.charAt(i10));
            i10++;
        }
        return x1.a(this.f11203a, b10.toString());
    }
}
