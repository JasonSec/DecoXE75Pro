package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"kotlinx/coroutines/rx2/RxAwaitKt$awaitOne$2$1", "Lio/reactivex/g0;", "Lio/reactivex/disposables/b;", "sub", "Lkotlin/d1;", "onSubscribe", "t", "onNext", "(Ljava/lang/Object;)V", "onComplete", "", "e", "onError", "subscription", "Lio/reactivex/disposables/b;", "value", "Ljava/lang/Object;", "", "seenValue", "Z", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
public final class RxAwaitKt$awaitOne$2$1 implements g0<T> {
    final /* synthetic */ CancellableContinuation<T> $cont;
    final /* synthetic */ T $default;
    final /* synthetic */ Mode $mode;
    private boolean seenValue;
    private b subscription;
    @Nullable
    private T value;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            iArr[Mode.FIRST.ordinal()] = 1;
            iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
            iArr[Mode.LAST.ordinal()] = 3;
            iArr[Mode.SINGLE.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    RxAwaitKt$awaitOne$2$1(CancellableContinuation<? super T> cancellableContinuation, Mode mode, T t10) {
        this.$cont = cancellableContinuation;
        this.$mode = mode;
        this.$default = t10;
    }

    public void onComplete() {
        CancellableContinuation<T> cancellableContinuation;
        T a10;
        if (!this.seenValue) {
            if (this.$mode == Mode.FIRST_OR_DEFAULT) {
                cancellableContinuation = this.$cont;
                Result.a aVar = Result.Companion;
                a10 = this.$default;
            } else if (this.$cont.isActive()) {
                cancellableContinuation = this.$cont;
                Result.a aVar2 = Result.Companion;
                a10 = d0.a(new NoSuchElementException("No value received via onNext for " + this.$mode));
            } else {
                return;
            }
            cancellableContinuation.resumeWith(Result.m3constructorimpl(a10));
        } else if (this.$cont.isActive()) {
            CancellableContinuation<T> cancellableContinuation2 = this.$cont;
            Result.a aVar3 = Result.Companion;
            cancellableContinuation2.resumeWith(Result.m3constructorimpl(this.value));
        }
    }

    public void onError(@NotNull Throwable th2) {
        CancellableContinuation<T> cancellableContinuation = this.$cont;
        Result.a aVar = Result.Companion;
        cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0055, code lost:
        if (r6 == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0070, code lost:
        if (r6 == null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0076, code lost:
        r1 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onNext(T r6) {
        /*
            r5 = this;
            kotlinx.coroutines.rx2.Mode r0 = r5.$mode
            int[] r1 = kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            java.lang.String r2 = "subscription"
            r3 = 1
            if (r0 == r3) goto L_0x005d
            r4 = 2
            if (r0 == r4) goto L_0x005d
            r4 = 3
            if (r0 == r4) goto L_0x001a
            r4 = 4
            if (r0 == r4) goto L_0x001a
            goto L_0x007a
        L_0x001a:
            kotlinx.coroutines.rx2.Mode r0 = r5.$mode
            kotlinx.coroutines.rx2.Mode r4 = kotlinx.coroutines.rx2.Mode.SINGLE
            if (r0 != r4) goto L_0x0058
            boolean r0 = r5.seenValue
            if (r0 == 0) goto L_0x0058
            kotlinx.coroutines.CancellableContinuation<T> r6 = r5.$cont
            boolean r6 = r6.isActive()
            if (r6 == 0) goto L_0x0053
            kotlinx.coroutines.CancellableContinuation<T> r6 = r5.$cont
            kotlin.Result$a r0 = kotlin.Result.Companion
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "More than one onNext value for "
            r3.append(r4)
            kotlinx.coroutines.rx2.Mode r4 = r5.$mode
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            java.lang.Object r0 = kotlin.d0.a(r0)
            java.lang.Object r0 = kotlin.Result.m3constructorimpl(r0)
            r6.resumeWith(r0)
        L_0x0053:
            io.reactivex.disposables.b r6 = r5.subscription
            if (r6 != 0) goto L_0x0076
            goto L_0x0072
        L_0x0058:
            r5.value = r6
            r5.seenValue = r3
            goto L_0x007a
        L_0x005d:
            boolean r0 = r5.seenValue
            if (r0 != 0) goto L_0x007a
            r5.seenValue = r3
            kotlinx.coroutines.CancellableContinuation<T> r0 = r5.$cont
            kotlin.Result$a r3 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.Result.m3constructorimpl(r6)
            r0.resumeWith(r6)
            io.reactivex.disposables.b r6 = r5.subscription
            if (r6 != 0) goto L_0x0076
        L_0x0072:
            kotlin.jvm.internal.f0.S(r2)
            goto L_0x0077
        L_0x0076:
            r1 = r6
        L_0x0077:
            r1.dispose()
        L_0x007a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxAwaitKt$awaitOne$2$1.onNext(java.lang.Object):void");
    }

    public void onSubscribe(@NotNull b bVar) {
        this.subscription = bVar;
        this.$cont.invokeOnCancellation(new RxAwaitKt$awaitOne$2$1$onSubscribe$1(bVar));
    }
}
