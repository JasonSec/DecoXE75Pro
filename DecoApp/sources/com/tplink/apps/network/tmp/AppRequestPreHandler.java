package com.tplink.apps.network.tmp;

import gm.l;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.subjects.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0006R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\n\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/apps/network/tmp/AppRequestPreHandler;", "T", "", "Lio/reactivex/z;", "f", "result", "Lkotlin/d1;", "j", "(Ljava/lang/Object;)V", "", "e", "h", "Lio/reactivex/disposables/b;", "disposable", "i", "b", "", "a", "S", "()S", "opCode", "", "J", "c", "()J", "cmdID", "", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "cmdParamsMd5", "Lio/reactivex/disposables/a;", "Lio/reactivex/disposables/a;", "realRequestDisposable", "Lio/reactivex/subjects/c;", "Lio/reactivex/subjects/c;", "realSubject", "<init>", "(SJLjava/lang/String;)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class AppRequestPreHandler<T> {

    /* renamed from: a  reason: collision with root package name */
    private final short f44961a;

    /* renamed from: b  reason: collision with root package name */
    private final long f44962b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f44963c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a f44964d = new a();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final c<T> f44965e;

    public AppRequestPreHandler(short s10, long j10, @NotNull String str) {
        f0.p(str, "cmdParamsMd5");
        this.f44961a = s10;
        this.f44962b = j10;
        this.f44963c = str;
        io.reactivex.subjects.a l10 = io.reactivex.subjects.a.l();
        f0.o(l10, "create()");
        this.f44965e = l10;
    }

    /* access modifiers changed from: private */
    public static final void g(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void b() {
        this.f44964d.e();
    }

    public final long c() {
        return this.f44962b;
    }

    @NotNull
    public final String d() {
        return this.f44963c;
    }

    public final short e() {
        return this.f44961a;
    }

    @NotNull
    public final z<T> f() {
        z<T> doOnSubscribe = this.f44965e.doOnSubscribe(new a0(new AppRequestPreHandler$getProxyRequest$1(this)));
        f0.o(doOnSubscribe, "fun getProxyRequest(): O…cribe(disposable) }\n    }");
        return doOnSubscribe;
    }

    public final void h(@NotNull Throwable th2) {
        f0.p(th2, "e");
        if (!this.f44965e.i()) {
            this.f44965e.onError(th2);
        }
    }

    public final void i(@NotNull b bVar) {
        f0.p(bVar, "disposable");
        this.f44964d.b(bVar);
    }

    public final void j(@Nullable T t10) {
        if (!this.f44965e.g() && !this.f44965e.i()) {
            if (t10 != null) {
                this.f44965e.onNext(t10);
            }
            this.f44965e.onComplete();
        }
    }
}
