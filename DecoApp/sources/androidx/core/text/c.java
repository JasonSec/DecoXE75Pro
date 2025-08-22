package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@SuppressLint({"InlinedApi"})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9324a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9325b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9326c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9327d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f9328e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f9329f = 8;

    /* renamed from: g  reason: collision with root package name */
    public static final int f9330g = 16;

    /* renamed from: h  reason: collision with root package name */
    public static final int f9331h = 32;

    /* renamed from: i  reason: collision with root package name */
    public static final int f9332i = 256;

    /* renamed from: j  reason: collision with root package name */
    public static final int f9333j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f9334k = 63;

    @RequiresApi(24)
    static class a {
        private a() {
        }

        @DoNotInline
        static Spanned a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }

        @DoNotInline
        static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i10, imageGetter, tagHandler);
        }

        @DoNotInline
        static String c(Spanned spanned, int i10) {
            return Html.toHtml(spanned, i10);
        }
    }

    private c() {
    }

    @NonNull
    public static Spanned a(@NonNull String str, int i10) {
        return a.a(str, i10);
    }

    @NonNull
    public static Spanned b(@NonNull String str, int i10, @Nullable Html.ImageGetter imageGetter, @Nullable Html.TagHandler tagHandler) {
        return a.b(str, i10, imageGetter, tagHandler);
    }

    @NonNull
    public static String c(@NonNull Spanned spanned, int i10) {
        return a.c(spanned, i10);
    }
}
