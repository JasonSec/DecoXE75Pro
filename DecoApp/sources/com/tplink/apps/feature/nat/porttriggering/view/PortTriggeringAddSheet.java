package com.tplink.apps.feature.nat.porttriggering.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringServiceSheet;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import d8.e;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import y7.e0;
import y7.f0;
import y7.g0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\u001a\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0016R\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/f0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "S3", "P3", "U3", "Z3", "h4", "", "isTriggeringProtocol", "f4", "M3", "success", "e4", "(Ljava/lang/Boolean;)V", "b4", "K3", "a4", "O3", "N3", "T3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "x2", "Lkotlin/p;", "R3", "()Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "editViewModel", "<init>", "()V", "y2", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortTriggeringAddSheet extends Hilt_PortTriggeringAddSheet<f0> implements TPModalBottomSheet.b {
    private static final int E3 = 32;
    private static sb.c M3 = null;
    @NotNull
    public static final String O2 = "PortTriggeringAddSheet";
    @NotNull
    public static final String V2 = "FragmentTlProtocol";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    private static final String f32923w3 = "FragmentPortTriggeringMultiplePortHelp";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f32924y2 = new a((u) null);
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f32925x2 = FragmentViewModelLazyKt.h(this, n0.d(PortTriggeringEditViewModel.class), new PortTriggeringAddSheet$special$$inlined$activityViewModels$default$1(this), new PortTriggeringAddSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortTriggeringAddSheet$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$a;", "", "", "FRAGMENT_PORT_TRIGGERING_MULTIPLE_PORTS_HELP", "Ljava/lang/String;", "FRAGMENT_PORT_TRIGGERING_PROTOCOL", "", "SERVICE_NAME_MAX_LENGTH", "I", "TAG", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32926a;

        b(PortTriggeringAddSheet portTriggeringAddSheet) {
            this.f32926a = portTriggeringAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            TPTextField tPTextField;
            String str;
            kotlin.jvm.internal.f0.p(editable, "s");
            byte[] bytes = editable.toString().getBytes(kotlin.text.d.f92868b);
            kotlin.jvm.internal.f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 32) {
                tPTextField = PortTriggeringAddSheet.G3(this.f32926a).f35334h;
                str = this.f32926a.getString(c.e.mp_wl_port_forwarding_valid_service_name);
            } else {
                tPTextField = PortTriggeringAddSheet.G3(this.f32926a).f35334h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32927a;

        c(PortTriggeringAddSheet portTriggeringAddSheet) {
            this.f32927a = portTriggeringAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            kotlin.jvm.internal.f0.p(editable, "s");
            this.f32927a.a4();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32928a;

        d(PortTriggeringAddSheet portTriggeringAddSheet) {
            this.f32928a = portTriggeringAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            kotlin.jvm.internal.f0.p(editable, "s");
            this.f32928a.T3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32929a;

        e(PortTriggeringAddSheet portTriggeringAddSheet) {
            this.f32929a = portTriggeringAddSheet;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            kotlin.jvm.internal.f0.p(editable, "s");
            this.f32929a.M3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            kotlin.jvm.internal.f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$f", "Ld8/e$a;", "Le8/b;", "bean", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f32930a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32931b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ArrayList<e8.b> f32932c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d8.e f32933d;

        f(boolean z10, PortTriggeringAddSheet portTriggeringAddSheet, ArrayList<e8.b> arrayList, d8.e eVar) {
            this.f32930a = z10;
            this.f32931b = portTriggeringAddSheet;
            this.f32932c = arrayList;
            this.f32933d = eVar;
        }

        public void a(@NotNull e8.b bVar) {
            String str;
            String str2;
            boolean z10;
            kotlin.jvm.internal.f0.p(bVar, "bean");
            (this.f32930a ? PortTriggeringAddSheet.G3(this.f32931b).f35338l : PortTriggeringAddSheet.G3(this.f32931b).f35336j).setContentText(bVar.g());
            this.f32931b.a4();
            this.f32931b.M3();
            ArrayList<e8.b> arrayList = this.f32932c;
            int i10 = 0;
            for (T next : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                e8.b bVar2 = (e8.b) next;
                if (kotlin.jvm.internal.f0.g(bVar, bVar2)) {
                    str = null;
                    str2 = null;
                    z10 = true;
                } else if (bVar2.h()) {
                    str = null;
                    str2 = null;
                    z10 = false;
                } else {
                    i10 = i11;
                }
                arrayList.set(i10, e8.b.e(bVar2, str, str2, z10, 3, (Object) null));
                i10 = i11;
            }
            this.f32933d.h(CollectionsKt___CollectionsKt.Q5(this.f32932c));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet$g", "Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringServiceSheet$b;", "", "serviceType", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements PortTriggeringServiceSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringAddSheet f32934a;

        g(PortTriggeringAddSheet portTriggeringAddSheet) {
            this.f32934a = portTriggeringAddSheet;
        }

        public void a(@NotNull String str) {
            int i10;
            TPTextField tPTextField;
            kotlin.jvm.internal.f0.p(str, "serviceType");
            this.f32934a.R3().T(str);
            TPTwoLineItemView tPTwoLineItemView = PortTriggeringAddSheet.G3(this.f32934a).f35337k;
            PortTriggeringEditViewModel F3 = this.f32934a.R3();
            String I = this.f32934a.R3().I();
            if (I == null) {
                I = "Custom";
            }
            tPTwoLineItemView.setContentText(F3.R(I));
            PortTriggeringAddSheet.G3(this.f32934a).f35334h.setText(kotlin.jvm.internal.f0.g(str, "Custom") ? "" : this.f32934a.R3().I());
            if (kotlin.jvm.internal.f0.g(PortTriggeringAddSheet.G3(this.f32934a).f35337k.getContent().getText(), "Custom")) {
                tPTextField = PortTriggeringAddSheet.G3(this.f32934a).f35334h;
                i10 = 0;
            } else {
                tPTextField = PortTriggeringAddSheet.G3(this.f32934a).f35334h;
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            EditText editText = PortTriggeringAddSheet.G3(this.f32934a).f35334h.getEditText();
            if (editText != null) {
                editText.setSelection(PortTriggeringAddSheet.G3(this.f32934a).f35334h.getText().length());
            }
            PortTriggeringEditViewModel F32 = this.f32934a.R3();
            Context requireContext = this.f32934a.requireContext();
            kotlin.jvm.internal.f0.o(requireContext, "requireContext()");
            PortTriggeringEditViewModel.b y10 = F32.y(str, requireContext);
            PortTriggeringAddSheet.G3(this.f32934a).f35335i.setText(y10.i());
            EditText editText2 = PortTriggeringAddSheet.G3(this.f32934a).f35335i.getEditText();
            if (editText2 != null) {
                editText2.setSelection(PortTriggeringAddSheet.G3(this.f32934a).f35335i.getText().length());
            }
            PortTriggeringAddSheet.G3(this.f32934a).f35333g.setText(y10.g());
            EditText editText3 = PortTriggeringAddSheet.G3(this.f32934a).f35333g.getEditText();
            if (editText3 != null) {
                editText3.setSelection(PortTriggeringAddSheet.G3(this.f32934a).f35333g.getText().length());
            }
            PortTriggeringAddSheet.G3(this.f32934a).f35338l.getContent().setText(y10.j());
            PortTriggeringAddSheet.G3(this.f32934a).f35336j.getContent().setText(y10.h());
            this.f32934a.a4();
            this.f32934a.T3();
            this.f32934a.M3();
        }
    }

    public static final /* synthetic */ f0 G3(PortTriggeringAddSheet portTriggeringAddSheet) {
        return (f0) portTriggeringAddSheet.Y2();
    }

    private final void K3() {
        R3().p(PortTriggeringEditViewModel.A(R3(), ((f0) Y2()).f35334h.getText(), ((f0) Y2()).f35333g.getText(), ((f0) Y2()).f35336j.getContent().getText().toString(), ((f0) Y2()).f35335i.getText(), ((f0) Y2()).f35338l.getContent().getText().toString(), (Boolean) null, 32, (Object) null));
    }

    /* access modifiers changed from: private */
    public final void M3() {
        Boolean bool;
        if (!TextUtils.isEmpty(((f0) Y2()).f35334h.getText())) {
            byte[] bytes = ((f0) Y2()).f35334h.getText().getBytes(kotlin.text.d.f92868b);
            kotlin.jvm.internal.f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length <= 32) {
                boolean z10 = true;
                if (!(((f0) Y2()).f35335i.getText().length() == 0) && !R3().M(((f0) Y2()).f35335i.getText()) && !O3()) {
                    if (((f0) Y2()).f35333g.getText().length() != 0) {
                        z10 = false;
                    }
                    if (!z10 && !R3().M(((f0) Y2()).f35333g.getText()) && !N3()) {
                        bool = Boolean.TRUE;
                        h2(bool);
                    }
                }
            }
        }
        bool = Boolean.FALSE;
        h2(bool);
    }

    private final boolean N3() {
        return R3().u(((f0) Y2()).f35333g.getText(), ((f0) Y2()).f35336j.getContent().getText().toString());
    }

    private final boolean O3() {
        return R3().u(((f0) Y2()).f35335i.getText(), ((f0) Y2()).f35338l.getContent().getText().toString());
    }

    private final void P3() {
        SingleLiveEvent2<Boolean> F = R3().F();
        x viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        F.j(viewLifecycleOwner, new r(new PortTriggeringAddSheet$doSubscribeViewMode$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void Q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final PortTriggeringEditViewModel R3() {
        return (PortTriggeringEditViewModel) this.f32925x2.getValue();
    }

    private final void S3() {
        PortTriggeringEditViewModel R3 = R3();
        Context requireContext = requireContext();
        kotlin.jvm.internal.f0.o(requireContext, "requireContext()");
        R3.L(requireContext);
        U3();
        Z3();
    }

    /* access modifiers changed from: private */
    public final void T3() {
        String str;
        TPTextField tPTextField;
        String text = ((f0) Y2()).f35333g.getText();
        if ((text.length() > 0) && R3().M(text)) {
            tPTextField = ((f0) Y2()).f35333g;
            s0 s0Var = s0.f92571a;
            str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
            kotlin.jvm.internal.f0.o(str, "format(locale, format, *args)");
        } else if (N3()) {
            tPTextField = ((f0) Y2()).f35333g;
            str = getString(c.e.mp_wl_port_triggering_external_duplication);
        } else {
            tPTextField = ((f0) Y2()).f35333g;
            str = null;
        }
        tPTextField.setError((CharSequence) str);
    }

    private final void U3() {
        ((f0) Y2()).f35337k.setOnClickListener(new l(this));
        ((f0) Y2()).f35338l.setOnClickListener(new m(this));
        ((f0) Y2()).f35336j.setOnClickListener(new n(this));
        Layer layer = ((f0) Y2()).f35328b;
        kotlin.jvm.internal.f0.o(layer, "viewBinding.clMultiplePortsTip");
        com.tplink.design.util.accessibility.g.g(layer).r(new PortTriggeringAddSheet$setItemClickListener$4(this)).g();
        ((f0) Y2()).f35328b.setOnClickListener(new o(this));
    }

    /* access modifiers changed from: private */
    public static final void V3(PortTriggeringAddSheet portTriggeringAddSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet", "setItemClickListener$lambda$1", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
            portTriggeringAddSheet.h4();
        }
    }

    /* access modifiers changed from: private */
    public static final void W3(PortTriggeringAddSheet portTriggeringAddSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet", "setItemClickListener$lambda$2", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
            portTriggeringAddSheet.f4(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void X3(PortTriggeringAddSheet portTriggeringAddSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet", "setItemClickListener$lambda$3", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
            portTriggeringAddSheet.f4(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void Y3(PortTriggeringAddSheet portTriggeringAddSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet", "setItemClickListener$lambda$4", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
            portTriggeringAddSheet.b4();
        }
    }

    private final void Z3() {
        e eVar = new e(this);
        ((f0) Y2()).f35334h.addTextChangedListener(eVar);
        ((f0) Y2()).f35335i.addTextChangedListener(eVar);
        ((f0) Y2()).f35333g.addTextChangedListener(eVar);
        ((f0) Y2()).f35334h.addTextChangedListener(new b(this));
        ((f0) Y2()).f35335i.addTextChangedListener(new c(this));
        ((f0) Y2()).f35333g.addTextChangedListener(new d(this));
    }

    /* access modifiers changed from: private */
    public final void a4() {
        String str;
        TPTextField tPTextField;
        String text = ((f0) Y2()).f35335i.getText();
        if ((text.length() > 0) && R3().M(text)) {
            tPTextField = ((f0) Y2()).f35335i;
            s0 s0Var = s0.f92571a;
            str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
            kotlin.jvm.internal.f0.o(str, "format(locale, format, *args)");
        } else if (O3()) {
            tPTextField = ((f0) Y2()).f35335i;
            str = getString(c.e.mp_wl_port_triggering_triggering_duplication);
        } else {
            tPTextField = ((f0) Y2()).f35335i;
            str = null;
        }
        tPTextField.setError((CharSequence) str);
    }

    private final void b4() {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().F(b.p.ThemeOverlay_TPDesign_BottomSheetDialog).u(TPModalBottomSheet.ScreenType.HALF_SCREEN).h(false).A(c.f.mp_svg_nav_help).m(c.f.mp_svg_cross_circle).j(c.k.common_close).z(false).f(c.C0303c.mp_wl_sheet_port_triggering_multiple_ports_help).g(new s(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, f32923w3);
    }

    /* access modifiers changed from: private */
    public static final void c4(PortTriggeringAddSheet portTriggeringAddSheet, TPModalBottomSheet tPModalBottomSheet, View view) {
        kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
        kotlin.jvm.internal.f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        kotlin.jvm.internal.f0.p(view, "view");
        g0 a10 = g0.a(view);
        kotlin.jvm.internal.f0.o(a10, "bind(view)");
        a10.f35362b.setOnClickListener(new q(portTriggeringAddSheet));
    }

    /* access modifiers changed from: private */
    public static final void d4(PortTriggeringAddSheet portTriggeringAddSheet, View view) {
        if (M3 == null) {
            M3 = new sb.c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringAddSheet", "showMultiplePortsFragment$lambda$7$lambda$6", new Object[]{view}))) {
            kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
            Fragment s02 = portTriggeringAddSheet.getChildFragmentManager().s0(f32923w3);
            if (s02 != null) {
                portTriggeringAddSheet.getChildFragmentManager().u().B(s02).q();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void e4(Boolean bool) {
        if (bool == null) {
            TPTopBar W0 = W0();
            if (W0 != null) {
                W0.setEndOptionLoadingIndicatorVisible(true);
                return;
            }
            return;
        }
        TPTopBar W02 = W0();
        if (W02 != null) {
            W02.setEndOptionLoadingIndicatorVisible(false);
        }
        boolean booleanValue = bool.booleanValue();
        if (booleanValue) {
            dismiss();
        } else if (!booleanValue) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_save_failed);
            kotlin.jvm.internal.f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            NestedScrollView b10 = ((f0) Y2()).getRoot();
            kotlin.jvm.internal.f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void f4(boolean z10) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(c.f.mp_svg_nav_arrow_start).x(c.k.talkback_back).G(c.e.mp_wl_port_forwarding_protocol).h(false).f(c.C0303c.mp_wl_sheet_port_forwarding_select_protocol).g(new p(this, z10));
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.f0.o(childFragmentManager, "childFragmentManager");
        g10.L(childFragmentManager, V2);
    }

    /* access modifiers changed from: private */
    public static final void g4(PortTriggeringAddSheet portTriggeringAddSheet, boolean z10, TPModalBottomSheet tPModalBottomSheet, View view) {
        kotlin.jvm.internal.f0.p(portTriggeringAddSheet, "this$0");
        kotlin.jvm.internal.f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        kotlin.jvm.internal.f0.p(view, "view");
        e0 a10 = e0.a(view);
        kotlin.jvm.internal.f0.o(a10, "bind(\n                    view\n                )");
        ArrayList arrayList = new ArrayList();
        int i10 = c.e.mp_wl_port_forwarding_protocol_tcp_and_udp;
        String string = portTriggeringAddSheet.getString(i10);
        kotlin.jvm.internal.f0.o(string, "getString(R.string.mp_wl…ing_protocol_tcp_and_udp)");
        f0 f0Var = (f0) portTriggeringAddSheet.Y2();
        arrayList.add(new e8.b(string, "ALL", (z10 ? f0Var.f35338l : f0Var.f35336j).getContent().getText().equals(portTriggeringAddSheet.getString(i10))));
        int i11 = c.e.mp_wl_port_forwarding_protocol_tcp;
        String string2 = portTriggeringAddSheet.getString(i11);
        kotlin.jvm.internal.f0.o(string2, "getString(R.string.mp_wl…_forwarding_protocol_tcp)");
        f0 f0Var2 = (f0) portTriggeringAddSheet.Y2();
        arrayList.add(new e8.b(string2, "TCP", (z10 ? f0Var2.f35338l : f0Var2.f35336j).getContent().getText().equals(portTriggeringAddSheet.getString(i11))));
        int i12 = c.e.mp_wl_port_forwarding_protocol_udp;
        String string3 = portTriggeringAddSheet.getString(i12);
        kotlin.jvm.internal.f0.o(string3, "getString(R.string.mp_wl…_forwarding_protocol_udp)");
        f0 f0Var3 = (f0) portTriggeringAddSheet.Y2();
        arrayList.add(new e8.b(string3, "UDP", (z10 ? f0Var3.f35338l : f0Var3.f35336j).getContent().getText().equals(portTriggeringAddSheet.getString(i12))));
        d8.e eVar = new d8.e();
        eVar.h(CollectionsKt___CollectionsKt.Q5(arrayList));
        eVar.n(new f(z10, portTriggeringAddSheet, arrayList, eVar));
        a10.f35320b.setAdapter(eVar);
    }

    private final void h4() {
        PortTriggeringServiceSheet a10 = PortTriggeringServiceSheet.f32947w3.a(R3().I());
        a10.D3(new g(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, PortTriggeringServiceSheet.class.getName());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.e.mp_wl_port_forwarding_add_rule_title));
        o2(Integer.valueOf(c.k.common_save));
        h2(Boolean.FALSE);
        V1(this);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_port_triggering_add));
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L3 */
    public f0 G2(@NotNull View view, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(view, "container");
        f0 a10 = f0.a(view);
        kotlin.jvm.internal.f0.o(a10, "bind(container)");
        return a10;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        kotlin.jvm.internal.f0.p(tPModalBottomSheet, "sheet");
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        com.tplink.apps.extensions.inputmethod.a.a(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        K3();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        S3();
        P3();
    }
}
