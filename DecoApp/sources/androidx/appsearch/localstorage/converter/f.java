package androidx.appsearch.localstorage.converter;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.u;
import androidx.core.util.r;
import com.google.android.icing.proto.f2;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class f {
    private f() {
    }

    @NonNull
    public static u a(@NonNull f2 f2Var, @NonNull String str) {
        r.l(f2Var);
        r.l(str);
        u.a aVar = new u.a();
        for (int i10 = 0; i10 < f2Var.X4(); i10++) {
            aVar.a(f2Var.n7(i10).substring(str.length()));
        }
        for (int i11 = 0; i11 < f2Var.f3(); i11++) {
            aVar.c(f2Var.J2(i11).substring(str.length()));
        }
        return aVar.i();
    }
}
