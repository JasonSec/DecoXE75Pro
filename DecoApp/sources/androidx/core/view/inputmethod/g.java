package androidx.core.view.inputmethod;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.r;
import fr.bmartel.protocol.http.utils.c;

@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9883a = 16777216;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9884b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f9885c = new String[0];

    /* renamed from: d  reason: collision with root package name */
    private static final String f9886d = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: e  reason: collision with root package name */
    private static final String f9887e = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";

    /* renamed from: f  reason: collision with root package name */
    private static final String f9888f = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT";

    /* renamed from: g  reason: collision with root package name */
    private static final String f9889g = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD";

    /* renamed from: h  reason: collision with root package name */
    private static final String f9890h = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END";
    @VisibleForTesting

    /* renamed from: i  reason: collision with root package name */
    static final int f9891i = 2048;
    @VisibleForTesting

    /* renamed from: j  reason: collision with root package name */
    static final int f9892j = 1024;

    @RequiresApi(30)
    private static class a {
        private a() {
        }

        static CharSequence a(@NonNull EditorInfo editorInfo, int i10) {
            return editorInfo.getInitialSelectedText(i10);
        }

        static CharSequence b(@NonNull EditorInfo editorInfo, int i10, int i11) {
            return editorInfo.getInitialTextAfterCursor(i10, i11);
        }

        static CharSequence c(@NonNull EditorInfo editorInfo, int i10, int i11) {
            return editorInfo.getInitialTextBeforeCursor(i10, i11);
        }

        static void d(@NonNull EditorInfo editorInfo, CharSequence charSequence, int i10) {
            editorInfo.setInitialSurroundingSubText(charSequence, i10);
        }
    }

    @NonNull
    public static String[] a(@NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] a10 = editorInfo.contentMimeTypes;
            return a10 != null ? a10 : f9885c;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f9885c;
        }
        String[] stringArray = bundle.getStringArray(f9886d);
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray(f9887e);
        }
        return stringArray != null ? stringArray : f9885c;
    }

    @Nullable
    public static CharSequence b(@NonNull EditorInfo editorInfo, int i10) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return a.a(editorInfo, i10);
        }
        if (editorInfo.extras == null) {
            return null;
        }
        int min = Math.min(editorInfo.initialSelStart, editorInfo.initialSelEnd);
        int max = Math.max(editorInfo.initialSelStart, editorInfo.initialSelEnd);
        int i11 = editorInfo.extras.getInt(f9889g);
        int i12 = editorInfo.extras.getInt(f9890h);
        int i13 = max - min;
        if (editorInfo.initialSelStart < 0 || editorInfo.initialSelEnd < 0 || i12 - i11 != i13 || (charSequence = editorInfo.extras.getCharSequence(f9888f)) == null) {
            return null;
        }
        return (i10 & 1) != 0 ? charSequence.subSequence(i11, i12) : TextUtils.substring(charSequence, i11, i12);
    }

    @Nullable
    public static CharSequence c(@NonNull EditorInfo editorInfo, int i10, int i11) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return a.b(editorInfo, i10, i11);
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(f9888f)) == null) {
            return null;
        }
        int i12 = editorInfo.extras.getInt(f9890h);
        int i13 = i11 & 1;
        int min = Math.min(i10, charSequence.length() - i12) + i12;
        return i13 != 0 ? charSequence.subSequence(i12, min) : TextUtils.substring(charSequence, i12, min);
    }

    @Nullable
    public static CharSequence d(@NonNull EditorInfo editorInfo, int i10, int i11) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return a.c(editorInfo, i10, i11);
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(f9888f)) == null) {
            return null;
        }
        int i12 = editorInfo.extras.getInt(f9889g);
        int i13 = i11 & 1;
        int min = i12 - Math.min(i10, i12);
        return i13 != 0 ? charSequence.subSequence(min, i12) : TextUtils.substring(charSequence, min, i12);
    }

    static int e(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            return 1;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return 0;
        }
        boolean containsKey = bundle.containsKey(f9886d);
        boolean containsKey2 = editorInfo.extras.containsKey(f9887e);
        if (containsKey && containsKey2) {
            return 4;
        }
        if (containsKey) {
            return 3;
        }
        return containsKey2 ? 2 : 0;
    }

    private static boolean f(CharSequence charSequence, int i10, int i11) {
        if (i11 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i10));
        }
        if (i11 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i10));
    }

    private static boolean g(int i10) {
        int i11 = i10 & c.f80366b;
        return i11 == 129 || i11 == 225 || i11 == 18;
    }

    public static void h(@NonNull EditorInfo editorInfo, @Nullable String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(f9886d, strArr);
        editorInfo.extras.putStringArray(f9887e, strArr);
    }

    public static void i(@NonNull EditorInfo editorInfo, @NonNull CharSequence charSequence, int i10) {
        r.l(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            a.d(editorInfo, charSequence, i10);
            return;
        }
        int i11 = editorInfo.initialSelStart;
        int i12 = editorInfo.initialSelEnd;
        int i13 = i11 > i12 ? i12 - i10 : i11 - i10;
        int i14 = i11 > i12 ? i11 - i10 : i12 - i10;
        int length = charSequence.length();
        if (i10 < 0 || i13 < 0 || i14 > length) {
            k(editorInfo, (CharSequence) null, 0, 0);
        } else if (g(editorInfo.inputType)) {
            k(editorInfo, (CharSequence) null, 0, 0);
        } else if (length <= 2048) {
            k(editorInfo, charSequence, i13, i14);
        } else {
            l(editorInfo, charSequence, i13, i14);
        }
    }

    public static void j(@NonNull EditorInfo editorInfo, @NonNull CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            a.d(editorInfo, charSequence, 0);
        } else {
            i(editorInfo, charSequence, 0);
        }
    }

    private static void k(EditorInfo editorInfo, CharSequence charSequence, int i10, int i11) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence(f9888f, charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt(f9889g, i10);
        editorInfo.extras.putInt(f9890h, i11);
    }

    private static void l(EditorInfo editorInfo, CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - i10;
        int i13 = i12 > 1024 ? 0 : i12;
        int i14 = 2048 - i13;
        int min = Math.min(charSequence.length() - i11, i14 - Math.min(i10, (int) (((double) i14) * 0.8d)));
        int min2 = Math.min(i10, i14 - min);
        int i15 = i10 - min2;
        if (f(charSequence, i15, 0)) {
            i15++;
            min2--;
        }
        if (f(charSequence, (i11 + min) - 1, 1)) {
            min--;
        }
        CharSequence concat = i13 != i12 ? TextUtils.concat(new CharSequence[]{charSequence.subSequence(i15, i15 + min2), charSequence.subSequence(i11, min + i11)}) : charSequence.subSequence(i15, min2 + i13 + min + i15);
        int i16 = min2 + 0;
        k(editorInfo, concat, i16, i13 + i16);
    }
}
