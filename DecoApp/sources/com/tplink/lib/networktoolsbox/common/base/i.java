package com.tplink.lib.networktoolsbox.common.base;

import ac.b;
import android.view.View;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/i;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f53995a = new a((u) null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u001e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/i$a;", "", "Landroid/view/View;", "view", "", "visible", "Lkotlin/d1;", "b", "c", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "items", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @BindingAdapter({"cameraItem"})
        public final void a(@NotNull RecyclerView recyclerView, @NotNull List<CameraDevicesItem> list) {
            f0.p(recyclerView, "recyclerView");
            f0.p(list, "items");
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            f0.n(adapter, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.common.adapter.camera_detection.CameraDetectionAdapter");
            ((b) adapter).i(list);
        }

        @JvmStatic
        @BindingAdapter({"visibleOrGone"})
        public final void b(@NotNull View view, boolean z10) {
            f0.p(view, "view");
            view.setVisibility(z10 ? 0 : 8);
        }

        @JvmStatic
        @BindingAdapter({"visibleOrInvisible"})
        public final void c(@NotNull View view, boolean z10) {
            f0.p(view, "view");
            view.setVisibility(z10 ? 0 : 4);
        }
    }

    @JvmStatic
    @BindingAdapter({"cameraItem"})
    public static final void a(@NotNull RecyclerView recyclerView, @NotNull List<CameraDevicesItem> list) {
        f53995a.a(recyclerView, list);
    }

    @JvmStatic
    @BindingAdapter({"visibleOrGone"})
    public static final void b(@NotNull View view, boolean z10) {
        f53995a.b(view, z10);
    }

    @JvmStatic
    @BindingAdapter({"visibleOrInvisible"})
    public static final void c(@NotNull View view, boolean z10) {
        f53995a.c(view, z10);
    }
}
