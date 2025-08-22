package com.tplink.lib.networktoolsbox.ui.pingTest;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ6\u0010\b\u001a\u00020\u00072.\u0010\u0006\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003`\u0005J\u001a\u0010\n\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000bH\u0016R<\u0010\u0015\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003`\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002XD¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/TPTagAdapter;", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/d;", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "", "Lkotlin/collections/ArrayList;", "list", "Lkotlin/d1;", "k", "info", "j", "", "a", "position", "", "b", "", "c", "Landroid/view/View;", "d", "Ljava/util/ArrayList;", "mList", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "Ljava/lang/String;", "IP_REGULAR_EXPRESSION", "context", "<init>", "(Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TPTagAdapter extends d {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<Pair<String, String>> f54480b = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Context f54481c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f54482d = "^[0-9.]+$";

    public TPTagAdapter(@NotNull Context context) {
        f0.p(context, "context");
        this.f54481c = context;
    }

    public int a() {
        return this.f54480b.size();
    }

    @Nullable
    public Object b(int i10) {
        return null;
    }

    public long c(int i10) {
        return 0;
    }

    @NotNull
    public View d(int i10) {
        View inflate = View.inflate(this.f54481c, c.l.tools_item_ping_tag, (ViewGroup) null);
        View findViewById = inflate.findViewById(c.i.tv_tag);
        f0.n(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById;
        textView.setText((CharSequence) this.f54480b.get(i10).getFirst());
        g.g(textView).r(new TPTagAdapter$getView$1(this, i10));
        f0.o(inflate, "view");
        return inflate;
    }

    public final void j(@NotNull Pair<String, String> pair) {
        f0.p(pair, "info");
        this.f54480b.add(pair);
        e();
    }

    public final void k(@NotNull ArrayList<Pair<String, String>> arrayList) {
        f0.p(arrayList, "list");
        this.f54480b.clear();
        this.f54480b.addAll(arrayList);
        e();
    }
}
