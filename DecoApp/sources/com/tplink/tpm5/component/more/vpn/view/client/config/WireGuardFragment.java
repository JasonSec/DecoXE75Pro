package com.tplink.tpm5.component.more.vpn.view.client.config;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment;
import gk.cu;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0002H\u0014J\b\u0010\u0018\u001a\u00020\u0002H\u0014J\b\u0010\u0019\u001a\u00020\u0002H\u0014J\b\u0010\u001a\u001a\u00020\u0002H\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014¨\u0006!"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardBaseFragment;", "Lkotlin/d1;", "V5", "o6", "R5", "b6", "s6", "h6", "q6", "m6", "T5", "X5", "Z5", "k6", "A6", "u6", "x6", "", "clickable", "j6", "", "Q5", "X4", "g5", "h5", "o5", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "Z3", "<init>", "()V", "ad", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class WireGuardFragment extends WireGuardBaseFragment {
    @NotNull

    /* renamed from: ad  reason: collision with root package name */
    public static final a f69542ad = new a((u) null);

    /* renamed from: ed  reason: collision with root package name */
    private static final int f69543ed = 6;

    /* renamed from: fd  reason: collision with root package name */
    private static sb.c f69544fd;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "", "id", "Lcom/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment;", "a", "", "DEFAULT_MAX_SERVER", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final WireGuardFragment a(@NotNull ServerSettingBean serverSettingBean, @NotNull String str) {
            f0.p(serverSettingBean, "setting");
            f0.p(str, "id");
            WireGuardFragment wireGuardFragment = new WireGuardFragment();
            Bundle bundle = new Bundle();
            WireGuardBaseFragment.a aVar = WireGuardBaseFragment.f69536x2;
            bundle.putParcelable(WireGuardBaseFragment.w4(), serverSettingBean);
            bundle.putString(WireGuardBaseFragment.a4(), str);
            wireGuardFragment.setArguments(bundle);
            return wireGuardFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69545a;

        b(WireGuardFragment wireGuardFragment) {
            this.f69545a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69545a).f81138b.setError((CharSequence) null);
            this.f69545a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69546a;

        c(WireGuardFragment wireGuardFragment) {
            this.f69546a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69546a).f81139c.setError((CharSequence) null);
            this.f69546a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69547a;

        d(WireGuardFragment wireGuardFragment) {
            this.f69547a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                WireGuardBaseFragment.a aVar = WireGuardBaseFragment.f69536x2;
                if (length > WireGuardBaseFragment.v4()) {
                    tPTextField = WireGuardFragment.N5(this.f69547a).f81157u;
                    str = this.f69547a.getString(R.string.common_invalid_params_exceed_limit, Integer.valueOf(WireGuardBaseFragment.v4()));
                } else if (!Pattern.compile(WireGuardBaseFragment.r4()).matcher(valueOf).matches()) {
                    tPTextField = WireGuardFragment.N5(this.f69547a).f81157u;
                    str = this.f69547a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                this.f69547a.X4();
            }
            WireGuardFragment.N5(this.f69547a).f81157u.setError((CharSequence) null);
            this.f69547a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69548a;

        e(WireGuardFragment wireGuardFragment) {
            this.f69548a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69548a).f81143g.setError((CharSequence) null);
            this.f69548a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69549a;

        f(WireGuardFragment wireGuardFragment) {
            this.f69549a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69549a).f81144h.setError((CharSequence) null);
            this.f69549a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$g", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69550a;

        g(WireGuardFragment wireGuardFragment) {
            this.f69550a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69550a).f81140d.setError((CharSequence) null);
            this.f69550a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$h", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69551a;

        h(WireGuardFragment wireGuardFragment) {
            this.f69551a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69551a).f81148l.setError((CharSequence) null);
            this.f69551a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$i", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class i implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69552a;

        i(WireGuardFragment wireGuardFragment) {
            this.f69552a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69552a).f81151o.setError((CharSequence) null);
            this.f69552a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$j", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class j implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69553a;

        j(WireGuardFragment wireGuardFragment) {
            this.f69553a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String string;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                WireGuardBaseFragment.a aVar = WireGuardBaseFragment.f69536x2;
                if (length > WireGuardBaseFragment.u4()) {
                    tPTextField = WireGuardFragment.N5(this.f69553a).f81152p;
                    string = this.f69553a.getString(R.string.vpn_server_contain_characters, Integer.valueOf(WireGuardBaseFragment.u4()));
                } else if (!Pattern.compile(WireGuardBaseFragment.q4()).matcher(valueOf).matches()) {
                    tPTextField = WireGuardFragment.N5(this.f69553a).f81152p;
                    string = this.f69553a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) string);
                this.f69553a.X4();
            }
            WireGuardFragment.N5(this.f69553a).f81152p.setError((CharSequence) null);
            this.f69553a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$k", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class k implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69554a;

        k(WireGuardFragment wireGuardFragment) {
            this.f69554a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String string;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                WireGuardBaseFragment.a aVar = WireGuardBaseFragment.f69536x2;
                if (length > WireGuardBaseFragment.u4()) {
                    tPTextField = WireGuardFragment.N5(this.f69554a).f81153q;
                    string = this.f69554a.getString(R.string.vpn_server_contain_characters, Integer.valueOf(WireGuardBaseFragment.u4()));
                } else if (!Pattern.compile(WireGuardBaseFragment.q4()).matcher(valueOf).matches()) {
                    tPTextField = WireGuardFragment.N5(this.f69554a).f81153q;
                    string = this.f69554a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) string);
                this.f69554a.X4();
            }
            WireGuardFragment.N5(this.f69554a).f81153q.setError((CharSequence) null);
            this.f69554a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$l", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class l implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69555a;

        l(WireGuardFragment wireGuardFragment) {
            this.f69555a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String string;
            String valueOf = String.valueOf(editable);
            if (!(editable == null || editable.length() == 0)) {
                int length = valueOf.length();
                WireGuardBaseFragment.a aVar = WireGuardBaseFragment.f69536x2;
                if (length > WireGuardBaseFragment.u4()) {
                    tPTextField = WireGuardFragment.N5(this.f69555a).f81154r;
                    string = this.f69555a.getString(R.string.vpn_server_contain_characters, Integer.valueOf(WireGuardBaseFragment.u4()));
                } else if (!Pattern.compile(WireGuardBaseFragment.q4()).matcher(valueOf).matches()) {
                    tPTextField = WireGuardFragment.N5(this.f69555a).f81154r;
                    string = this.f69555a.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) string);
                this.f69555a.X4();
            }
            WireGuardFragment.N5(this.f69555a).f81154r.setError((CharSequence) null);
            this.f69555a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment$m", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class m implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WireGuardFragment f69556a;

        m(WireGuardFragment wireGuardFragment) {
            this.f69556a = wireGuardFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            WireGuardFragment.N5(this.f69556a).f81141e.setError((CharSequence) null);
            this.f69556a.X4();
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r0 = r0.getMaxCount();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A6() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.viewmodel.WireGuardVPNClientViewModel r0 = r4.x4()
            androidx.lifecycle.LiveData r0 = r0.i0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean) r0
            if (r0 == 0) goto L_0x001b
            java.lang.Integer r0 = r0.getMaxCount()
            if (r0 == 0) goto L_0x001b
            int r0 = r0.intValue()
            goto L_0x001c
        L_0x001b:
            r0 = 6
        L_0x001c:
            x2.b r1 = new x2.b
            android.content.Context r2 = r4.requireContext()
            r1.<init>(r2)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r3] = r0
            r0 = 2131960750(0x7f1323ae, float:1.9558177E38)
            java.lang.String r0 = r4.getString(r0, r2)
            r1.n(r0)
            com.tplink.tpm5.component.more.vpn.view.client.config.i0 r0 = new com.tplink.tpm5.component.more.vpn.view.client.config.i0
            r0.<init>()
            r2 = 2131953198(0x7f13062e, float:1.954286E38)
            r1.B(r2, r0)
            r1.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment.A6():void");
    }

    /* access modifiers changed from: private */
    public static final void B6(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void C6(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ cu N5(WireGuardFragment wireGuardFragment) {
        return (cu) wireGuardFragment.Y2();
    }

    private final int Q5() {
        String vendors;
        if (!x4().s0() || (vendors = s4().getVendors()) == null) {
            return R.string.vpn_wire_guard_vpn;
        }
        switch (vendors.hashCode()) {
            case -1896108446:
                return !vendors.equals("ipvanish") ? R.string.vpn_wire_guard_vpn : R.string.vpn_client_ipvanish;
            case -220784900:
                return !vendors.equals("purevpn") ? R.string.vpn_wire_guard_vpn : R.string.vpn_client_pure_vpn;
            case 1472291215:
                return !vendors.equals("surfshark") ? R.string.vpn_wire_guard_vpn : R.string.vpn_client_surk_shark;
            case 2127370337:
                return !vendors.equals("nordvpn") ? R.string.vpn_wire_guard_vpn : R.string.vpn_client_nord_vpn;
            default:
                return R.string.vpn_wire_guard_vpn;
        }
    }

    private final void R5() {
        ((cu) Y2()).f81138b.addTextChangedListener(new b(this));
        EditText editText = ((cu) Y2()).f81138b.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new l0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void S5(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81138b.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().p0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81138b;
                str = wireGuardFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81138b;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void T5() {
        ((cu) Y2()).f81139c.addTextChangedListener(new c(this));
        EditText editText = ((cu) Y2()).f81139c.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new t0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void U5(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81139c.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().l0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81139c;
                str = wireGuardFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81139c;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void V5() {
        ((cu) Y2()).f81157u.addTextChangedListener(new d(this));
        EditText editText = ((cu) Y2()).f81157u.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new z0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void W5(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        if (z10) {
            editText.setSelection(editText.getText().length());
            ((cu) wireGuardFragment.Y2()).f81157u.setError((CharSequence) null);
        }
        wireGuardFragment.X4();
    }

    private final void X5() {
        ((cu) Y2()).f81143g.addTextChangedListener(new e(this));
        EditText editText = ((cu) Y2()).f81143g.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new y0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void Y5(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81143g.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().m0(text) && !wireGuardFragment.x4().n0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81143g;
                str = wireGuardFragment.getString(R.string.common_invalid_format);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81143g;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void Z5() {
        ((cu) Y2()).f81144h.addTextChangedListener(new f(this));
        EditText editText = ((cu) Y2()).f81144h.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new c1(editText, this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005a, code lost:
        if ((r6 <= r3 && r3 <= r2) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a6(android.widget.EditText r3, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment r4, android.view.View r5, boolean r6) {
        /*
            java.lang.String r5 = "$it"
            kotlin.jvm.internal.f0.p(r3, r5)
            java.lang.String r5 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r5)
            r5 = 0
            if (r6 == 0) goto L_0x0024
            android.text.Editable r6 = r3.getText()
            int r6 = r6.length()
            r3.setSelection(r6)
        L_0x0018:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81144h
        L_0x0020:
            r3.setError((java.lang.CharSequence) r5)
            goto L_0x0084
        L_0x0024:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81144h
            java.lang.String r3 = r3.getText()
            int r6 = r3.length()
            r0 = 1
            r1 = 0
            if (r6 != 0) goto L_0x003a
            r6 = r0
            goto L_0x003b
        L_0x003a:
            r6 = r1
        L_0x003b:
            if (r6 != 0) goto L_0x0018
            int r6 = r3.length()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.e4()
            if (r6 > r2) goto L_0x005d
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.n4()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.j4()
            int r3 = java.lang.Integer.parseInt(r3)
            if (r6 > r3) goto L_0x0059
            if (r3 > r2) goto L_0x0059
            r3 = r0
            goto L_0x005a
        L_0x0059:
            r3 = r1
        L_0x005a:
            if (r3 == 0) goto L_0x005d
            goto L_0x0018
        L_0x005d:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81144h
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.n4()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r1] = r6
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.j4()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r0] = r6
            r6 = 2131953139(0x7f1305f3, float:1.954274E38)
            java.lang.String r5 = r4.getString(r6, r5)
            goto L_0x0020
        L_0x0084:
            r4.X4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment.a6(android.widget.EditText, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment, android.view.View, boolean):void");
    }

    private final void b6() {
        ((cu) Y2()).f81140d.addTextChangedListener(new g(this));
        EditText editText = ((cu) Y2()).f81140d.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new o0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void c6(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81140d.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().m0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81140d;
                str = wireGuardFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81140d;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    /* access modifiers changed from: private */
    public static final void d6(WireGuardFragment wireGuardFragment, View view) {
        if (f69544fd == null) {
            f69544fd = new sb.c();
        }
        if (!f69544fd.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment", "setFunctionListener$lambda$24", new Object[]{view}))) {
            f0.p(wireGuardFragment, "this$0");
            wireGuardFragment.Y4();
        }
    }

    /* access modifiers changed from: private */
    public static final void e6(WireGuardFragment wireGuardFragment, View view) {
        if (f69544fd == null) {
            f69544fd = new sb.c();
        }
        if (!f69544fd.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment", "setFunctionListener$lambda$25", new Object[]{view}))) {
            f0.p(wireGuardFragment, "this$0");
            wireGuardFragment.b5();
        }
    }

    /* access modifiers changed from: private */
    public static final void f6(WireGuardFragment wireGuardFragment, View view) {
        if (f69544fd == null) {
            f69544fd = new sb.c();
        }
        if (!f69544fd.b(sb.d.b("com/tplink/tpm5/component/more/vpn/view/client/config/WireGuardFragment", "setFunctionListener$lambda$26", new Object[]{view}))) {
            f0.p(wireGuardFragment, "this$0");
            if (f0.g(wireGuardFragment.s4().getId(), wireGuardFragment.b4())) {
                wireGuardFragment.x6();
            } else {
                wireGuardFragment.u6();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g6(WireGuardFragment wireGuardFragment, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(wireGuardFragment, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            wireGuardFragment.X4();
        }
    }

    private final void h6() {
        ((cu) Y2()).f81148l.addTextChangedListener(new h(this));
        EditText editText = ((cu) Y2()).f81148l.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new x0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0066, code lost:
        if ((r7 <= r4 && r4 <= r2) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void i6(android.widget.EditText r4, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment r5, android.view.View r6, boolean r7) {
        /*
            java.lang.String r6 = "$it"
            kotlin.jvm.internal.f0.p(r4, r6)
            java.lang.String r6 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r6)
            r6 = 0
            if (r7 == 0) goto L_0x0025
            android.text.Editable r7 = r4.getText()
            int r7 = r7.length()
            r4.setSelection(r7)
        L_0x0018:
            t1.c r4 = r5.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81148l
        L_0x0020:
            r4.setError((java.lang.CharSequence) r6)
            goto L_0x0090
        L_0x0025:
            t1.c r4 = r5.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81148l
            java.lang.String r4 = r4.getText()
            int r7 = r4.length()
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x003b
            r7 = r0
            goto L_0x003c
        L_0x003b:
            r7 = r1
        L_0x003c:
            if (r7 != 0) goto L_0x0018
            int r7 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.m4()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.h4()
            int r3 = r4.length()
            if (r7 > r3) goto L_0x0050
            if (r3 > r2) goto L_0x0050
            r7 = r0
            goto L_0x0051
        L_0x0050:
            r7 = r1
        L_0x0051:
            if (r7 == 0) goto L_0x0069
            int r7 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.l4()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.g4()
            int r4 = java.lang.Integer.parseInt(r4)
            if (r7 > r4) goto L_0x0065
            if (r4 > r2) goto L_0x0065
            r4 = r0
            goto L_0x0066
        L_0x0065:
            r4 = r1
        L_0x0066:
            if (r4 == 0) goto L_0x0069
            goto L_0x0018
        L_0x0069:
            t1.c r4 = r5.Y2()
            gk.cu r4 = (gk.cu) r4
            com.tplink.design.text.TPTextField r4 = r4.f81148l
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            int r7 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.l4()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r1] = r7
            int r7 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.g4()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r0] = r7
            r7 = 2131953139(0x7f1305f3, float:1.954274E38)
            java.lang.String r6 = r5.getString(r7, r6)
            goto L_0x0020
        L_0x0090:
            r5.X4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment.i6(android.widget.EditText, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment, android.view.View, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void j6(boolean z10) {
        ((cu) Y2()).f81157u.setEnabled(z10);
        ((cu) Y2()).f81146j.setEnabled(z10);
        ((cu) Y2()).f81145i.setEnabled(z10);
        ((cu) Y2()).f81149m.getActionSwitch().setEnabled(z10);
        ((cu) Y2()).f81153q.setEnabled(z10);
        ((cu) Y2()).f81138b.setEnabled(z10);
        ((cu) Y2()).f81140d.setEnabled(z10);
        ((cu) Y2()).f81141e.setEnabled(z10);
        ((cu) Y2()).f81148l.setEnabled(z10);
        ((cu) Y2()).f81154r.setEnabled(z10);
        ((cu) Y2()).f81152p.setEnabled(z10);
        ((cu) Y2()).f81139c.setEnabled(z10);
        ((cu) Y2()).f81143g.setEnabled(z10);
        ((cu) Y2()).f81144h.setEnabled(z10);
        ((cu) Y2()).f81151o.setEnabled(z10);
    }

    private final void k6() {
        ((cu) Y2()).f81151o.addTextChangedListener(new i(this));
        EditText editText = ((cu) Y2()).f81151o.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new n0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005a, code lost:
        if ((r6 <= r3 && r3 <= r2) != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void l6(android.widget.EditText r3, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment r4, android.view.View r5, boolean r6) {
        /*
            java.lang.String r5 = "$it"
            kotlin.jvm.internal.f0.p(r3, r5)
            java.lang.String r5 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r5)
            r5 = 0
            if (r6 == 0) goto L_0x0024
            android.text.Editable r6 = r3.getText()
            int r6 = r6.length()
            r3.setSelection(r6)
        L_0x0018:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81151o
        L_0x0020:
            r3.setError((java.lang.CharSequence) r5)
            goto L_0x0084
        L_0x0024:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81151o
            java.lang.String r3 = r3.getText()
            int r6 = r3.length()
            r0 = 1
            r1 = 0
            if (r6 != 0) goto L_0x003a
            r6 = r0
            goto L_0x003b
        L_0x003a:
            r6 = r1
        L_0x003b:
            if (r6 != 0) goto L_0x0018
            int r6 = r3.length()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.i4()
            if (r6 > r2) goto L_0x005d
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.k4()
            int r2 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.f4()
            int r3 = java.lang.Integer.parseInt(r3)
            if (r6 > r3) goto L_0x0059
            if (r3 > r2) goto L_0x0059
            r3 = r0
            goto L_0x005a
        L_0x0059:
            r3 = r1
        L_0x005a:
            if (r3 == 0) goto L_0x005d
            goto L_0x0018
        L_0x005d:
            t1.c r3 = r4.Y2()
            gk.cu r3 = (gk.cu) r3
            com.tplink.design.text.TPTextField r3 = r3.f81151o
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.k4()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r1] = r6
            int r6 = com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardBaseFragment.f4()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r0] = r6
            r6 = 2131953139(0x7f1305f3, float:1.954274E38)
            java.lang.String r5 = r4.getString(r6, r5)
            goto L_0x0020
        L_0x0084:
            r4.X4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment.l6(android.widget.EditText, com.tplink.tpm5.component.more.vpn.view.client.config.WireGuardFragment, android.view.View, boolean):void");
    }

    private final void m6() {
        ((cu) Y2()).f81152p.addTextChangedListener(new j(this));
        EditText editText = ((cu) Y2()).f81152p.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new w0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void n6(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81152p.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().x0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81152p;
                str = wireGuardFragment.getString(R.string.common_invalid_format);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81152p;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void o6() {
        ((cu) Y2()).f81153q.addTextChangedListener(new k(this));
        EditText editText = ((cu) Y2()).f81153q.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new m0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void p6(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81153q.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().x0(text)) {
                if (text.length() != WireGuardBaseFragment.u4()) {
                    tPTextField = ((cu) wireGuardFragment.Y2()).f81153q;
                    str = wireGuardFragment.getString(R.string.vpn_server_contain_characters, Integer.valueOf(WireGuardBaseFragment.u4()));
                } else {
                    tPTextField = ((cu) wireGuardFragment.Y2()).f81153q;
                    str = wireGuardFragment.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81153q;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void q6() {
        ((cu) Y2()).f81154r.addTextChangedListener(new l(this));
        EditText editText = ((cu) Y2()).f81154r.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new k0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void r6(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81154r.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().x0(text)) {
                if (text.length() != WireGuardBaseFragment.u4()) {
                    tPTextField = ((cu) wireGuardFragment.Y2()).f81154r;
                    str = wireGuardFragment.getString(R.string.vpn_server_contain_characters, Integer.valueOf(WireGuardBaseFragment.u4()));
                } else {
                    tPTextField = ((cu) wireGuardFragment.Y2()).f81154r;
                    str = wireGuardFragment.getString(R.string.common_invalid_format);
                }
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81154r;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void s6() {
        ((cu) Y2()).f81141e.addTextChangedListener(new m(this));
        EditText editText = ((cu) Y2()).f81141e.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new j0(editText, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t6(EditText editText, WireGuardFragment wireGuardFragment, View view, boolean z10) {
        TPTextField tPTextField;
        f0.p(editText, "$it");
        f0.p(wireGuardFragment, "this$0");
        String str = null;
        if (z10) {
            editText.setSelection(editText.getText().length());
        } else {
            String text = ((cu) wireGuardFragment.Y2()).f81141e.getText();
            if (!(text.length() == 0) && !wireGuardFragment.x4().m0(text)) {
                tPTextField = ((cu) wireGuardFragment.Y2()).f81141e;
                str = wireGuardFragment.getString(R.string.advanced_ip_invalid);
                tPTextField.setError((CharSequence) str);
                wireGuardFragment.X4();
            }
        }
        tPTextField = ((cu) wireGuardFragment.Y2()).f81141e;
        tPTextField.setError((CharSequence) str);
        wireGuardFragment.X4();
    }

    private final void u6() {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.n(getString(R.string.vpn_server_delete_title, s4().getName()));
        bVar.B(R.string.common_delete, new u0(this));
        bVar.s(getString(R.string.common_cancel), new v0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void v6(WireGuardFragment wireGuardFragment, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardFragment, "this$0");
        wireGuardFragment.x4().K0(wireGuardFragment.s4());
        dialogInterface.dismiss();
        wireGuardFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void w6(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void x6() {
        x2.b bVar = new x2.b(requireContext(), 2132017987);
        bVar.K(getString(R.string.vpn_server_delete_title, s4().getName()));
        bVar.n(getString(R.string.vpn_server_disconnect_delete_message, s4().getName()));
        bVar.B(R.string.vpn_server_disconnect_delete, new a1(this));
        bVar.s(getString(R.string.common_cancel), new b1());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void y6(WireGuardFragment wireGuardFragment, DialogInterface dialogInterface, int i10) {
        f0.p(wireGuardFragment, "this$0");
        wireGuardFragment.x4().K0(wireGuardFragment.s4());
        dialogInterface.dismiss();
        wireGuardFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void z6(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    public void X4() {
        h2(Boolean.valueOf(Q4() ? S4() : S4() && R4()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ServerSettingBean Z3() {
        String text = ((cu) Y2()).f81157u.getText();
        if (f0.g(text, "")) {
            text = getString(Q5());
            f0.o(text, "{\n            getString(…faultNameRes())\n        }");
        }
        String str = text;
        String text2 = ((cu) Y2()).f81140d.getText();
        String str2 = f0.g(text2, "") ? null : text2;
        String text3 = ((cu) Y2()).f81141e.getText();
        String str3 = f0.g(text3, "") ? null : text3;
        String text4 = ((cu) Y2()).f81148l.getText();
        Integer valueOf = f0.g(text4, "") ? null : Integer.valueOf(Integer.parseInt(text4));
        String text5 = ((cu) Y2()).f81152p.getText();
        return new ServerSettingBean(s4().getId(), "wireguardvpn", s4().getVendors(), str, (String) null, (String) null, (String) null, (String) null, s4().getVpnServerInfo(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, f0.g(text5, "") ? null : new ClientIpSecBean(text5), Boolean.valueOf(((cu) Y2()).f81149m.I()), ((cu) Y2()).f81153q.getText(), ((cu) Y2()).f81138b.getText(), str2, str3, valueOf, ((cu) Y2()).f81154r.getText(), ((cu) Y2()).f81139c.getText(), ((cu) Y2()).f81143g.getText(), Integer.valueOf(Integer.parseInt(((cu) Y2()).f81144h.getText())), Integer.valueOf(Integer.parseInt(((cu) Y2()).f81151o.getText())), 32496, (u) null);
    }

    /* access modifiers changed from: protected */
    public void g5() {
        V5();
        o6();
        R5();
        b6();
        s6();
        h6();
        q6();
        m6();
        T5();
        X5();
        Z5();
        k6();
    }

    /* access modifiers changed from: protected */
    public void h5() {
        ((cu) Y2()).f81146j.setOnClickListener(new p0(this));
        ((cu) Y2()).f81145i.setOnClickListener(new q0(this));
        ((cu) Y2()).f81142f.setOnClickListener(new r0(this));
        ((cu) Y2()).f81149m.setActionCheckedChangeListener(new s0(this));
    }

    /* access modifiers changed from: protected */
    public void o5() {
        super.o5();
        x4().W().j(getViewLifecycleOwner(), new d1(new WireGuardFragment$subscribeToViewModel$1(this)));
    }
}
