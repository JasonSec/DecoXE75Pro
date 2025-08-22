package com.tplink.apps.feature.security.norton.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.security.norton.model.l;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.PublicIpLookUpHistoryAdapter;
import com.tplink.apps.feature.security.norton.analysis.NortonAnalysis;
import com.tplink.apps.feature.security.norton.bean.ListType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.f;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u000b*\u00010\b\u0007\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003789B\u0007¢\u0006\u0004\b4\u00105J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J$\u0010\r\u001a\u00020\u00052\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u001c\u0010\u0016\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0005H\u0002J\u0012\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010$\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\b\u0010%\u001a\u00020\u0005H\u0014R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u0006:"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lq8/d;", "Lcom/tplink/apps/data/security/norton/model/l;", "publicIpLookupResult", "Lkotlin/d1;", "g3", "", "content", "J2", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "publicIpLookupResults", "R2", "O2", "L2", "V2", "T2", "Q2", "str", "", "checkZero", "H2", "M2", "Landroid/view/View;", "view", "ip", "e3", "d3", "c3", "n3", "P2", "U2", "Landroid/os/Bundle;", "savedInstanceState", "G2", "e2", "onDestroy", "Lcom/tplink/apps/feature/security/norton/viewmodel/PublicIpLookupViewModel;", "S", "Lkotlin/p;", "K2", "()Lcom/tplink/apps/feature/security/norton/viewmodel/PublicIpLookupViewModel;", "viewModel", "Lcom/tplink/apps/feature/security/norton/adapter/PublicIpLookUpHistoryAdapter;", "W", "Lcom/tplink/apps/feature/security/norton/adapter/PublicIpLookUpHistoryAdapter;", "adapter", "com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$d", "X", "Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$d;", "callback", "<init>", "()V", "Y", "a", "b", "c", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class PublicIpLookUpActivity extends Hilt_PublicIpLookUpActivity<q8.d> {
    @NotNull
    public static final a Y = new a((u) null);
    @NotNull
    public static final String Z = "LEARN_MORE_HISTORY";

    /* renamed from: b1  reason: collision with root package name */
    private static final int f39821b1 = 3;

    /* renamed from: i1  reason: collision with root package name */
    private static sb.c f39822i1;
    @NotNull
    private final p S = r.a(new PublicIpLookUpActivity$viewModel$2(this));
    @Nullable
    private PublicIpLookUpHistoryAdapter W;
    @NotNull
    private final d X = new d(this);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$a;", "", "", "LEARN_MORE_HISTORY", "Ljava/lang/String;", "", "NUM_THREE", "I", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u001a\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J*\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$b;", "Landroid/text/TextWatcher;", "", "str", "Lkotlin/d1;", "a", "Landroid/text/Editable;", "s", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "editText", "b", "nextEditText", "Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$c;", "c", "Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$c;", "textChangeListener", "et", "nextEt", "listener", "<init>", "(Landroid/widget/EditText;Landroid/widget/EditText;Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$c;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    private static final class b implements TextWatcher {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final EditText f39823a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final EditText f39824b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final c f39825c;

        public b(@NotNull EditText editText, @Nullable EditText editText2, @NotNull c cVar) {
            f0.p(editText, "et");
            f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f39823a = editText;
            this.f39824b = editText2;
            this.f39825c = cVar;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(EditText editText, EditText editText2, c cVar, int i10, u uVar) {
            this(editText, (i10 & 2) != 0 ? null : editText2, cVar);
        }

        private final void a(String str) {
            String str2 = "";
            int i10 = 0;
            while (i10 < str.length() && str2.length() < 3) {
                if (f0.g(com.alibaba.android.arouter.utils.b.f17338h, String.valueOf(str.charAt(i10)))) {
                    if (!(str2.length() == 0)) {
                        break;
                    }
                } else {
                    str2 = str2 + str.charAt(i10);
                }
                i10++;
            }
            r8.a.a(this.f39823a, str2);
            EditText editText = this.f39824b;
            if (editText != null && i10 < str.length()) {
                editText.requestFocus();
                String substring = str.substring(i10);
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                r8.a.a(editText, substring);
            }
        }

        public void afterTextChanged(@Nullable Editable editable) {
            String valueOf = String.valueOf(editable);
            if (StringsKt__StringsKt.V2(valueOf, com.alibaba.android.arouter.utils.b.f17338h, false, 2, (Object) null) || valueOf.length() > 3) {
                a(valueOf);
            } else {
                Integer X0 = t.X0(valueOf);
                if (X0 != null && X0.intValue() > 255) {
                    r8.a.a(this.f39823a, "255");
                }
            }
            this.f39825c.b();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$c;", "", "Lkotlin/d1;", "b", "c", "", "enable", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a(boolean z10);

        void b();

        void c();
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$d", "Lcom/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$c;", "Lkotlin/d1;", "b", "c", "", "enable", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PublicIpLookUpActivity f39826a;

        d(PublicIpLookUpActivity publicIpLookUpActivity) {
            this.f39826a = publicIpLookUpActivity;
        }

        public void a(boolean z10) {
            PublicIpLookUpActivity.z2(this.f39826a).f51643b.setEnabled(z10);
        }

        public void b() {
            this.f39826a.c3();
        }

        public void c() {
            this.f39826a.d3();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity$e", "Lcom/tplink/apps/feature/security/norton/adapter/PublicIpLookUpHistoryAdapter$c;", "", "ip", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements PublicIpLookUpHistoryAdapter.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PublicIpLookUpActivity f39827a;

        e(PublicIpLookUpActivity publicIpLookUpActivity) {
            this.f39827a = publicIpLookUpActivity;
        }

        public void a(@NotNull String str) {
            f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
            if (!PublicIpLookUpActivity.z2(this.f39827a).f51643b.getInProgress()) {
                PublicIpLookUpActivity.z2(this.f39827a).f51643b.setInProgress(true);
                List T4 = StringsKt__StringsKt.T4(str, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null);
                if (T4.size() > 3) {
                    EditText editText = PublicIpLookUpActivity.z2(this.f39827a).f51645d;
                    f0.o(editText, "viewBinding.etIpAddress1");
                    r8.a.a(editText, (String) T4.get(0));
                    EditText editText2 = PublicIpLookUpActivity.z2(this.f39827a).f51646e;
                    f0.o(editText2, "viewBinding.etIpAddress2");
                    r8.a.a(editText2, (String) T4.get(1));
                    EditText editText3 = PublicIpLookUpActivity.z2(this.f39827a).f51647f;
                    f0.o(editText3, "viewBinding.etIpAddress3");
                    r8.a.a(editText3, (String) T4.get(2));
                    EditText editText4 = PublicIpLookUpActivity.z2(this.f39827a).f51648g;
                    f0.o(editText4, "viewBinding.etIpAddress4");
                    r8.a.a(editText4, (String) T4.get(3));
                }
                this.f39827a.K2().H(str, this.f39827a);
            }
        }

        public void b(@NotNull View view, @NotNull String str) {
            f0.p(view, "view");
            f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
            this.f39827a.e3(view, str);
        }
    }

    private final boolean H2(String str, boolean z10) {
        TextView textView;
        int i10;
        if (str == null || str.length() == 0) {
            textView = ((q8.d) J1()).f51658q;
            i10 = c.g.mp_hs_security_norton_public_ip_lookup_invalid_ip_warning;
        } else if (!z10 || !f0.g(str, "0")) {
            return true;
        } else {
            textView = ((q8.d) J1()).f51658q;
            i10 = c.g.mp_hs_security_norton_public_ip_lookup_ip_start_error;
        }
        textView.setText(getString(i10));
        return false;
    }

    static /* synthetic */ boolean I2(PublicIpLookUpActivity publicIpLookUpActivity, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return publicIpLookUpActivity.H2(str, z10);
    }

    private final String J2(String str) {
        if (!(str.length() == 0) && !f0.g(str, "--")) {
            return str;
        }
        String string = getString(c.k.common_unknown);
        f0.o(string, "{\n            getString(…common_unknown)\n        }");
        return string;
    }

    /* access modifiers changed from: private */
    public final PublicIpLookupViewModel K2() {
        return (PublicIpLookupViewModel) this.S.getValue();
    }

    private final void L2() {
        TextView textView = ((q8.d) J1()).f51654m;
        f0.o(textView, "viewBinding.tvEnterIp");
        g.g(textView).t();
        TextView textView2 = ((q8.d) J1()).f51651j;
        f0.o(textView2, "viewBinding.recentResultTitle");
        g.g(textView2).t();
        TPUnderlineButton tPUnderlineButton = ((q8.d) J1()).f51644c;
        f0.o(tPUnderlineButton, "viewBinding.clearTextBtn");
        g.g(tPUnderlineButton).g();
        TPIndeterminateProgressButton tPIndeterminateProgressButton = ((q8.d) J1()).f51643b;
        f0.o(tPIndeterminateProgressButton, "viewBinding.btnLookup");
        g.g(tPIndeterminateProgressButton).r(new PublicIpLookUpActivity$initAccessibility$1(this));
        TPUnderlineButton tPUnderlineButton2 = ((q8.d) J1()).f51656o;
        f0.o(tPUnderlineButton2, "viewBinding.tvLookupCurrentIp");
        g.g(tPUnderlineButton2).g();
    }

    private final void M2() {
        int i10;
        Window window;
        EditText editText = ((q8.d) J1()).f51645d;
        f0.o(editText, "viewBinding.etIpAddress1");
        EditText editText2 = ((q8.d) J1()).f51646e;
        f0.o(editText2, "viewBinding.etIpAddress2");
        EditText editText3 = ((q8.d) J1()).f51647f;
        f0.o(editText3, "viewBinding.etIpAddress3");
        EditText editText4 = ((q8.d) J1()).f51648g;
        f0.o(editText4, "viewBinding.etIpAddress4");
        editText.addTextChangedListener(new b(editText, editText2, this.X));
        editText2.addTextChangedListener(new b(editText2, editText3, this.X));
        editText3.addTextChangedListener(new b(editText3, editText4, this.X));
        editText4.addTextChangedListener(new b(editText4, (EditText) null, this.X));
        editText2.setOnKeyListener(new r8.d(editText2, editText));
        editText3.setOnKeyListener(new r8.d(editText3, editText2));
        editText4.setOnKeyListener(new r8.d(editText4, editText3));
        l1 l1Var = new l1();
        editText.setOnFocusChangeListener(l1Var);
        editText2.setOnFocusChangeListener(l1Var);
        editText3.setOnFocusChangeListener(l1Var);
        editText4.setOnFocusChangeListener(l1Var);
        editText.setImeOptions(5);
        editText2.setImeOptions(5);
        editText3.setImeOptions(5);
        editText4.setImeOptions(6);
        if (e7.c.p(this)) {
            window = getWindow();
            i10 = 32;
        } else {
            window = getWindow();
            i10 = 16;
        }
        window.setSoftInputMode(i10);
    }

    /* access modifiers changed from: private */
    public static final void N2(View view, boolean z10) {
        if (!z10) {
            f0.n(view, "null cannot be cast to non-null type android.widget.EditText");
            EditText editText = (EditText) view;
            String obj = editText.getText().toString();
            while (obj.length() > 1 && u.u2(obj, "0", false, 2, (Object) null)) {
                obj = obj.substring(1);
                f0.o(obj, "this as java.lang.String).substring(startIndex)");
            }
            r8.a.a(editText, obj);
        }
    }

    private final void O2() {
        M2();
        L2();
        c3();
        K2().K();
    }

    private final boolean P2() {
        Editable text = ((q8.d) J1()).f51645d.getText();
        f0.o(text, "viewBinding.etIpAddress1.text");
        if (text.length() > 0) {
            Editable text2 = ((q8.d) J1()).f51646e.getText();
            f0.o(text2, "viewBinding.etIpAddress2.text");
            if (text2.length() > 0) {
                Editable text3 = ((q8.d) J1()).f51647f.getText();
                f0.o(text3, "viewBinding.etIpAddress3.text");
                if (text3.length() > 0) {
                    Editable text4 = ((q8.d) J1()).f51648g.getText();
                    f0.o(text4, "viewBinding.etIpAddress4.text");
                    if (text4.length() > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void Q2() {
        String obj = ((q8.d) J1()).f51645d.getText().toString();
        String obj2 = ((q8.d) J1()).f51646e.getText().toString();
        String obj3 = ((q8.d) J1()).f51647f.getText().toString();
        String obj4 = ((q8.d) J1()).f51648g.getText().toString();
        if (!H2(obj, true) || !I2(this, obj2, false, 2, (Object) null) || !I2(this, obj3, false, 2, (Object) null) || !I2(this, obj4, false, 2, (Object) null)) {
            ((q8.d) J1()).f51643b.setInProgress(false);
            ((q8.d) J1()).f51658q.setVisibility(0);
            d3();
            return;
        }
        String str = obj + '.' + obj2 + '.' + obj3 + '.' + obj4;
        EditText editText = ((q8.d) J1()).f51645d;
        f0.o(editText, "viewBinding.etIpAddress1");
        r8.a.b(editText);
        ((q8.d) J1()).f51658q.setVisibility(8);
        c3();
        if (K2().O(str)) {
            new x2.b(this).n(getString(c.g.mp_hs_security_norton_public_ip_lookup_ip_reserved, new Object[]{str})).B(c.k.common_ok, (DialogInterface.OnClickListener) null).d(false).O();
            ((q8.d) J1()).f51643b.setInProgress(false);
            return;
        }
        ((q8.d) J1()).f51643b.setInProgress(true);
        K2().H(str, this);
    }

    /* access modifiers changed from: private */
    public final void R2(ArrayList<l> arrayList) {
        Group group;
        int i10 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            group = ((q8.d) J1()).f51649h;
            i10 = 8;
        } else {
            ArrayList<f> x10 = K2().x(arrayList);
            if (x10.size() >= K2().N()) {
                x10.add(new f(Z, (String) null, (String) null, ListType.BOTTOM));
            }
            if (this.W == null) {
                this.W = new PublicIpLookUpHistoryAdapter(this, new e(this), K2().N());
                ((q8.d) J1()).f51650i.setAdapter(this.W);
            }
            List T5 = CollectionsKt___CollectionsKt.T5(x10);
            PublicIpLookUpHistoryAdapter publicIpLookUpHistoryAdapter = this.W;
            if (publicIpLookUpHistoryAdapter != null) {
                publicIpLookUpHistoryAdapter.h(T5);
            }
            ((q8.d) J1()).f51650i.post(new q1(this));
            group = ((q8.d) J1()).f51649h;
        }
        group.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void S2(PublicIpLookUpActivity publicIpLookUpActivity) {
        f0.p(publicIpLookUpActivity, "this$0");
        ((q8.d) publicIpLookUpActivity.J1()).f51650i.scrollToPosition(0);
    }

    private final void T2() {
        ((q8.d) J1()).f51645d.clearFocus();
        ((q8.d) J1()).f51646e.clearFocus();
        ((q8.d) J1()).f51647f.clearFocus();
        ((q8.d) J1()).f51648g.clearFocus();
    }

    private final void U2() {
        TextView textView = ((q8.d) J1()).f51658q;
        f0.o(textView, "viewBinding.tvWarning");
        g.b(textView);
    }

    private final void V2() {
        ((q8.d) J1()).f51652k.setOnClickListener(new r1(this));
        ((q8.d) J1()).f51643b.setOnClickListener(new s1(this));
        ((q8.d) J1()).f51656o.setOnClickListener(new t1(this));
        ((q8.d) J1()).f51648g.setOnEditorActionListener(new u1(this));
        ((q8.d) J1()).f51644c.setOnClickListener(new v1(this));
    }

    /* access modifiers changed from: private */
    public static final void W2(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (f39822i1 == null) {
            f39822i1 = new sb.c();
        }
        if (!f39822i1.b(sb.d.b("com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity", "setOnClickListener$lambda$10", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            publicIpLookUpActivity.T2();
            EditText editText = ((q8.d) publicIpLookUpActivity.J1()).f51648g;
            f0.o(editText, "viewBinding.etIpAddress4");
            r8.a.b(editText);
            ((q8.d) publicIpLookUpActivity.J1()).f51643b.setInProgress(true);
            publicIpLookUpActivity.K2().z(publicIpLookUpActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean X2(PublicIpLookUpActivity publicIpLookUpActivity, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(publicIpLookUpActivity, "this$0");
        if (6 != i10 || !publicIpLookUpActivity.P2()) {
            return false;
        }
        publicIpLookUpActivity.T2();
        publicIpLookUpActivity.Q2();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void Y2(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (f39822i1 == null) {
            f39822i1 = new sb.c();
        }
        if (!f39822i1.b(sb.d.b("com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity", "setOnClickListener$lambda$13", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            new x2.b(publicIpLookUpActivity).m(c.g.mp_hs_security_norton_clear_history_tips).B(c.k.common_clear, new x1(publicIpLookUpActivity)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z2(PublicIpLookUpActivity publicIpLookUpActivity, DialogInterface dialogInterface, int i10) {
        f0.p(publicIpLookUpActivity, "this$0");
        publicIpLookUpActivity.K2().v();
    }

    /* access modifiers changed from: private */
    public static final void a3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (f39822i1 == null) {
            f39822i1 = new sb.c();
        }
        if (!f39822i1.b(sb.d.b("com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity", "setOnClickListener$lambda$8", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            publicIpLookUpActivity.T2();
            EditText editText = ((q8.d) publicIpLookUpActivity.J1()).f51648g;
            f0.o(editText, "viewBinding.etIpAddress4");
            r8.a.b(editText);
        }
    }

    /* access modifiers changed from: private */
    public static final void b3(PublicIpLookUpActivity publicIpLookUpActivity, View view) {
        if (f39822i1 == null) {
            f39822i1 = new sb.c();
        }
        if (!f39822i1.b(sb.d.b("com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity", "setOnClickListener$lambda$9", new Object[]{view}))) {
            f0.p(publicIpLookUpActivity, "this$0");
            publicIpLookUpActivity.T2();
            publicIpLookUpActivity.Q2();
        }
    }

    /* access modifiers changed from: private */
    public final void c3() {
        EditText editText = ((q8.d) J1()).f51645d;
        int i10 = c.b.mp_hs_security_norton_bg_box_edit_text;
        editText.setBackgroundResource(i10);
        ((q8.d) J1()).f51646e.setBackgroundResource(i10);
        ((q8.d) J1()).f51647f.setBackgroundResource(i10);
        ((q8.d) J1()).f51648g.setBackgroundResource(i10);
        n3();
        ((q8.d) J1()).f51658q.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void d3() {
        ((q8.d) J1()).f51643b.setEnabled(false);
        EditText editText = ((q8.d) J1()).f51645d;
        int i10 = c.b.mp_hs_security_norton_bg_box_edit_text_error;
        editText.setBackgroundResource(i10);
        ((q8.d) J1()).f51646e.setBackgroundResource(i10);
        ((q8.d) J1()).f51647f.setBackgroundResource(i10);
        ((q8.d) J1()).f51648g.setBackgroundResource(i10);
        ((q8.d) J1()).f51658q.setVisibility(0);
        U2();
    }

    /* access modifiers changed from: private */
    public final void e3(View view, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new p1(this, str)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void f3(PublicIpLookUpActivity publicIpLookUpActivity, String str, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(publicIpLookUpActivity, "this$0");
        f0.p(str, "$ip");
        publicIpLookUpActivity.K2().y(str);
    }

    /* access modifiers changed from: private */
    public final void g3(l lVar) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.f.mp_svg_nav_info).m(c.f.mp_svg_cross_circle).z(false).j(c.k.common_close).f(c.d.mp_hs_security_norton_sheet_ip_lookup_result).g(new w1(this, lVar));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "IpLookupResultBottomSheet");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (r1 != null) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007e, code lost:
        if (r1 != null) goto L_0x0080;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h3(com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity r4, com.tplink.apps.data.security.norton.model.l r5, com.tplink.design.bottomsheet.TPModalBottomSheet r6, android.view.View r7) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "$publicIpLookupResult"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "tpModalBottomSheet"
            kotlin.jvm.internal.f0.p(r6, r0)
            r0 = 0
            if (r7 == 0) goto L_0x0017
            q8.w r7 = q8.w.a(r7)
            goto L_0x0018
        L_0x0017:
            r7 = r0
        L_0x0018:
            com.tplink.apps.feature.security.norton.viewmodel.PublicIpLookupViewModel r1 = r4.K2()
            java.lang.String r1 = r1.E()
            java.lang.String r2 = r5.f()
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            if (r1 == 0) goto L_0x0059
            int r1 = com.tplink.apps.feature.security.norton.c.g.mp_hs_security_norton_public_ip_lookup_lookup_current_ip_address
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r2 = "getString(R.string.mp_hs…ookup_current_ip_address)"
            kotlin.jvm.internal.f0.o(r1, r2)
            if (r7 == 0) goto L_0x003a
            android.widget.TextView r2 = r7.f51804b
            goto L_0x003b
        L_0x003a:
            r2 = r0
        L_0x003b:
            if (r2 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r2.setText(r1)
        L_0x0041:
            if (r7 == 0) goto L_0x0083
            android.widget.TextView r2 = r7.f51804b
            if (r2 == 0) goto L_0x0083
            com.tplink.design.util.accessibility.d r2 = com.tplink.design.util.accessibility.g.g(r2)
            if (r2 == 0) goto L_0x0083
            com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity$showTestResult$1$1 r3 = new com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity$showTestResult$1$1
            r3.<init>(r1, r5)
            com.tplink.design.util.accessibility.d r1 = r2.r(r3)
            if (r1 == 0) goto L_0x0083
            goto L_0x0080
        L_0x0059:
            if (r7 == 0) goto L_0x005e
            android.widget.TextView r1 = r7.f51804b
            goto L_0x005f
        L_0x005e:
            r1 = r0
        L_0x005f:
            if (r1 != 0) goto L_0x0062
            goto L_0x0069
        L_0x0062:
            java.lang.String r2 = r5.f()
            r1.setText(r2)
        L_0x0069:
            if (r7 == 0) goto L_0x0083
            android.widget.TextView r1 = r7.f51804b
            if (r1 == 0) goto L_0x0083
            com.tplink.design.util.accessibility.d r1 = com.tplink.design.util.accessibility.g.g(r1)
            if (r1 == 0) goto L_0x0083
            com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity$showTestResult$1$2 r2 = new com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity$showTestResult$1$2
            r2.<init>(r4, r5)
            com.tplink.design.util.accessibility.d r1 = r1.r(r2)
            if (r1 == 0) goto L_0x0083
        L_0x0080:
            r1.t()
        L_0x0083:
            if (r7 == 0) goto L_0x008e
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51805c
            if (r1 == 0) goto L_0x008e
            android.widget.TextView r1 = r1.getContent()
            goto L_0x008f
        L_0x008e:
            r1 = r0
        L_0x008f:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != 0) goto L_0x0095
            goto L_0x0098
        L_0x0095:
            r1.setMaxLines(r2)
        L_0x0098:
            if (r7 == 0) goto L_0x00a3
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51805c
            if (r1 == 0) goto L_0x00a3
            android.widget.TextView r1 = r1.getTitle()
            goto L_0x00a4
        L_0x00a3:
            r1 = r0
        L_0x00a4:
            if (r1 != 0) goto L_0x00a7
            goto L_0x00aa
        L_0x00a7:
            r1.setMaxLines(r2)
        L_0x00aa:
            if (r7 == 0) goto L_0x00b5
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51807e
            if (r1 == 0) goto L_0x00b5
            android.widget.TextView r1 = r1.getContent()
            goto L_0x00b6
        L_0x00b5:
            r1 = r0
        L_0x00b6:
            if (r1 != 0) goto L_0x00b9
            goto L_0x00bc
        L_0x00b9:
            r1.setMaxLines(r2)
        L_0x00bc:
            if (r7 == 0) goto L_0x00c6
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51807e
            if (r1 == 0) goto L_0x00c6
            android.widget.TextView r0 = r1.getTitle()
        L_0x00c6:
            if (r0 != 0) goto L_0x00c9
            goto L_0x00cc
        L_0x00c9:
            r0.setMaxLines(r2)
        L_0x00cc:
            java.lang.String r0 = ""
            if (r7 == 0) goto L_0x00e2
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51807e
            if (r1 == 0) goto L_0x00e2
            java.lang.String r2 = r5.h()
            if (r2 != 0) goto L_0x00db
            r2 = r0
        L_0x00db:
            java.lang.String r2 = r4.J2(r2)
            r1.setContentText((java.lang.String) r2)
        L_0x00e2:
            if (r7 == 0) goto L_0x00f7
            com.tplink.design.list.TPTwoLineItemView r1 = r7.f51805c
            if (r1 == 0) goto L_0x00f7
            java.lang.String r5 = r5.g()
            if (r5 != 0) goto L_0x00ef
            goto L_0x00f0
        L_0x00ef:
            r0 = r5
        L_0x00f0:
            java.lang.String r4 = r4.J2(r0)
            r1.setContentText((java.lang.String) r4)
        L_0x00f7:
            if (r7 == 0) goto L_0x0105
            android.widget.Button r4 = r7.f51808f
            if (r4 == 0) goto L_0x0105
            com.tplink.apps.feature.security.norton.view.y1 r5 = new com.tplink.apps.feature.security.norton.view.y1
            r5.<init>(r6)
            r4.setOnClickListener(r5)
        L_0x0105:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity.h3(com.tplink.apps.feature.security.norton.view.PublicIpLookUpActivity, com.tplink.apps.data.security.norton.model.l, com.tplink.design.bottomsheet.TPModalBottomSheet, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void i3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f39822i1 == null) {
            f39822i1 = new sb.c();
        }
        if (!f39822i1.b(sb.d.b("com/tplink/apps/feature/security/norton/view/PublicIpLookUpActivity", "showTestResult$lambda$6$lambda$5", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void j3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void n3() {
        ((q8.d) J1()).f51643b.setEnabled(P2());
    }

    public static final /* synthetic */ q8.d z2(PublicIpLookUpActivity publicIpLookUpActivity) {
        return (q8.d) publicIpLookUpActivity.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G2 */
    public q8.d t1(@Nullable Bundle bundle) {
        q8.d c10 = q8.d.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        K2().B();
        K2().G().j(this, new z1(new PublicIpLookUpActivity$subscribeViewModel$1(this)));
        O2();
        V2();
        K2().getEditTextIp().j(this, new m1(new PublicIpLookUpActivity$subscribeViewModel$2(this)));
        K2().getResult().j(this, new n1(new PublicIpLookUpActivity$subscribeViewModel$3(this)));
        K2().F().j(this, new o1(new PublicIpLookUpActivity$subscribeViewModel$4(this)));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        BaseMvvmActivity.X1(this, "N360", NortonAnalysis.ACTION_NORTON_PUBLIC_IP_LOOK_UP, (String) null, 4, (Object) null);
        super.onDestroy();
    }
}
