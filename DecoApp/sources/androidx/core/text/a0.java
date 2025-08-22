package androidx.core.text;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\b¨\u0006\u0002"}, d2 = {"", "a", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class a0 {
    @NotNull
    public static final String a(@NotNull String str) {
        f0.p(str, "<this>");
        String htmlEncode = TextUtils.htmlEncode(str);
        f0.o(htmlEncode, "htmlEncode(this)");
        return htmlEncode;
    }
}
