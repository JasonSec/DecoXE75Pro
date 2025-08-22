package androidx.appsearch.localstorage.converter;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.q;
import androidx.appsearch.app.r;
import com.google.android.icing.proto.b2;
import com.google.android.icing.proto.c2;
import com.google.android.icing.proto.h2;
import com.google.android.icing.proto.j2;
import com.google.android.icing.proto.w1;
import i.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class d {
    private d() {
    }

    private static q.b a(@NonNull h2 h2Var, @NonNull String str) {
        int S6 = h2Var.S6();
        return new q.b.a(str).b(new q.c(S6, h2Var.M3() + S6)).d(new q.c(S6, h2Var.C5() + S6)).c(new q.c(h2Var.X3(), h2Var.X3() + h2Var.a6())).a();
    }

    @NonNull
    private static q b(@NonNull b2.f fVar, @NonNull String str, @NonNull String str2, @NonNull Map<String, w1> map) {
        q.a f10 = new q.a(str, str2).e(a.c(fVar.C(), c.c(str, str2), map)).f(fVar.r0());
        if (fVar.O5()) {
            for (int i10 = 0; i10 < fVar.l8().L4(); i10++) {
                j2.c j82 = fVar.l8().j8(i10);
                for (int i11 = 0; i11 < j82.r5(); i11++) {
                    f10.a(a(j82.V5(i11), j82.q1()));
                }
            }
        }
        return f10.b();
    }

    @NonNull
    public static r c(@NonNull c2 c2Var, @NonNull List<String> list, @NonNull List<String> list2, @NonNull Map<String, Map<String, w1>> map) {
        androidx.core.util.r.b(c2Var.O2() == list.size(), "Size of results does not match the number of package names.");
        Bundle bundle = new Bundle();
        bundle.putLong(r.f1922e, c2Var.N6());
        ArrayList arrayList = new ArrayList(c2Var.O2());
        for (int i10 = 0; i10 < c2Var.O2(); i10++) {
            arrayList.add(b(c2Var.E5(i10), list.get(i10), list2.get(i10), map.get(c.c(list.get(i10), list2.get(i10)))).a());
        }
        bundle.putParcelableArrayList(r.f1921d, arrayList);
        return new r(bundle);
    }
}
