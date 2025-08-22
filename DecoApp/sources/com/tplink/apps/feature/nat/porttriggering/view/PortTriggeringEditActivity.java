package com.tplink.apps.feature.nat.porttriggering.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringServiceSheet;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel;
import com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import d8.e;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import y7.e0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\b\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u001a\u001a\u00020\u0003H\u0002J\u0019\u0010\u001b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001b\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\u0012\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\u0012\u0010\"\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010#\u001a\u00020\bH\u0014J\u0012\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Ly7/h;", "Lkotlin/d1;", "R2", "U2", "L2", "T2", "", "success", "Q2", "(Ljava/lang/Boolean;)V", "S2", "c3", "D2", "C2", "X2", "J2", "H2", "G2", "I2", "g3", "K2", "V2", "isTriggering", "j3", "l3", "i3", "f3", "W2", "F2", "Landroid/os/Bundle;", "savedInstanceState", "E2", "e2", "O1", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "S", "Landroid/view/MenuItem;", "menuDoneItem", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel;", "W", "Lkotlin/p;", "P2", "()Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "X", "O2", "()Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringEditViewModel;", "editViewModel", "<init>", "()V", "Y", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortTriggeringEditActivity extends Hilt_PortTriggeringEditActivity<y7.h> {
    @NotNull
    public static final a Y = new a((u) null);
    @NotNull
    private static final String Z = "FragmentPortTriggeringProtocol";

    /* renamed from: b1  reason: collision with root package name */
    private static sb.c f32935b1;
    /* access modifiers changed from: private */
    @Nullable
    public MenuItem S;
    @NotNull
    private final p W = new ViewModelLazy(n0.d(PortTriggeringViewModel.class), new PortTriggeringEditActivity$special$$inlined$viewModels$default$2(this), new PortTriggeringEditActivity$special$$inlined$viewModels$default$1(this), new PortTriggeringEditActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    @NotNull
    private final p X = new ViewModelLazy(n0.d(PortTriggeringEditViewModel.class), new PortTriggeringEditActivity$special$$inlined$viewModels$default$5(this), new PortTriggeringEditActivity$special$$inlined$viewModels$default$4(this), new PortTriggeringEditActivity$special$$inlined$viewModels$default$6((gm.a) null, this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$a;", "", "", "FRAGMENT_PORT_FORWARDING_PROTOCOL", "Ljava/lang/String;", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32936a;

        b(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32936a = portTriggeringEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f32936a.W2();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32937a;

        c(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32937a = portTriggeringEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f32937a.f3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32938a;

        d(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32938a = portTriggeringEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            this.f32938a.f3();
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32939a;

        e(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32939a = portTriggeringEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            String text = PortTriggeringEditActivity.x2(this.f32939a).f35372h.getText();
            if (!(text.length() == 0)) {
                byte[] bytes = text.getBytes(kotlin.text.d.f92868b);
                f0.o(bytes, "this as java.lang.String).getBytes(charset)");
                if (bytes.length <= 32) {
                    this.f32939a.F2();
                    return;
                }
            }
            MenuItem w22 = this.f32939a.S;
            if (w22 != null) {
                w22.setEnabled(false);
            }
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32940a;

        f(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32940a = portTriggeringEditActivity;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            TPTextField tPTextField;
            String str;
            f0.p(editable, "s");
            byte[] bytes = editable.toString().getBytes(kotlin.text.d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 32) {
                tPTextField = PortTriggeringEditActivity.x2(this.f32940a).f35371g;
                str = this.f32940a.getString(c.e.mp_wl_port_forwarding_valid_service_name);
            } else {
                tPTextField = PortTriggeringEditActivity.x2(this.f32940a).f35372h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$g", "Ld8/e$a;", "Le8/b;", "bean", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f32941a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32942b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ArrayList<e8.b> f32943c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d8.e f32944d;

        g(boolean z10, PortTriggeringEditActivity portTriggeringEditActivity, ArrayList<e8.b> arrayList, d8.e eVar) {
            this.f32941a = z10;
            this.f32942b = portTriggeringEditActivity;
            this.f32943c = arrayList;
            this.f32944d = eVar;
        }

        public void a(@NotNull e8.b bVar) {
            String str;
            String str2;
            boolean z10;
            f0.p(bVar, "bean");
            (this.f32941a ? PortTriggeringEditActivity.x2(this.f32942b).f35376l : PortTriggeringEditActivity.x2(this.f32942b).f35374j).setContentText(bVar.g());
            ArrayList<e8.b> arrayList = this.f32943c;
            int i10 = 0;
            for (T next : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                e8.b bVar2 = (e8.b) next;
                if (f0.g(bVar, bVar2)) {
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
            this.f32944d.h(CollectionsKt___CollectionsKt.Q5(this.f32943c));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity$h", "Lcom/tplink/apps/feature/nat/porttriggering/view/PortTriggeringServiceSheet$b;", "", "serviceType", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements PortTriggeringServiceSheet.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortTriggeringEditActivity f32945a;

        h(PortTriggeringEditActivity portTriggeringEditActivity) {
            this.f32945a = portTriggeringEditActivity;
        }

        public void a(@NotNull String str) {
            int i10;
            TPTextField tPTextField;
            f0.p(str, "serviceType");
            this.f32945a.O2().T(str);
            TPTwoLineItemView tPTwoLineItemView = PortTriggeringEditActivity.x2(this.f32945a).f35375k;
            PortTriggeringEditViewModel v22 = this.f32945a.O2();
            String I = this.f32945a.O2().I();
            if (I == null) {
                I = "Custom";
            }
            tPTwoLineItemView.setContentText(v22.R(I));
            PortTriggeringEditViewModel v23 = this.f32945a.O2();
            String I2 = this.f32945a.O2().I();
            if (I2 == null) {
                I2 = "Custom";
            }
            if (f0.g(v23.R(I2), "Custom")) {
                tPTextField = PortTriggeringEditActivity.x2(this.f32945a).f35372h;
                i10 = 0;
            } else {
                tPTextField = PortTriggeringEditActivity.x2(this.f32945a).f35372h;
                i10 = 8;
            }
            tPTextField.setVisibility(i10);
            PortTriggeringEditActivity.x2(this.f32945a).f35372h.setText(f0.g(str, "Custom") ? "" : this.f32945a.O2().I());
            EditText editText = PortTriggeringEditActivity.x2(this.f32945a).f35372h.getEditText();
            if (editText != null) {
                editText.setSelection(PortTriggeringEditActivity.x2(this.f32945a).f35372h.getText().length());
            }
            PortTriggeringEditViewModel.b y10 = this.f32945a.O2().y(str, this.f32945a);
            PortTriggeringEditActivity.x2(this.f32945a).f35373i.setText(y10.i());
            EditText editText2 = PortTriggeringEditActivity.x2(this.f32945a).f35373i.getEditText();
            if (editText2 != null) {
                editText2.setSelection(PortTriggeringEditActivity.x2(this.f32945a).f35373i.getText().length());
            }
            PortTriggeringEditActivity.x2(this.f32945a).f35371g.setText(y10.g());
            EditText editText3 = PortTriggeringEditActivity.x2(this.f32945a).f35371g.getEditText();
            if (editText3 != null) {
                editText3.setSelection(PortTriggeringEditActivity.x2(this.f32945a).f35371g.getText().length());
            }
            PortTriggeringEditActivity.x2(this.f32945a).f35376l.getContent().setText(y10.j());
            PortTriggeringEditActivity.x2(this.f32945a).f35374j.getContent().setText(y10.h());
        }
    }

    private final void C2() {
        ((y7.h) J1()).f35371g.addTextChangedListener(new b(this));
        ((y7.h) J1()).f35373i.addTextChangedListener(new c(this));
        ((y7.h) J1()).f35376l.getContent().addTextChangedListener(new d(this));
    }

    private final void D2() {
        e eVar = new e(this);
        ((y7.h) J1()).f35372h.addTextChangedListener(eVar);
        ((y7.h) J1()).f35375k.getContent().addTextChangedListener(eVar);
    }

    /* access modifiers changed from: private */
    public final void F2() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(J2() && I2() && !H2() && !G2());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0055, code lost:
        if (kotlin.jvm.internal.f0.g(r0, r2) == false) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean G2() {
        /*
            r3 = this;
            t1.c r0 = r3.J1()
            y7.h r0 = (y7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f35371g
            java.lang.String r0 = r0.getText()
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r1 = r3.O2()
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = r1.D()
            r2 = 0
            if (r1 == 0) goto L_0x001c
            java.lang.String r1 = r1.getExternalPort()
            goto L_0x001d
        L_0x001c:
            r1 = r2
        L_0x001d:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0057
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r3.O2()
            java.util.LinkedHashMap r0 = r0.H()
            t1.c r1 = r3.J1()
            y7.h r1 = (y7.h) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35374j
            android.widget.TextView r1 = r1.getContent()
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r1 = r3.O2()
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = r1.D()
            if (r1 == 0) goto L_0x0051
            java.lang.String r2 = r1.getExternalProtocol()
        L_0x0051:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 != 0) goto L_0x0083
        L_0x0057:
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r3.O2()
            t1.c r1 = r3.J1()
            y7.h r1 = (y7.h) r1
            com.tplink.design.text.TPTextField r1 = r1.f35371g
            java.lang.String r1 = r1.getText()
            t1.c r2 = r3.J1()
            y7.h r2 = (y7.h) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f35374j
            android.widget.TextView r2 = r2.getContent()
            java.lang.CharSequence r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            boolean r0 = r0.t(r1, r2)
            if (r0 == 0) goto L_0x0083
            r0 = 1
            goto L_0x0084
        L_0x0083:
            r0 = 0
        L_0x0084:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity.G2():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0055, code lost:
        if (kotlin.jvm.internal.f0.g(r0, r2) == false) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean H2() {
        /*
            r3 = this;
            t1.c r0 = r3.J1()
            y7.h r0 = (y7.h) r0
            com.tplink.design.text.TPTextField r0 = r0.f35373i
            java.lang.String r0 = r0.getText()
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r1 = r3.O2()
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = r1.D()
            r2 = 0
            if (r1 == 0) goto L_0x001c
            java.lang.String r1 = r1.getTriggeringPort()
            goto L_0x001d
        L_0x001c:
            r1 = r2
        L_0x001d:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0057
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r3.O2()
            java.util.LinkedHashMap r0 = r0.H()
            t1.c r1 = r3.J1()
            y7.h r1 = (y7.h) r1
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f35376l
            android.widget.TextView r1 = r1.getContent()
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r1 = r3.O2()
            com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo r1 = r1.D()
            if (r1 == 0) goto L_0x0051
            java.lang.String r2 = r1.getTriggeringProtocol()
        L_0x0051:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 != 0) goto L_0x0083
        L_0x0057:
            com.tplink.apps.feature.nat.porttriggering.viewmodel.PortTriggeringEditViewModel r0 = r3.O2()
            t1.c r1 = r3.J1()
            y7.h r1 = (y7.h) r1
            com.tplink.design.text.TPTextField r1 = r1.f35373i
            java.lang.String r1 = r1.getText()
            t1.c r2 = r3.J1()
            y7.h r2 = (y7.h) r2
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f35376l
            android.widget.TextView r2 = r2.getContent()
            java.lang.CharSequence r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            boolean r0 = r0.u(r1, r2)
            if (r0 == 0) goto L_0x0083
            r0 = 1
            goto L_0x0084
        L_0x0083:
            r0 = 0
        L_0x0084:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity.H2():boolean");
    }

    private final boolean I2() {
        return O2().v(((y7.h) J1()).f35372h.getText(), ((y7.h) J1()).f35371g.getText(), ((y7.h) J1()).f35374j.getContent().getText().toString(), ((y7.h) J1()).f35373i.getText(), ((y7.h) J1()).f35376l.getContent().getText().toString(), Boolean.valueOf(((y7.h) J1()).f35370f.getActionSwitch().isChecked()));
    }

    private final boolean J2() {
        return O2().x(((y7.h) J1()).f35372h.getText(), ((y7.h) J1()).f35371g.getText(), ((y7.h) J1()).f35373i.getText());
    }

    private final void K2() {
        PortTriggeringInfo z10 = O2().z(((y7.h) J1()).f35372h.getText(), ((y7.h) J1()).f35371g.getText(), ((y7.h) J1()).f35374j.getContent().getText().toString(), ((y7.h) J1()).f35373i.getText(), ((y7.h) J1()).f35376l.getContent().getText().toString(), Boolean.valueOf(((y7.h) J1()).f35370f.getActionSwitch().isChecked()));
        PortTriggeringInfo D = O2().D();
        z10.setPortTriggeringId(D != null ? D.getPortTriggeringId() : null);
        P2().n(z10);
    }

    private final void L2() {
        O2().F().j(this, new u(new PortTriggeringEditActivity$doSubscribeViewModel$1(this)));
        P2().s().j(this, new v(new PortTriggeringEditActivity$doSubscribeViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void M2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final PortTriggeringEditViewModel O2() {
        return (PortTriggeringEditViewModel) this.X.getValue();
    }

    private final PortTriggeringViewModel P2() {
        return (PortTriggeringViewModel) this.W.getValue();
    }

    /* access modifiers changed from: private */
    public final void Q2(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            MenuItem menuItem2 = this.S;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            finish();
        } else if (f0.g(bool, Boolean.FALSE)) {
            MenuItem menuItem3 = this.S;
            if (menuItem3 != null) {
                menuItem3.setActionView((View) null);
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            View findViewById = findViewById(16908290);
            f0.o(findViewById, "findViewById(android.R.id.content)");
            String string = getString(c.e.mp_wl_port_forwarding_failed_to_load_page_tip);
            f0.o(string, "getString(R.string.mp_wl…_failed_to_load_page_tip)");
            companion.b(findViewById, string, PortTriggeringEditActivity$handleDeletePortTriggeringInfoEvent$1.f32946a);
        }
    }

    private final void R2() {
        PortTriggeringEditViewModel O2 = O2();
        Serializable serializableExtra = getIntent().getSerializableExtra("port_item");
        O2.S(serializableExtra instanceof PortTriggeringInfo ? (PortTriggeringInfo) serializableExtra : null);
        O2().L(this);
    }

    private final void S2() {
        String str;
        String str2;
        String externalProtocol;
        String triggeringProtocol;
        String triggeringPort;
        String externalPort;
        String serviceType;
        PortTriggeringEditViewModel O2 = O2();
        PortTriggeringEditViewModel O22 = O2();
        PortTriggeringInfo D = O2().D();
        if (D == null || (str = D.getServiceType()) == null) {
            str = "Custom";
        }
        O2.T(O22.R(str));
        TPTwoLineItemView tPTwoLineItemView = ((y7.h) J1()).f35375k;
        PortTriggeringEditViewModel O23 = O2();
        PortTriggeringInfo D2 = O2().D();
        if (D2 == null || (str2 = D2.getServiceType()) == null) {
            str2 = "Custom";
        }
        tPTwoLineItemView.setContentText(O23.R(str2));
        boolean z10 = false;
        ((y7.h) J1()).f35372h.setVisibility(f0.g(((y7.h) J1()).f35375k.getContent().getText(), "Custom") ? 0 : 8);
        PortTriggeringInfo D3 = O2().D();
        if (!(D3 == null || (serviceType = D3.getServiceType()) == null)) {
            ((y7.h) J1()).f35372h.setText(serviceType);
        }
        EditText editText = ((y7.h) J1()).f35372h.getEditText();
        if (editText != null) {
            editText.setSelection(((y7.h) J1()).f35372h.getText().length());
        }
        PortTriggeringInfo D4 = O2().D();
        if (!(D4 == null || (externalPort = D4.getExternalPort()) == null)) {
            ((y7.h) J1()).f35371g.setText(externalPort);
        }
        PortTriggeringInfo D5 = O2().D();
        if (!(D5 == null || (triggeringPort = D5.getTriggeringPort()) == null)) {
            ((y7.h) J1()).f35373i.setText(triggeringPort);
        }
        TPTwoLineItemView tPTwoLineItemView2 = ((y7.h) J1()).f35376l;
        PortTriggeringInfo D6 = O2().D();
        String str3 = null;
        tPTwoLineItemView2.setContentText((D6 == null || (triggeringProtocol = D6.getTriggeringProtocol()) == null) ? null : O2().G(triggeringProtocol));
        TPTwoLineItemView tPTwoLineItemView3 = ((y7.h) J1()).f35374j;
        PortTriggeringInfo D7 = O2().D();
        if (!(D7 == null || (externalProtocol = D7.getExternalProtocol()) == null)) {
            str3 = O2().G(externalProtocol);
        }
        tPTwoLineItemView3.setContentText(str3);
        TPSwitch actionSwitch = ((y7.h) J1()).f35370f.getActionSwitch();
        PortTriggeringInfo D8 = O2().D();
        if (D8 != null) {
            z10 = f0.g(D8.getEnable(), Boolean.TRUE);
        }
        actionSwitch.setChecked(z10);
    }

    private final void T2() {
        setTitle(c.e.mp_wl_port_forwarding_edit_rule);
    }

    private final void U2() {
        T2();
        S2();
        X2();
        c3();
    }

    private final void V2() {
        PortTriggeringInfo z10 = O2().z(((y7.h) J1()).f35372h.getText(), ((y7.h) J1()).f35371g.getText(), ((y7.h) J1()).f35374j.getContent().getText().toString(), ((y7.h) J1()).f35373i.getText(), ((y7.h) J1()).f35376l.getContent().getText().toString(), Boolean.valueOf(((y7.h) J1()).f35370f.getActionSwitch().isChecked()));
        PortTriggeringInfo D = O2().D();
        z10.setPortTriggeringId(D != null ? D.getPortTriggeringId() : null);
        O2().N(z10);
    }

    /* access modifiers changed from: private */
    public final void W2() {
        String str;
        TPTextField tPTextField;
        String text = ((y7.h) J1()).f35371g.getText();
        if ((text.length() > 0) && O2().M(text)) {
            tPTextField = ((y7.h) J1()).f35371g;
            s0 s0Var = s0.f92571a;
            str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
            f0.o(str, "format(locale, format, *args)");
        } else if (G2()) {
            tPTextField = ((y7.h) J1()).f35371g;
            str = getString(c.e.mp_wl_port_triggering_external_duplication);
        } else {
            tPTextField = ((y7.h) J1()).f35371g;
            str = null;
        }
        tPTextField.setError((CharSequence) str);
        F2();
    }

    private final void X2() {
        ((y7.h) J1()).f35375k.setOnClickListener(new a0(this));
        ((y7.h) J1()).f35374j.setOnClickListener(new b0(this));
        ((y7.h) J1()).f35376l.setOnClickListener(new c0(this));
        ((y7.h) J1()).f35366b.setOnClickListener(new d0(this));
    }

    /* access modifiers changed from: private */
    public static final void Y2(PortTriggeringEditActivity portTriggeringEditActivity, View view) {
        if (f32935b1 == null) {
            f32935b1 = new sb.c();
        }
        if (!f32935b1.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity", "setItemClickListener$lambda$10", new Object[]{view}))) {
            f0.p(portTriggeringEditActivity, "this$0");
            portTriggeringEditActivity.j3(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void Z2(PortTriggeringEditActivity portTriggeringEditActivity, View view) {
        if (f32935b1 == null) {
            f32935b1 = new sb.c();
        }
        if (!f32935b1.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity", "setItemClickListener$lambda$11", new Object[]{view}))) {
            f0.p(portTriggeringEditActivity, "this$0");
            portTriggeringEditActivity.j3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void a3(PortTriggeringEditActivity portTriggeringEditActivity, View view) {
        if (f32935b1 == null) {
            f32935b1 = new sb.c();
        }
        if (!f32935b1.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity", "setItemClickListener$lambda$12", new Object[]{view}))) {
            f0.p(portTriggeringEditActivity, "this$0");
            portTriggeringEditActivity.g3();
        }
    }

    /* access modifiers changed from: private */
    public static final void b3(PortTriggeringEditActivity portTriggeringEditActivity, View view) {
        if (f32935b1 == null) {
            f32935b1 = new sb.c();
        }
        if (!f32935b1.b(sb.d.b("com/tplink/apps/feature/nat/porttriggering/view/PortTriggeringEditActivity", "setItemClickListener$lambda$9", new Object[]{view}))) {
            f0.p(portTriggeringEditActivity, "this$0");
            portTriggeringEditActivity.l3();
        }
    }

    private final void c3() {
        D2();
        C2();
        if (((y7.h) J1()).f35371g.getEditText() != null) {
            EditText editText = ((y7.h) J1()).f35371g.getEditText();
            if (editText != null) {
                editText.setImeOptions(6);
            }
            EditText editText2 = ((y7.h) J1()).f35371g.getEditText();
            if (editText2 != null) {
                editText2.setImeActionLabel(getString(c.k.common_done), 6);
            }
            EditText editText3 = ((y7.h) J1()).f35371g.getEditText();
            if (editText3 != null) {
                editText3.setOnEditorActionListener(new w(this));
            }
        }
        ((y7.h) J1()).f35372h.addTextChangedListener(new f(this));
        ((y7.h) J1()).f35370f.getActionSwitch().setOnUserCheckedChangeListener(new x(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
        if (r1.isEnabled() == true) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean d3(com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity r0, android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
        /*
            java.lang.String r1 = "this$0"
            kotlin.jvm.internal.f0.p(r0, r1)
            r1 = 6
            r3 = 0
            if (r1 != r2) goto L_0x001d
            android.view.MenuItem r1 = r0.S
            if (r1 == 0) goto L_0x001d
            if (r1 == 0) goto L_0x0017
            boolean r1 = r1.isEnabled()
            r2 = 1
            if (r1 != r2) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r2 = r3
        L_0x0018:
            if (r2 == 0) goto L_0x001d
            r0.V2()
        L_0x001d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity.d3(com.tplink.apps.feature.nat.porttriggering.view.PortTriggeringEditActivity, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    /* access modifiers changed from: private */
    public static final void e3(PortTriggeringEditActivity portTriggeringEditActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(portTriggeringEditActivity, "this$0");
        f0.p(compoundButton, a0.B);
        if (z11) {
            ((y7.h) portTriggeringEditActivity.J1()).f35370f.getActionSwitch().setChecked(z10);
            portTriggeringEditActivity.F2();
        }
    }

    /* access modifiers changed from: private */
    public final void f3() {
        String str;
        TPTextField tPTextField;
        String text = ((y7.h) J1()).f35373i.getText();
        if ((text.length() > 0) && O2().M(text)) {
            tPTextField = ((y7.h) J1()).f35373i;
            s0 s0Var = s0.f92571a;
            str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{1, 65535}, 2));
            f0.o(str, "format(locale, format, *args)");
        } else if (H2()) {
            tPTextField = ((y7.h) J1()).f35373i;
            str = getString(c.e.mp_wl_port_triggering_triggering_duplication);
        } else {
            tPTextField = ((y7.h) J1()).f35373i;
            str = null;
        }
        tPTextField.setError((CharSequence) str);
        F2();
    }

    private final void g3() {
        new x2.b(this, c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_port_forwarding_port_rule_delete).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.k.common_delete, new y(this)).O();
    }

    /* access modifiers changed from: private */
    public static final void h3(PortTriggeringEditActivity portTriggeringEditActivity, DialogInterface dialogInterface, int i10) {
        f0.p(portTriggeringEditActivity, "this$0");
        portTriggeringEditActivity.K2();
    }

    /* access modifiers changed from: private */
    public final void i3(Boolean bool) {
        if (bool == null) {
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.S;
        if (menuItem2 != null) {
            menuItem2.setActionView((View) null);
        }
        boolean booleanValue = bool.booleanValue();
        if (booleanValue) {
            finish();
        } else if (!booleanValue) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_save_failed);
            f0.o(string, "getString(com.tplink.app…tring.common_save_failed)");
            ConstraintLayout b10 = ((y7.h) J1()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void j3(boolean z10) {
        TPModalBottomSheet.Builder g10 = new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).A(c.f.mp_svg_nav_arrow_start).x(c.k.talkback_back).G(c.e.mp_wl_port_forwarding_protocol).h(false).f(c.C0303c.mp_wl_sheet_port_forwarding_select_protocol).g(new z(z10, this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        g10.L(B0, Z);
    }

    /* access modifiers changed from: private */
    public static final void k3(boolean z10, PortTriggeringEditActivity portTriggeringEditActivity, TPModalBottomSheet tPModalBottomSheet, View view) {
        List list;
        boolean z11 = z10;
        PortTriggeringEditActivity portTriggeringEditActivity2 = portTriggeringEditActivity;
        f0.p(portTriggeringEditActivity2, "this$0");
        f0.p(tPModalBottomSheet, "<anonymous parameter 0>");
        f0.p(view, "view");
        e0 a10 = e0.a(view);
        f0.o(a10, "bind(\n                    view\n                )");
        ArrayList arrayList = new ArrayList();
        if (z11) {
            String string = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
            f0.o(string, "getString(R.string.mp_wl…ing_protocol_tcp_and_udp)");
            String string2 = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_tcp);
            f0.o(string2, "getString(R.string.mp_wl…_forwarding_protocol_tcp)");
            String string3 = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_udp);
            f0.o(string3, "getString(R.string.mp_wl…_forwarding_protocol_udp)");
            list = CollectionsKt__CollectionsKt.M(new e8.b(string, "ALL", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35376l.getContent().getText().toString()), "ALL")), new e8.b(string2, "TCP", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35376l.getContent().getText().toString()), "TCP")), new e8.b(string3, "UDP", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35376l.getContent().getText().toString()), "UDP")));
        } else {
            String string4 = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_tcp_and_udp);
            f0.o(string4, "getString(R.string.mp_wl…ing_protocol_tcp_and_udp)");
            String string5 = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_tcp);
            f0.o(string5, "getString(R.string.mp_wl…_forwarding_protocol_tcp)");
            String string6 = portTriggeringEditActivity2.getString(c.e.mp_wl_port_forwarding_protocol_udp);
            f0.o(string6, "getString(R.string.mp_wl…_forwarding_protocol_udp)");
            list = CollectionsKt__CollectionsKt.M(new e8.b(string4, "ALL", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35374j.getContent().getText().toString()), "ALL")), new e8.b(string5, "TCP", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35374j.getContent().getText().toString()), "TCP")), new e8.b(string6, "UDP", f0.g(portTriggeringEditActivity.O2().H().get(((y7.h) portTriggeringEditActivity.J1()).f35374j.getContent().getText().toString()), "UDP")));
        }
        arrayList.addAll(list);
        d8.e eVar = new d8.e();
        eVar.h(CollectionsKt___CollectionsKt.Q5(arrayList));
        eVar.n(new g(z11, portTriggeringEditActivity2, arrayList, eVar));
        a10.f35320b.setAdapter(eVar);
    }

    private final void l3() {
        PortTriggeringServiceSheet a10 = PortTriggeringServiceSheet.f32947w3.a(O2().I());
        a10.D3(new h(this));
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        a10.show(B0, PortTriggeringServiceSheet.class.getName());
    }

    public static final /* synthetic */ y7.h x2(PortTriggeringEditActivity portTriggeringEditActivity) {
        return (y7.h) portTriggeringEditActivity.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E2 */
    public y7.h t1(@Nullable Bundle bundle) {
        y7.h c10 = y7.h.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return I2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        R2();
        U2();
        L2();
    }

    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_done, menu);
        MenuItem findItem = menu != null ? menu.findItem(c.g.common_done) : null;
        this.S = findItem;
        if (findItem != null) {
            findItem.setTitle(c.k.common_save);
        }
        F2();
        return true;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.tplink.libtputility.platform.a.m(this);
        V2();
        return true;
    }
}
