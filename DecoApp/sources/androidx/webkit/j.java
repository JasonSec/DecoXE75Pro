package androidx.webkit;

import android.os.Handler;
import android.webkit.WebMessagePort;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationHandler;

public abstract class j {

    public static abstract class a {
        public void a(@NonNull j jVar, @Nullable i iVar) {
        }
    }

    public abstract void a();

    @RequiresApi(23)
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract WebMessagePort b();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract InvocationHandler c();

    public abstract void d(@NonNull i iVar);

    public abstract void e(@Nullable Handler handler, @NonNull a aVar);

    public abstract void f(@NonNull a aVar);
}
