package com.github.florent37.runtimepermission.kotlin;

import com.github.florent37.runtimepermission.c;
import com.github.florent37.runtimepermission.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/github/florent37/runtimepermission/kotlin/PermissionException;", "Ljava/lang/Exception;", "Lkotlin/d1;", "goToSettings", "askAgain", "", "isAccepted", "hasDenied", "hasForeverDenied", "", "", "accepted", "Ljava/util/List;", "getAccepted", "()Ljava/util/List;", "foreverDenied", "getForeverDenied", "denied", "getDenied", "Lcom/github/florent37/runtimepermission/e;", "runtimePermission", "Lcom/github/florent37/runtimepermission/e;", "getRuntimePermission", "()Lcom/github/florent37/runtimepermission/e;", "Lcom/github/florent37/runtimepermission/c;", "permissionResult", "Lcom/github/florent37/runtimepermission/c;", "getPermissionResult", "()Lcom/github/florent37/runtimepermission/c;", "<init>", "(Lcom/github/florent37/runtimepermission/c;)V", "runtime-permission-kotlin_release"}, k = 1, mv = {1, 4, 0})
public final class PermissionException extends Exception {
    @NotNull
    private final List<String> accepted;
    @NotNull
    private final List<String> denied;
    @NotNull
    private final List<String> foreverDenied;
    @NotNull
    private final c permissionResult;
    @NotNull
    private final e runtimePermission;

    public PermissionException(@NotNull c cVar) {
        f0.q(cVar, "permissionResult");
        this.permissionResult = cVar;
        List<String> b10 = cVar.b();
        f0.h(b10, "permissionResult.accepted");
        this.accepted = b10;
        List<String> d10 = cVar.d();
        f0.h(d10, "permissionResult.foreverDenied");
        this.foreverDenied = d10;
        List<String> c10 = cVar.c();
        f0.h(c10, "permissionResult.denied");
        this.denied = c10;
        e e10 = cVar.e();
        f0.h(e10, "permissionResult.runtimePermission");
        this.runtimePermission = e10;
    }

    public final void askAgain() {
        this.permissionResult.a();
    }

    @NotNull
    public final List<String> getAccepted() {
        return this.accepted;
    }

    @NotNull
    public final List<String> getDenied() {
        return this.denied;
    }

    @NotNull
    public final List<String> getForeverDenied() {
        return this.foreverDenied;
    }

    @NotNull
    public final c getPermissionResult() {
        return this.permissionResult;
    }

    @NotNull
    public final e getRuntimePermission() {
        return this.runtimePermission;
    }

    public final void goToSettings() {
        this.permissionResult.f();
    }

    public final boolean hasDenied() {
        return this.permissionResult.g();
    }

    public final boolean hasForeverDenied() {
        return this.permissionResult.h();
    }

    public final boolean isAccepted() {
        return this.permissionResult.i();
    }
}
