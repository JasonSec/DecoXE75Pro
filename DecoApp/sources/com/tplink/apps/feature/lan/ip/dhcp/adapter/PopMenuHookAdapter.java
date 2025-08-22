package com.tplink.apps.feature.lan.ip.dhcp.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/adapter/PopMenuHookAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/tplink/apps/feature/lan/ip/dhcp/adapter/c;", "", "position", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "Landroid/content/Context;", "context", "", "list", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class PopMenuHookAdapter extends ArrayAdapter<c> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopMenuHookAdapter(@NotNull Context context, @NotNull List<c> list) {
        super(context, c.C0297c.mp_wl_layout_pop_menu_hook, c.b.title, list);
        f0.p(context, "context");
        f0.p(list, "list");
    }

    @NotNull
    public View getView(int i10, @Nullable View view, @NotNull ViewGroup viewGroup) {
        f0.p(viewGroup, "parent");
        View view2 = super.getView(i10, view, viewGroup);
        f0.o(view2, "super.getView(position, convertView, parent)");
        c cVar = (c) getItem(i10);
        if (cVar != null) {
            TextView textView = (TextView) view2.findViewById(c.b.title);
            textView.setMaxLines(Integer.MAX_VALUE);
            if (cVar.g() == 0) {
                textView.setText(cVar.f());
            } else {
                textView.setText(cVar.g());
            }
            ((ImageView) view2.findViewById(c.b.icon)).setVisibility(cVar.h() ? 0 : 4);
            g.g(view2).f(new PopMenuHookAdapter$getView$1$1(cVar));
        }
        return view2;
    }
}
