package com.tplink.design.util.accessibility;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0005B\u0019\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/design/util/accessibility/h;", "Ljava/lang/Runnable;", "", "text", "Lkotlin/d1;", "a", "run", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "Ljava/lang/ref/WeakReference;", "weakReference", "b", "Ljava/lang/CharSequence;", "announceDescription", "announceView", "announceText", "<init>", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "c", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class h implements Runnable {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f46998c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    public static final long f46999d = 250;

    /* renamed from: e  reason: collision with root package name */
    public static final long f47000e = 500;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<View> f47001a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f47002b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/design/util/accessibility/h$a;", "", "", "ANNOUNCE_DELAY_LONG_TIME", "J", "ANNOUNCE_DELAY_NORMAL_TIME", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public h(@NotNull View view, @Nullable CharSequence charSequence) {
        f0.p(view, "announceView");
        this.f47001a = new WeakReference<>(view);
        this.f47002b = charSequence;
    }

    public final void a(@Nullable CharSequence charSequence) {
        this.f47002b = charSequence;
    }

    public void run() {
        View rootView;
        View view = this.f47001a.get();
        if (view != null && (rootView = view.getRootView()) != null) {
            rootView.announceForAccessibility(this.f47002b);
        }
    }
}
