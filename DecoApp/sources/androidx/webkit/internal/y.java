package androidx.webkit.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.i;
import androidx.webkit.j;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;

public class y implements WebMessageBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private i f15259a;

    public y(@NonNull i iVar) {
        this.f15259a = iVar;
    }

    @NonNull
    private static j[] a(InvocationHandler[] invocationHandlerArr) {
        j[] jVarArr = new j[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            jVarArr[i10] = new b0(invocationHandlerArr[i10]);
        }
        return jVarArr;
    }

    @NonNull
    public static i b(@NonNull WebMessageBoundaryInterface webMessageBoundaryInterface) {
        return new i(webMessageBoundaryInterface.getData(), a(webMessageBoundaryInterface.getPorts()));
    }

    @Nullable
    public String getData() {
        return this.f15259a.a();
    }

    @Nullable
    public InvocationHandler[] getPorts() {
        j[] b10 = this.f15259a.b();
        if (b10 == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[b10.length];
        for (int i10 = 0; i10 < b10.length; i10++) {
            invocationHandlerArr[i10] = b10[i10].c();
        }
        return invocationHandlerArr;
    }

    @NonNull
    public String[] getSupportedFeatures() {
        return new String[0];
    }
}
