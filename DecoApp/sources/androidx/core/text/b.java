package androidx.core.text;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\b¨\u0006\u0005"}, d2 = {"", "", "a", "", "b", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int b(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return TextUtils.getTrimmedLength(charSequence);
    }
}
