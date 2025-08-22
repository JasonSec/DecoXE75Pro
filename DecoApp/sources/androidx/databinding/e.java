package androidx.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class e {
    @NonNull
    public List<e> a() {
        return Collections.emptyList();
    }

    public abstract String b(int i10);

    public abstract ViewDataBinding c(f fVar, View view, int i10);

    public abstract ViewDataBinding d(f fVar, View[] viewArr, int i10);

    public abstract int e(String str);
}
