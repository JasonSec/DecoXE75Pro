package ac;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;
import gm.l;
import ic.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B.\u0012%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR1\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0018j\b\u0012\u0004\u0012\u00020\u000e`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lac/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lac/b$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "holder", "position", "Lkotlin/d1;", "f", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "list", "i", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "a", "Lgm/l;", "clickBlock", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mList", "<init>", "(Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<a> {

    /* renamed from: c  reason: collision with root package name */
    private static c f53461c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final l<CameraDevicesItem, d1> f53462a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<CameraDevicesItem> f53463b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lac/b$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lic/u;", "I", "Lic/u;", "S", "()Lic/u;", "binding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final u I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            u a10 = u.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final u S() {
            return this.I;
        }
    }

    public b() {
        this((l) null, 1, (kotlin.jvm.internal.u) null);
    }

    public b(@Nullable l<? super CameraDevicesItem, d1> lVar) {
        this.f53462a = lVar;
        this.f53463b = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(l lVar, int i10, kotlin.jvm.internal.u uVar) {
        this((i10 & 1) != 0 ? null : lVar);
    }

    /* access modifiers changed from: private */
    public static final void g(b bVar, CameraDevicesItem cameraDevicesItem, View view) {
        if (f53461c == null) {
            f53461c = new c();
        }
        if (!f53461c.b(d.b("com/tplink/lib/networktoolsbox/common/adapter/camera_detection/CameraDetectionAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            f0.p(cameraDevicesItem, "$detectedCameraItem");
            l<CameraDevicesItem, d1> lVar = bVar.f53462a;
            if (lVar != null) {
                lVar.invoke(cameraDevicesItem);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        CameraDevicesItem cameraDevicesItem = this.f53463b.get(i10);
        f0.o(cameraDevicesItem, "mList[position]");
        CameraDevicesItem cameraDevicesItem2 = cameraDevicesItem;
        TPThreeLineItemView tPThreeLineItemView = aVar.S().f66832b;
        tPThreeLineItemView.setStartIcon(cameraDevicesItem2.getType());
        tPThreeLineItemView.getTitle().setText(cameraDevicesItem2.getName());
        tPThreeLineItemView.getTitle().setTextSize(16.0f);
        tPThreeLineItemView.setContentText(cameraDevicesItem2.getIp());
        tPThreeLineItemView.getContent().setTextSize(14.0f);
        tPThreeLineItemView.getDetail().setText(cameraDevicesItem2.getBrand());
        tPThreeLineItemView.getDetail().setTextSize(14.0f);
        tPThreeLineItemView.setEndIcon(c.h.tools_ic_next_gray_rtl);
        tPThreeLineItemView.K(false);
        aVar.f13134a.setOnClickListener(new a(this, cameraDevicesItem2));
    }

    public int getItemCount() {
        return this.f53463b.size();
    }

    @NotNull
    /* renamed from: h */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.l.tools_adapter_camera_detection, viewGroup, false);
        f0.o(inflate, "from(parent.context)\n   …detection, parent, false)");
        return new a(inflate);
    }

    public final void i(@NotNull List<CameraDevicesItem> list) {
        f0.p(list, "list");
        this.f53463b.clear();
        this.f53463b.addAll(list);
        notifyDataSetChanged();
    }
}
