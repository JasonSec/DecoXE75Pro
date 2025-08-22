package com.tplink.lib.networktoolsbox.ui.pingTest;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/d;", "", "", "a", "position", "b", "", "c", "Landroid/view/View;", "d", "Lkotlin/d1;", "e", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/d$a;", "listener", "f", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/d$a;", "mOnNotifyDataSetChangedListener", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f54489a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/d$a;", "", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    public abstract int a();

    @Nullable
    public abstract Object b(int i10);

    public abstract long c(int i10);

    @Nullable
    public abstract View d(int i10);

    public final void e() {
        a aVar = this.f54489a;
        if (aVar != null) {
            f0.m(aVar);
            aVar.a();
        }
    }

    public final void f(@Nullable a aVar) {
        this.f54489a = aVar;
    }
}
