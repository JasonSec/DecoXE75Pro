package com.tplink.tpm5.component.more.vpn.view.server.detail;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.fn;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u001a\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006'"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/fn;", "Lkotlin/d1;", "G3", "", "start", "end", "", "L3", "", "startIP", "endIP", "F3", "K3", "E3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "C3", "q3", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$b;", "listener", "M3", "V1", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$b;", "b2", "I", "maxClient", "i2", "Ljava/lang/String;", "v2", "<init>", "()V", "w2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ClientIPAddressFragment extends BaseMvvmModalSheet<fn> {
    private static final int E3 = 8;
    private static final int O2 = 0;
    private static final int V2 = 255;
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public static final a f69989w2 = new a((u) null);

    /* renamed from: w3  reason: collision with root package name */
    private static final int f69990w3 = 10;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private static final String f69991x2 = "CLIENT_IP";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private static final String f69992y2 = "MAX_CLIENT";
    private b V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f69993b2 = 10;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public String f69994i2 = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public String f69995v2 = "";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$a;", "", "", "clientIP", "", "maxClient", "Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment;", "a", "CLIENT_IP", "Ljava/lang/String;", "DEFAULT_BIT_COUNT", "I", "DEFAULT_MAX_CLIENT", "END_IP", "MAX_CLIENT", "START_IP", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ClientIPAddressFragment a(@NotNull String str, int i10) {
            f0.p(str, "clientIP");
            ClientIPAddressFragment clientIPAddressFragment = new ClientIPAddressFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ClientIPAddressFragment.f69991x2, str);
            bundle.putInt(ClientIPAddressFragment.f69992y2, i10);
            clientIPAddressFragment.setArguments(bundle);
            return clientIPAddressFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$b;", "", "", "clientIP", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull String str);
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClientIPAddressFragment f69996a;

        c(ClientIPAddressFragment clientIPAddressFragment) {
            this.f69996a = clientIPAddressFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f69996a.f69994i2 = String.valueOf(editable);
            ClientIPAddressFragment.y3(this.f69996a).f81924g.setVisibility(8);
            ClientIPAddressFragment.y3(this.f69996a).f81922e.setVisibility(8);
            ClientIPAddressFragment clientIPAddressFragment = this.f69996a;
            clientIPAddressFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(clientIPAddressFragment.f69994i2) || !TextUtils.isEmpty(this.f69996a.f69995v2)));
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/server/detail/ClientIPAddressFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClientIPAddressFragment f69997a;

        d(ClientIPAddressFragment clientIPAddressFragment) {
            this.f69997a = clientIPAddressFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f69997a.f69995v2 = String.valueOf(editable);
            ClientIPAddressFragment.y3(this.f69997a).f81924g.setVisibility(8);
            ClientIPAddressFragment.y3(this.f69997a).f81922e.setVisibility(8);
            ClientIPAddressFragment clientIPAddressFragment = this.f69997a;
            clientIPAddressFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(clientIPAddressFragment.f69994i2) || !TextUtils.isEmpty(this.f69997a.f69995v2)));
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public static final void D3(ClientIPAddressFragment clientIPAddressFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(clientIPAddressFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        clientIPAddressFragment.E3();
    }

    private final void E3() {
        b bVar;
        if (!K3(this.f69994i2, this.f69995v2) || (bVar = this.V1) == null) {
            h2(Boolean.valueOf(L3(this.f69994i2, this.f69995v2)));
            return;
        }
        if (bVar == null) {
            f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            bVar = null;
        }
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%s-%s", Arrays.copyOf(new Object[]{this.f69994i2, this.f69995v2}, 2));
        f0.o(format, "format(locale, format, *args)");
        bVar.a(format);
        dismiss();
    }

    private final boolean F3(int i10, int i11) {
        int i12;
        TextView textView;
        if ((i10 >>> 8) == (i11 >>> 8)) {
            int i13 = i10 & 255;
            int i14 = i11 & 255;
            if (i13 == 0 || i13 == 255 || i14 == 0 || i14 == 255) {
                ((fn) Y2()).f81924g.setVisibility(8);
                ((fn) Y2()).f81922e.setVisibility(0);
                textView = ((fn) Y2()).f81922e;
                i12 = R.string.advanced_ip_invalid;
            } else if (i14 < i13) {
                ((fn) Y2()).f81924g.setVisibility(8);
                ((fn) Y2()).f81922e.setVisibility(0);
                textView = ((fn) Y2()).f81922e;
                i12 = R.string.vpn_server_end_ip_greater_than_start;
            } else if ((i14 - i13) + 1 > this.f69993b2) {
                ((fn) Y2()).f81924g.setVisibility(8);
                ((fn) Y2()).f81922e.setVisibility(0);
                ((fn) Y2()).f81922e.setText(getString(R.string.vpn_server_client_ip_address_tv_text, Integer.valueOf(this.f69993b2)));
                return false;
            } else {
                ((fn) Y2()).f81922e.setVisibility(8);
                ((fn) Y2()).f81924g.setVisibility(8);
                return true;
            }
        } else {
            ((fn) Y2()).f81924g.setVisibility(8);
            ((fn) Y2()).f81922e.setVisibility(0);
            textView = ((fn) Y2()).f81922e;
            i12 = R.string.vpn_server_client_ip_out_of_range_hint;
        }
        textView.setText(i12);
        return false;
    }

    private final void G3() {
        ((fn) Y2()).f81923f.setText(this.f69994i2);
        ((fn) Y2()).f81923f.addTextChangedListener(new c(this));
        EditText editText = ((fn) Y2()).f81923f.getEditText();
        if (editText != null) {
            editText.setImeOptions(5);
            editText.setOnFocusChangeListener(new k0(editText, this));
        }
        ((fn) Y2()).f81921d.setText(this.f69995v2);
        ((fn) Y2()).f81921d.addTextChangedListener(new d(this));
        EditText editText2 = ((fn) Y2()).f81921d.getEditText();
        if (editText2 != null) {
            editText2.setImeOptions(6);
            editText2.setImeActionLabel(getString(R.string.common_save), 6);
            editText2.setOnFocusChangeListener(new l0(editText2, this));
            editText2.setOnEditorActionListener(new m0(this));
        }
        ((fn) Y2()).f81924g.setText(getString(R.string.vpn_server_client_ip_address_tv_text, Integer.valueOf(this.f69993b2)));
        EditText editText3 = ((fn) Y2()).f81923f.getEditText();
        if (editText3 != null) {
            editText3.requestFocus();
            nk.b.A(requireActivity(), getDialog(), editText3);
        }
    }

    /* access modifiers changed from: private */
    public static final void H3(EditText editText, ClientIPAddressFragment clientIPAddressFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(clientIPAddressFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            clientIPAddressFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(clientIPAddressFragment.f69994i2) || !TextUtils.isEmpty(clientIPAddressFragment.f69995v2)));
        }
    }

    /* access modifiers changed from: private */
    public static final void I3(EditText editText, ClientIPAddressFragment clientIPAddressFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(clientIPAddressFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            clientIPAddressFragment.h2(Boolean.valueOf(!TextUtils.isEmpty(clientIPAddressFragment.f69994i2) || !TextUtils.isEmpty(clientIPAddressFragment.f69995v2)));
        }
    }

    /* access modifiers changed from: private */
    public static final boolean J3(ClientIPAddressFragment clientIPAddressFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(clientIPAddressFragment, "this$0");
        if (6 != i10 || !f0.g(clientIPAddressFragment.a1(), Boolean.TRUE)) {
            return false;
        }
        clientIPAddressFragment.E3();
        return false;
    }

    private final boolean K3(String str, String str2) {
        if (!vd.b.j(str) || !vd.b.j(str2)) {
            return false;
        }
        int a10 = vd.b.a(str);
        int a11 = vd.b.a(str2);
        if ((a10 >>> 8) != (a11 >>> 8)) {
            return false;
        }
        int i10 = a10 & 255;
        int i11 = a11 & 255;
        return (i10 != 0 && i10 != 255) && (i11 != 0 && i11 != 255) && i10 <= i11 && i11 - i10 < this.f69993b2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0058, code lost:
        if (r8 != 255) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0020, code lost:
        if (r8 != 255) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean L3(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            boolean r0 = vd.b.j(r8)
            r1 = 2131960875(0x7f13242b, float:1.9558431E38)
            r2 = 2131951981(0x7f13016d, float:1.9540392E38)
            r3 = 255(0xff, float:3.57E-43)
            java.lang.String r4 = ""
            r5 = 8
            r6 = 0
            if (r0 == 0) goto L_0x0045
            boolean r0 = kotlin.jvm.internal.f0.g(r9, r4)
            if (r0 == 0) goto L_0x0045
            int r8 = vd.b.a(r8)
            r8 = r8 & r3
            if (r8 == 0) goto L_0x0097
            if (r8 == r3) goto L_0x0097
        L_0x0022:
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81924g
            r8.setVisibility(r5)
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81922e
            r8.setVisibility(r6)
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81922e
            r8.setText(r1)
            goto L_0x00b8
        L_0x0045:
            boolean r0 = vd.b.j(r9)
            if (r0 == 0) goto L_0x005b
            boolean r0 = kotlin.jvm.internal.f0.g(r8, r4)
            if (r0 == 0) goto L_0x005b
            int r8 = vd.b.a(r9)
            r8 = r8 & r3
            if (r8 == 0) goto L_0x0097
            if (r8 == r3) goto L_0x0097
            goto L_0x0022
        L_0x005b:
            boolean r0 = kotlin.jvm.internal.f0.g(r8, r4)
            if (r0 == 0) goto L_0x007e
            boolean r0 = kotlin.jvm.internal.f0.g(r9, r4)
            if (r0 == 0) goto L_0x007e
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81924g
            r8.setVisibility(r6)
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81922e
            r8.setVisibility(r5)
            goto L_0x00b8
        L_0x007e:
            boolean r0 = vd.b.j(r8)
            if (r0 == 0) goto L_0x0097
            boolean r0 = vd.b.j(r9)
            if (r0 == 0) goto L_0x0097
            int r8 = vd.b.a(r8)
            int r9 = vd.b.a(r9)
            boolean r6 = r7.F3(r8, r9)
            goto L_0x00b8
        L_0x0097:
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81924g
            r8.setVisibility(r5)
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81922e
            r8.setVisibility(r6)
            t1.c r8 = r7.Y2()
            gk.fn r8 = (gk.fn) r8
            android.widget.TextView r8 = r8.f81922e
            r8.setText(r2)
        L_0x00b8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.detail.ClientIPAddressFragment.L3(java.lang.String, java.lang.String):boolean");
    }

    public static final /* synthetic */ fn y3(ClientIPAddressFragment clientIPAddressFragment) {
        return (fn) clientIPAddressFragment.Y2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C3 */
    public fn G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        fn a10 = fn.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vpn_server_client_ip_address));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_client_ip_address));
        V1(new n0(this));
    }

    public final void M3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V1 = bVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f69993b2 = arguments.getInt(f69992y2, this.f69993b2);
            String string = arguments.getString(f69991x2, "");
            if (!f0.g(string, "")) {
                f0.o(string, "clientIP");
                List T4 = StringsKt__StringsKt.T4(string, new String[]{"-"}, false, 0, 6, (Object) null);
                this.f69994i2 = (String) T4.get(0);
                this.f69995v2 = (String) T4.get(1);
                ((fn) Y2()).f81924g.setVisibility(8);
            }
        }
        G3();
    }
}
