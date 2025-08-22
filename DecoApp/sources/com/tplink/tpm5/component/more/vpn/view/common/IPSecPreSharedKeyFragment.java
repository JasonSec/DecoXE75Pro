package com.tplink.tpm5.component.more.vpn.view.common;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.ot;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/ot;", "Lkotlin/d1;", "z3", "y3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "w3", "q3", "Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$b;", "listener", "B3", "V1", "Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$b;", "<init>", "()V", "b2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class IPSecPreSharedKeyFragment extends BaseMvvmModalSheet<ot> {
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final a f69823b2 = new a((u) null);
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private static final String f69824i2 = "^[a-zA-Z0-9`\\-~!#$%^()_'{}=*+\\[\\]\\\\;,./|:?@]{1,32}$";
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private static final String f69825v2 = "IPSec Pre-Shared Key";

    /* renamed from: w2  reason: collision with root package name */
    private static final int f69826w2 = 32;
    private b V1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$a;", "", "", "psk", "Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment;", "a", "IP_SEC_KEY", "Ljava/lang/String;", "", "MAX_PSK_LENGTH", "I", "PSK_REGEX", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPSecPreSharedKeyFragment a(@NotNull String str) {
            f0.p(str, "psk");
            IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment = new IPSecPreSharedKeyFragment();
            Bundle bundle = new Bundle();
            bundle.putString(IPSecPreSharedKeyFragment.f69825v2, str);
            iPSecPreSharedKeyFragment.setArguments(bundle);
            return iPSecPreSharedKeyFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$b;", "", "", "psk", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull String str);
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/common/IPSecPreSharedKeyFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPSecPreSharedKeyFragment f69827a;

        c(IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment) {
            this.f69827a = iPSecPreSharedKeyFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment;
            Boolean bool;
            if (editable == null || editable.length() == 0) {
                IPSecPreSharedKeyFragment.u3(this.f69827a).f84271b.setError((CharSequence) null);
            } else if (editable.toString().length() > 32) {
                IPSecPreSharedKeyFragment.u3(this.f69827a).f84271b.setError((CharSequence) this.f69827a.getString(R.string.common_invalid_params_exceed_limit, 32));
            } else {
                IPSecPreSharedKeyFragment.u3(this.f69827a).f84271b.setError((CharSequence) null);
                iPSecPreSharedKeyFragment = this.f69827a;
                bool = Boolean.TRUE;
                iPSecPreSharedKeyFragment.h2(bool);
            }
            iPSecPreSharedKeyFragment = this.f69827a;
            bool = Boolean.FALSE;
            iPSecPreSharedKeyFragment.h2(bool);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public static final boolean A3(IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(iPSecPreSharedKeyFragment, "this$0");
        if (6 != i10 || !f0.g(iPSecPreSharedKeyFragment.a1(), Boolean.TRUE)) {
            return false;
        }
        iPSecPreSharedKeyFragment.y3();
        return false;
    }

    public static final /* synthetic */ ot u3(IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment) {
        return (ot) iPSecPreSharedKeyFragment.Y2();
    }

    /* access modifiers changed from: private */
    public static final void x3(IPSecPreSharedKeyFragment iPSecPreSharedKeyFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(iPSecPreSharedKeyFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        iPSecPreSharedKeyFragment.y3();
    }

    private final void y3() {
        String text = ((ot) Y2()).f84271b.getText();
        if (Pattern.compile(f69824i2).matcher(text).matches()) {
            b bVar = this.V1;
            if (bVar != null) {
                if (bVar == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    bVar = null;
                }
                bVar.a(text);
            }
            dismiss();
            return;
        }
        ((ot) Y2()).f84271b.setError((CharSequence) getString(R.string.common_invalid_format));
        h2(Boolean.FALSE);
    }

    private final void z3() {
        ((ot) Y2()).f84271b.addTextChangedListener(new c(this));
        EditText editText = ((ot) Y2()).f84271b.getEditText();
        if (editText != null) {
            editText.setImeOptions(6);
            editText.setImeActionLabel(getString(R.string.common_save), 6);
            editText.setOnEditorActionListener(new a(this));
            editText.requestFocus();
            editText.setSelection(((ot) Y2()).f84271b.getText().length());
            nk.b.A(requireActivity(), requireDialog(), editText);
        }
    }

    public final void B3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V1 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_server_ipsec_key));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_vpn_ipsec_key));
        V1(new b(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((ot) Y2()).f84271b.setText(arguments.getString(f69825v2, ""));
        }
        z3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w3 */
    public ot G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        ot a10 = ot.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
