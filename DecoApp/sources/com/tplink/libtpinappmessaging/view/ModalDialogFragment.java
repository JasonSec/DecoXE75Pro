package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.k;
import com.bumptech.glide.load.engine.h;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.windowmanager.b;
import gm.p;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import yc.b;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 42\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b2\u00103J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J>\u0010\u0015\u001a\u00020\u000526\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050\rJ\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010$R*\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "", "isWebpageUrl", "listener", "v0", "W", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "N", "v", "isShowing", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "h0", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "a", "Ljava/lang/String;", "imageUrl", "b", "jumpUrl", "c", "Z", "d", "imageDescription", "e", "Lgm/p;", "modalListener", "f", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "onWindowDismissListener", "<init>", "()V", "h", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class ModalDialogFragment extends DialogFragment implements com.tplink.libtpinappmessaging.windowmanager.a {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f55730h = new a((u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f55731i = "image_file_path";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f55732j = "jump_url";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f55733k = "is_web_page_url";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final String f55734l = "modal_image_description";

    /* renamed from: m  reason: collision with root package name */
    private static c f55735m;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f55736a = "";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f55737b = "";

    /* renamed from: c  reason: collision with root package name */
    private boolean f55738c = true;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public String f55739d = "";
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private p<? super String, ? super Boolean, d1> f55740e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b f55741f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public Map<Integer, View> f55742g = new LinkedHashMap();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment$a;", "", "", "imageFilePath", "jumpUrl", "", "isWebpageUrl", "imageDescription", "Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment;", "a", "KEY_IMAGE_DESCRIPTION", "Ljava/lang/String;", "KEY_IS_WEB_PAGE_URL", "KEY_JUMP_URL", "KEY_URL", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ModalDialogFragment a(@Nullable String str, @Nullable String str2, boolean z10, @Nullable String str3) {
            ModalDialogFragment modalDialogFragment = new ModalDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ModalDialogFragment.f55731i, str);
            bundle.putString(ModalDialogFragment.f55732j, str2);
            bundle.putBoolean(ModalDialogFragment.f55733k, z10);
            bundle.putString(ModalDialogFragment.f55734l, str3);
            modalDialogFragment.setArguments(bundle);
            return modalDialogFragment;
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(ModalDialogFragment modalDialogFragment, View view) {
        if (f55735m == null) {
            f55735m = new c();
        }
        if (!f55735m.b(d.b("com/tplink/libtpinappmessaging/view/ModalDialogFragment", "onCreateView$lambda-1$lambda-0", new Object[]{view}))) {
            f0.p(modalDialogFragment, "this$0");
            p<? super String, ? super Boolean, d1> pVar = modalDialogFragment.f55740e;
            if (pVar != null) {
                pVar.invoke(modalDialogFragment.f55737b, Boolean.valueOf(modalDialogFragment.f55738c));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(ModalDialogFragment modalDialogFragment, View view) {
        if (f55735m == null) {
            f55735m = new c();
        }
        if (!f55735m.b(d.b("com/tplink/libtpinappmessaging/view/ModalDialogFragment", "onCreateView$lambda-2", new Object[]{view}))) {
            f0.p(modalDialogFragment, "this$0");
            Dialog dialog = modalDialogFragment.getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void N(@NotNull Activity activity, @NotNull FragmentManager fragmentManager) {
        f0.p(activity, "activity");
        f0.p(fragmentManager, "manager");
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            show(fragmentManager, W());
        }
    }

    @NotNull
    public String W() {
        String simpleName = ModalDialogFragment.class.getSimpleName();
        f0.o(simpleName, "ModalDialogFragment::class.java.simpleName");
        return simpleName;
    }

    public void h0(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55741f = bVar;
    }

    public boolean isShowing() {
        return isShowing();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString(f55731i) : null;
        String str2 = "";
        String str3 = string == null ? str2 : string;
        this.f55736a = str3;
        this.f55736a = (String) CollectionsKt___CollectionsKt.w2(StringsKt__StringsKt.T4(str3, new String[]{"?"}, false, 0, 6, (Object) null));
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(f55732j) : null;
        if (string2 == null) {
            string2 = str2;
        }
        this.f55737b = string2;
        Bundle arguments3 = getArguments();
        this.f55738c = arguments3 != null ? arguments3.getBoolean(f55733k) : true;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str = arguments4.getString(f55734l);
        }
        if (str != null) {
            str2 = str;
        }
        this.f55739d = str2;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        f0.p(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        boolean z10 = true;
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View inflate = layoutInflater.inflate(b.k.layout_modal, viewGroup, false);
        int i10 = b.h.iv_modal;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) inflate.findViewById(i10);
        roundCornerImageView.setRadius(14.0f);
        roundCornerImageView.setOnClickListener(new d(this));
        ((k) ((k) ((k) com.bumptech.glide.c.E(roundCornerImageView.getContext()).r(this.f55736a).M0(false)).t(h.f18948b)).A0((int) com.tplink.libtpinappmessaging.view.banner.utils.b.a(316.0f), (int) com.tplink.libtpinappmessaging.view.banner.utils.b.a(420.0f))).u1(roundCornerImageView);
        int i11 = b.h.layout_delete;
        inflate.findViewById(i11).setOnClickListener(new e(this));
        View findViewById = inflate.findViewById(i10);
        f0.o(findViewById, "view.findViewById<RoundC…ImageView>(R.id.iv_modal)");
        com.tplink.libtpinappmessaging.accessibility.b d10 = IACAccessibilityUtilsKt.d(findViewById);
        if (this.f55737b.length() <= 0) {
            z10 = false;
        }
        d10.u(z10).r(new ModalDialogFragment$onCreateView$3(this));
        View findViewById2 = inflate.findViewById(i11);
        f0.o(findViewById2, "view.findViewById<View>(R.id.layout_delete)");
        IACAccessibilityUtilsKt.d(findViewById2).g().r(new ModalDialogFragment$onCreateView$4(this));
        AppCompatImageView appCompatImageView = (AppCompatImageView) inflate.findViewById(b.h.iv_delete);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(com.tplink.libtpinappmessaging.accessibility.a.f55353a.a() ? b.g.iac_ic_common_close_high_contrast : b.g.iac_ic_common_close);
        }
        return inflate;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        q0();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        com.tplink.libtpinappmessaging.windowmanager.b bVar = this.f55741f;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }

    public void q0() {
        this.f55742g.clear();
    }

    @Nullable
    public View r0(int i10) {
        View findViewById;
        Map<Integer, View> map = this.f55742g;
        View view = map.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (findViewById = view2.findViewById(i10)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    public void v() {
        dismiss();
    }

    public final void v0(@NotNull p<? super String, ? super Boolean, d1> pVar) {
        f0.p(pVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55740e = pVar;
    }
}
