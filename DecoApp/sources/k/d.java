package k;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.AppSearchSchema;
import androidx.appsearch.app.k;
import androidx.appsearch.app.u;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.collection.a;
import androidx.collection.c;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {
    private d() {
    }

    public static void a(@NonNull Set<String> set, @NonNull Set<String> set2) throws AppSearchException {
        if (set.size() > 0 || set2.size() > 0) {
            throw new AppSearchException(7, "Schema is incompatible.\n  Deleted types: " + set + "\n  Incompatible types: " + set2);
        }
    }

    public static void b(@NonNull u uVar, @NonNull Set<String> set) throws AppSearchException {
        c cVar = new c(uVar.c());
        cVar.removeAll(set);
        c cVar2 = new c(uVar.b());
        cVar2.removeAll(set);
        a(cVar2, cVar);
    }

    @NonNull
    public static Map<String, k> c(@NonNull Set<AppSearchSchema> set, @NonNull Map<String, k> map, int i10, int i11) {
        if (i10 == i11) {
            return Collections.emptyMap();
        }
        c cVar = new c(set.size());
        for (AppSearchSchema e10 : set) {
            cVar.add(e10.e());
        }
        a aVar = new a();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            k kVar = (k) next.getValue();
            if (cVar.contains(str) && kVar.c(i10, i11)) {
                aVar.put(str, kVar);
            }
        }
        return aVar;
    }
}
