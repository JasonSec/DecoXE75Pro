package com.tplink.libtpinappmessaging.view.banner.utils;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.view.banner.Banner;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u000bB!\u0012\u000e\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u001f\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/utils/ScrollSpeedManger;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$x;", "state", "", "position", "Lkotlin/d1;", "smoothScrollToPosition", "Lcom/tplink/libtpinappmessaging/view/banner/Banner;", "a", "Lcom/tplink/libtpinappmessaging/view/banner/Banner;", "l", "()Lcom/tplink/libtpinappmessaging/view/banner/Banner;", "banner", "linearLayoutManager", "<init>", "(Lcom/tplink/libtpinappmessaging/view/banner/Banner;Landroidx/recyclerview/widget/LinearLayoutManager;)V", "b", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class ScrollSpeedManger extends LinearLayoutManager {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f55876b = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Banner<?, ?> f55877a;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/utils/ScrollSpeedManger$a;", "", "Lcom/tplink/libtpinappmessaging/view/banner/Banner;", "banner", "Lkotlin/d1;", "a", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Banner<?, ?> banner) {
            Class<ViewPager2> cls = ViewPager2.class;
            f0.p(banner, HitTask.PushType.BANNER);
            if (banner.getScrollTime() >= 100) {
                try {
                    ViewPager2 viewPager2 = banner.getViewPager2();
                    View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
                    if (childAt != null) {
                        RecyclerView recyclerView = (RecyclerView) childAt;
                        recyclerView.setOverScrollMode(2);
                        ScrollSpeedManger scrollSpeedManger = new ScrollSpeedManger(banner, (LinearLayoutManager) recyclerView.getLayoutManager());
                        recyclerView.setLayoutManager(scrollSpeedManger);
                        Field declaredField = cls.getDeclaredField("mLayoutManager");
                        f0.o(declaredField, "ViewPager2::class.java.g…edField(\"mLayoutManager\")");
                        declaredField.setAccessible(true);
                        declaredField.set(viewPager2, scrollSpeedManger);
                        Field declaredField2 = cls.getDeclaredField("mPageTransformerAdapter");
                        f0.o(declaredField2, "ViewPager2::class.java.g…mPageTransformerAdapter\")");
                        declaredField2.setAccessible(true);
                        Object obj = declaredField2.get(viewPager2);
                        if (obj != null) {
                            Field declaredField3 = obj.getClass().getDeclaredField("mLayoutManager");
                            f0.o(declaredField3, "aClass.getDeclaredField(\"mLayoutManager\")");
                            declaredField3.setAccessible(true);
                            declaredField3.set(obj, scrollSpeedManger);
                        }
                        Field declaredField4 = cls.getDeclaredField("mScrollEventAdapter");
                        f0.o(declaredField4, "ViewPager2::class.java.g…ld(\"mScrollEventAdapter\")");
                        declaredField4.setAccessible(true);
                        Object obj2 = declaredField4.get(viewPager2);
                        if (obj2 != null) {
                            Field declaredField5 = obj2.getClass().getDeclaredField("mLayoutManager");
                            f0.o(declaredField5, "aClass.getDeclaredField(\"mLayoutManager\")");
                            declaredField5.setAccessible(true);
                            declaredField5.set(obj2, scrollSpeedManger);
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0005"}, d2 = {"com/tplink/libtpinappmessaging/view/banner/utils/ScrollSpeedManger$b", "Landroidx/recyclerview/widget/r;", "", "dx", "x", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b extends r {

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ ScrollSpeedManger f55878x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ScrollSpeedManger scrollSpeedManger, Context context) {
            super(context);
            this.f55878x = scrollSpeedManger;
        }

        /* access modifiers changed from: protected */
        public int x(int i10) {
            return this.f55878x.l().getScrollTime();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ScrollSpeedManger(@org.jetbrains.annotations.NotNull com.tplink.libtpinappmessaging.view.banner.Banner<?, ?> r3, @org.jetbrains.annotations.Nullable androidx.recyclerview.widget.LinearLayoutManager r4) {
        /*
            r2 = this;
            java.lang.String r0 = "banner"
            kotlin.jvm.internal.f0.p(r3, r0)
            android.content.Context r0 = r3.getContext()
            kotlin.jvm.internal.f0.m(r4)
            int r4 = r4.getOrientation()
            r1 = 0
            r2.<init>(r0, r4, r1)
            r2.f55877a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.banner.utils.ScrollSpeedManger.<init>(com.tplink.libtpinappmessaging.view.banner.Banner, androidx.recyclerview.widget.LinearLayoutManager):void");
    }

    @JvmStatic
    public static final void m(@NotNull Banner<?, ?> banner) {
        f55876b.a(banner);
    }

    @NotNull
    public final Banner<?, ?> l() {
        return this.f55877a;
    }

    public void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @Nullable RecyclerView.x xVar, int i10) {
        f0.p(recyclerView, "recyclerView");
        b bVar = new b(this, recyclerView.getContext());
        bVar.q(i10);
        startSmoothScroll(bVar);
    }
}
