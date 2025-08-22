package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.utils.b;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.ui.TPPasteDisableEditText;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel.PublicIpLookUpViewModel;
import ec.a;
import gm.l;
import ic.o;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Route(path = "/publicIpLookup/Main")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u001c\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\u0012\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lic/o;", "Lkotlin/d1;", "o3", "u3", "n3", "l3", "", "str", "", "checkZero", "b3", "k3", "j3", "h3", "g3", "m3", "d3", "t3", "Landroid/os/Bundle;", "savedInstanceState", "a3", "e2", "onResume", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpViewModel;", "W", "Lkotlin/p;", "f3", "()Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpHistoryFragment;", "X", "e3", "()Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpHistoryFragment;", "historyListFragment", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PublicIpLookUpActivity extends BaseActivity<o> {
    private static c Y;
    @NotNull
    private final p W = r.a(new PublicIpLookUpActivity$mViewModel$2(this));
    @NotNull
    private final p X = r.a(PublicIpLookUpActivity$historyListFragment$2.f54354a);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J*\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity$a;", "Landroid/text/TextWatcher;", "", "str", "Lkotlin/d1;", "a", "Landroid/text/Editable;", "s", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "editText", "b", "nextEditText", "et", "nextEt", "<init>", "(Landroid/widget/EditText;Landroid/widget/EditText;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements TextWatcher {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final EditText f54352a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final EditText f54353b;

        public a(@NotNull EditText editText, @Nullable EditText editText2) {
            f0.p(editText, "et");
            this.f54352a = editText;
            this.f54353b = editText2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(EditText editText, EditText editText2, int i10, u uVar) {
            this(editText, (i10 & 2) != 0 ? null : editText2);
        }

        private final void a(String str) {
            String str2 = "";
            int i10 = 0;
            while (i10 < str.length() && str2.length() < 3) {
                if (f0.g(b.f17338h, String.valueOf(str.charAt(i10)))) {
                    if (!(str2.length() == 0)) {
                        break;
                    }
                } else {
                    str2 = str2 + str.charAt(i10);
                }
                i10++;
            }
            ExtensionKt.A(this.f54352a, str2);
            EditText editText = this.f54353b;
            if (editText != null && i10 < str.length()) {
                editText.requestFocus();
                String substring = str.substring(i10);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                ExtensionKt.A(editText, substring);
            }
        }

        public void afterTextChanged(@Nullable Editable editable) {
            String valueOf = String.valueOf(editable);
            if (StringsKt__StringsKt.V2(valueOf, b.f17338h, false, 2, (Object) null) || valueOf.length() > 3) {
                a(valueOf);
                return;
            }
            Integer X0 = t.X0(valueOf);
            if (X0 != null && X0.intValue() > 255) {
                ExtensionKt.A(this.f54352a, "255");
            }
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final /* synthetic */ o X2(PublicIpLookUpActivity publicIpLookUpActivity) {
        return (o) publicIpLookUpActivity.J1();
    }

    private final boolean b3(String str, boolean z10) {
        TextView textView;
        int i10;
        if (str == null || str.length() == 0) {
            textView = ((o) J1()).f66613v;
            i10 = c.r.tools_ip_lookup_invalid_ip_warning;
        } else if (!z10 || !f0.g(str, "0")) {
            return true;
        } else {
            textView = ((o) J1()).f66613v;
            i10 = c.r.tools_ip_lookup_ip_start_error;
        }
        textView.setText(getString(i10));
        return false;
    }

    static /* synthetic */ boolean c3(PublicIpLookUpActivity publicIpLookUpActivity, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return publicIpLookUpActivity.b3(str, z10);
    }

    /* access modifiers changed from: private */
    public final void d3() {
        f3().getCurrentIP();
    }

    private final PublicIpLookUpHistoryFragment e3() {
        return (PublicIpLookUpHistoryFragment) this.X.getValue();
    }

    /* access modifiers changed from: private */
    public final PublicIpLookUpViewModel f3() {
        return (PublicIpLookUpViewModel) this.W.getValue();
    }

    private final void g3() {
        TPTextView tPTextView = ((o) J1()).f66606o;
        f0.o(tPTextView, "viewBinding.tvIp");
        g.g(tPTextView).r(new PublicIpLookUpActivity$initAccessibility$1(this));
        Layer layer = ((o) J1()).f66599h;
        f0.o(layer, "viewBinding.locationLayer");
        g.g(layer).r(new PublicIpLookUpActivity$initAccessibility$2(this));
        Layer layer2 = ((o) J1()).f66598g;
        f0.o(layer2, "viewBinding.ispLayer");
        g.g(layer2).r(new PublicIpLookUpActivity$initAccessibility$3(this));
        TPConstraintCardView tPConstraintCardView = ((o) J1()).f66614w;
        f0.o(tPConstraintCardView, "viewBinding.vpnCard");
        g.g(tPConstraintCardView).g().r(new PublicIpLookUpActivity$initAccessibility$4(this));
    }

    private final void h3() {
        TPPasteDisableEditText tPPasteDisableEditText = ((o) J1()).f66594c;
        f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress1");
        TPPasteDisableEditText tPPasteDisableEditText2 = ((o) J1()).f66595d;
        f0.o(tPPasteDisableEditText2, "viewBinding.etIpAddress2");
        TPPasteDisableEditText tPPasteDisableEditText3 = ((o) J1()).f66596e;
        f0.o(tPPasteDisableEditText3, "viewBinding.etIpAddress3");
        TPPasteDisableEditText tPPasteDisableEditText4 = ((o) J1()).f66597f;
        f0.o(tPPasteDisableEditText4, "viewBinding.etIpAddress4");
        tPPasteDisableEditText.addTextChangedListener(new a(tPPasteDisableEditText, tPPasteDisableEditText2));
        tPPasteDisableEditText2.addTextChangedListener(new a(tPPasteDisableEditText2, tPPasteDisableEditText3));
        tPPasteDisableEditText3.addTextChangedListener(new a(tPPasteDisableEditText3, tPPasteDisableEditText4));
        tPPasteDisableEditText4.addTextChangedListener(new a(tPPasteDisableEditText4, (EditText) null, 2, (u) null));
        tPPasteDisableEditText2.setOnKeyListener(new com.tplink.lib.networktoolsbox.common.base.wifi.b(tPPasteDisableEditText2, tPPasteDisableEditText));
        tPPasteDisableEditText3.setOnKeyListener(new com.tplink.lib.networktoolsbox.common.base.wifi.b(tPPasteDisableEditText3, tPPasteDisableEditText2));
        tPPasteDisableEditText4.setOnKeyListener(new com.tplink.lib.networktoolsbox.common.base.wifi.b(tPPasteDisableEditText4, tPPasteDisableEditText3));
        d dVar = new d();
        tPPasteDisableEditText.setOnFocusChangeListener(dVar);
        tPPasteDisableEditText2.setOnFocusChangeListener(dVar);
        tPPasteDisableEditText3.setOnFocusChangeListener(dVar);
        tPPasteDisableEditText4.setOnFocusChangeListener(dVar);
    }

    /* access modifiers changed from: private */
    public static final void i3(View view, boolean z10) {
        if (!z10) {
            f0.n(view, "null cannot be cast to non-null type android.widget.EditText");
            EditText editText = (EditText) view;
            String obj = editText.getText().toString();
            while (obj.length() > 1 && u.u2(obj, "0", false, 2, (Object) null)) {
                obj = obj.substring(1);
                f0.o(obj, "this as java.lang.String).substring(startIndex)");
            }
            ExtensionKt.A(editText, obj);
        }
    }

    private final void j3() {
        f1(((o) J1()).f66604m);
        ActionBar W0 = W0();
        if (W0 != null) {
            W0.d0(false);
        }
    }

    private final void k3() {
        j3();
        h3();
        g3();
    }

    /* access modifiers changed from: private */
    public final void l3() {
        String valueOf = String.valueOf(((o) J1()).f66594c.getText());
        String valueOf2 = String.valueOf(((o) J1()).f66595d.getText());
        String valueOf3 = String.valueOf(((o) J1()).f66596e.getText());
        String valueOf4 = String.valueOf(((o) J1()).f66597f.getText());
        if (!b3(valueOf, true) || !c3(this, valueOf2, false, 2, (Object) null) || !c3(this, valueOf3, false, 2, (Object) null) || !c3(this, valueOf4, false, 2, (Object) null)) {
            ((o) J1()).f66613v.setVisibility(0);
            ((o) J1()).f66613v.announceForAccessibility(((o) J1()).f66613v.getText());
            return;
        }
        TPPasteDisableEditText tPPasteDisableEditText = ((o) J1()).f66594c;
        f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress1");
        ExtensionKt.H(tPPasteDisableEditText);
        ((o) J1()).f66613v.setVisibility(8);
        PublicIpLookUpViewModel f32 = f3();
        f32.getIPLocation(valueOf + '.' + valueOf2 + '.' + valueOf3 + '.' + valueOf4);
    }

    private final void m3() {
        super.y2(PublicIpLookUpActivity$observeWiFiChange$1.f54355a, new PublicIpLookUpActivity$observeWiFiChange$2(this), new PublicIpLookUpActivity$observeWiFiChange$3(this), PublicIpLookUpActivity$observeWiFiChange$4.f54356a);
    }

    /* access modifiers changed from: private */
    public final void n3() {
        ((o) J1()).f66594c.clearFocus();
        ((o) J1()).f66595d.clearFocus();
        ((o) J1()).f66596e.clearFocus();
        ((o) J1()).f66597f.clearFocus();
    }

    private final void o3() {
        ((o) J1()).f66593b.setOnClickListener(new e(this));
        ((o) J1()).f66611t.setOnClickListener(new f(this));
        ((o) J1()).f66602k.setOnClickListener(new g(this));
        ((o) J1()).f66614w.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final void p3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity", "setOnClickListener$lambda$2", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                publicIpLookUpActivity.n3();
                TPPasteDisableEditText tPPasteDisableEditText = X2(publicIpLookUpActivity).f66597f;
                f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress4");
                ExtensionKt.H(tPPasteDisableEditText);
                publicIpLookUpActivity.l3();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity", "setOnClickListener$lambda$4", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ExtensionKt.D(view) > 800 || (view instanceof Checkable)) {
                ExtensionKt.V(view, currentTimeMillis);
                publicIpLookUpActivity.n3();
                TPPasteDisableEditText tPPasteDisableEditText = X2(publicIpLookUpActivity).f66597f;
                f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress4");
                ExtensionKt.H(tPPasteDisableEditText);
                publicIpLookUpActivity.f3().getCurrentIPLocation();
                publicIpLookUpActivity.f3().setShowVPNCard(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void r3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity", "setOnClickListener$lambda$5", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            publicIpLookUpActivity.n3();
            TPPasteDisableEditText tPPasteDisableEditText = ((o) publicIpLookUpActivity.J1()).f66597f;
            f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress4");
            ExtensionKt.H(tPPasteDisableEditText);
        }
    }

    /* access modifiers changed from: private */
    public static final void s3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(d.b("com/tplink/lib/networktoolsbox/ui/ipLookUp/view/PublicIpLookUpActivity", "setOnClickListener$lambda$6", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            if (publicIpLookUpActivity.f3().isVPNSupported()) {
                com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.VPN.PAGER_MAIN).navigation();
                sk.c.k().v(a.b.f65999e, a.C0487a.f65985u, a.c.D);
            }
        }
    }

    private final void t3() {
        PublicIpLookUpHistoryFragment e32 = e3();
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        e32.show(B0, "history");
    }

    private final void u3() {
        f3().getEditTextIp().j(this, new a(new PublicIpLookUpActivity$subscribeToViewModel$1(this)));
        f3().getShowResult().j(this, new b(new PublicIpLookUpActivity$subscribeToViewModel$2(this)));
        f3().getResult().j(this, new c(new PublicIpLookUpActivity$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void v3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a3 */
    public o t1(@Nullable Bundle bundle) {
        o c10 = o.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        k3();
        o3();
        u3();
        K2(f3());
        m3();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        MenuItem findItem;
        getMenuInflater().inflate(c.m.tools_menu_history, menu);
        if (menu == null || (findItem = menu.findItem(c.i.menu_history)) == null) {
            return true;
        }
        p0.q(findItem, e.a.a(this, c.f.tools_textColorPrimary));
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        n3();
        TPPasteDisableEditText tPPasteDisableEditText = ((o) J1()).f66597f;
        f0.o(tPPasteDisableEditText, "viewBinding.etIpAddress4");
        ExtensionKt.H(tPPasteDisableEditText);
        if (menuItem.getItemId() == c.i.menu_history) {
            t3();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        d3();
    }
}
