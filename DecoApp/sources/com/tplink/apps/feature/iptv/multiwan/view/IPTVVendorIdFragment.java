package com.tplink.apps.feature.iptv.multiwan.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;
import t7.k;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002()B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006*"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lt7/k;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "C3", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "B3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment$b;", "listener", "G3", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "x2", "Lkotlin/p;", "D3", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanViewModel;", "mViewModel", "y2", "Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment$b;", "mListener", "", "O2", "Z", "mIsAddVendor", "", "V2", "Ljava/lang/String;", "mVendorId", "<init>", "()V", "w3", "a", "b", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVVendorIdFragment extends Hilt_IPTVVendorIdFragment<k> implements TPModalBottomSheet.b {
    @NotNull
    private static final String E3 = "is_add_vendor";
    @NotNull
    private static final String E4 = "^[\\x20-\\x7e]+$";
    @NotNull
    private static final String M3 = "vendor_id";
    private static sb.c M4;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f31760w3 = new a((u) null);
    private boolean O2 = true;
    /* access modifiers changed from: private */
    @Nullable
    public String V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31761x2 = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanViewModel.class), new IPTVVendorIdFragment$special$$inlined$activityViewModels$default$1(this), new IPTVVendorIdFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVVendorIdFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private b f31762y2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment$a;", "", "", "isAddVendor", "", "vendorId", "Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment;", "a", "IS_ADD_VENDOR", "Ljava/lang/String;", "VENDOR_ID", "VENDOR_ID_REGEX", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ IPTVVendorIdFragment b(a aVar, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return aVar.a(z10, str);
        }

        @NotNull
        public final IPTVVendorIdFragment a(boolean z10, @Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(IPTVVendorIdFragment.E3, Boolean.valueOf(z10));
            if (str != null) {
                bundle.putSerializable(IPTVVendorIdFragment.M3, str);
            }
            IPTVVendorIdFragment iPTVVendorIdFragment = new IPTVVendorIdFragment();
            iPTVVendorIdFragment.setArguments(bundle);
            return iPTVVendorIdFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment$b;", "", "Lkotlin/d1;", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPTVVendorIdFragment f31763a;

        c(IPTVVendorIdFragment iPTVVendorIdFragment) {
            this.f31763a = iPTVVendorIdFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            IPTVVendorIdFragment iPTVVendorIdFragment;
            Boolean bool;
            TPTextField tPTextField;
            String str = null;
            String obj = editable != null ? editable.toString() : null;
            if ((obj == null || obj.length() == 0) || obj.toString().length() > 64) {
                tPTextField = IPTVVendorIdFragment.z3(this.f31763a).f35052e;
                str = this.f31763a.getString(c.k.please_enter_from_to_characters, 1, 64);
            } else if (!Pattern.compile(IPTVVendorIdFragment.E4).matcher(obj).matches()) {
                tPTextField = IPTVVendorIdFragment.z3(this.f31763a).f35052e;
                str = this.f31763a.getString(c.k.common_invalid_format);
            } else if (f0.g(this.f31763a.V2, obj)) {
                tPTextField = IPTVVendorIdFragment.z3(this.f31763a).f35052e;
            } else {
                IPTVVendorIdFragment iPTVVendorIdFragment2 = this.f31763a;
                for (String g10 : this.f31763a.D3().z()) {
                    if (f0.g(g10, obj)) {
                        IPTVVendorIdFragment.z3(iPTVVendorIdFragment2).f35052e.setError((CharSequence) iPTVVendorIdFragment2.getString(c.C0298c.mp_wl_iptv_vendor_exists));
                        iPTVVendorIdFragment2.h2(Boolean.FALSE);
                        return;
                    }
                }
                IPTVVendorIdFragment.z3(this.f31763a).f35052e.setError((CharSequence) null);
                iPTVVendorIdFragment = this.f31763a;
                bool = Boolean.TRUE;
                iPTVVendorIdFragment.h2(bool);
            }
            tPTextField.setError((CharSequence) str);
            iPTVVendorIdFragment = this.f31763a;
            bool = Boolean.FALSE;
            iPTVVendorIdFragment.h2(bool);
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void C3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O2 = arguments.getBoolean(E3, true);
            this.V2 = arguments.getString(M3);
        }
    }

    /* access modifiers changed from: private */
    public final IPTVMultiWanViewModel D3() {
        return (IPTVMultiWanViewModel) this.f31761x2.getValue();
    }

    private final void E3() {
        C2(Integer.valueOf(this.O2 ? c.C0298c.mp_wl_iptv_add_vendor_id_title : c.C0298c.mp_wl_iptv_edit_vendor_id_title));
        TPConstraintCardView tPConstraintCardView = ((k) Y2()).f35049b;
        f0.o(tPConstraintCardView, "viewBinding.mpDeleteVendorCv");
        tPConstraintCardView.setVisibility(this.O2 ^ true ? 0 : 8);
        ((k) Y2()).f35050c.setOnClickListener(new a1(this));
        String str = this.V2;
        if (str != null) {
            ((k) Y2()).f35052e.setText(str);
        }
        ((k) Y2()).f35052e.addTextChangedListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void F3(IPTVVendorIdFragment iPTVVendorIdFragment, View view) {
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(d.b("com/tplink/apps/feature/iptv/multiwan/view/IPTVVendorIdFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(iPTVVendorIdFragment, "this$0");
            iPTVVendorIdFragment.D3().V(iPTVVendorIdFragment.V2);
            b bVar = iPTVVendorIdFragment.f31762y2;
            if (bVar != null) {
                bVar.a();
            }
            iPTVVendorIdFragment.dismiss();
        }
    }

    public static final /* synthetic */ k z3(IPTVVendorIdFragment iPTVVendorIdFragment) {
        return (k) iPTVVendorIdFragment.Y2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: B3 */
    public k G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        k a10 = k.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public final void G3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31762y2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.b.mp_wl_fragment_iptv_vendor_id));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(D3().z());
        String text = ((k) Y2()).f35052e.getText();
        if (this.O2) {
            arrayList.add(text);
        } else {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                } else if (f0.g(arrayList.get(i10), this.V2)) {
                    arrayList.set(i10, text);
                    break;
                } else {
                    i10++;
                }
            }
        }
        D3().c0(arrayList);
        b bVar = this.f31762y2;
        if (bVar != null) {
            bVar.a();
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        C3();
        E3();
    }
}
