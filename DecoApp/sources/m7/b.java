package m7;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.t;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lm7/b;", "Landroidx/recyclerview/widget/t;", "Ln7/a;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "m", "holder", "position", "Lkotlin/d1;", "k", "Lm7/b$a;", "listener", "n", "c", "Lm7/b$a;", "<init>", "()V", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class b extends t<n7.a, e> {

    /* renamed from: d  reason: collision with root package name */
    private static c f33818d;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f33819c;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lm7/b$a;", "", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;", "type", "", "value", "Lkotlin/d1;", "I", "more_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void I(@NotNull RebootScheduleType rebootScheduleType, @NotNull String str);
    }

    public b() {
        super(new c());
    }

    /* access modifiers changed from: private */
    public static final void l(b bVar, n7.a aVar, View view) {
        if (f33818d == null) {
            f33818d = new c();
        }
        if (!f33818d.b(d.b("com/tplink/apps/feature/advanced/more/rebootschedule/adapter/RebootScheduleAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            a aVar2 = bVar.f33819c;
            if (aVar2 != null) {
                aVar2.I(aVar.i(), aVar.j());
            }
        }
    }

    /* renamed from: k */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        n7.a aVar = (n7.a) f(i10);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        T.getTitle().setText(aVar.h());
        T.setContentText(aVar.j());
        eVar.f13134a.setOnClickListener(new a(this, aVar));
    }

    @NotNull
    /* renamed from: m */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void n(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f33819c = aVar;
    }
}
