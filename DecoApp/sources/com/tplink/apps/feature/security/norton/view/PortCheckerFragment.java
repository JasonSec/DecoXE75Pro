package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.x;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.g;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J$\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lq8/g;", "Lkotlin/d1;", "E1", "F1", "Landroid/view/View;", "v", "", "hostName", "J1", "Landroid/os/Bundle;", "savedInstanceState", "l1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "C1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/apps/feature/security/norton/adapter/x;", "o", "Lcom/tplink/apps/feature/security/norton/adapter/x;", "portListAdapter", "Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "p", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "viewModel", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class PortCheckerFragment extends Hilt_PortCheckerFragment<g> {

    /* renamed from: q  reason: collision with root package name */
    private static c f39808q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public x f39809o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f39810p = FragmentViewModelLazyKt.h(this, n0.d(PortCheckerViewModel.class), new PortCheckerFragment$special$$inlined$activityViewModels$default$1(this), new PortCheckerFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortCheckerFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/security/norton/view/PortCheckerFragment$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TextWatcher {

        /* renamed from: b  reason: collision with root package name */
        private static c f39811b;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerFragment f39812a;

        a(PortCheckerFragment portCheckerFragment) {
            this.f39812a = portCheckerFragment;
        }

        /* access modifiers changed from: private */
        public static final void b(PortCheckerFragment portCheckerFragment, View view) {
            if (f39811b == null) {
                f39811b = new c();
            }
            if (!f39811b.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerFragment$initView$1", "afterTextChanged$lambda$1", new Object[]{view}))) {
                f0.p(portCheckerFragment, "this$0");
                f.a(portCheckerFragment).V(c.C0342c.action_PortCheckerFragment_to_PortCheckerScanFragment);
                String targetHost = portCheckerFragment.D1().getTargetHost();
                if (targetHost != null) {
                    PortCheckerViewModel A1 = portCheckerFragment.D1();
                    Context requireContext = portCheckerFragment.requireContext();
                    f0.o(requireContext, "requireContext()");
                    A1.s0(targetHost, requireContext);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0089, code lost:
            if ((r4.length() > 0) == true) goto L_0x008d;
         */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x004b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r4) {
            /*
                r3 = this;
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                q8.g r4 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r4)
                com.tplink.design.text.TPTextField r4 = r4.f51671d
                r0 = 0
                r4.setError((java.lang.CharSequence) r0)
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r4.D1()
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r1 = r3.f39812a
                q8.g r1 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r1)
                com.tplink.design.text.TPTextField r1 = r1.f51671d
                java.lang.String r1 = r1.getText()
                r4.setTargetHost(r1)
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r4.D1()
                boolean r4 = r4.checkHostValid()
                r1 = 1
                r2 = 0
                if (r4 == 0) goto L_0x0069
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r4.D1()
                java.lang.String r4 = r4.getTargetHost()
                if (r4 == 0) goto L_0x0048
                int r4 = r4.length()
                if (r4 <= 0) goto L_0x0043
                r4 = r1
                goto L_0x0044
            L_0x0043:
                r4 = r2
            L_0x0044:
                if (r4 != r1) goto L_0x0048
                r4 = r1
                goto L_0x0049
            L_0x0048:
                r4 = r2
            L_0x0049:
                if (r4 == 0) goto L_0x0069
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                q8.g r4 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r4)
                android.widget.Button r4 = r4.f51669b
                r4.setEnabled(r1)
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                q8.g r4 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r4)
                android.widget.Button r4 = r4.f51669b
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r0 = r3.f39812a
                com.tplink.apps.feature.security.norton.view.q0 r1 = new com.tplink.apps.feature.security.norton.view.q0
                r1.<init>(r0)
                r4.setOnClickListener(r1)
                goto L_0x00a2
            L_0x0069:
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                q8.g r4 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r4)
                android.widget.Button r4 = r4.f51669b
                r4.setEnabled(r2)
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r4.D1()
                java.lang.String r4 = r4.getTargetHost()
                if (r4 == 0) goto L_0x008c
                int r4 = r4.length()
                if (r4 <= 0) goto L_0x0088
                r4 = r1
                goto L_0x0089
            L_0x0088:
                r4 = r2
            L_0x0089:
                if (r4 != r1) goto L_0x008c
                goto L_0x008d
            L_0x008c:
                r1 = r2
            L_0x008d:
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r4 = r3.f39812a
                q8.g r4 = com.tplink.apps.feature.security.norton.view.PortCheckerFragment.z1(r4)
                com.tplink.design.text.TPTextField r4 = r4.f51671d
                if (r1 == 0) goto L_0x009f
                com.tplink.apps.feature.security.norton.view.PortCheckerFragment r0 = r3.f39812a
                int r1 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_target_host_invalid
                java.lang.String r0 = r0.getString(r1)
            L_0x009f:
                r4.setError((java.lang.CharSequence) r0)
            L_0x00a2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.view.PortCheckerFragment.a.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/security/norton/view/PortCheckerFragment$b", "Lcom/tplink/apps/feature/security/norton/adapter/x$a;", "", "hostName", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements x.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerFragment f39813a;

        b(PortCheckerFragment portCheckerFragment) {
            this.f39813a = portCheckerFragment;
        }

        public void a(@NotNull String str) {
            f0.p(str, "hostName");
            this.f39813a.D1().setTargetHost(str);
            f.a(this.f39813a).V(c.C0342c.action_PortCheckerFragment_to_PortCheckerScanFragment);
            String targetHost = this.f39813a.D1().getTargetHost();
            if (targetHost != null) {
                PortCheckerFragment portCheckerFragment = this.f39813a;
                PortCheckerViewModel A1 = portCheckerFragment.D1();
                Context requireContext = portCheckerFragment.requireContext();
                f0.o(requireContext, "requireContext()");
                A1.s0(targetHost, requireContext);
            }
        }

        public void b(@NotNull View view, @NotNull String str) {
            f0.p(view, "view");
            f0.p(str, "hostName");
            this.f39813a.J1(view, str);
        }
    }

    /* access modifiers changed from: private */
    public final PortCheckerViewModel D1() {
        return (PortCheckerViewModel) this.f39810p.getValue();
    }

    private final void E1() {
        j1(((g) N0()).f51680m.f22378b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00c9, code lost:
        if (r4.e0(r6) != false) goto L_0x00cb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F1() {
        /*
            r8 = this;
            r8.E1()
            r0 = 1
            r8.setHasOptionsMenu(r0)
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            android.widget.TextView r1 = r1.f51684q
            int r2 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_keep_history_num
            java.lang.Object[] r3 = new java.lang.Object[r0]
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r8.D1()
            int r4 = r4.T()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 0
            r3[r5] = r4
            java.lang.String r2 = r8.getString(r2, r3)
            r1.setText(r2)
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            android.widget.Button r1 = r1.f51669b
            r1.setEnabled(r5)
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            com.tplink.design.text.TPTextField r1 = r1.f51671d
            com.tplink.apps.feature.security.norton.view.PortCheckerFragment$a r2 = new com.tplink.apps.feature.security.norton.view.PortCheckerFragment$a
            r2.<init>(r8)
            r1.addTextChangedListener(r2)
            com.tplink.apps.feature.security.norton.adapter.x r1 = new com.tplink.apps.feature.security.norton.adapter.x
            r1.<init>()
            r8.f39809o = r1
            com.tplink.apps.feature.security.norton.view.PortCheckerFragment$b r2 = new com.tplink.apps.feature.security.norton.view.PortCheckerFragment$b
            r2.<init>(r8)
            r1.j(r2)
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f51677j
            com.tplink.apps.feature.security.norton.adapter.x r2 = r8.f39809o
            r1.setAdapter(r2)
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r1 = r8.D1()
            androidx.lifecycle.f0 r1 = r1.R()
            java.lang.Object r1 = r1.f()
            com.tplink.apps.data.security.norton.model.h r1 = (com.tplink.apps.data.security.norton.model.h) r1
            java.lang.String r2 = "requireContext()"
            r3 = 8
            if (r1 == 0) goto L_0x00f4
            java.util.ArrayList r4 = r1.d()
            if (r4 == 0) goto L_0x007f
            int r4 = r4.size()
            goto L_0x0080
        L_0x007f:
            r4 = r5
        L_0x0080:
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r6 = r8.D1()
            int r6 = r6.T()
            if (r4 <= r6) goto L_0x009b
            java.util.ArrayList r4 = r1.d()
            if (r4 == 0) goto L_0x009b
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r6 = r8.D1()
            int r6 = r6.T()
            r4.subList(r5, r6)
        L_0x009b:
            java.util.ArrayList r4 = r1.d()
            if (r4 == 0) goto L_0x00b0
            com.tplink.apps.feature.security.norton.adapter.x r6 = r8.f39809o
            if (r6 == 0) goto L_0x00b0
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r7 = r8.D1()
            int r7 = r7.T()
            r6.i(r4, r7)
        L_0x00b0:
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r8.D1()
            boolean r4 = r4.f0()
            if (r4 != 0) goto L_0x00cb
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r4 = r8.D1()
            android.content.Context r6 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r6, r2)
            boolean r4 = r4.e0(r6)
            if (r4 == 0) goto L_0x00dd
        L_0x00cb:
            java.util.ArrayList r1 = r1.d()
            if (r1 == 0) goto L_0x00da
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x00d8
            goto L_0x00da
        L_0x00d8:
            r1 = r5
            goto L_0x00db
        L_0x00da:
            r1 = r0
        L_0x00db:
            if (r1 == 0) goto L_0x00e9
        L_0x00dd:
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            androidx.constraintlayout.widget.Group r1 = r1.f51673f
            r1.setVisibility(r3)
            goto L_0x00f4
        L_0x00e9:
            t1.c r1 = r8.N0()
            q8.g r1 = (q8.g) r1
            androidx.constraintlayout.widget.Group r1 = r1.f51673f
            r1.setVisibility(r5)
        L_0x00f4:
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r1 = r8.D1()
            android.content.Context r4 = r8.requireContext()
            kotlin.jvm.internal.f0.o(r4, r2)
            boolean r1 = r1.e0(r4)
            if (r1 == 0) goto L_0x01c3
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r1 = r8.D1()
            boolean r1 = r1.f0()
            if (r1 == 0) goto L_0x0186
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r1 = r8.D1()
            java.lang.String r1 = r1.O()
            if (r1 == 0) goto L_0x0121
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0120
            goto L_0x0121
        L_0x0120:
            r0 = r5
        L_0x0121:
            if (r0 != 0) goto L_0x0142
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51690w
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51690w
            com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel r1 = r8.D1()
            java.lang.String r1 = r1.O()
            r0.setText(r1)
            goto L_0x014d
        L_0x0142:
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51690w
            r0.setVisibility(r3)
        L_0x014d:
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f51686s
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51685r
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            androidx.constraintlayout.widget.Group r0 = r0.f51674g
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.Button r0 = r0.f51669b
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            androidx.constraintlayout.widget.Group r0 = r0.f51672e
            r0.setVisibility(r3)
            goto L_0x0205
        L_0x0186:
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51690w
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            androidx.constraintlayout.widget.Group r0 = r0.f51674g
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f51686s
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51685r
            r0.setVisibility(r5)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f51686s
            com.tplink.apps.feature.security.norton.view.k0 r1 = new com.tplink.apps.feature.security.norton.view.k0
            r1.<init>(r8)
            r0.setOnClickListener(r1)
            goto L_0x0205
        L_0x01c3:
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            androidx.constraintlayout.widget.Group r0 = r0.f51674g
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51690w
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.Button r0 = r0.f51669b
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f51686s
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51685r
            r0.setVisibility(r3)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            androidx.constraintlayout.widget.Group r0 = r0.f51672e
            r0.setVisibility(r5)
        L_0x0205:
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51689v
            com.tplink.apps.feature.security.norton.view.l0 r1 = new com.tplink.apps.feature.security.norton.view.l0
            r1.<init>(r8)
            r0.setOnClickListener(r1)
            t1.c r0 = r8.N0()
            q8.g r0 = (q8.g) r0
            android.widget.TextView r0 = r0.f51685r
            com.tplink.apps.feature.security.norton.view.m0 r1 = new com.tplink.apps.feature.security.norton.view.m0
            r1.<init>(r8)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.view.PortCheckerFragment.F1():void");
    }

    /* access modifiers changed from: private */
    public static final void G1(PortCheckerFragment portCheckerFragment, View view) {
        if (f39808q == null) {
            f39808q = new sb.c();
        }
        if (!f39808q.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(portCheckerFragment, "this$0");
            PortCheckerClientListFragment portCheckerClientListFragment = new PortCheckerClientListFragment();
            FragmentManager childFragmentManager = portCheckerFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            portCheckerClientListFragment.show(childFragmentManager, PortCheckerClientListFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(PortCheckerFragment portCheckerFragment, View view) {
        if (f39808q == null) {
            f39808q = new sb.c();
        }
        if (!f39808q.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(portCheckerFragment, "this$0");
            portCheckerFragment.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(PortCheckerFragment portCheckerFragment, View view) {
        if (f39808q == null) {
            f39808q = new sb.c();
        }
        if (!f39808q.b(d.b("com/tplink/apps/feature/security/norton/view/PortCheckerFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(portCheckerFragment, "this$0");
            f.a(portCheckerFragment).V(c.C0342c.action_PortCheckerFragment_to_PortCheckerScanFragment);
            PortCheckerViewModel D1 = portCheckerFragment.D1();
            Context requireContext = portCheckerFragment.requireContext();
            f0.o(requireContext, "requireContext()");
            D1.w0(requireContext);
        }
    }

    /* access modifiers changed from: private */
    public final void J1(View view, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireContext, view);
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireContext2, arrayList)).o(new n0(this, str)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void K1(PortCheckerFragment portCheckerFragment, String str, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(portCheckerFragment, "this$0");
        f0.p(str, "$hostName");
        portCheckerFragment.D1().D(str);
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ g z1(PortCheckerFragment portCheckerFragment) {
        return (g) portCheckerFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        g d10 = g.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(\n            inf…          false\n        )");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
        PortCheckerViewModel D1 = D1();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        D1.c0(requireContext);
        D1().H();
        D1().R().j(getViewLifecycleOwner(), new o0(new PortCheckerFragment$subscribeViewModel$1(this)));
        D1().a0().j(getViewLifecycleOwner(), new p0(new PortCheckerFragment$subscribeViewModel$2(this)));
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.e.mp_hs_security_norton_tools_menu_history, menu);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.C0342c.menu_history) {
            return super.onOptionsItemSelected(menuItem);
        }
        f.a(this).V(c.C0342c.action_PortCheckerFragment_to_PortCheckerHistoryListFragment);
        return true;
    }
}
