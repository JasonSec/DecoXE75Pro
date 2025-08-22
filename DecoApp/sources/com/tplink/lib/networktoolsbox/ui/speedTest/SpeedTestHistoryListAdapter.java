package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.shape.n;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.speedTest.g;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.l;
import ic.h1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0015\u0019B1\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0017J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0014\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00110%j\b\u0012\u0004\u0012\u00020\u0011`&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$b;", "", "speed", "i", "Landroid/view/ViewGroup;", "parent", "", "viewType", "m", "holder", "position", "Lkotlin/d1;", "k", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "list", "n", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "b", "Lgm/l;", "expandBlock", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$a;", "c", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$a;", "listener", "d", "Lkotlin/p;", "j", "()F", "originSpeedBarWidth", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "mList", "<init>", "(Landroid/content/Context;Lgm/l;Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestHistoryListAdapter extends RecyclerView.Adapter<b> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f54635a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final l<SpeedTestHistoryItem, d1> f54636b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final a f54637c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f54638d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<SpeedTestHistoryItem> f54639e;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$a;", "", "Landroid/view/View;", "view", "", "touchX", "touchY", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "item", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view, float f10, float f11, @NotNull SpeedTestHistoryItem speedTestHistoryItem);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lic/h1;", "I", "Lic/h1;", "S", "()Lic/h1;", "binding", "<init>", "(Lic/h1;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final h1 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull h1 h1Var) {
            super(h1Var.getRoot());
            f0.p(h1Var, "binding");
            this.I = h1Var;
        }

        @NotNull
        public final h1 S() {
            return this.I;
        }
    }

    public SpeedTestHistoryListAdapter(@NotNull Context context, @Nullable l<? super SpeedTestHistoryItem, d1> lVar, @Nullable a aVar) {
        f0.p(context, "context");
        this.f54635a = context;
        this.f54636b = lVar;
        this.f54637c = aVar;
        this.f54638d = r.a(new SpeedTestHistoryListAdapter$originSpeedBarWidth$2(this));
        this.f54639e = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SpeedTestHistoryListAdapter(Context context, l lVar, a aVar, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : lVar, aVar);
    }

    private final float i(float f10) {
        float f11;
        String str;
        float floatValue;
        int intValue;
        Object obj;
        int i10;
        float f12;
        float f13;
        Object obj2;
        String str2;
        ArrayList s10 = CollectionsKt__CollectionsKt.s(0, 5, 15, 25, 75, 150, 500);
        float j10 = j() / 6.0f;
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        if (f10 <= ((float) ((Number) s10.get(0)).intValue()) || f10 > ((float) ((Number) s10.get(1)).intValue())) {
            if (f10 <= ((float) ((Number) s10.get(1)).intValue()) || f10 > ((float) ((Number) s10.get(2)).intValue())) {
                if (f10 > ((float) ((Number) s10.get(2)).intValue()) && f10 <= ((float) ((Number) s10.get(3)).intValue())) {
                    f13 = ((float) 2) * j10;
                    Object obj3 = s10.get(2);
                    str2 = "speedList[2]";
                    f0.o(obj3, str2);
                    f12 = j10 * (f10 - ((Number) obj3).floatValue());
                    i10 = ((Number) s10.get(3)).intValue();
                    obj2 = s10.get(2);
                } else if (f10 <= ((float) ((Number) s10.get(3)).intValue()) || f10 > ((float) ((Number) s10.get(4)).intValue())) {
                    if (f10 > ((float) ((Number) s10.get(4)).intValue()) && f10 <= ((float) ((Number) s10.get(5)).intValue())) {
                        f11 = ((float) 4) * j10;
                        Object obj4 = s10.get(4);
                        str = "speedList[4]";
                        f0.o(obj4, str);
                        floatValue = j10 * (f10 - ((Number) obj4).floatValue());
                        intValue = ((Number) s10.get(5)).intValue();
                        obj = s10.get(4);
                    } else if (f10 <= ((float) ((Number) s10.get(5)).intValue()) || f10 > ((float) ((Number) s10.get(6)).intValue())) {
                        return j();
                    } else {
                        f11 = ((float) 5) * j10;
                        Object obj5 = s10.get(5);
                        str = "speedList[5]";
                        f0.o(obj5, str);
                        floatValue = j10 * (f10 - ((Number) obj5).floatValue());
                        intValue = ((Number) s10.get(6)).intValue();
                        obj = s10.get(5);
                    }
                    f0.o(obj2, str);
                } else {
                    f13 = ((float) 3) * j10;
                    Object obj6 = s10.get(3);
                    str2 = "speedList[3]";
                    f0.o(obj6, str2);
                    f12 = j10 * (f10 - ((Number) obj6).floatValue());
                    i10 = ((Number) s10.get(4)).intValue();
                    obj2 = s10.get(3);
                }
                f0.o(obj2, str2);
            } else {
                f13 = ((float) 1) * j10;
                Object obj7 = s10.get(1);
                f0.o(obj7, "speedList[1]");
                f12 = j10 * (f10 - ((Number) obj7).floatValue());
                i10 = ((Number) s10.get(2)).intValue();
                obj2 = s10.get(1);
                f0.o(obj2, "speedList[1]");
            }
            return f13 + (f12 / ((float) (i10 - ((Number) obj2).intValue())));
        }
        float f14 = j10 * f10;
        Object obj8 = s10.get(1);
        f0.o(obj8, "speedList[1]");
        return f14 / ((Number) obj8).floatValue();
    }

    private final float j() {
        return ((Number) this.f54638d.getValue()).floatValue();
    }

    /* access modifiers changed from: private */
    public static final boolean l(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        f0.p(floatRef, "$currentTouchX");
        f0.p(floatRef2, "$currentTouchY");
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    public int getItemCount() {
        return this.f54639e.size();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: k */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        h1 S = bVar.S();
        SpeedTestHistoryItem speedTestHistoryItem = this.f54639e.get(i10);
        f0.o(speedTestHistoryItem, "mList[position]");
        SpeedTestHistoryItem speedTestHistoryItem2 = speedTestHistoryItem;
        TextView textView = S.f66450m;
        g.a aVar = g.f54651a;
        textView.setText(aVar.a(speedTestHistoryItem2.getPing(), this.f54635a));
        S.f66448k.setText(aVar.b(speedTestHistoryItem2.getDownload(), this.f54635a));
        S.f66454q.setText(aVar.b(speedTestHistoryItem2.getUpload(), this.f54635a));
        float i11 = i(speedTestHistoryItem2.getDownload());
        ViewGroup.LayoutParams layoutParams = S.f66441d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) i11;
        }
        int i12 = 8;
        S.f66441d.setVisibility(i11 < 1.0f ? 8 : 0);
        float i13 = i(speedTestHistoryItem2.getUpload());
        ViewGroup.LayoutParams layoutParams2 = S.f66455r.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = (int) i13;
        }
        S.f66455r.setVisibility(i13 < 1.0f ? 8 : 0);
        S.f66443f.setImageDrawable(e.a.b(this.f54635a, speedTestHistoryItem2.isExpand() ? c.h.tools_drop_up : c.h.tools_drop_down));
        S.f66443f.setVisibility(speedTestHistoryItem2.getShowTriangle() ? 0 : 8);
        ImageView imageView = S.f66443f;
        f0.o(imageView, "binding.ivTriangle");
        ExtensionKt.W(imageView, new SpeedTestHistoryListAdapter$onBindViewHolder$1(this, speedTestHistoryItem2, (kotlin.coroutines.c<? super SpeedTestHistoryListAdapter$onBindViewHolder$1>) null));
        n.b bVar2 = new n.b();
        float dimension = this.f54635a.getResources().getDimension(c.g.tools_common_card_radius);
        float f10 = speedTestHistoryItem2.getShowSSID() ? dimension : 0.0f;
        if (!speedTestHistoryItem2.getShowTriangle() && (!speedTestHistoryItem2.getShowSSID() || !speedTestHistoryItem2.isSingle())) {
            dimension = 0.0f;
        }
        S.f66439b.setShapeAppearanceModel(bVar2.K(f10).P(f10).x(dimension).C(dimension).m());
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        S.f66442e.setOnTouchListener(new d(floatRef, floatRef2));
        ImageView imageView2 = S.f66442e;
        f0.o(imageView2, "binding.ivDelete");
        ExtensionKt.W(imageView2, new SpeedTestHistoryListAdapter$onBindViewHolder$3(this, S, floatRef, floatRef2, speedTestHistoryItem2, (kotlin.coroutines.c<? super SpeedTestHistoryListAdapter$onBindViewHolder$3>) null));
        S.f66445h.setVisibility(speedTestHistoryItem2.getShowSectionDivider() ? 0 : 8);
        S.f66451n.setText(speedTestHistoryItem2.getSsid());
        Group group = S.f66446i;
        if (speedTestHistoryItem2.getShowSSID()) {
            i12 = 0;
        }
        group.setVisibility(i12);
        S.f66452o.setText(speedTestHistoryItem2.getTime());
    }

    @NotNull
    /* renamed from: m */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        h1 d10 = h1.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n               …rent, false\n            )");
        return new b(d10);
    }

    public final void n(@NotNull List<SpeedTestHistoryItem> list) {
        f0.p(list, "list");
        this.f54639e.clear();
        this.f54639e.addAll(list);
        notifyDataSetChanged();
    }
}
