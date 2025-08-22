package com.tplink.apps.feature.advanced.more.mountingguide.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import k7.o;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u0012B'\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$b;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "holder", "position", "Lkotlin/d1;", "g", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$a;", "b", "Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$a;", "callback", "", "", "c", "Ljava/util/List;", "placeList", "deviceTypeList", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$a;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class DeviceMountAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private static c f30082d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f30083a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final a f30084b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private List<String> f30085c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$a;", "", "", "type", "Lkotlin/d1;", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/card/TPConstraintCardView;", "I", "Lcom/tplink/design/card/TPConstraintCardView;", "S", "()Lcom/tplink/design/card/TPConstraintCardView;", "V", "(Lcom/tplink/design/card/TPConstraintCardView;)V", "card", "Lcom/tplink/design/list/TPSingleLineItemView;", "J", "Lcom/tplink/design/list/TPSingleLineItemView;", "U", "()Lcom/tplink/design/list/TPSingleLineItemView;", "X", "(Lcom/tplink/design/list/TPSingleLineItemView;)V", "deviceName", "Landroid/widget/ImageView;", "K", "Landroid/widget/ImageView;", "T", "()Landroid/widget/ImageView;", "W", "(Landroid/widget/ImageView;)V", "deviceImg", "Lk7/o;", "binding", "<init>", "(Lk7/o;)V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private TPConstraintCardView I;
        @NotNull
        private TPSingleLineItemView J;
        @NotNull
        private ImageView K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull o oVar) {
            super(oVar.getRoot());
            f0.p(oVar, "binding");
            TPConstraintCardView tPConstraintCardView = oVar.f33756b;
            f0.o(tPConstraintCardView, "binding.deviceTypeCard");
            this.I = tPConstraintCardView;
            TPSingleLineItemView tPSingleLineItemView = oVar.f33758d;
            f0.o(tPSingleLineItemView, "binding.deviceTypeSl");
            this.J = tPSingleLineItemView;
            ImageView imageView = oVar.f33757c;
            f0.o(imageView, "binding.deviceTypeIv");
            this.K = imageView;
        }

        @NotNull
        public final TPConstraintCardView S() {
            return this.I;
        }

        @NotNull
        public final ImageView T() {
            return this.K;
        }

        @NotNull
        public final TPSingleLineItemView U() {
            return this.J;
        }

        public final void V(@NotNull TPConstraintCardView tPConstraintCardView) {
            f0.p(tPConstraintCardView, "<set-?>");
            this.I = tPConstraintCardView;
        }

        public final void W(@NotNull ImageView imageView) {
            f0.p(imageView, "<set-?>");
            this.K = imageView;
        }

        public final void X(@NotNull TPSingleLineItemView tPSingleLineItemView) {
            f0.p(tPSingleLineItemView, "<set-?>");
            this.J = tPSingleLineItemView;
        }
    }

    public DeviceMountAdapter(@NotNull Context context, @NotNull List<String> list, @Nullable a aVar) {
        f0.p(context, "context");
        f0.p(list, "deviceTypeList");
        this.f30083a = context;
        this.f30084b = aVar;
        this.f30085c = list;
    }

    /* access modifiers changed from: private */
    public static final void h(DeviceMountAdapter deviceMountAdapter, View view) {
        if (f30082d == null) {
            f30082d = new c();
        }
        if (!f30082d.b(d.b("com/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(deviceMountAdapter, "this$0");
            a aVar = deviceMountAdapter.f30084b;
            if (aVar != null) {
                aVar.a("OUTDOOR");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void i(DeviceMountAdapter deviceMountAdapter, View view) {
        if (f30082d == null) {
            f30082d = new c();
        }
        if (!f30082d.b(d.b("com/tplink/apps/feature/advanced/more/mountingguide/adapter/DeviceMountAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(deviceMountAdapter, "this$0");
            a aVar = deviceMountAdapter.f30084b;
            if (aVar != null) {
                aVar.a("POE");
            }
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        TPConstraintCardView S;
        View.OnClickListener bVar2;
        f0.p(bVar, "holder");
        bVar.U().setEnabled(false);
        g.g(bVar.S()).r(new DeviceMountAdapter$onBindViewHolder$1(bVar)).g();
        String str = this.f30085c.get(i10);
        if (f0.g(str, "OUTDOOR")) {
            bVar.U().setTitleText(c.g.mp_ad_hx510_outdoor);
            bVar.T().setImageResource(c.e.mp_ad_ic_outdoor_device);
            S = bVar.S();
            bVar2 = new a(this);
        } else if (f0.g(str, "POE")) {
            bVar.U().setTitleText(c.g.mp_ad_hx510_poe);
            bVar.T().setImageResource(c.e.mp_ad_ic_poe_device);
            S = bVar.S();
            bVar2 = new b(this);
        } else {
            return;
        }
        S.setOnClickListener(bVar2);
    }

    public int getItemCount() {
        return this.f30085c.size();
    }

    @NotNull
    /* renamed from: j */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        o d10 = o.d(LayoutInflater.from(this.f30083a), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f…(context), parent, false)");
        return new b(d10);
    }
}
