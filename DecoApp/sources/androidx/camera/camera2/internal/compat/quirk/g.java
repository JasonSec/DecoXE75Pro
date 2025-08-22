package androidx.camera.camera2.internal.compat.quirk;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.impl.a2;
import java.util.ArrayList;

@RequiresApi(21)
public class g {
    private g() {
    }

    @NonNull
    public static a2 a(@NonNull String str, @NonNull b0 b0Var) {
        ArrayList arrayList = new ArrayList();
        if (a.c(b0Var)) {
            arrayList.add(new a(b0Var));
        }
        if (c.b(b0Var)) {
            arrayList.add(new c());
        }
        if (x.a(b0Var)) {
            arrayList.add(new x());
        }
        if (e.b(b0Var)) {
            arrayList.add(new e(b0Var));
        }
        if (v.a(b0Var)) {
            arrayList.add(new v());
        }
        if (f.a(b0Var)) {
            arrayList.add(new f());
        }
        if (g0.d(b0Var)) {
            arrayList.add(new g0());
        }
        if (r.a(b0Var)) {
            arrayList.add(new r());
        }
        if (b.a(b0Var)) {
            arrayList.add(new b());
        }
        if (j.a(b0Var)) {
            arrayList.add(new j());
        }
        if (z.a(b0Var)) {
            arrayList.add(new z());
        }
        if (i.a(b0Var)) {
            arrayList.add(new i());
        }
        if (t.a(b0Var)) {
            arrayList.add(new t());
        }
        if (w.a(b0Var)) {
            arrayList.add(new w());
        }
        if (s.a(b0Var)) {
            arrayList.add(new s());
        }
        return new a2(arrayList);
    }
}
