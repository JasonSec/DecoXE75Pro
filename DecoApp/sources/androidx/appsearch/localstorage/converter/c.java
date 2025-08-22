package androidx.appsearch.localstorage.converter;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.AppSearchSchema;
import androidx.core.util.r;
import com.google.android.icing.proto.PropertyConfigProto;
import com.google.android.icing.proto.StringIndexingConfig;
import com.google.android.icing.proto.TermMatchType;
import com.google.android.icing.proto.m;
import com.google.android.icing.proto.w1;
import com.google.android.icing.proto.x1;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1996a = "AppSearchSchemaToProtoC";

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1997a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f1998b;

        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0063 */
        static {
            /*
                com.google.android.icing.proto.TermMatchType$Code[] r0 = com.google.android.icing.proto.TermMatchType.Code.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1998b = r0
                r1 = 1
                com.google.android.icing.proto.TermMatchType$Code r2 = com.google.android.icing.proto.TermMatchType.Code.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f1998b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.icing.proto.TermMatchType$Code r3 = com.google.android.icing.proto.TermMatchType.Code.EXACT_ONLY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f1998b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.icing.proto.TermMatchType$Code r4 = com.google.android.icing.proto.TermMatchType.Code.PREFIX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code[] r3 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f1997a = r3
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r4 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.STRING     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = f1997a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r3 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.INT64     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f1997a     // Catch:{ NoSuchFieldError -> 0x004d }
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r1 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.DOUBLE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                int[] r0 = f1997a     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r1 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f1997a     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r1 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.BYTES     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f1997a     // Catch:{ NoSuchFieldError -> 0x006e }
                com.google.android.icing.proto.PropertyConfigProto$DataType$Code r1 = com.google.android.icing.proto.PropertyConfigProto.DataType.Code.DOCUMENT     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appsearch.localstorage.converter.c.a.<clinit>():void");
        }
    }

    private c() {
    }

    private static int a(@NonNull TermMatchType.Code code) {
        int i10 = a.f1998b[code.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        Log.w(f1996a, "Invalid indexingType: " + code.getNumber());
        return 0;
    }

    @NonNull
    private static TermMatchType.Code b(int i10) {
        if (i10 == 0) {
            return TermMatchType.Code.UNKNOWN;
        }
        if (i10 == 1) {
            return TermMatchType.Code.EXACT_ONLY;
        }
        if (i10 == 2) {
            return TermMatchType.Code.PREFIX;
        }
        throw new IllegalArgumentException("Invalid indexingType: " + i10);
    }

    @NonNull
    private static StringIndexingConfig.TokenizerType.Code c(int i10) {
        StringIndexingConfig.TokenizerType.Code forNumber = StringIndexingConfig.TokenizerType.Code.forNumber(i10);
        if (forNumber != null) {
            return forNumber;
        }
        throw new IllegalArgumentException("Invalid tokenizerType: " + i10);
    }

    @NonNull
    public static AppSearchSchema d(@NonNull x1 x1Var) {
        r.l(x1Var);
        AppSearchSchema.b bVar = new AppSearchSchema.b(x1Var.getSchemaType());
        List<PropertyConfigProto> R1 = x1Var.R1();
        for (int i10 = 0; i10 < R1.size(); i10++) {
            bVar.a(f(R1.get(i10)));
        }
        return bVar.b();
    }

    @NonNull
    private static AppSearchSchema.d e(@NonNull PropertyConfigProto propertyConfigProto) {
        return new AppSearchSchema.d.a(propertyConfigProto.q1(), propertyConfigProto.getSchemaType()).b(propertyConfigProto.u().getNumber()).c(propertyConfigProto.V4().p7()).a();
    }

    @NonNull
    private static AppSearchSchema.PropertyConfig f(@NonNull PropertyConfigProto propertyConfigProto) {
        r.l(propertyConfigProto);
        switch (a.f1997a[propertyConfigProto.U7().ordinal()]) {
            case 1:
                return i(propertyConfigProto);
            case 2:
                return new AppSearchSchema.f.a(propertyConfigProto.q1()).b(propertyConfigProto.u().getNumber()).a();
            case 3:
                return new AppSearchSchema.e.a(propertyConfigProto.q1()).b(propertyConfigProto.u().getNumber()).a();
            case 4:
                return new AppSearchSchema.a.C0015a(propertyConfigProto.q1()).b(propertyConfigProto.u().getNumber()).a();
            case 5:
                return new AppSearchSchema.c.a(propertyConfigProto.q1()).b(propertyConfigProto.u().getNumber()).a();
            case 6:
                return e(propertyConfigProto);
            default:
                throw new IllegalArgumentException("Invalid dataType: " + propertyConfigProto.U7());
        }
    }

    @NonNull
    private static PropertyConfigProto g(@NonNull AppSearchSchema.PropertyConfig propertyConfig) {
        r.l(propertyConfig);
        PropertyConfigProto.b o92 = PropertyConfigProto.X9().o9(propertyConfig.e());
        int d10 = propertyConfig.d();
        PropertyConfigProto.DataType.Code forNumber = PropertyConfigProto.DataType.Code.forNumber(d10);
        if (forNumber != null) {
            o92.l9(forNumber);
            PropertyConfigProto.Cardinality.Code forNumber2 = PropertyConfigProto.Cardinality.Code.forNumber(propertyConfig.c());
            if (forNumber2 != null) {
                o92.k9(forNumber2);
                if (propertyConfig instanceof AppSearchSchema.StringPropertyConfig) {
                    AppSearchSchema.StringPropertyConfig stringPropertyConfig = (AppSearchSchema.StringPropertyConfig) propertyConfig;
                    o92.t9((StringIndexingConfig) StringIndexingConfig.D9().e9(b(stringPropertyConfig.g())).f9(c(stringPropertyConfig.h())).c());
                } else if (propertyConfig instanceof AppSearchSchema.d) {
                    AppSearchSchema.d dVar = (AppSearchSchema.d) propertyConfig;
                    o92.q9(dVar.g()).m9(m.A9().d9(dVar.h()));
                }
                return (PropertyConfigProto) o92.c();
            }
            throw new IllegalArgumentException("Invalid cardinality: " + d10);
        }
        throw new IllegalArgumentException("Invalid dataType: " + d10);
    }

    @NonNull
    public static w1 h(@NonNull AppSearchSchema appSearchSchema, int i10) {
        r.l(appSearchSchema);
        w1.b p92 = w1.W9().n9(appSearchSchema.e()).p9(i10);
        List<AppSearchSchema.PropertyConfig> d10 = appSearchSchema.d();
        for (int i11 = 0; i11 < d10.size(); i11++) {
            p92.g9(g(d10.get(i11)));
        }
        return (w1) p92.c();
    }

    @NonNull
    private static AppSearchSchema.StringPropertyConfig i(@NonNull PropertyConfigProto propertyConfigProto) {
        AppSearchSchema.StringPropertyConfig.a d10 = new AppSearchSchema.StringPropertyConfig.a(propertyConfigProto.q1()).b(propertyConfigProto.u().getNumber()).d(propertyConfigProto.s5().R2().getNumber());
        d10.c(a(propertyConfigProto.s5().f1()));
        return d10.a();
    }
}
