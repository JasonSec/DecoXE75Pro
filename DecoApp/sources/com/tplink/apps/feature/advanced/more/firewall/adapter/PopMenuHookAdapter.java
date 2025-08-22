package com.tplink.apps.feature.advanced.more.firewall.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/firewall/adapter/PopMenuHookAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/tplink/apps/feature/advanced/more/firewall/adapter/a;", "", "position", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "Landroid/content/Context;", "context", "", "list", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class PopMenuHookAdapter extends ArrayAdapter<a> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopMenuHookAdapter(@NotNull Context context, @NotNull List<a> list) {
        super(context, c.d.mp_ad_layout_pop_menu_hook, c.C0293c.title, list);
        f0.p(context, "context");
        f0.p(list, "list");
    }

    @NotNull
    public View getView(int i10, @Nullable View view, @NotNull ViewGroup viewGroup) {
        f0.p(viewGroup, "parent");
        View view2 = super.getView(i10, view, viewGroup);
        f0.o(view2, "super.getView(position, convertView, parent)");
        a aVar = (a) getItem(i10);
        if (aVar != null) {
            TextView textView = (TextView) view2.findViewById(c.C0293c.title);
            textView.setMaxLines(Integer.MAX_VALUE);
            if (aVar.g() == 0) {
                textView.setText(aVar.f());
                g.g(view2).r(new PopMenuHookAdapter$getView$1$1(aVar));
            } else {
                textView.setText(aVar.g());
            }
            ((ImageView) view2.findViewById(c.C0293c.icon)).setVisibility(aVar.h() ? 0 : 4);
            g.g(view2).f(new PopMenuHookAdapter$getView$1$2(aVar)).g();
        }
        return view2;
    }
}
