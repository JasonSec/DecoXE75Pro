package com.tplink.apps.feature.security.norton.viewmodel;

import com.tplink.apps.data.security.norton.model.i;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class PortCheckerViewModel$startSendEvent$1$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ PortCheckerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerViewModel$startSendEvent$1$1(PortCheckerViewModel portCheckerViewModel) {
        super(1);
        this.this$0 = portCheckerViewModel;
    }

    public final void a(Long l10) {
        b r10;
        this.this$0.f39930j.lock();
        if (this.this$0.f39936p) {
            this.this$0.f39930j.unlock();
            r10 = this.this$0.f39945y;
            if (r10 == null) {
                return;
            }
        } else if (this.this$0.f39931k.isEmpty()) {
            this.this$0.f39930j.unlock();
            this.this$0.X().n(Boolean.TRUE);
            r10 = this.this$0.f39945y;
            if (r10 == null) {
                return;
            }
        } else {
            Object removeFirst = this.this$0.f39931k.removeFirst();
            f0.o(removeFirst, "openingPorts.removeFirst()");
            this.this$0.W().n((i) removeFirst);
            this.this$0.f39930j.unlock();
            return;
        }
        r10.dispose();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
