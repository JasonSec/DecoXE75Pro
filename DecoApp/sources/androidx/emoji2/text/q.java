package androidx.emoji2.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.text.w;
import java.util.stream.IntStream;

class q implements Spannable {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11393a = false;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private Spannable f11394b;

    @RequiresApi(24)
    private static class a {
        private a() {
        }

        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        public boolean a(CharSequence charSequence) {
            return charSequence instanceof w;
        }
    }

    @RequiresApi(28)
    static class c extends b {
        c() {
        }

        /* access modifiers changed from: package-private */
        public boolean a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof w);
        }
    }

    q(@NonNull Spannable spannable) {
        this.f11394b = spannable;
    }

    q(@NonNull Spanned spanned) {
        this.f11394b = new SpannableString(spanned);
    }

    q(@NonNull CharSequence charSequence) {
        this.f11394b = new SpannableString(charSequence);
    }

    private void a() {
        Spannable spannable = this.f11394b;
        if (!this.f11393a && c().a(spannable)) {
            this.f11394b = new SpannableString(spannable);
        }
        this.f11393a = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* access modifiers changed from: package-private */
    public Spannable b() {
        return this.f11394b;
    }

    public char charAt(int i10) {
        return this.f11394b.charAt(i10);
    }

    @RequiresApi(api = 24)
    @NonNull
    public IntStream chars() {
        return a.a(this.f11394b);
    }

    @RequiresApi(api = 24)
    @NonNull
    public IntStream codePoints() {
        return a.b(this.f11394b);
    }

    public int getSpanEnd(Object obj) {
        return this.f11394b.getSpanEnd(obj);
    }

    public int getSpanFlags(Object obj) {
        return this.f11394b.getSpanFlags(obj);
    }

    public int getSpanStart(Object obj) {
        return this.f11394b.getSpanStart(obj);
    }

    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return this.f11394b.getSpans(i10, i11, cls);
    }

    public int length() {
        return this.f11394b.length();
    }

    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f11394b.nextSpanTransition(i10, i11, cls);
    }

    public void removeSpan(Object obj) {
        a();
        this.f11394b.removeSpan(obj);
    }

    public void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f11394b.setSpan(obj, i10, i11, i12);
    }

    @NonNull
    public CharSequence subSequence(int i10, int i11) {
        return this.f11394b.subSequence(i10, i11);
    }

    @NonNull
    public String toString() {
        return this.f11394b.toString();
    }
}
