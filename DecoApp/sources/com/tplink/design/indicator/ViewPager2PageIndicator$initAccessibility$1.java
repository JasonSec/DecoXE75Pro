package com.tplink.design.indicator;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ViewPager2PageIndicator$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ ViewPager2 $viewPager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ViewPager2PageIndicator$initAccessibility$1(ViewPager2 viewPager2) {
        super(0);
        this.$viewPager = viewPager2;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$viewPager.getContext().getString(b.o.tpds_page_control);
        f0.o(string, "viewPager.context.getStr…string.tpds_page_control)");
        Context context = this.$viewPager.getContext();
        int i10 = b.o.tpds_page_control_tips;
        RecyclerView.Adapter adapter = this.$viewPager.getAdapter();
        f0.m(adapter);
        String string2 = context.getString(i10, new Object[]{String.valueOf(this.$viewPager.getCurrentItem() + 1), String.valueOf(adapter.getItemCount())});
        f0.o(string2, "viewPager.context.getStr…r!!.itemCount.toString())");
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
