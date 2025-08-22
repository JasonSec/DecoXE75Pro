package com.tplink.apps.feature.lan.ip.lanip.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s7.m;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J$\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u000bH\u0014J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u001b\u0010#\u001a\u00020\u001e8FX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/m;", "Lkotlin/d1;", "L1", "", "subnetMask", "N1", "B1", "J1", "O1", "", "M1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Q0", "z0", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "o", "Lkotlin/p;", "K1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "doneMenu", "q", "Ljava/lang/String;", "oriSubnetMask", "r", "newSubnetMask", "s", "Z", "isSecondSubnetMask", "<init>", "()V", "t", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class SubnetMaskFragment extends Hilt_SubnetMaskFragment<m> {
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final a f32172t = new a((u) null);
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f32173u = "IS_SECOND_SUBNET_MASK";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f32174v = "255.255.255.0";
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final String f32175w = "255.255.252.0";
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final String f32176x = "255.255.0.0";
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final String f32177y = "255.0.0.0";

    /* renamed from: z  reason: collision with root package name */
    private static c f32178z;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32179o = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new SubnetMaskFragment$special$$inlined$activityViewModels$default$1(this), new SubnetMaskFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new SubnetMaskFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f32180p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public String f32181q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private String f32182r = "";

    /* renamed from: s  reason: collision with root package name */
    private boolean f32183s;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment$a;", "", "", "DEFAULT_SUBNET_MASK_1", "Ljava/lang/String;", "DEFAULT_SUBNET_MASK_2", "DEFAULT_SUBNET_MASK_3", "DEFAULT_SUBNET_MASK_4", "IS_SECOND_SUBNET_MASK", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubnetMaskFragment f32184a;

        b(SubnetMaskFragment subnetMaskFragment) {
            this.f32184a = subnetMaskFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (editable == null || editable.length() == 0) {
                MenuItem y12 = this.f32184a.f32180p;
                if (y12 != null) {
                    y12.setEnabled(false);
                }
                SubnetMaskFragment.A1(this.f32184a).f34928d.setError((CharSequence) null);
            } else if (f0.g(editable.toString(), this.f32184a.f32181q)) {
                SubnetMaskFragment.A1(this.f32184a).f34928d.setError((CharSequence) null);
                MenuItem y13 = this.f32184a.f32180p;
                if (y13 != null) {
                    y13.setEnabled(false);
                }
            } else {
                SubnetMaskFragment.A1(this.f32184a).f34928d.setError((CharSequence) null);
                MenuItem y14 = this.f32184a.f32180p;
                if (y14 != null) {
                    y14.setEnabled(true);
                }
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ m A1(SubnetMaskFragment subnetMaskFragment) {
        return (m) subnetMaskFragment.N0();
    }

    private final void B1() {
        ((m) N0()).f34929e.setOnClickListener(new p1(this));
        ((m) N0()).f34930f.setOnClickListener(new q1(this));
        ((m) N0()).f34931g.setOnClickListener(new r1(this));
        ((m) N0()).f34932h.setOnClickListener(new s1(this));
        ((m) N0()).f34927c.setOnClickListener(new t1(this));
        EditText editText = ((m) N0()).f34928d.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new u1(this));
        }
        ((m) N0()).f34928d.addTextChangedListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void C1(SubnetMaskFragment subnetMaskFragment, View view) {
        if (f32178z == null) {
            f32178z = new c();
        }
        if (!f32178z.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment", "addSubnetMaskListener$lambda$2", new Object[]{view}))) {
            f0.p(subnetMaskFragment, "this$0");
            subnetMaskFragment.f32182r = f32174v;
            subnetMaskFragment.J1(f32174v);
            MenuItem menuItem = subnetMaskFragment.f32180p;
            if (menuItem != null) {
                menuItem.setEnabled(subnetMaskFragment.M1(f32174v));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(SubnetMaskFragment subnetMaskFragment, View view) {
        if (f32178z == null) {
            f32178z = new c();
        }
        if (!f32178z.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment", "addSubnetMaskListener$lambda$3", new Object[]{view}))) {
            f0.p(subnetMaskFragment, "this$0");
            subnetMaskFragment.f32182r = f32175w;
            subnetMaskFragment.J1(f32175w);
            MenuItem menuItem = subnetMaskFragment.f32180p;
            if (menuItem != null) {
                menuItem.setEnabled(subnetMaskFragment.M1(f32175w));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(SubnetMaskFragment subnetMaskFragment, View view) {
        if (f32178z == null) {
            f32178z = new c();
        }
        if (!f32178z.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment", "addSubnetMaskListener$lambda$4", new Object[]{view}))) {
            f0.p(subnetMaskFragment, "this$0");
            subnetMaskFragment.f32182r = f32176x;
            subnetMaskFragment.J1(f32176x);
            MenuItem menuItem = subnetMaskFragment.f32180p;
            if (menuItem != null) {
                menuItem.setEnabled(subnetMaskFragment.M1(f32176x));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(SubnetMaskFragment subnetMaskFragment, View view) {
        if (f32178z == null) {
            f32178z = new c();
        }
        if (!f32178z.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment", "addSubnetMaskListener$lambda$5", new Object[]{view}))) {
            f0.p(subnetMaskFragment, "this$0");
            subnetMaskFragment.f32182r = f32177y;
            subnetMaskFragment.J1(f32177y);
            MenuItem menuItem = subnetMaskFragment.f32180p;
            if (menuItem != null) {
                menuItem.setEnabled(subnetMaskFragment.M1(f32177y));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(SubnetMaskFragment subnetMaskFragment, View view) {
        if (f32178z == null) {
            f32178z = new c();
        }
        if (!f32178z.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/SubnetMaskFragment", "addSubnetMaskListener$lambda$6", new Object[]{view}))) {
            f0.p(subnetMaskFragment, "this$0");
            ((m) subnetMaskFragment.N0()).f34929e.setEndIcon((Drawable) null);
            ((m) subnetMaskFragment.N0()).f34930f.setEndIcon((Drawable) null);
            ((m) subnetMaskFragment.N0()).f34931g.setEndIcon((Drawable) null);
            ((m) subnetMaskFragment.N0()).f34932h.setEndIcon((Drawable) null);
            ((m) subnetMaskFragment.N0()).f34927c.setEndIcon(c.f.mp_svg_hook);
            ((m) subnetMaskFragment.N0()).f34927c.K(true);
            ((m) subnetMaskFragment.N0()).f34928d.setVisibility(0);
            ((m) subnetMaskFragment.N0()).f34928d.setFocusable(true);
            EditText editText = ((m) subnetMaskFragment.N0()).f34928d.getEditText();
            if (editText != null) {
                editText.requestFocus();
            }
            subnetMaskFragment.O1();
        }
    }

    /* access modifiers changed from: private */
    public static final void H1(SubnetMaskFragment subnetMaskFragment, View view, boolean z10) {
        f0.p(subnetMaskFragment, "this$0");
        if (z10) {
            com.tplink.libtputility.platform.a.v(subnetMaskFragment.requireActivity());
            return;
        }
        com.tplink.libtputility.platform.a.m(subnetMaskFragment.requireActivity());
        if (!vd.b.j(((m) subnetMaskFragment.N0()).f34928d.getText()) || !vd.b.r(((m) subnetMaskFragment.N0()).f34928d.getText()) || !vd.b.s(((m) subnetMaskFragment.N0()).f34928d.getText())) {
            ((m) subnetMaskFragment.N0()).f34928d.setError((CharSequence) subnetMaskFragment.getString(c.e.mp_wl_lanip_lan_ip_invalid_subnet_mask));
            ((m) subnetMaskFragment.N0()).f34928d.requestAccessibilityFocus();
            MenuItem menuItem = subnetMaskFragment.f32180p;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                return;
            }
            return;
        }
        ((m) subnetMaskFragment.N0()).f34928d.setError((CharSequence) null);
        subnetMaskFragment.f32182r = ((m) subnetMaskFragment.N0()).f34928d.getText();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00ab, code lost:
        r4.setEndIcon(com.tplink.apps.design.c.f.mp_svg_hook);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J1(java.lang.String r4) {
        /*
            r3 = this;
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34929e
            r1 = 0
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34930f
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34931g
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34932h
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34927c
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34927c
            r2 = 0
            r0.K(r2)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.text.TPTextField r0 = r0.f34928d
            r2 = 8
            r0.setVisibility(r2)
            t1.c r0 = r3.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.text.TPTextField r0 = r0.f34928d
            r0.setError((java.lang.CharSequence) r1)
            int r0 = r4.hashCode()
            switch(r0) {
                case -1578602215: goto L_0x009a;
                case -1578599332: goto L_0x0088;
                case -1226224454: goto L_0x0076;
                case -1142999912: goto L_0x0064;
                default: goto L_0x0063;
            }
        L_0x0063:
            goto L_0x00b0
        L_0x0064:
            java.lang.String r0 = "255.0.0.0"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x006d
            goto L_0x00b0
        L_0x006d:
            t1.c r4 = r3.N0()
            s7.m r4 = (s7.m) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f34932h
            goto L_0x00ab
        L_0x0076:
            java.lang.String r0 = "255.255.0.0"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x007f
            goto L_0x00b0
        L_0x007f:
            t1.c r4 = r3.N0()
            s7.m r4 = (s7.m) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f34931g
            goto L_0x00ab
        L_0x0088:
            java.lang.String r0 = "255.255.255.0"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x0091
            goto L_0x00b0
        L_0x0091:
            t1.c r4 = r3.N0()
            s7.m r4 = (s7.m) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f34929e
            goto L_0x00ab
        L_0x009a:
            java.lang.String r0 = "255.255.252.0"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L_0x00a3
            goto L_0x00b0
        L_0x00a3:
            t1.c r4 = r3.N0()
            s7.m r4 = (s7.m) r4
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f34930f
        L_0x00ab:
            int r0 = com.tplink.apps.design.c.f.mp_svg_hook
            r4.setEndIcon((int) r0)
        L_0x00b0:
            r3.O1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment.J1(java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0045, code lost:
        if (r0 != null) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005c, code lost:
        if (r0 != null) goto L_0x005e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L1() {
        /*
            r4 = this;
            androidx.fragment.app.FragmentActivity r0 = r4.requireActivity()
            int r1 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r0 = r0.findViewById(r1)
            com.google.android.material.appbar.MaterialToolbar r0 = (com.google.android.material.appbar.MaterialToolbar) r0
            int r1 = com.tplink.apps.feature.ip.c.e.mp_wl_lanip_subnet_mask
            java.lang.String r1 = r4.getString(r1)
            r0.setTitle((java.lang.CharSequence) r1)
            android.os.Bundle r0 = r4.getArguments()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0026
            java.lang.String r3 = "IS_SECOND_SUBNET_MASK"
            boolean r0 = r0.getBoolean(r3)
            if (r0 != r2) goto L_0x0026
            r1 = r2
        L_0x0026:
            r4.f32183s = r1
            r0 = 0
            if (r1 != r2) goto L_0x0048
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r1 = r4.K1()
            com.tplink.apps.data.lan.ip.lanip.model.e r1 = r1.N()
            com.tplink.apps.data.lan.ip.lanip.model.b r1 = r1.e()
            if (r1 == 0) goto L_0x0043
            com.tplink.apps.data.lan.ip.lanip.model.i r1 = r1.s()
            if (r1 == 0) goto L_0x0043
            java.lang.String r0 = r1.h()
        L_0x0043:
            r4.f32181q = r0
            if (r0 == 0) goto L_0x0061
            goto L_0x005e
        L_0x0048:
            com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel r1 = r4.K1()
            com.tplink.apps.data.lan.ip.lanip.model.e r1 = r1.N()
            com.tplink.apps.data.lan.ip.lanip.model.b r1 = r1.e()
            if (r1 == 0) goto L_0x005a
            java.lang.String r0 = r1.v()
        L_0x005a:
            r4.f32181q = r0
            if (r0 == 0) goto L_0x0061
        L_0x005e:
            r4.N1(r0)
        L_0x0061:
            r4.B1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment.L1():void");
    }

    private final boolean M1(String str) {
        return !f0.g(str, this.f32181q);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r3.setEndIcon(com.tplink.apps.design.c.f.mp_svg_hook);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0055, code lost:
        ((s7.m) N0()).f34927c.setEndIcon(com.tplink.apps.design.c.f.mp_svg_hook);
        ((s7.m) N0()).f34927c.getDivider().setVisibility(0);
        ((s7.m) N0()).f34928d.setVisibility(0);
        ((s7.m) N0()).f34928d.setText(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0088, code lost:
        O1();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x008b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void N1(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            switch(r0) {
                case -1578602215: goto L_0x003e;
                case -1578599332: goto L_0x002c;
                case -1226224454: goto L_0x001a;
                case -1142999912: goto L_0x0008;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x0055
        L_0x0008:
            java.lang.String r0 = "255.0.0.0"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0011
            goto L_0x0055
        L_0x0011:
            t1.c r3 = r2.N0()
            s7.m r3 = (s7.m) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f34932h
            goto L_0x004f
        L_0x001a:
            java.lang.String r0 = "255.255.0.0"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0023
            goto L_0x0055
        L_0x0023:
            t1.c r3 = r2.N0()
            s7.m r3 = (s7.m) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f34931g
            goto L_0x004f
        L_0x002c:
            java.lang.String r0 = "255.255.255.0"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x0055
        L_0x0035:
            t1.c r3 = r2.N0()
            s7.m r3 = (s7.m) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f34929e
            goto L_0x004f
        L_0x003e:
            java.lang.String r0 = "255.255.252.0"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0047
            goto L_0x0055
        L_0x0047:
            t1.c r3 = r2.N0()
            s7.m r3 = (s7.m) r3
            com.tplink.design.list.TPSingleLineItemView r3 = r3.f34930f
        L_0x004f:
            int r0 = com.tplink.apps.design.c.f.mp_svg_hook
            r3.setEndIcon((int) r0)
            goto L_0x0088
        L_0x0055:
            t1.c r0 = r2.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34927c
            int r1 = com.tplink.apps.design.c.f.mp_svg_hook
            r0.setEndIcon((int) r1)
            t1.c r0 = r2.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f34927c
            com.tplink.design.divider.MaterialDivider r0 = r0.getDivider()
            r1 = 0
            r0.setVisibility(r1)
            t1.c r0 = r2.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.text.TPTextField r0 = r0.f34928d
            r0.setVisibility(r1)
            t1.c r0 = r2.N0()
            s7.m r0 = (s7.m) r0
            com.tplink.design.text.TPTextField r0 = r0.f34928d
            r0.setText(r3)
        L_0x0088:
            r2.O1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment.N1(java.lang.String):void");
    }

    private final void O1() {
        boolean z10 = true;
        ((m) N0()).f34929e.setSelected(((m) N0()).f34929e.getEndIcon().getVisibility() == 0);
        ((m) N0()).f34930f.setSelected(((m) N0()).f34930f.getEndIcon().getVisibility() == 0);
        ((m) N0()).f34931g.setSelected(((m) N0()).f34931g.getEndIcon().getVisibility() == 0);
        ((m) N0()).f34932h.setSelected(((m) N0()).f34932h.getEndIcon().getVisibility() == 0);
        TPSingleLineItemView tPSingleLineItemView = ((m) N0()).f34927c;
        if (((m) N0()).f34927c.getEndIcon().getVisibility() != 0) {
            z10 = false;
        }
        tPSingleLineItemView.setSelected(z10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m d10 = m.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final LanIpViewModel K1() {
        return (LanIpViewModel) this.f32179o.getValue();
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f32180p;
        return menuItem != null && menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        L1();
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem add = menu.add(getString(c.k.common_done));
        add.setShowAsAction(2);
        add.setEnabled(false);
        this.f32180p = add;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (!f0.g(menuItem, this.f32180p)) {
            return super.onOptionsItemSelected(menuItem);
        }
        ((m) N0()).f34928d.clearFocus();
        MenuItem menuItem2 = this.f32180p;
        boolean z10 = false;
        if (menuItem2 != null && menuItem2.isEnabled()) {
            z10 = true;
        }
        if (z10) {
            K1().H0(this.f32182r, this.f32183s);
            f.a(this).s0();
        }
        return true;
    }

    public void z0() {
        f.a(this).s0();
    }
}
