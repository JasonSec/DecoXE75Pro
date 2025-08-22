package com.github.florent37.runtimepermission.kotlin.coroutines.experimental;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.github.florent37.runtimepermission.kotlin.NoActivityException;
import com.github.florent37.runtimepermission.kotlin.PermissionException;
import j2.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.g;
import kotlin.d0;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00072\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Landroidx/fragment/app/FragmentActivity;", "", "", "permissions", "Lcom/github/florent37/runtimepermission/c;", "b", "(Landroidx/fragment/app/FragmentActivity;[Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Landroidx/fragment/app/Fragment;", "a", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "runtime-permission-kotlin_release"}, k = 2, mv = {1, 4, 0})
public final class a {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "kotlin.jvm.PlatformType", "result", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 4, 0})
    /* renamed from: com.github.florent37.runtimepermission.kotlin.coroutines.experimental.a$a  reason: collision with other inner class name */
    static final class C0232a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f20349a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f20350b;

        C0232a(Ref.BooleanRef booleanRef, c cVar) {
            this.f20349a = booleanRef;
            this.f20350b = cVar;
        }

        public final void a(com.github.florent37.runtimepermission.c cVar) {
            Object obj;
            c cVar2;
            Ref.BooleanRef booleanRef = this.f20349a;
            if (!booleanRef.element) {
                booleanRef.element = true;
                f0.h(cVar, "result");
                if (cVar.i()) {
                    cVar2 = this.f20350b;
                    Result.a aVar = Result.Companion;
                    obj = cVar;
                } else {
                    cVar2 = this.f20350b;
                    PermissionException permissionException = new PermissionException(cVar);
                    Result.a aVar2 = Result.Companion;
                    obj = d0.a(permissionException);
                }
                cVar2.resumeWith(Result.m3constructorimpl(obj));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/github/florent37/runtimepermission/c;", "kotlin.jvm.PlatformType", "result", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 4, 0})
    static final class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f20351a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f20352b;

        b(Ref.BooleanRef booleanRef, c cVar) {
            this.f20351a = booleanRef;
            this.f20352b = cVar;
        }

        public final void a(com.github.florent37.runtimepermission.c cVar) {
            Object obj;
            c cVar2;
            Ref.BooleanRef booleanRef = this.f20351a;
            if (!booleanRef.element) {
                booleanRef.element = true;
                f0.h(cVar, "result");
                if (cVar.i()) {
                    cVar2 = this.f20352b;
                    Result.a aVar = Result.Companion;
                    obj = cVar;
                } else {
                    cVar2 = this.f20352b;
                    PermissionException permissionException = new PermissionException(cVar);
                    Result.a aVar2 = Result.Companion;
                    obj = d0.a(permissionException);
                }
                cVar2.resumeWith(Result.m3constructorimpl(obj));
            }
        }
    }

    @Nullable
    public static final Object a(@NotNull Fragment fragment, @NotNull String[] strArr, @NotNull c<? super com.github.florent37.runtimepermission.c> cVar) {
        g gVar = new g(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        if (fragment.getActivity() == null) {
            NoActivityException noActivityException = new NoActivityException();
            Result.a aVar = Result.Companion;
            gVar.resumeWith(Result.m3constructorimpl(d0.a(noActivityException)));
        } else {
            com.github.florent37.runtimepermission.e.g(fragment, new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).q(new b(booleanRef, gVar)).c();
        }
        Object a10 = gVar.a();
        if (a10 == b.h()) {
            kotlin.coroutines.jvm.internal.e.c(cVar);
        }
        return a10;
    }

    @Nullable
    public static final Object b(@NotNull FragmentActivity fragmentActivity, @NotNull String[] strArr, @NotNull c<? super com.github.florent37.runtimepermission.c> cVar) {
        g gVar = new g(IntrinsicsKt__IntrinsicsJvmKt.d(cVar));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        com.github.florent37.runtimepermission.e.h(fragmentActivity, new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).q(new C0232a(booleanRef, gVar)).c();
        Object a10 = gVar.a();
        if (a10 == b.h()) {
            kotlin.coroutines.jvm.internal.e.c(cVar);
        }
        return a10;
    }
}
