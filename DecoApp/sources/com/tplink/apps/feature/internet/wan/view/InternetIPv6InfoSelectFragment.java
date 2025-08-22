package com.tplink.apps.feature.internet.wan.view;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import o7.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q7.e;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002+,B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/k;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "y3", "A3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment$b;", "listener", "C3", "Lq7/e;", "x2", "Lkotlin/p;", "z3", "()Lq7/e;", "mAdapter", "y2", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment$b;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "O2", "Ljava/util/ArrayList;", "mIPv6SettingParams", "V2", "I", "titleId", "w3", "Ljava/lang/Integer;", "defaultSelectedParam", "<init>", "()V", "E3", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetIPv6InfoSelectFragment extends Hilt_InternetIPv6InfoSelectFragment<k> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "param_list";
    @NotNull
    private static final String M3 = "param_page_title";
    @NotNull
    private static final String M4 = "param_default_selected";
    private static c S4;
    @NotNull
    private final ArrayList<Integer> O2 = new ArrayList<>();
    private int V2 = c.d.mp_wl_internet_connection_type;
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private Integer f31464w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31465x2 = r.a(new InternetIPv6InfoSelectFragment$mAdapter$2(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private b f31466y2;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment$a;", "", "", "titleId", "", "params", "defaultSelectedParam", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment;", "a", "(ILjava/util/List;Ljava/lang/Integer;)Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment;", "", "PARAM_DEFAULT_SELECTED", "Ljava/lang/String;", "PARAM_LIST", "PARAM_PAGE_TITLE", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetIPv6InfoSelectFragment a(int i10, @NotNull List<Integer> list, @Nullable Integer num) {
            f0.p(list, "params");
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            bundle.putInt(InternetIPv6InfoSelectFragment.M3, i10);
            bundle.putIntegerArrayList(InternetIPv6InfoSelectFragment.E4, arrayList);
            if (num != null) {
                bundle.putInt(InternetIPv6InfoSelectFragment.M4, num.intValue());
            }
            InternetIPv6InfoSelectFragment internetIPv6InfoSelectFragment = new InternetIPv6InfoSelectFragment();
            internetIPv6InfoSelectFragment.setArguments(bundle);
            return internetIPv6InfoSelectFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment$b;", "", "", "param", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(int i10);
    }

    private final void A3() {
        C2(Integer.valueOf(this.V2));
        ((k) Y2()).f33945b.setAdapter(z3());
        z3().j(this.O2);
        z3().l(this.f31464w3);
        z3().k(new x0(this));
    }

    /* access modifiers changed from: private */
    public static final void B3(InternetIPv6InfoSelectFragment internetIPv6InfoSelectFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6InfoSelectFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(internetIPv6InfoSelectFragment, "this$0");
            internetIPv6InfoSelectFragment.h2(Boolean.valueOf(!f0.g((Integer) view.getTag(), internetIPv6InfoSelectFragment.f31464w3)));
        }
    }

    private final void y3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V2 = arguments.getInt(M3);
            ArrayList<Integer> arrayList = this.O2;
            ArrayList<Integer> integerArrayList = arguments.getIntegerArrayList(E4);
            if (integerArrayList == null) {
                integerArrayList = new ArrayList<>();
            } else {
                f0.o(integerArrayList, "getIntegerArrayList(PARAM_LIST) ?: ArrayList()");
            }
            arrayList.addAll(integerArrayList);
            this.f31464w3 = Integer.valueOf(arguments.getInt(M4));
        }
    }

    private final e z3() {
        return (e) this.f31465x2.getValue();
    }

    public final void C3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31466y2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_param_select));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        b bVar = this.f31466y2;
        if (bVar != null) {
            Integer f10 = z3().f();
            bVar.a(f10 != null ? f10.intValue() : c.d.mp_wl_stateful);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        y3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x3 */
    public k G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k a10 = k.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
