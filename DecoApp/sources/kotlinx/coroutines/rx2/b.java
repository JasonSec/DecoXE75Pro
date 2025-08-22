package kotlinx.coroutines.rx2;

import io.reactivex.b0;
import io.reactivex.c0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;

public final /* synthetic */ class b implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f92983a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Flow f92984b;

    public /* synthetic */ b(CoroutineContext coroutineContext, Flow flow) {
        this.f92983a = coroutineContext;
        this.f92984b = flow;
    }

    public final void subscribe(b0 b0Var) {
        RxConvertKt.m93asObservable$lambda0(this.f92983a, this.f92984b, b0Var);
    }
}
