package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.os.b0;
import androidx.core.util.m;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class w implements Spannable {

    /* renamed from: e  reason: collision with root package name */
    private static final char f9387e = '\n';

    /* renamed from: f  reason: collision with root package name */
    private static final Object f9388f = new Object();
    @GuardedBy("sLock")
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private static Executor f9389g;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Spannable f9390a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f9391b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final int[] f9392c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final PrecomputedText f9393d;

    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f9394a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f9395b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9396c;

        /* renamed from: d  reason: collision with root package name */
        private final int f9397d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f9398e;

        /* renamed from: androidx.core.text.w$a$a  reason: collision with other inner class name */
        public static class C0074a {
            @NonNull

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f9399a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f9400b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            /* renamed from: c  reason: collision with root package name */
            private int f9401c = 1;

            /* renamed from: d  reason: collision with root package name */
            private int f9402d = 1;

            public C0074a(@NonNull TextPaint textPaint) {
                this.f9399a = textPaint;
            }

            @NonNull
            public a a() {
                return new a(this.f9399a, this.f9400b, this.f9401c, this.f9402d);
            }

            @RequiresApi(23)
            public C0074a b(int i10) {
                this.f9401c = i10;
                return this;
            }

            @RequiresApi(23)
            public C0074a c(int i10) {
                this.f9402d = i10;
                return this;
            }

            @RequiresApi(18)
            public C0074a d(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f9400b = textDirectionHeuristic;
                return this;
            }
        }

        @RequiresApi(28)
        public a(@NonNull PrecomputedText.Params params) {
            this.f9394a = params.getTextPaint();
            this.f9395b = params.getTextDirection();
            this.f9396c = params.getBreakStrategy();
            this.f9397d = params.getHyphenationFrequency();
            this.f9398e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        a(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            this.f9398e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build() : null;
            this.f9394a = textPaint;
            this.f9395b = textDirectionHeuristic;
            this.f9396c = i10;
            this.f9397d = i11;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public boolean a(@NonNull a aVar) {
            if (this.f9396c == aVar.b() && this.f9397d == aVar.c() && this.f9394a.getTextSize() == aVar.e().getTextSize() && this.f9394a.getTextScaleX() == aVar.e().getTextScaleX() && this.f9394a.getTextSkewX() == aVar.e().getTextSkewX() && this.f9394a.getLetterSpacing() == aVar.e().getLetterSpacing() && TextUtils.equals(this.f9394a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) && this.f9394a.getFlags() == aVar.e().getFlags() && this.f9394a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return this.f9394a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f9394a.getTypeface().equals(aVar.e().getTypeface());
            }
            return false;
        }

        @RequiresApi(23)
        public int b() {
            return this.f9396c;
        }

        @RequiresApi(23)
        public int c() {
            return this.f9397d;
        }

        @RequiresApi(18)
        @Nullable
        public TextDirectionHeuristic d() {
            return this.f9395b;
        }

        @NonNull
        public TextPaint e() {
            return this.f9394a;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f9395b == aVar.d();
        }

        public int hashCode() {
            return m.b(Float.valueOf(this.f9394a.getTextSize()), Float.valueOf(this.f9394a.getTextScaleX()), Float.valueOf(this.f9394a.getTextSkewX()), Float.valueOf(this.f9394a.getLetterSpacing()), Integer.valueOf(this.f9394a.getFlags()), this.f9394a.getTextLocales(), this.f9394a.getTypeface(), Boolean.valueOf(this.f9394a.isElegantTextHeight()), this.f9395b, Integer.valueOf(this.f9396c), Integer.valueOf(this.f9397d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f9394a.getTextSize());
            sb2.append(", textScaleX=" + this.f9394a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f9394a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f9394a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f9394a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f9394a.getTextLocales());
            sb2.append(", typeface=" + this.f9394a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f9394a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f9395b);
            sb2.append(", breakStrategy=" + this.f9396c);
            sb2.append(", hyphenationFrequency=" + this.f9397d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    private static class b extends FutureTask<w> {

        private static class a implements Callable<w> {

            /* renamed from: a  reason: collision with root package name */
            private a f9403a;

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f9404b;

            a(@NonNull a aVar, @NonNull CharSequence charSequence) {
                this.f9403a = aVar;
                this.f9404b = charSequence;
            }

            /* renamed from: a */
            public w call() throws Exception {
                return w.a(this.f9404b, this.f9403a);
            }
        }

        b(@NonNull a aVar, @NonNull CharSequence charSequence) {
            super(new a(aVar, charSequence));
        }
    }

    @RequiresApi(28)
    private w(@NonNull PrecomputedText precomputedText, @NonNull a aVar) {
        this.f9390a = precomputedText;
        this.f9391b = aVar;
        this.f9392c = null;
        this.f9393d = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    private w(@NonNull CharSequence charSequence, @NonNull a aVar, @NonNull int[] iArr) {
        this.f9390a = new SpannableString(charSequence);
        this.f9391b = aVar;
        this.f9392c = iArr;
        this.f9393d = null;
    }

    @SuppressLint({"WrongConstant"})
    public static w a(@NonNull CharSequence charSequence, @NonNull a aVar) {
        PrecomputedText.Params params;
        r.l(charSequence);
        r.l(aVar);
        try {
            b0.b("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params = aVar.f9398e) != null) {
                return new w(PrecomputedText.create(charSequence, params), aVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i10 = 0;
            while (i10 < length) {
                int indexOf = TextUtils.indexOf(charSequence, 10, i10, length);
                i10 = indexOf < 0 ? length : indexOf + 1;
                arrayList.add(Integer.valueOf(i10));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.e(), Integer.MAX_VALUE).setBreakStrategy(aVar.b()).setHyphenationFrequency(aVar.c()).setTextDirection(aVar.d()).build();
            w wVar = new w(charSequence, aVar, iArr);
            b0.d();
            return wVar;
        } finally {
            b0.d();
        }
    }

    @UiThread
    public static Future<w> g(@NonNull CharSequence charSequence, @NonNull a aVar, @Nullable Executor executor) {
        b bVar = new b(aVar, charSequence);
        if (executor == null) {
            synchronized (f9388f) {
                if (f9389g == null) {
                    f9389g = Executors.newFixedThreadPool(1);
                }
                executor = f9389g;
            }
        }
        executor.execute(bVar);
        return bVar;
    }

    @IntRange(from = 0)
    public int b() {
        return Build.VERSION.SDK_INT >= 29 ? this.f9393d.getParagraphCount() : this.f9392c.length;
    }

    @IntRange(from = 0)
    public int c(@IntRange(from = 0) int i10) {
        r.g(i10, 0, b(), "paraIndex");
        return Build.VERSION.SDK_INT >= 29 ? this.f9393d.getParagraphEnd(i10) : this.f9392c[i10];
    }

    public char charAt(int i10) {
        return this.f9390a.charAt(i10);
    }

    @IntRange(from = 0)
    public int d(@IntRange(from = 0) int i10) {
        r.g(i10, 0, b(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f9393d.getParagraphStart(i10);
        }
        if (i10 == 0) {
            return 0;
        }
        return this.f9392c[i10 - 1];
    }

    @NonNull
    public a e() {
        return this.f9391b;
    }

    @RequiresApi(28)
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PrecomputedText f() {
        Spannable spannable = this.f9390a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    public int getSpanEnd(Object obj) {
        return this.f9390a.getSpanEnd(obj);
    }

    public int getSpanFlags(Object obj) {
        return this.f9390a.getSpanFlags(obj);
    }

    public int getSpanStart(Object obj) {
        return this.f9390a.getSpanStart(obj);
    }

    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? this.f9393d.getSpans(i10, i11, cls) : this.f9390a.getSpans(i10, i11, cls);
    }

    public int length() {
        return this.f9390a.length();
    }

    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f9390a.nextSpanTransition(i10, i11, cls);
    }

    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f9393d.removeSpan(obj);
        } else {
            this.f9390a.removeSpan(obj);
        }
    }

    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f9393d.setSpan(obj, i10, i11, i12);
        } else {
            this.f9390a.setSpan(obj, i10, i11, i12);
        }
    }

    public CharSequence subSequence(int i10, int i11) {
        return this.f9390a.subSequence(i10, i11);
    }

    @NonNull
    public String toString() {
        return this.f9390a.toString();
    }
}
