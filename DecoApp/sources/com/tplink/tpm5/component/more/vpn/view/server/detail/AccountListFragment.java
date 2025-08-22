package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.extentions.f;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.VPNAccountRemoveParams;
import com.tplink.tpm5.component.more.vpn.view.server.detail.AccountItemFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import ej.b;
import gk.zl;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002EFB\u0007¢\u0006\u0004\bB\u0010CJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u001a\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010!\u001a\u00020\u0003H\u0016J\u0012\u0010\"\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u000e\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0002@\u0002X.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010>¨\u0006G"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/zl;", "Lkotlin/d1;", "V3", "W3", "q4", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "serverList", "v4", "w4", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "account", "p4", "", "action", "U3", "c4", "i4", "f4", "clientMaxCount", "j4", "Landroid/view/View;", "v", "d4", "m4", "a4", "Landroid/os/Bundle;", "savedInstanceState", "L2", "container", "Q3", "onStop", "q3", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "listener", "b4", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "V1", "Lkotlin/p;", "T3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "viewModel", "b2", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/a;", "i2", "Lcom/tplink/tpm5/component/more/vpn/adapter/server/a;", "accountAdapter", "", "v2", "Z", "isAddServer", "", "w2", "Ljava/lang/String;", "vpnType", "x2", "Ljava/util/List;", "accountList", "y2", "I", "clientCount", "O2", "accountMaxCount", "<init>", "()V", "V2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountListFragment extends BaseMvvmModalSheet<zl> {
    @NotNull
    private static final String E3 = "ACCOUNT_LIST";
    @NotNull
    private static final String E4 = "CLIENT_COUNT";
    @NotNull
    private static final String M3 = "IS_ADD_SERVER";
    @NotNull
    private static final String M4 = "ACCOUNT_MAX_COUNT";
    private static sb.c S4 = null;
    @NotNull
    public static final a V2 = new a((u) null);
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private static final String f69974w3 = "VPN_TYPE";
    private int O2 = 16;
    @NotNull
    private final p V1 = r.a(new AccountListFragment$viewModel$2(this));

    /* renamed from: b2  reason: collision with root package name */
    private b f69975b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public com.tplink.tpm5.component.more.vpn.adapter.server.a f69976i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f69977v2 = true;

    /* renamed from: w2  reason: collision with root package name */
    private String f69978w2;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public List<AccountBean> f69979x2;

    /* renamed from: y2  reason: collision with root package name */
    private int f69980y2;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J>\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$a;", "", "", "clientCount", "maxAccount", "Ljava/util/ArrayList;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "Lkotlin/collections/ArrayList;", "list", "", "vpnType", "", "isAddServer", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment;", "a", "ACCOUNT_LIST", "Ljava/lang/String;", "ACCOUNT_MAX_COUNT", "CLIENT_COUNT", "IS_ADD_SERVER", "VPN_TYPE", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final AccountListFragment a(int i10, int i11, @NotNull ArrayList<AccountBean> arrayList, @NotNull String str, boolean z10) {
            f0.p(arrayList, "list");
            f0.p(str, "vpnType");
            AccountListFragment accountListFragment = new AccountListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VPN_TYPE", str);
            bundle.putParcelableArrayList(AccountListFragment.E3, arrayList);
            bundle.putBoolean(AccountListFragment.M3, z10);
            bundle.putInt(AccountListFragment.E4, i10);
            bundle.putInt(AccountListFragment.M4, i11);
            accountListFragment.setArguments(bundle);
            return accountListFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$b;", "", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "list", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull List<AccountBean> list);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$c", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/AccountItemFragment$b;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "item", "Lkotlin/d1;", "a", "c", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements AccountItemFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountListFragment f69981a;

        c(AccountListFragment accountListFragment) {
            this.f69981a = accountListFragment;
        }

        public void a(@NotNull AccountBean accountBean) {
            f0.p(accountBean, "item");
            List J3 = this.f69981a.f69979x2;
            com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = null;
            if (J3 == null) {
                f0.S("accountList");
                J3 = null;
            }
            J3.remove(accountBean);
            com.tplink.tpm5.component.more.vpn.adapter.server.a I3 = this.f69981a.f69976i2;
            if (I3 == null) {
                f0.S("accountAdapter");
            } else {
                aVar = I3;
            }
            aVar.notifyDataSetChanged();
            this.f69981a.w4();
        }

        public void b() {
            com.tplink.tpm5.component.more.vpn.adapter.server.a I3 = this.f69981a.f69976i2;
            if (I3 == null) {
                f0.S("accountAdapter");
                I3 = null;
            }
            I3.notifyDataSetChanged();
            this.f69981a.w4();
        }

        public void c(@NotNull AccountBean accountBean) {
            f0.p(accountBean, "item");
            List J3 = this.f69981a.f69979x2;
            com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = null;
            if (J3 == null) {
                f0.S("accountList");
                J3 = null;
            }
            J3.add(accountBean);
            com.tplink.tpm5.component.more.vpn.adapter.server.a I3 = this.f69981a.f69976i2;
            if (I3 == null) {
                f0.S("accountAdapter");
            } else {
                aVar = I3;
            }
            aVar.notifyDataSetChanged();
            this.f69981a.w4();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$d", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ArrayList<String> f69982a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<Integer> f69983b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AccountListFragment f69984c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AccountBean f69985d;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment$d$a", "Lej/b$a;", "", "action", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements b.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AccountListFragment f69986a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AccountBean f69987b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ androidx.appcompat.app.c f69988c;

            a(AccountListFragment accountListFragment, AccountBean accountBean, androidx.appcompat.app.c cVar) {
                this.f69986a = accountListFragment;
                this.f69987b = accountBean;
                this.f69988c = cVar;
            }

            public void a(int i10) {
                this.f69986a.U3(i10, this.f69987b);
                this.f69988c.dismiss();
            }
        }

        d(ArrayList<String> arrayList, ArrayList<Integer> arrayList2, AccountListFragment accountListFragment, AccountBean accountBean) {
            this.f69982a = arrayList;
            this.f69983b = arrayList2;
            this.f69984c = accountListFragment;
            this.f69985d = accountBean;
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            RecyclerView recyclerView = (RecyclerView) cVar.findViewById(R.id.vpn_type_rv);
            ej.b bVar = new ej.b(this.f69982a, this.f69983b);
            bVar.i(new a(this.f69984c, this.f69985d, cVar));
            if (recyclerView != null) {
                recyclerView.setAdapter(bVar);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class e<T> implements Comparator {
        public final int compare(T t10, T t11) {
            String id2 = ((AccountBean) t10).getId();
            Integer num = null;
            Integer valueOf = id2 != null ? Integer.valueOf(Integer.parseInt(id2)) : null;
            String id3 = ((AccountBean) t11).getId();
            if (id3 != null) {
                num = Integer.valueOf(Integer.parseInt(id3));
            }
            return b.g(valueOf, num);
        }
    }

    /* access modifiers changed from: private */
    public static final void R3(AccountListFragment accountListFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(accountListFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        b bVar = accountListFragment.f69975b2;
        if (bVar != null) {
            List<AccountBean> list = null;
            if (bVar == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                bVar = null;
            }
            List<AccountBean> list2 = accountListFragment.f69979x2;
            if (list2 == null) {
                f0.S("accountList");
            } else {
                list = list2;
            }
            bVar.a(list);
        }
        accountListFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void S3(AccountListFragment accountListFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(accountListFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        accountListFragment.i4();
    }

    /* access modifiers changed from: private */
    public final VPNServerViewModel T3() {
        return (VPNServerViewModel) this.V1.getValue();
    }

    /* access modifiers changed from: private */
    public final void U3(int i10, AccountBean accountBean) {
        String str;
        if (i10 == 0) {
            VPNServerViewModel T3 = T3();
            if (accountBean == null || (str = accountBean.getId()) == null) {
                str = "";
            }
            T3.Z0(str);
        } else if (i10 == 1) {
            c4(accountBean);
        }
    }

    private final void V3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("VPN_TYPE", "");
            f0.o(string, "bundle.getString(VPN_TYPE, \"\")");
            this.f69978w2 = string;
            ArrayList parcelableArrayList = arguments.getParcelableArrayList(E3);
            f0.n(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> }");
            this.f69979x2 = parcelableArrayList;
            this.f69977v2 = arguments.getBoolean(M3, this.f69977v2);
            this.f69980y2 = arguments.getInt(E4, this.f69980y2);
            this.O2 = arguments.getInt(M4, this.O2);
        }
    }

    private final void W3() {
        String str = this.f69978w2;
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = null;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        if (f0.g("wireguardvpn", str)) {
            C2(Integer.valueOf(R.string.vpn_server_wire_guard_peer_list));
            ((zl) Y2()).f86925b.setBlankActionText((int) R.string.vpn_server_wire_guard_add_peer);
        }
        List<AccountBean> list = this.f69979x2;
        if (list == null) {
            f0.S("accountList");
            list = null;
        }
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar2 = new com.tplink.tpm5.component.more.vpn.adapter.server.a(list);
        this.f69976i2 = aVar2;
        aVar2.g(new u(this));
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar3 = this.f69976i2;
        if (aVar3 == null) {
            f0.S("accountAdapter");
            aVar3 = null;
        }
        aVar3.h(new b0(this));
        RecyclerView recyclerView = ((zl) Y2()).f86927d;
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar4 = this.f69976i2;
        if (aVar4 == null) {
            f0.S("accountAdapter");
        } else {
            aVar = aVar4;
        }
        recyclerView.setAdapter(aVar);
        ((zl) Y2()).f86925b.setBlankActionClickListener(new c0(this));
        w4();
    }

    /* access modifiers changed from: private */
    public static final void X3(AccountListFragment accountListFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(accountListFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean");
            AccountBean accountBean = (AccountBean) tag;
            String str = accountListFragment.f69978w2;
            if (str == null) {
                f0.S("vpnType");
                str = null;
            }
            if (f0.g(str, "wireguardvpn")) {
                accountListFragment.p4(accountBean);
            } else {
                accountListFragment.c4(accountBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean Y3(AccountListFragment accountListFragment, View view) {
        f0.p(accountListFragment, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean");
        AccountBean accountBean = (AccountBean) tag;
        if (!accountListFragment.f69977v2) {
            String str = accountListFragment.f69978w2;
            if (str == null) {
                f0.S("vpnType");
                str = null;
            }
            if (f0.g(str, "wireguardvpn")) {
                f0.o(view, "it");
                accountListFragment.d4(view, accountBean);
                return true;
            }
        }
        accountListFragment.m4(accountBean);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void Z3(AccountListFragment accountListFragment, View view) {
        if (S4 == null) {
            S4 = new sb.c();
        }
        if (!S4.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/server/detail/AccountListFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(accountListFragment, "this$0");
            accountListFragment.i4();
        }
    }

    private final void a4(AccountBean accountBean) {
        List<AccountBean> list = this.f69979x2;
        String str = null;
        if (list == null) {
            f0.S("accountList");
            list = null;
        }
        list.remove(accountBean);
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = this.f69976i2;
        if (aVar == null) {
            f0.S("accountAdapter");
            aVar = null;
        }
        List<AccountBean> list2 = this.f69979x2;
        if (list2 == null) {
            f0.S("accountList");
            list2 = null;
        }
        aVar.i(list2);
        w4();
        if (!this.f69977v2) {
            ArrayList arrayList = new ArrayList();
            String id2 = accountBean.getId();
            if (id2 == null) {
                id2 = "";
            }
            arrayList.add(id2);
            String str2 = this.f69978w2;
            if (str2 == null) {
                f0.S("vpnType");
            } else {
                str = str2;
            }
            T3().a2(new VPNAccountRemoveParams(str, arrayList));
        }
    }

    private final void c4(AccountBean accountBean) {
        AccountItemFragment.a aVar = AccountItemFragment.O2;
        String str = this.f69978w2;
        List<AccountBean> list = null;
        if (str == null) {
            f0.S("vpnType");
            str = null;
        }
        boolean z10 = this.f69977v2;
        List<AccountBean> list2 = this.f69979x2;
        if (list2 == null) {
            f0.S("accountList");
        } else {
            list = list2;
        }
        AccountItemFragment a10 = aVar.a(accountBean, str, z10, (ArrayList) list);
        a10.z4(new c(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, AccountItemFragment.class.getName());
    }

    private final void d4(View view, AccountBean accountBean) {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        new TPPopupMenu(requireContext, view, R.menu.menu_remove_share).i(d0.f9815c).l(new f0(this, accountBean)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean e4(AccountListFragment accountListFragment, AccountBean accountBean, MenuItem menuItem) {
        f0.p(accountListFragment, "this$0");
        f0.p(accountBean, "$account");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_remove) {
            accountListFragment.m4(accountBean);
            return true;
        } else if (itemId != R.id.menu_share) {
            return true;
        } else {
            VPNServerViewModel T3 = accountListFragment.T3();
            String id2 = accountBean.getId();
            if (id2 == null) {
                id2 = "";
            }
            T3.Z0(id2);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final void f4() {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.n(getString(R.string.vpn_server_account_num_hint, Integer.valueOf(this.O2)));
        bVar.B(R.string.common_ok, new d0());
        bVar.s(getString(R.string.common_cancel), new e0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void g4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void h4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i4() {
        /*
            r4 = this;
            java.lang.String r0 = r4.f69978w2
            r1 = 0
            if (r0 != 0) goto L_0x000b
            java.lang.String r0 = "vpnType"
            kotlin.jvm.internal.f0.S(r0)
            r0 = r1
        L_0x000b:
            int r2 = r0.hashCode()
            r3 = -1847375948(0xffffffff91e347b4, float:-3.5858476E-28)
            if (r2 == r3) goto L_0x0043
            r3 = -1391810702(0xffffffffad0aa772, float:-7.881572E-12)
            if (r2 == r3) goto L_0x0031
            r3 = -361755912(0xffffffffea700af8, float:-7.25485E25)
            if (r2 == r3) goto L_0x001f
            goto L_0x004b
        L_0x001f:
            java.lang.String r2 = "pptpvpn"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0028
            goto L_0x004b
        L_0x0028:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r4.T3()
            int r0 = r0.Q0()
            goto L_0x0056
        L_0x0031:
            java.lang.String r2 = "l2tpvpn"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x003a
            goto L_0x004b
        L_0x003a:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r4.T3()
            int r0 = r0.N0()
            goto L_0x0056
        L_0x0043:
            java.lang.String r2 = "wireguardvpn"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x004e
        L_0x004b:
            r0 = 10
            goto L_0x0056
        L_0x004e:
            com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel r0 = r4.T3()
            int r0 = r0.q1()
        L_0x0056:
            java.util.List<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> r2 = r4.f69979x2
            if (r2 != 0) goto L_0x0060
            java.lang.String r2 = "accountList"
            kotlin.jvm.internal.f0.S(r2)
            r2 = r1
        L_0x0060:
            int r2 = r2.size()
            int r3 = r4.O2
            if (r2 < r3) goto L_0x006c
            r4.f4()
            goto L_0x0077
        L_0x006c:
            int r2 = r4.f69980y2
            if (r2 < r0) goto L_0x0074
            r4.j4(r0)
            goto L_0x0077
        L_0x0074:
            r4.c4(r1)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.detail.AccountListFragment.i4():void");
    }

    private final void j4(int i10) {
        x2.b bVar = new x2.b(requireContext());
        bVar.d(false);
        bVar.K(getString(R.string.vpn_server_clients_num_title, Integer.valueOf(i10)));
        bVar.m(R.string.vpn_server_clients_num_message);
        bVar.B(R.string.vpn_server_continue_add_account, new g0(this));
        bVar.s(getString(R.string.common_cancel), new h0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void k4(AccountListFragment accountListFragment, DialogInterface dialogInterface, int i10) {
        f0.p(accountListFragment, "this$0");
        accountListFragment.c4((AccountBean) null);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void l4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void m4(AccountBean accountBean) {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.m(R.string.vpn_server_delete_account);
        bVar.B(R.string.common_delete, new x(this, accountBean));
        bVar.s(getString(R.string.common_cancel), new y());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void n4(AccountListFragment accountListFragment, AccountBean accountBean, DialogInterface dialogInterface, int i10) {
        f0.p(accountListFragment, "this$0");
        f0.p(accountBean, "$account");
        accountListFragment.a4(accountBean);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void o4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void p4(AccountBean accountBean) {
        if (this.f69977v2) {
            c4(accountBean);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(getString(R.string.vpn_server_wire_guard_share_server));
        arrayList2.add(0);
        arrayList.add(getString(R.string.vpn_server_wire_guard_edit_peer));
        arrayList2.add(1);
        x2.b F0 = new x2.b(requireContext()).L(R.layout.layout_vpn_type_select);
        f0.o(F0, "MaterialAlertDialogBuild…t.layout_vpn_type_select)");
        f.o(F0, new d(arrayList, arrayList2, this, accountBean));
    }

    private final void q4() {
        T3().Y0().j(getViewLifecycleOwner(), new i0(new AccountListFragment$subscribeToViewModel$1(this)));
        T3().F0().j(getViewLifecycleOwner(), new j0(new AccountListFragment$subscribeToViewModel$2(this)));
        T3().E0().j(getViewLifecycleOwner(), new v(new AccountListFragment$subscribeToViewModel$3(this)));
        T3().p1().j(getViewLifecycleOwner(), new w(new AccountListFragment$subscribeToViewModel$4(this)));
    }

    /* access modifiers changed from: private */
    public static final void r4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void v4(List<VPNServerBean> list) {
        for (VPNServerBean next : list) {
            String type = next.getType();
            String str = this.f69978w2;
            List<AccountBean> list2 = null;
            if (str == null) {
                f0.S("vpnType");
                str = null;
            }
            if (f0.g(type, str)) {
                List<AccountBean> accountList = next.getAccountList();
                if (accountList == null) {
                    accountList = new ArrayList<>();
                }
                this.f69979x2 = accountList;
                if (accountList.size() > 1) {
                    y.n0(accountList, new e());
                }
                com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = this.f69976i2;
                if (aVar == null) {
                    f0.S("accountAdapter");
                    aVar = null;
                }
                List<AccountBean> list3 = this.f69979x2;
                if (list3 == null) {
                    f0.S("accountList");
                } else {
                    list2 = list3;
                }
                aVar.i(list2);
                w4();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void w4() {
        com.tplink.tpm5.component.more.vpn.adapter.server.a aVar = this.f69976i2;
        if (aVar == null) {
            f0.S("accountAdapter");
            aVar = null;
        }
        if (aVar.getItemCount() != 0) {
            ((zl) Y2()).f86925b.setVisibility(8);
            ((zl) Y2()).f86926c.setVisibility(0);
            return;
        }
        ((zl) Y2()).f86925b.setVisibility(0);
        ((zl) Y2()).f86926c.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_server_account_list));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_add));
        g2(Integer.valueOf(R.string.common_add));
        S1(Integer.valueOf(R.layout.sheet_account_list));
        b2(new z(this));
        V1(new a0(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Q3 */
    public zl G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        zl a10 = zl.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public final void b4(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69975b2 = bVar;
    }

    public void onStop() {
        super.onStop();
        b bVar = this.f69975b2;
        if (bVar != null) {
            List<AccountBean> list = null;
            if (bVar == null) {
                f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                bVar = null;
            }
            List<AccountBean> list2 = this.f69979x2;
            if (list2 == null) {
                f0.S("accountList");
            } else {
                list = list2;
            }
            bVar.a(list);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        V3();
        W3();
        q4();
    }
}
