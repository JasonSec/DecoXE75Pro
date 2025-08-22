package com.tplink.lib.networktoolsbox.ui.guiding.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import ec.a;
import ic.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\u0012"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFirstShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/r0;", "Lkotlin/d1;", "J0", "K0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "I0", "G0", "<init>", "()V", "f", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideIntroFirstShareFragment extends BaseFragment<r0> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f54305f = new a((u) null);

    /* renamed from: g  reason: collision with root package name */
    private static c f54306g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFirstShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFirstShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final GuideIntroFirstShareFragment a() {
            return new GuideIntroFirstShareFragment();
        }
    }

    private final void J0() {
        K0();
        sk.c.k().v(a.b.f65998d, "ActionEnter", a.c.f66035l);
    }

    private final void K0() {
        ((r0) u0()).f66739c.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void L0(GuideIntroFirstShareFragment guideIntroFirstShareFragment, View view) {
        if (f54306g == null) {
            f54306g = new c();
        }
        if (!f54306g.b(d.b("com/tplink/lib/networktoolsbox/ui/guiding/view/GuideIntroFirstShareFragment", "setOnClickListener$lambda$0", new Object[]{view}))) {
            f0.p(guideIntroFirstShareFragment, "this$0");
            ExtensionKt.L(guideIntroFirstShareFragment, c.i.action_guideIntroFirstShareFragment_to_guideIntroSecondShareFragment);
            sk.c.k().v(a.b.f65998d, a.C0487a.f65953e, a.c.f66036m);
        }
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        J0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I0 */
    public r0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        r0 d10 = r0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
