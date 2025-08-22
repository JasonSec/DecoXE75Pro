package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface m {

    public interface a {
        void b(@NonNull f fVar, boolean z10);

        boolean c(@NonNull f fVar);
    }

    void b(f fVar, boolean z10);

    boolean c(f fVar, i iVar);

    void d(a aVar);

    void e(Parcelable parcelable);

    boolean f(r rVar);

    n g(ViewGroup viewGroup);

    int getId();

    Parcelable h();

    void i(boolean z10);

    boolean j();

    boolean k(f fVar, i iVar);

    void l(Context context, f fVar);
}
