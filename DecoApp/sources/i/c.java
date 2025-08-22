package i;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appsearch.exceptions.AppSearchException;
import com.google.android.icing.proto.c1;
import com.google.android.icing.proto.o;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f16176a = "AppSearchPrefixUtil";
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    public static final char f16177b = '/';
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    public static final char f16178c = '$';

    private c() {
    }

    public static void a(@NonNull o.b bVar, @NonNull String str) {
        bVar.y9(str + bVar.getSchema());
        bVar.u9(str + bVar.U());
        for (int i10 = 0; i10 < bVar.m1(); i10++) {
            int i42 = bVar.M0(i10).i4();
            if (i42 > 0) {
                c1.b bVar2 = (c1.b) bVar.M0(i10).O();
                for (int i11 = 0; i11 < i42; i11++) {
                    o.b bVar3 = (o.b) bVar2.Q2(i11).O();
                    a(bVar3, str);
                    bVar2.C9(i11, bVar3);
                }
                bVar.w9(i10, bVar2);
            }
        }
    }

    @NonNull
    public static String b(@NonNull String str) {
        return str + '$';
    }

    @NonNull
    public static String c(@NonNull String str, @NonNull String str2) {
        return str + '$' + str2 + f16177b;
    }

    @NonNull
    public static String d(@NonNull String str) {
        StringBuilder sb2;
        String str2;
        int indexOf = str.indexOf(36);
        int indexOf2 = str.indexOf(47);
        if (indexOf == -1) {
            sb2 = new StringBuilder();
            str2 = "Malformed prefix doesn't contain package delimiter: ";
        } else if (indexOf2 != -1) {
            return str.substring(indexOf + 1, indexOf2);
        } else {
            sb2 = new StringBuilder();
            str2 = "Malformed prefix doesn't contain database delimiter: ";
        }
        sb2.append(str2);
        sb2.append(str);
        Log.wtf(f16176a, sb2.toString());
        return "";
    }

    @NonNull
    public static String e(@NonNull String str) {
        int indexOf = str.indexOf(36);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        Log.wtf(f16176a, "Malformed prefix doesn't contain package delimiter: " + str);
        return "";
    }

    @NonNull
    public static String f(@NonNull String str) throws AppSearchException {
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf + 1);
        }
        throw new AppSearchException(2, "The prefixed value \"" + str + "\" doesn't contain a valid database name");
    }

    @NonNull
    public static String g(@NonNull String str) throws AppSearchException {
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(indexOf + 1);
        }
        throw new AppSearchException(2, "The prefixed value \"" + str + "\" doesn't contain a valid database name");
    }

    @NonNull
    public static String h(@NonNull o.b bVar) throws AppSearchException {
        String f10 = f(bVar.getSchema());
        String f11 = f(bVar.U());
        if (f10.equals(f11)) {
            bVar.y9(g(bVar.getSchema()));
            bVar.u9(g(bVar.U()));
            for (int i10 = 0; i10 < bVar.m1(); i10++) {
                int i42 = bVar.M0(i10).i4();
                if (i42 > 0) {
                    c1.b bVar2 = (c1.b) bVar.M0(i10).O();
                    int i11 = 0;
                    while (i11 < i42) {
                        o.b bVar3 = (o.b) bVar2.Q2(i11).O();
                        String h10 = h(bVar3);
                        if (h10.equals(f10)) {
                            bVar2.C9(i11, bVar3);
                            i11++;
                        } else {
                            throw new AppSearchException(2, "Found unexpected multiple prefix names in document: " + f10 + ", " + h10);
                        }
                    }
                    bVar.w9(i10, bVar2);
                }
            }
            return f10;
        }
        throw new AppSearchException(2, "Found unexpected multiple prefix names in document: " + f10 + ", " + f11);
    }
}
