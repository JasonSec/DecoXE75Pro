package com.tplink.apps.feature.security.norton.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.ReplacementTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.adapter.MacLookupHistoryAdapter;
import com.tplink.apps.feature.security.norton.analysis.NortonAnalysis;
import com.tplink.apps.feature.security.norton.bean.ListType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.MacAddressLookupViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.Regex;
import org.apache.commons.codec.language.l;
import org.bouncycastle.pqc.math.linearalgebra.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.x;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001.\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003456B\u0007¢\u0006\u0004\b2\u00103J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J$\u0010\u0010\u001a\u00020\u00052\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0002J\u0012\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010\"\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010#\u001a\u00020\u0005H\u0014R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00067"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lq8/a;", "Lcom/tplink/apps/data/security/norton/model/c;", "macLookupResult", "Lkotlin/d1;", "Z2", "", "content", "G2", "J2", "I2", "P2", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "macLookupResults", "M2", "F2", "L2", "Landroid/view/View;", "view", "mac", "X2", "str", "", "E2", "W2", "V2", "f3", "K2", "O2", "Landroid/os/Bundle;", "savedInstanceState", "D2", "e2", "onDestroy", "Lcom/tplink/apps/feature/security/norton/viewmodel/MacAddressLookupViewModel;", "S", "Lkotlin/p;", "H2", "()Lcom/tplink/apps/feature/security/norton/viewmodel/MacAddressLookupViewModel;", "viewModel", "Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter;", "W", "Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter;", "adapter", "com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$d", "X", "Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$d;", "callback", "<init>", "()V", "a", "b", "c", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class MacAddressLookupActivity extends Hilt_MacAddressLookupActivity<q8.a> {
    private static sb.c Y;
    @NotNull
    private final p S = r.a(new MacAddressLookupActivity$viewModel$2(this));
    @Nullable
    private MacLookupHistoryAdapter W;
    @NotNull
    private final d X = new d(this);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u001a\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J*\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016J*\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$a;", "Landroid/text/TextWatcher;", "", "str", "Lkotlin/d1;", "a", "Landroid/text/Editable;", "s", "afterTextChanged", "", "", "start", "count", "after", "beforeTextChanged", "before", "onTextChanged", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "editText", "b", "nextEditText", "Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$b;", "c", "Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$b;", "textChangeListener", "et", "nextEt", "listener", "<init>", "(Landroid/widget/EditText;Landroid/widget/EditText;Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$b;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements TextWatcher {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final EditText f39770a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final EditText f39771b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final b f39772c;

        public a(@NotNull EditText editText, @Nullable EditText editText2, @NotNull b bVar) {
            f0.p(editText, "et");
            f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f39770a = editText;
            this.f39771b = editText2;
            this.f39772c = bVar;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(EditText editText, EditText editText2, b bVar, int i10, u uVar) {
            this(editText, (i10 & 2) != 0 ? null : editText2, bVar);
        }

        private final void a(String str) {
            boolean z10 = false;
            if (!StringsKt__StringsKt.V2(str, "-", false, 2, (Object) null)) {
                String substring = str.substring(0, str.length() >= 2 ? 2 : str.length());
                f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                r8.a.a(this.f39770a, substring);
                EditText editText = this.f39771b;
                if (editText != null && str.length() > 2) {
                    editText.requestFocus();
                    String substring2 = str.substring(2);
                    f0.o(substring2, "this as java.lang.String).substring(startIndex)");
                    r8.a.a(editText, substring2);
                    return;
                }
                return;
            }
            List T4 = StringsKt__StringsKt.T4(str, new String[]{"-"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = T4.iterator();
            while (true) {
                boolean z11 = true;
                if (!it2.hasNext()) {
                    break;
                }
                String str2 = (String) it2.next();
                if (str2.length() <= 0) {
                    z11 = false;
                }
                if (z11) {
                    if (str2.length() < 2) {
                        str2 = '0' + str2;
                    }
                    arrayList.add(str2);
                }
            }
            if (arrayList.size() > 0) {
                EditText editText2 = this.f39770a;
                Object obj = arrayList.get(0);
                f0.o(obj, "emptyStr[0]");
                String substring3 = ((String) obj).substring(0, ((String) arrayList.get(0)).length() >= 2 ? 2 : ((String) arrayList.get(0)).length());
                f0.o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                r8.a.a(editText2, substring3);
            } else if (StringsKt__StringsKt.V2(str, "-", false, 2, (Object) null)) {
                r8.a.a(this.f39770a, "00");
                EditText editText3 = this.f39771b;
                if (editText3 != null) {
                    editText3.requestFocus();
                }
            }
            String str3 = "";
            if (arrayList.size() > 1) {
                for (int i10 = 1; i10 < arrayList.size(); i10++) {
                    str3 = (str3 + l.f94698d) + ((String) arrayList.get(i10));
                }
            }
            EditText editText4 = this.f39771b;
            if (editText4 == null) {
                return;
            }
            if (str.length() > 2 || u.J1(str, "-", false, 2, (Object) null) || StringsKt__StringsKt.V2(str3, "-", false, 2, (Object) null)) {
                editText4.requestFocus();
                if (str3.length() > 0) {
                    z10 = true;
                }
                if (z10) {
                    r8.a.a(editText4, str3);
                }
            }
        }

        public void afterTextChanged(@Nullable Editable editable) {
            String valueOf = String.valueOf(editable);
            this.f39772c.b();
            if (StringsKt__StringsKt.V2(valueOf, "-", false, 2, (Object) null)) {
                if (valueOf.length() == 1) {
                    r8.a.a(this.f39770a, "");
                    return;
                }
            } else if (valueOf.length() <= 2) {
                return;
            }
            a(valueOf);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$b;", "", "Lkotlin/d1;", "b", "c", "", "enable", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z10);

        void b();

        void c();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0014¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$c;", "Landroid/text/method/ReplacementTransformationMethod;", "", "getOriginal", "getReplacement", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    private static final class c extends ReplacementTransformationMethod {
        /* access modifiers changed from: protected */
        @NotNull
        public char[] getOriginal() {
            return new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        }

        /* access modifiers changed from: protected */
        @NotNull
        public char[] getReplacement() {
            return new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', w.f102268e, 'M', 'N', 'O', 'P', 'Q', w.f102270g, 'S', 'T', w.f102269f, 'V', 'W', 'X', 'Y', w.f102266c};
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$d", "Lcom/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$b;", "Lkotlin/d1;", "b", "c", "", "enable", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MacAddressLookupActivity f39773a;

        d(MacAddressLookupActivity macAddressLookupActivity) {
            this.f39773a = macAddressLookupActivity;
        }

        public void a(boolean z10) {
            MacAddressLookupActivity.w2(this.f39773a).f51605b.setEnabled(z10);
        }

        public void b() {
            this.f39773a.V2();
        }

        public void c() {
            this.f39773a.W2();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity$e", "Lcom/tplink/apps/feature/security/norton/adapter/MacLookupHistoryAdapter$c;", "", "mac", "Lkotlin/d1;", "a", "Landroid/view/View;", "view", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements MacLookupHistoryAdapter.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MacAddressLookupActivity f39774a;

        e(MacAddressLookupActivity macAddressLookupActivity) {
            this.f39774a = macAddressLookupActivity;
        }

        public void a(@NotNull String str) {
            f0.p(str, "mac");
            if (!MacAddressLookupActivity.w2(this.f39774a).f51605b.getInProgress()) {
                MacAddressLookupActivity.w2(this.f39774a).f51605b.setInProgress(true);
                List T4 = StringsKt__StringsKt.T4(str, new String[]{"-"}, false, 0, 6, (Object) null);
                if (T4.size() > 2) {
                    EditText editText = MacAddressLookupActivity.w2(this.f39774a).f51607d;
                    f0.o(editText, "viewBinding.etMacAddress1");
                    r8.a.a(editText, (String) T4.get(0));
                    EditText editText2 = MacAddressLookupActivity.w2(this.f39774a).f51608e;
                    f0.o(editText2, "viewBinding.etMacAddress2");
                    r8.a.a(editText2, (String) T4.get(1));
                    EditText editText3 = MacAddressLookupActivity.w2(this.f39774a).f51609f;
                    f0.o(editText3, "viewBinding.etMacAddress3");
                    r8.a.a(editText3, (String) T4.get(2));
                }
                this.f39774a.H2().x(str, this.f39774a);
            }
        }

        public void b(@NotNull View view, @NotNull String str) {
            f0.p(view, "view");
            f0.p(str, "mac");
            this.f39774a.X2(view, str);
        }
    }

    private final boolean E2(String str) {
        if (str == null) {
            return false;
        }
        return new Regex("[A-Fa-f0-9]{2}").matches(str);
    }

    private final void F2() {
        ((q8.a) J1()).f51607d.clearFocus();
        ((q8.a) J1()).f51608e.clearFocus();
        ((q8.a) J1()).f51609f.clearFocus();
    }

    private final String G2(String str) {
        if (!(str.length() == 0) && !f0.g(str, "--")) {
            return str;
        }
        String string = getString(c.k.common_unknown);
        f0.o(string, "{\n            getString(…common_unknown)\n        }");
        return string;
    }

    /* access modifiers changed from: private */
    public final MacAddressLookupViewModel H2() {
        return (MacAddressLookupViewModel) this.S.getValue();
    }

    private final void I2() {
        TextView textView = ((q8.a) J1()).f51615l;
        f0.o(textView, "viewBinding.tvEnterMac");
        g.g(textView).t();
        TextView textView2 = ((q8.a) J1()).f51612i;
        f0.o(textView2, "viewBinding.recentResultTitle");
        g.g(textView2).t();
        TPUnderlineButton tPUnderlineButton = ((q8.a) J1()).f51606c;
        f0.o(tPUnderlineButton, "viewBinding.clearTextBtn");
        g.g(tPUnderlineButton).g();
        TPIndeterminateProgressButton tPIndeterminateProgressButton = ((q8.a) J1()).f51605b;
        f0.o(tPIndeterminateProgressButton, "viewBinding.btnLookup");
        g.g(tPIndeterminateProgressButton).r(new MacAddressLookupActivity$initAccessibility$1(this));
    }

    private final void J2() {
        int i10;
        Window window;
        EditText editText = ((q8.a) J1()).f51607d;
        f0.o(editText, "viewBinding.etMacAddress1");
        EditText editText2 = ((q8.a) J1()).f51608e;
        f0.o(editText2, "viewBinding.etMacAddress2");
        EditText editText3 = ((q8.a) J1()).f51609f;
        f0.o(editText3, "viewBinding.etMacAddress3");
        c cVar = new c();
        editText.setTransformationMethod(cVar);
        editText2.setTransformationMethod(cVar);
        editText3.setTransformationMethod(cVar);
        editText.addTextChangedListener(new a(editText, editText2, this.X));
        editText2.addTextChangedListener(new a(editText2, editText3, this.X));
        editText3.addTextChangedListener(new a(editText3, (EditText) null, this.X));
        editText2.setOnKeyListener(new r8.d(editText2, editText));
        editText3.setOnKeyListener(new r8.d(editText3, editText2));
        editText.setImeOptions(5);
        editText2.setImeOptions(5);
        editText3.setImeOptions(6);
        if (e7.c.p(this)) {
            window = getWindow();
            i10 = 32;
        } else {
            window = getWindow();
            i10 = 16;
        }
        window.setSoftInputMode(i10);
    }

    private final boolean K2() {
        Editable text = ((q8.a) J1()).f51607d.getText();
        f0.o(text, "viewBinding.etMacAddress1.text");
        if (text.length() > 0) {
            Editable text2 = ((q8.a) J1()).f51608e.getText();
            f0.o(text2, "viewBinding.etMacAddress2.text");
            if (text2.length() > 0) {
                Editable text3 = ((q8.a) J1()).f51609f.getText();
                f0.o(text3, "viewBinding.etMacAddress3.text");
                if (text3.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void L2() {
        String obj = ((q8.a) J1()).f51607d.getText().toString();
        String obj2 = ((q8.a) J1()).f51608e.getText().toString();
        String obj3 = ((q8.a) J1()).f51609f.getText().toString();
        if (!E2(obj) || !E2(obj2) || !E2(obj3)) {
            ((q8.a) J1()).f51605b.setInProgress(false);
            W2();
            return;
        }
        ((q8.a) J1()).f51618o.setVisibility(8);
        EditText editText = ((q8.a) J1()).f51607d;
        f0.o(editText, "viewBinding.etMacAddress1");
        r8.a.b(editText);
        ((q8.a) J1()).f51605b.setInProgress(true);
        String upperCase = (obj + l.f94698d + obj2 + l.f94698d + obj3).toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        H2().x(upperCase, this);
        V2();
    }

    /* access modifiers changed from: private */
    public final void M2(ArrayList<com.tplink.apps.data.security.norton.model.c> arrayList) {
        Group group;
        int i10 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            group = ((q8.a) J1()).f51610g;
            i10 = 8;
        } else {
            ArrayList<p8.a> p10 = H2().p(arrayList);
            if (p10.size() >= H2().w()) {
                p10.add(new p8.a(MacLookupHistoryAdapter.f39613g, (String) null, (String) null, ListType.BOTTOM));
            }
            if (this.W == null) {
                this.W = new MacLookupHistoryAdapter(this, new e(this), H2().w());
                ((q8.a) J1()).f51611h.setAdapter(this.W);
            }
            List T5 = CollectionsKt___CollectionsKt.T5(p10);
            MacLookupHistoryAdapter macLookupHistoryAdapter = this.W;
            if (macLookupHistoryAdapter != null) {
                macLookupHistoryAdapter.h(T5);
            }
            ((q8.a) J1()).f51611h.post(new j(this));
            group = ((q8.a) J1()).f51610g;
        }
        group.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void N2(MacAddressLookupActivity macAddressLookupActivity) {
        f0.p(macAddressLookupActivity, "this$0");
        ((q8.a) macAddressLookupActivity.J1()).f51611h.scrollToPosition(0);
    }

    private final void O2() {
        TextView textView = ((q8.a) J1()).f51618o;
        f0.o(textView, "viewBinding.tvWarning");
        g.b(textView);
    }

    private final void P2() {
        V2();
        ((q8.a) J1()).f51613j.setOnClickListener(new b(this));
        ((q8.a) J1()).f51605b.setOnClickListener(new e(this));
        ((q8.a) J1()).f51606c.setOnClickListener(new f(this));
        ((q8.a) J1()).f51609f.setOnEditorActionListener(new g(this));
    }

    /* access modifiers changed from: private */
    public static final boolean Q2(MacAddressLookupActivity macAddressLookupActivity, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(macAddressLookupActivity, "this$0");
        if (6 != i10 || !macAddressLookupActivity.K2()) {
            return false;
        }
        macAddressLookupActivity.F2();
        macAddressLookupActivity.L2();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void R2(MacAddressLookupActivity macAddressLookupActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(sb.d.b("com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity", "setOnClick$lambda$6", new Object[]{view}))) {
            f0.p(macAddressLookupActivity, "this$0");
            macAddressLookupActivity.F2();
            EditText editText = ((q8.a) macAddressLookupActivity.J1()).f51607d;
            f0.o(editText, "viewBinding.etMacAddress1");
            r8.a.b(editText);
        }
    }

    /* access modifiers changed from: private */
    public static final void S2(MacAddressLookupActivity macAddressLookupActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(sb.d.b("com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity", "setOnClick$lambda$7", new Object[]{view}))) {
            f0.p(macAddressLookupActivity, "this$0");
            macAddressLookupActivity.F2();
            macAddressLookupActivity.L2();
        }
    }

    /* access modifiers changed from: private */
    public static final void T2(MacAddressLookupActivity macAddressLookupActivity, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(sb.d.b("com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity", "setOnClick$lambda$9", new Object[]{view}))) {
            f0.p(macAddressLookupActivity, "this$0");
            new x2.b(macAddressLookupActivity).m(c.g.mp_hs_security_norton_clear_history_tips).B(c.k.common_clear, new h(macAddressLookupActivity)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public static final void U2(MacAddressLookupActivity macAddressLookupActivity, DialogInterface dialogInterface, int i10) {
        f0.p(macAddressLookupActivity, "this$0");
        macAddressLookupActivity.H2().n();
    }

    /* access modifiers changed from: private */
    public final void V2() {
        ((q8.a) J1()).f51618o.setVisibility(8);
        EditText editText = ((q8.a) J1()).f51607d;
        int i10 = c.b.mp_hs_security_norton_bg_box_edit_text;
        editText.setBackgroundResource(i10);
        ((q8.a) J1()).f51608e.setBackgroundResource(i10);
        ((q8.a) J1()).f51609f.setBackgroundResource(i10);
        f3();
    }

    /* access modifiers changed from: private */
    public final void W2() {
        ((q8.a) J1()).f51618o.setVisibility(0);
        ((q8.a) J1()).f51605b.setEnabled(false);
        EditText editText = ((q8.a) J1()).f51607d;
        int i10 = c.b.mp_hs_security_norton_bg_box_edit_text_error;
        editText.setBackgroundResource(i10);
        ((q8.a) J1()).f51608e.setBackgroundResource(i10);
        ((q8.a) J1()).f51609f.setBackgroundResource(i10);
        O2();
    }

    /* access modifiers changed from: private */
    public final void X2(View view, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new k(this, str)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void Y2(MacAddressLookupActivity macAddressLookupActivity, String str, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(macAddressLookupActivity, "this$0");
        f0.p(str, "$mac");
        macAddressLookupActivity.H2().q(str);
    }

    /* access modifiers changed from: private */
    public final void Z2(com.tplink.apps.data.security.norton.model.c cVar) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(c.f.mp_svg_nav_info).m(c.f.mp_svg_cross_circle_surface).z(false).j(c.k.common_close).f(c.d.mp_hs_security_norton_sheet_mac_lookup_result).g(new d(cVar, this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, "MacLookupResultBottomSheet");
    }

    /* access modifiers changed from: private */
    public static final void a3(com.tplink.apps.data.security.norton.model.c cVar, MacAddressLookupActivity macAddressLookupActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        Button button;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TextView textView;
        com.tplink.design.util.accessibility.d g10;
        com.tplink.design.util.accessibility.d r10;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        f0.p(cVar, "$macLookupResult");
        f0.p(macAddressLookupActivity, "this$0");
        f0.p(tPModalBottomSheet, "tpModalBottomSheet");
        TextView textView2 = null;
        x a10 = view != null ? x.a(view) : null;
        TextView content = (a10 == null || (tPTwoLineItemView6 = a10.f51810b) == null) ? null : tPTwoLineItemView6.getContent();
        if (content != null) {
            content.setMaxLines(Integer.MAX_VALUE);
        }
        TextView title = (a10 == null || (tPTwoLineItemView5 = a10.f51810b) == null) ? null : tPTwoLineItemView5.getTitle();
        if (title != null) {
            title.setMaxLines(Integer.MAX_VALUE);
        }
        TextView content2 = (a10 == null || (tPTwoLineItemView4 = a10.f51812d) == null) ? null : tPTwoLineItemView4.getContent();
        if (content2 != null) {
            content2.setMaxLines(Integer.MAX_VALUE);
        }
        TextView title2 = (a10 == null || (tPTwoLineItemView3 = a10.f51812d) == null) ? null : tPTwoLineItemView3.getTitle();
        if (title2 != null) {
            title2.setMaxLines(Integer.MAX_VALUE);
        }
        if (a10 != null) {
            textView2 = a10.f51813e;
        }
        if (textView2 != null) {
            textView2.setText(cVar.f());
        }
        if (!(a10 == null || (textView = a10.f51813e) == null || (g10 = g.g(textView)) == null || (r10 = g10.r(new MacAddressLookupActivity$showTestResult$1$1(macAddressLookupActivity, cVar))) == null)) {
            r10.t();
        }
        String str = "";
        if (!(a10 == null || (tPTwoLineItemView2 = a10.f51812d) == null)) {
            String h10 = cVar.h();
            if (h10 == null) {
                h10 = str;
            }
            tPTwoLineItemView2.setContentText(macAddressLookupActivity.G2(h10));
        }
        if (!(a10 == null || (tPTwoLineItemView = a10.f51810b) == null)) {
            String g11 = cVar.g();
            if (g11 != null) {
                str = g11;
            }
            tPTwoLineItemView.setContentText(macAddressLookupActivity.G2(str));
        }
        if (a10 != null && (button = a10.f51814f) != null) {
            button.setOnClickListener(new i(tPModalBottomSheet));
        }
    }

    /* access modifiers changed from: private */
    public static final void b3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (Y == null) {
            Y = new sb.c();
        }
        if (!Y.b(sb.d.b("com/tplink/apps/feature/security/norton/view/MacAddressLookupActivity", "showTestResult$lambda$5$lambda$4", new Object[]{view}))) {
            f0.p(tPModalBottomSheet, "$tpModalBottomSheet");
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void c3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e3(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void f3() {
        ((q8.a) J1()).f51605b.setEnabled(K2());
    }

    public static final /* synthetic */ q8.a w2(MacAddressLookupActivity macAddressLookupActivity) {
        return (q8.a) macAddressLookupActivity.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D2 */
    public q8.a t1(@Nullable Bundle bundle) {
        q8.a c10 = q8.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        J2();
        I2();
        P2();
        H2().s().j(this, new l(new MacAddressLookupActivity$subscribeViewModel$1(this)));
        H2().getMacVendorData().j(this, new m(new MacAddressLookupActivity$subscribeViewModel$2(this)));
        H2().r().j(this, new c(new MacAddressLookupActivity$subscribeViewModel$3(this)));
        H2().t();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        BaseMvvmActivity.X1(this, "N360", NortonAnalysis.ACTION_NORTON_MAC_LOOK_UP, (String) null, 4, (Object) null);
        super.onDestroy();
    }
}
