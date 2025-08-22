package androidx.webkit.internal;

import androidx.annotation.NonNull;
import androidx.webkit.e;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptReferenceBoundaryInterface;
import org.chromium.support_lib_boundary.util.a;

public class k extends e {

    /* renamed from: a  reason: collision with root package name */
    private ScriptReferenceBoundaryInterface f15232a;

    private k(@NonNull ScriptReferenceBoundaryInterface scriptReferenceBoundaryInterface) {
        this.f15232a = scriptReferenceBoundaryInterface;
    }

    @NonNull
    public static k b(@NonNull InvocationHandler invocationHandler) {
        return new k((ScriptReferenceBoundaryInterface) a.a(ScriptReferenceBoundaryInterface.class, invocationHandler));
    }

    public void a() {
        this.f15232a.remove();
    }
}
