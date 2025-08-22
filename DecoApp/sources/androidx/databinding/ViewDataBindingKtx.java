package androidx.databinding;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0007R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/databinding/ViewDataBindingKtx;", "", "Landroidx/databinding/ViewDataBinding;", "viewDataBinding", "", "localFieldId", "Lkotlinx/coroutines/flow/Flow;", "observable", "", "c", "Landroidx/databinding/d;", "b", "Landroidx/databinding/d;", "CREATE_STATE_FLOW_LISTENER", "<init>", "()V", "StateFlowListener", "databindingKtx_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ViewDataBindingKtx {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final ViewDataBindingKtx f10248a = new ViewDataBindingKtx();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final d f10249b = new r();

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B'\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\u0004\b\u001f\u0010 J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002J\u0016\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\tH\u0016J\u001a\u0010\f\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016R\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006!"}, d2 = {"Landroidx/databinding/ViewDataBindingKtx$StateFlowListener;", "Landroidx/databinding/o;", "Lkotlinx/coroutines/flow/Flow;", "", "Landroidx/lifecycle/x;", "owner", "flow", "Lkotlin/d1;", "h", "Landroidx/databinding/t;", "c", "target", "f", "g", "lifecycleOwner", "b", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "_lifecycleOwnerRef", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "observerJob", "Landroidx/databinding/t;", "listener", "Landroidx/databinding/ViewDataBinding;", "binder", "", "localFieldId", "Ljava/lang/ref/ReferenceQueue;", "referenceQueue", "<init>", "(Landroidx/databinding/ViewDataBinding;ILjava/lang/ref/ReferenceQueue;)V", "databindingKtx_release"}, k = 1, mv = {1, 7, 1})
    public static final class StateFlowListener implements o<Flow<? extends Object>> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<x> f10250a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private Job f10251b;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final t<Flow<Object>> f10252c;

        public StateFlowListener(@Nullable ViewDataBinding viewDataBinding, int i10, @NotNull ReferenceQueue<ViewDataBinding> referenceQueue) {
            f0.p(referenceQueue, "referenceQueue");
            this.f10252c = new t<>(viewDataBinding, i10, this, referenceQueue);
        }

        private final void h(x xVar, Flow<? extends Object> flow) {
            Job job = this.f10251b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f10251b = BuildersKt__Builders_commonKt.launch$default(y.a(xVar), (CoroutineContext) null, (CoroutineStart) null, new ViewDataBindingKtx$StateFlowListener$startCollection$1(xVar, flow, this, (c<? super ViewDataBindingKtx$StateFlowListener$startCollection$1>) null), 3, (Object) null);
        }

        public void b(@Nullable x xVar) {
            WeakReference<x> weakReference = this.f10250a;
            if ((weakReference != null ? weakReference.get() : null) != xVar) {
                Job job = this.f10251b;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (xVar == null) {
                    this.f10250a = null;
                    return;
                }
                this.f10250a = new WeakReference<>(xVar);
                Flow b10 = this.f10252c.b();
                if (b10 != null) {
                    h(xVar, b10);
                }
            }
        }

        @NotNull
        public t<Flow<Object>> c() {
            return this.f10252c;
        }

        /* renamed from: f */
        public void e(@Nullable Flow<? extends Object> flow) {
            x xVar;
            WeakReference<x> weakReference = this.f10250a;
            if (weakReference != null && (xVar = weakReference.get()) != null && flow != null) {
                h(xVar, flow);
            }
        }

        /* renamed from: g */
        public void d(@Nullable Flow<? extends Object> flow) {
            Job job = this.f10251b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f10251b = null;
        }
    }

    private ViewDataBindingKtx() {
    }

    /* access modifiers changed from: private */
    public static final t b(ViewDataBinding viewDataBinding, int i10, ReferenceQueue referenceQueue) {
        f0.o(referenceQueue, "referenceQueue");
        return new StateFlowListener(viewDataBinding, i10, referenceQueue).c();
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final boolean c(@NotNull ViewDataBinding viewDataBinding, int i10, @Nullable Flow<?> flow) {
        f0.p(viewDataBinding, "viewDataBinding");
        viewDataBinding.f10235p = true;
        try {
            return viewDataBinding.z1(i10, flow, f10249b);
        } finally {
            viewDataBinding.f10235p = false;
        }
    }
}
