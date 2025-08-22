package androidx.appsearch.localstorage.converter;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.icing.proto.StatusProto;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1994a = "AppSearchResultCodeToPr";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1995a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.google.android.icing.proto.StatusProto$Code[] r0 = com.google.android.icing.proto.StatusProto.Code.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1995a = r0
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.OK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f1995a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.OUT_OF_SPACE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f1995a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.INTERNAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f1995a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f1995a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f1995a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.google.android.icing.proto.StatusProto$Code r1 = com.google.android.icing.proto.StatusProto.Code.INVALID_ARGUMENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appsearch.localstorage.converter.b.a.<clinit>():void");
        }
    }

    private b() {
    }

    public static int a(@NonNull StatusProto.Code code) {
        switch (a.f1995a[code.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 5;
            case 3:
                return 2;
            case 4:
                return 1;
            case 5:
                return 6;
            case 6:
                return 3;
            default:
                Log.e(f1994a, "Cannot convert IcingSearchEngine status code: " + code + " to AppSearchResultCode.");
                return 2;
        }
    }
}
