package androidx.activity.result;

import androidx.activity.result.j;
import b.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¨\u0006\u0004"}, d2 = {"Lb/b$k$f;", "mediaType", "Landroidx/activity/result/j;", "a", "activity_release"}, k = 2, mv = {1, 7, 1})
public final class k {
    @NotNull
    public static final j a(@NotNull b.k.f fVar) {
        f0.p(fVar, "mediaType");
        return new j.a().b(fVar).a();
    }

    public static /* synthetic */ j b(b.k.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = b.k.C0150b.f15476a;
        }
        return a(fVar);
    }
}
