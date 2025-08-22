package retrofit2;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a-\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00060\u000bj\u0002`\fH@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"T", "Lretrofit2/t;", "d", "(Lretrofit2/t;)Ljava/lang/Object;", "", "Lretrofit2/b;", "a", "(Lretrofit2/b;Lkotlin/coroutines/c;)Ljava/lang/Object;", "b", "Lretrofit2/s;", "c", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "e", "(Ljava/lang/Exception;Lkotlin/coroutines/c;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "KotlinExtensions")
public final class KotlinExtensions {

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/KotlinExtensions$a", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "Lkotlin/d1;", "b", "", "t", "a", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class a implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f103665a;

        a(CancellableContinuation cancellableContinuation) {
            this.f103665a = cancellableContinuation;
        }

        public void a(@NotNull b<T> bVar, @NotNull Throwable th2) {
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(th2, "t");
            CancellableContinuation cancellableContinuation = this.f103665a;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
        }

        public void b(@NotNull b<T> bVar, @NotNull s<T> sVar) {
            T t10;
            CancellableContinuation cancellableContinuation;
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(sVar, "response");
            if (sVar.g()) {
                t10 = sVar.a();
                if (t10 == null) {
                    Object j10 = bVar.m().j(i.class);
                    if (j10 == null) {
                        f0.L();
                    }
                    f0.h(j10, "call.request().tag(Invocation::class.java)!!");
                    Method b10 = ((i) j10).b();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Response from ");
                    f0.h(b10, "method");
                    Class<?> declaringClass = b10.getDeclaringClass();
                    f0.h(declaringClass, "method.declaringClass");
                    sb2.append(declaringClass.getName());
                    sb2.append('.');
                    sb2.append(b10.getName());
                    sb2.append(" was null but response body type was declared as non-null");
                    KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
                    cancellableContinuation = this.f103665a;
                    Result.a aVar = Result.Companion;
                    t10 = d0.a(kotlinNullPointerException);
                } else {
                    cancellableContinuation = this.f103665a;
                    Result.a aVar2 = Result.Companion;
                }
            } else {
                cancellableContinuation = this.f103665a;
                HttpException httpException = new HttpException(sVar);
                Result.a aVar3 = Result.Companion;
                t10 = d0.a(httpException);
            }
            cancellableContinuation.resumeWith(Result.m3constructorimpl(t10));
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J(\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016J \u0010\n\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/KotlinExtensions$b", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "Lkotlin/d1;", "b", "", "t", "a", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class b implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f103666a;

        b(CancellableContinuation cancellableContinuation) {
            this.f103666a = cancellableContinuation;
        }

        public void a(@NotNull b<T> bVar, @NotNull Throwable th2) {
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(th2, "t");
            CancellableContinuation cancellableContinuation = this.f103666a;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
        }

        public void b(@NotNull b<T> bVar, @NotNull s<T> sVar) {
            T t10;
            CancellableContinuation cancellableContinuation;
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(sVar, "response");
            if (sVar.g()) {
                cancellableContinuation = this.f103666a;
                t10 = sVar.a();
                Result.a aVar = Result.Companion;
            } else {
                cancellableContinuation = this.f103666a;
                HttpException httpException = new HttpException(sVar);
                Result.a aVar2 = Result.Companion;
                t10 = d0.a(httpException);
            }
            cancellableContinuation.resumeWith(Result.m3constructorimpl(t10));
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"retrofit2/KotlinExtensions$c", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "Lkotlin/d1;", "b", "", "t", "a", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class c implements d<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CancellableContinuation f103667a;

        c(CancellableContinuation cancellableContinuation) {
            this.f103667a = cancellableContinuation;
        }

        public void a(@NotNull b<T> bVar, @NotNull Throwable th2) {
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(th2, "t");
            CancellableContinuation cancellableContinuation = this.f103667a;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
        }

        public void b(@NotNull b<T> bVar, @NotNull s<T> sVar) {
            f0.q(bVar, NotificationCompat.f8184q0);
            f0.q(sVar, "response");
            CancellableContinuation cancellableContinuation = this.f103667a;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(sVar));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/d1;", "run", "()V", "retrofit2/KotlinExtensions$suspendAndThrow$2$1", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlin.coroutines.c f103668a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Exception f103669b;

        d(kotlin.coroutines.c cVar, Exception exc) {
            this.f103668a = cVar;
            this.f103669b = exc;
        }

        public final void run() {
            kotlin.coroutines.c d10 = IntrinsicsKt__IntrinsicsJvmKt.d(this.f103668a);
            Exception exc = this.f103669b;
            Result.a aVar = Result.Companion;
            d10.resumeWith(Result.m3constructorimpl(d0.a(exc)));
        }
    }

    @Nullable
    public static final <T> Object a(@NotNull b<T> bVar, @NotNull kotlin.coroutines.c<? super T> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(bVar));
        bVar.p3(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result;
    }

    @Nullable
    @JvmName(name = "awaitNullable")
    public static final <T> Object b(@NotNull b<T> bVar, @NotNull kotlin.coroutines.c<? super T> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(bVar));
        bVar.p3(new b(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result;
    }

    @Nullable
    public static final <T> Object c(@NotNull b<T> bVar, @NotNull kotlin.coroutines.c<? super s<T>> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(bVar));
        bVar.p3(new c(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == b.h()) {
            e.c(cVar);
        }
        return result;
    }

    private static final <T> T d(@NotNull t tVar) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return tVar.g(Object.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object e(@org.jetbrains.annotations.NotNull java.lang.Exception r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<?> r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions$suspendAndThrow$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions$suspendAndThrow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            boolean r4 = r5 instanceof kotlin.Result.Failure
            if (r4 != 0) goto L_0x002e
            goto L_0x0063
        L_0x002e:
            kotlin.Result$Failure r5 = (kotlin.Result.Failure) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        L_0x0033:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003b:
            boolean r2 = r5 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L_0x0066
            r0.L$0 = r4
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            retrofit2.KotlinExtensions$d r3 = new retrofit2.KotlinExtensions$d
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.b.h()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.b.h()
            if (r4 != r5) goto L_0x0060
            kotlin.coroutines.jvm.internal.e.c(r0)
        L_0x0060:
            if (r4 != r1) goto L_0x0063
            return r1
        L_0x0063:
            kotlin.d1 r4 = kotlin.d1.f92397a
            return r4
        L_0x0066:
            kotlin.Result$Failure r5 = (kotlin.Result.Failure) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.e(java.lang.Exception, kotlin.coroutines.c):java.lang.Object");
    }
}
