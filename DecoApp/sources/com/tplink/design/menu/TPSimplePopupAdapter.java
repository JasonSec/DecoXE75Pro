package com.tplink.design.menu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/design/menu/TPSimplePopupAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/tplink/design/menu/TPSimplePopupMenuItem;", "context", "Landroid/content/Context;", "objects", "", "(Landroid/content/Context;Ljava/util/List;)V", "getView", "Landroid/view/View;", "position", "", "convertView", "parent", "Landroid/view/ViewGroup;", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TPSimplePopupAdapter extends ArrayAdapter<TPSimplePopupMenuItem> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TPSimplePopupAdapter(@NotNull Context context, @NotNull List<TPSimplePopupMenuItem> list) {
        super(context, b.k.tpds_popup_window_item, b.h.title, list);
        f0.p(context, "context");
        f0.p(list, "objects");
    }

    @NotNull
    public View getView(int i10, @Nullable View view, @NotNull ViewGroup viewGroup) {
        f0.p(viewGroup, "parent");
        View view2 = super.getView(i10, view, viewGroup);
        f0.o(view2, "super.getView(position, convertView, parent)");
        TPSimplePopupMenuItem tPSimplePopupMenuItem = (TPSimplePopupMenuItem) getItem(i10);
        if (tPSimplePopupMenuItem != null) {
            TextView textView = (TextView) view2.findViewById(b.h.title);
            ImageView imageView = (ImageView) view2.findViewById(b.h.icon);
            if (tPSimplePopupMenuItem.m() == 0) {
                textView.setText(tPSimplePopupMenuItem.l());
            } else {
                textView.setText(tPSimplePopupMenuItem.m());
            }
            imageView.setImageResource(tPSimplePopupMenuItem.j());
            imageView.setVisibility(tPSimplePopupMenuItem.j() == 0 ? 8 : 0);
            g.g(view2).f(new TPSimplePopupAdapter$getView$1$1(tPSimplePopupMenuItem)).r(new TPSimplePopupAdapter$getView$1$2(tPSimplePopupMenuItem, textView));
        }
        return view2;
    }
}
