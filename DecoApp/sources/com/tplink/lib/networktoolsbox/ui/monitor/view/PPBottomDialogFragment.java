package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.common.utils.b;
import ic.v1;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0016\u0010\u000f\u001a\u00020\u00022\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/view/PPBottomDialogFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "J2", "K2", "Landroid/text/SpannableString;", "H2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "onCreate", "Lkotlin/Function0;", "confirmClick", "M2", "Lic/v1;", "X", "Lic/v1;", "I2", "()Lic/v1;", "N2", "(Lic/v1;)V", "mBinding", "Y", "Lgm/a;", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PPBottomDialogFragment extends TPModalBottomSheet {
    private static c Z;
    public v1 X;
    @Nullable
    private gm.a<d1> Y;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/monitor/view/PPBottomDialogFragment$a", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "p0", "Lkotlin/d1;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PPBottomDialogFragment f54440a;

        a(PPBottomDialogFragment pPBottomDialogFragment) {
            this.f54440a = pPBottomDialogFragment;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "p0");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", this.f54440a.getString(c.r.tools_privacy_policy)).withString("url", com.tplink.lib.networktoolsbox.b.f53820f).navigation();
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            f0.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/ui/monitor/view/PPBottomDialogFragment$b", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "p0", "Lkotlin/d1;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PPBottomDialogFragment f54441a;

        b(PPBottomDialogFragment pPBottomDialogFragment) {
            this.f54441a = pPBottomDialogFragment;
        }

        public void onClick(@NotNull View view) {
            f0.p(view, "p0");
            com.alibaba.android.arouter.launcher.a.j().d(RouterActivityPath.About.PAGER_COMMON_WEB).withString("toolbar_title", this.f54441a.getString(c.r.tools_terms_of_use)).withString("url", com.tplink.lib.networktoolsbox.b.f53821g).navigation();
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            f0.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    private final SpannableString H2() {
        String string = getString(c.r.tools_privacy_policy);
        f0.o(string, "getString(R.string.tools_privacy_policy)");
        String string2 = getString(c.r.tools_terms_of_use);
        f0.o(string2, "getString(R.string.tools_terms_of_use)");
        String string3 = getString(c.r.tools_pp_dialog_content, string, string2);
        f0.o(string3, "getString(R.string.tools…g_content, ppStr, touStr)");
        SpannableString spannableString = new SpannableString(string3);
        int r32 = StringsKt__StringsKt.r3(string3, string, 0, false, 6, (Object) null);
        int length = string.length() + r32;
        int r33 = StringsKt__StringsKt.r3(string3, string2, 0, false, 6, (Object) null);
        int length2 = string2.length() + r33;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getResources().getColor(c.f.tools_clickable_text_color));
        a aVar = new a(this);
        b bVar = new b(this);
        spannableString.setSpan(foregroundColorSpan, r32, length, 18);
        spannableString.setSpan(aVar, r32, length, 18);
        spannableString.setSpan(foregroundColorSpan, r33, length2, 18);
        spannableString.setSpan(bVar, r33, length2, 18);
        return spannableString;
    }

    private final void J2() {
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        S1(Integer.valueOf(c.l.tools_pp_bottom_dialog));
        u2(Integer.valueOf(c.h.tools_svg_policy_update));
        Boolean bool = Boolean.FALSE;
        r2(bool);
        C2(Integer.valueOf(c.r.tools_pp_dialog_title));
        setCancelable(false);
        R1(false);
        a2(false);
        U1(bool);
    }

    private final void K2() {
        TextView textView = I2().f66880c;
        textView.setText(H2());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        I2().f66879b.setOnClickListener(new r(this));
    }

    /* access modifiers changed from: private */
    public static final void L2(PPBottomDialogFragment pPBottomDialogFragment, View view) {
        if (Z == null) {
            Z = new sb.c();
        }
        if (!Z.b(d.b("com/tplink/lib/networktoolsbox/ui/monitor/view/PPBottomDialogFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(pPBottomDialogFragment, "this$0");
            b.a aVar = com.tplink.lib.networktoolsbox.common.utils.b.f54049a;
            Context requireContext = pPBottomDialogFragment.requireContext();
            f0.o(requireContext, "requireContext()");
            aVar.b(requireContext, true);
            gm.a<d1> aVar2 = pPBottomDialogFragment.Y;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            pPBottomDialogFragment.dismiss();
        }
    }

    @NotNull
    public final v1 I2() {
        v1 v1Var = this.X;
        if (v1Var != null) {
            return v1Var;
        }
        f0.S("mBinding");
        return null;
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        v1 a10 = v1.a(view);
        f0.o(a10, "bind(view)");
        N2(a10);
        K2();
    }

    public final void M2(@Nullable gm.a<d1> aVar) {
        this.Y = aVar;
    }

    public final void N2(@NotNull v1 v1Var) {
        f0.p(v1Var, "<set-?>");
        this.X = v1Var;
    }

    public void onCreate(@Nullable Bundle bundle) {
        J2();
        super.onCreate(bundle);
    }
}
