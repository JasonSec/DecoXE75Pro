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
import o7.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002()B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006*"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo7/k;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "y3", "z3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment$b;", "listener", "B3", "x2", "Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment$b;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "y2", "Ljava/util/ArrayList;", "connectionTypeList", "", "O2", "I", "titleId", "V2", "Ljava/lang/String;", "defaultSelectedType", "w3", "currentSelectedType", "<init>", "()V", "E3", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetConnectionTypeFragment extends Hilt_InternetConnectionTypeFragment<k> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "connection_type_list";
    @NotNull
    private static final String M3 = "page_title";
    @NotNull
    private static final String M4 = "default_selected_type";
    private static c S4;
    private int O2 = c.d.mp_wl_internet_connection_type;
    @Nullable
    private String V2;
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private String f31399w3;
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    private b f31400x2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final ArrayList<String> f31401y2 = new ArrayList<>();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment$a;", "", "", "titleId", "", "", "connectionTypeList", "defaultSelectedType", "Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment;", "a", "CONNECTION_TYPE_LIST", "Ljava/lang/String;", "DEFAULT_SELECTED_TYPE", "PAGE_TITLE", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final InternetConnectionTypeFragment a(int i10, @NotNull List<String> list, @Nullable String str) {
            f0.p(list, "connectionTypeList");
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            bundle.putInt(InternetConnectionTypeFragment.M3, i10);
            bundle.putStringArrayList(InternetConnectionTypeFragment.E4, arrayList);
            bundle.putString(InternetConnectionTypeFragment.M4, str);
            InternetConnectionTypeFragment internetConnectionTypeFragment = new InternetConnectionTypeFragment();
            internetConnectionTypeFragment.setArguments(bundle);
            return internetConnectionTypeFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment$b;", "", "", "param", "Lkotlin/d1;", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull String str);
    }

    /* access modifiers changed from: private */
    public static final void A3(InternetConnectionTypeFragment internetConnectionTypeFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetConnectionTypeFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(internetConnectionTypeFragment, "this$0");
            String str = (String) view.getTag();
            internetConnectionTypeFragment.f31399w3 = str;
            internetConnectionTypeFragment.h2(Boolean.valueOf(!f0.g(str, internetConnectionTypeFragment.V2)));
        }
    }

    private final void y3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O2 = arguments.getInt(M3);
            ArrayList<String> arrayList = this.f31401y2;
            ArrayList<String> stringArrayList = arguments.getStringArrayList(E4);
            if (stringArrayList == null) {
                stringArrayList = new ArrayList<>();
            } else {
                f0.o(stringArrayList, "getStringArrayList(CONNE…TYPE_LIST) ?: ArrayList()");
            }
            arrayList.addAll(stringArrayList);
            this.V2 = arguments.getString(M4);
        }
    }

    private final void z3() {
        C2(Integer.valueOf(this.O2));
        q7.b bVar = new q7.b(this.f31401y2, this.V2);
        ((k) Y2()).f33945b.setAdapter(bVar);
        bVar.j(new b(this));
    }

    public final void B3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31400x2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        R1(false);
        setCancelable(false);
        S1(Integer.valueOf(c.C0296c.mp_wl_fragment_multiwan_param_select));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        b bVar = this.f31400x2;
        if (bVar != null) {
            String str = this.f31399w3;
            if (str == null) {
                str = "";
            }
            bVar.a(str);
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        y3();
        z3();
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
