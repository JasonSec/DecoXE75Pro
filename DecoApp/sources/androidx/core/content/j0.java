package androidx.core.content;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.more.wan.b;
import java.util.ArrayList;

public final class j0 {
    private j0() {
    }

    @Nullable
    public static String a(@Nullable String str, @NonNull String[] strArr) {
        if (str == null) {
            return null;
        }
        String[] split = str.split(b.K);
        for (String str2 : strArr) {
            if (e(split, str2.split(b.K))) {
                return str2;
            }
        }
        return null;
    }

    @Nullable
    public static String b(@Nullable String[] strArr, @NonNull String str) {
        if (strArr == null) {
            return null;
        }
        String[] split = str.split(b.K);
        for (String str2 : strArr) {
            if (e(str2.split(b.K), split)) {
                return str2;
            }
        }
        return null;
    }

    public static boolean c(@Nullable String str, @NonNull String str2) {
        if (str == null) {
            return false;
        }
        return e(str.split(b.K), str2.split(b.K));
    }

    @NonNull
    public static String[] d(@Nullable String[] strArr, @NonNull String str) {
        if (strArr == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        String[] split = str.split(b.K);
        for (String str2 : strArr) {
            if (e(str2.split(b.K), split)) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static boolean e(@NonNull String[] strArr, @NonNull String[] strArr2) {
        if (strArr2.length != 2) {
            throw new IllegalArgumentException("Ill-formatted MIME type filter. Must be type/subtype.");
        } else if (strArr2[0].isEmpty() || strArr2[1].isEmpty()) {
            throw new IllegalArgumentException("Ill-formatted MIME type filter. Type or subtype empty.");
        } else if (strArr.length != 2) {
            return false;
        } else {
            if ("*".equals(strArr2[0]) || strArr2[0].equals(strArr[0])) {
                return "*".equals(strArr2[1]) || strArr2[1].equals(strArr[1]);
            }
            return false;
        }
    }
}
