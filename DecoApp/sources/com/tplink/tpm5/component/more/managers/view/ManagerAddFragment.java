package com.tplink.tpm5.component.more.managers.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.managers.viewmodel.z;
import gk.sp;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001a\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/tpm5/component/more/managers/view/ManagerAddFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/sp;", "Lkotlin/d1;", "B3", "", "z3", "", "code", "D3", "(Ljava/lang/Integer;)V", "", "s", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "y3", "q3", "L2", "Lcom/tplink/tpm5/component/more/managers/viewmodel/z;", "V1", "Lcom/tplink/tpm5/component/more/managers/viewmodel/z;", "mViewModel", "<init>", "()V", "b2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ManagerAddFragment extends BaseMvvmModalSheet<sp> {
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final a f63856b2 = new a((u) null);
    @Nullable
    private z V1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/managers/view/ManagerAddFragment$a;", "", "Lcom/tplink/tpm5/component/more/managers/view/ManagerAddFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ManagerAddFragment a() {
            return new ManagerAddFragment();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/managers/view/ManagerAddFragment$b", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ManagerAddFragment f63857a;

        b(ManagerAddFragment managerAddFragment) {
            this.f63857a = managerAddFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            ManagerAddFragment.v3(this.f63857a).f85331b.setError((CharSequence) null);
            if (ManagerAddFragment.v3(this.f63857a).f85331b.getText().length() > 0) {
                this.f63857a.h2(Boolean.TRUE);
            }
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    /* access modifiers changed from: private */
    public static final void A3(ManagerAddFragment managerAddFragment, TPModalBottomSheet tPModalBottomSheet) {
        z zVar;
        f0.p(managerAddFragment, "this$0");
        com.tplink.libtputility.platform.a.m(managerAddFragment.getActivity());
        managerAddFragment.h2(Boolean.FALSE);
        if (managerAddFragment.z3() && (zVar = managerAddFragment.V1) != null) {
            zVar.C(StringsKt__StringsKt.E5(((sp) managerAddFragment.Y2()).f85331b.getText()).toString());
        }
    }

    private final void B3() {
        ((sp) Y2()).f85331b.addTextChangedListener(new b(this));
        EditText editText = ((sp) Y2()).f85331b.getEditText();
        if (editText != null) {
            editText.setOnEditorActionListener(new a(this));
        }
        EditText editText2 = ((sp) Y2()).f85331b.getEditText();
        if (editText2 != null) {
            editText2.setImeOptions(6);
        }
        nk.b.A(requireActivity(), requireDialog(), ((sp) Y2()).f85331b.getEditText());
    }

    /* access modifiers changed from: private */
    public static final boolean C3(ManagerAddFragment managerAddFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(managerAddFragment, "this$0");
        if (xd.b.h(((sp) managerAddFragment.Y2()).f85331b.getText())) {
            ((sp) managerAddFragment.Y2()).f85331b.setError((CharSequence) null);
            z zVar = managerAddFragment.V1;
            if (zVar == null) {
                return true;
            }
            zVar.C(StringsKt__StringsKt.E5(((sp) managerAddFragment.Y2()).f85331b.getText()).toString());
            return true;
        }
        ((sp) managerAddFragment.Y2()).f85331b.setError((CharSequence) managerAddFragment.getString(R.string.managers_invalid_email_format));
        managerAddFragment.h2(Boolean.FALSE);
        ((sp) managerAddFragment.Y2()).f85331b.requestAccessibilityFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public final void D3(Integer num) {
        String str;
        String str2;
        if (num == null) {
            TPTopBar W0 = W0();
            if (W0 != null) {
                W0.setEndOptionLoadingIndicatorVisible(true);
            }
            ((sp) Y2()).f85331b.setEnabled(false);
        } else if (num.intValue() != 0) {
            TPTopBar W02 = W0();
            if (W02 != null) {
                W02.setEndOptionLoadingIndicatorVisible(false);
            }
            ((sp) Y2()).f85331b.setEnabled(true);
            int intValue = num.intValue();
            if (intValue == -20618) {
                str = getString(R.string.managers_remove_users_failed_account_not_exist);
                str2 = "getString(R.string.manag…failed_account_not_exist)";
            } else if (intValue != -20508) {
                str = getString(R.string.account_upload_avatar_failed);
                str2 = "getString(R.string.account_upload_avatar_failed)";
            } else {
                str = getString(R.string.parent_control_add_client_range_out);
                str2 = "getString(\n             …out\n                    )";
            }
            f0.o(str, str2);
            E3(str);
            h2(Boolean.FALSE);
        } else {
            dismiss();
        }
    }

    private final void E3(String str) {
        nk.b.D(str, ((sp) Y2()).getRoot());
    }

    /* access modifiers changed from: private */
    public static final void F3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ sp v3(ManagerAddFragment managerAddFragment) {
        return (sp) managerAddFragment.Y2();
    }

    private final boolean z3() {
        if (xd.b.h(((sp) Y2()).f85331b.getText())) {
            ((sp) Y2()).f85331b.setError((CharSequence) null);
            return true;
        }
        ((sp) Y2()).f85331b.setError((CharSequence) getString(R.string.managers_invalid_email_format));
        ((sp) Y2()).f85331b.requestAccessibilityFocus();
        return false;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.managers_add_manager));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new c(this));
        S1(Integer.valueOf(R.layout.sheet_manager_add));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        LiveData<Integer> J;
        z zVar = (z) new w0((a1) this, (w0.b) new i((Fragment) this)).a(z.class);
        this.V1 = zVar;
        if (!(zVar == null || (J = zVar.J()) == null)) {
            J.j(this, new b(new ManagerAddFragment$subscribeViewModel$1(this)));
        }
        B3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y3 */
    public sp G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        sp a10 = sp.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
