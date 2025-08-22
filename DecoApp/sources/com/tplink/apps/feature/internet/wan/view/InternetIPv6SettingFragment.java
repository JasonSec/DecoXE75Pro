package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.IPv6Lan;
import com.tplink.apps.data.internet.wan.model.IPv6Wan;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.view.InternetProfileAdvancedFragment;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import o7.i;
import o7.t;
import o7.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bl\u0010mJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J(\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J0\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\"j\b\u0012\u0004\u0012\u00020\u001f`#H\u0002J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u001fH\u0002J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u001fH\u0002J\u0018\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\"j\b\u0012\u0004\u0012\u00020\u001f`#H\u0002J\u0018\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\"j\b\u0012\u0004\u0012\u00020\u001f`#H\u0002J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u0010H\u0002J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u0010H\u0002J\b\u00100\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002J&\u0010:\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u0001062\b\u00109\u001a\u0004\u0018\u000108H\u0014J\u0012\u0010;\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u000108H\u0014J\u0006\u0010<\u001a\u00020\tR\u001b\u0010B\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010RR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010RR\u0016\u0010[\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010OR\u0018\u0010]\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010RR\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010RR\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010RR\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010RR\"\u0010k\u001a\u00020d8\u0006@\u0006X.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j¨\u0006n"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/i;", "Lkotlin/d1;", "k2", "", "isReadOnly", "g2", "i2", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "iPv6InfoBean", "x2", "y2", "Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "iPv6WanBean", "z2", "", "type", "t2", "q2", "Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;", "iPv6LanBean", "Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "ipInfoBean", "O1", "Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "userInfoBean", "Q1", "P1", "Z1", "b2", "", "titleResId", "currentResId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "resIdArrayList", "d2", "resId", "f2", "inputInvalid", "r2", "V1", "W1", "addressType", "T1", "assignedType", "U1", "S1", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "u2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "N1", "l1", "R1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "o", "Lkotlin/p;", "X1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "p", "Lo7/i;", "mBinding", "Lo7/t;", "q", "Lo7/t;", "mDynamicIpBinding", "Lo7/u;", "r", "Lo7/u;", "mPPPoEBinding", "s", "Z", "ipv6Enable", "t", "Ljava/lang/String;", "ipv6PDns", "u", "ipv6SDns", "v", "cacheUsername", "w", "cachePassword", "x", "enableDns", "y", "cacheConnectType", "z", "inetConnType", "A", "ipv6AddrType", "B", "wanAssignedType", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "C", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "Y1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "s2", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetIPv6SettingFragment extends Hilt_InternetIPv6SettingFragment<i> {
    private static sb.c D;
    @NotNull
    private String A = "stateful";
    @NotNull
    private String B = "nd_proxy";
    @Inject
    public z C;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31467o = r.a(new InternetIPv6SettingFragment$mViewModel$2(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private i f31468p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public t f31469q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public u f31470r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f31471s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private String f31472t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private String f31473u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private String f31474v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private String f31475w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f31476x = true;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private String f31477y;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    public String f31478z = "dynamic_ipv6";

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31479a;

        a(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31479a = internetIPv6SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            t G1 = this.f31479a.f31469q;
            TPSingleLineItemView tPSingleLineItemView = G1 != null ? G1.f33990b : null;
            f0.m(tPSingleLineItemView);
            tPSingleLineItemView.setActionChecked(z10);
            this.f31479a.X1().c1(this.f31479a.S1(), this.f31479a.R1());
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31480a;

        b(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31480a = internetIPv6SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            u H1 = this.f31480a.f31470r;
            TPSingleLineItemView tPSingleLineItemView = null;
            TPTextField tPTextField = H1 != null ? H1.f33995d : null;
            f0.m(tPTextField);
            int i10 = 8;
            tPTextField.setVisibility(z10 ? 8 : 0);
            u H12 = this.f31480a.f31470r;
            TPTextField tPTextField2 = H12 != null ? H12.f33994c : null;
            f0.m(tPTextField2);
            if (!z10) {
                i10 = 0;
            }
            tPTextField2.setVisibility(i10);
            if (z10 && !this.f31480a.X1().v0()) {
                this.f31480a.X1().W0();
                u H13 = this.f31480a.f31470r;
                TPTextField tPTextField3 = H13 != null ? H13.f33995d : null;
                f0.m(tPTextField3);
                tPTextField3.setVisibility(0);
                u H14 = this.f31480a.f31470r;
                TPTextField tPTextField4 = H14 != null ? H14.f33994c : null;
                f0.m(tPTextField4);
                tPTextField4.setVisibility(0);
                u H15 = this.f31480a.f31470r;
                if (H15 != null) {
                    tPSingleLineItemView = H15.f33996e;
                }
                f0.m(tPSingleLineItemView);
                tPSingleLineItemView.setActionChecked(false);
            }
            this.f31480a.X1().c1(this.f31480a.S1(), this.f31480a.R1());
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$c", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31481a;

        c(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31481a = internetIPv6SettingFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            u H1 = this.f31481a.f31470r;
            TPTextField tPTextField = H1 != null ? H1.f33995d : null;
            f0.m(tPTextField);
            tPTextField.setError((CharSequence) null);
            this.f31481a.X1().c1(this.f31481a.S1(), this.f31481a.R1());
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$d", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31482a;

        d(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31482a = internetIPv6SettingFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "editable");
            u H1 = this.f31482a.f31470r;
            TPTextField tPTextField = H1 != null ? H1.f33994c : null;
            f0.m(tPTextField);
            tPTextField.setError((CharSequence) null);
            this.f31482a.X1().c1(this.f31482a.S1(), this.f31482a.R1());
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$e", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31483a;

        e(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31483a = internetIPv6SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            u H1 = this.f31483a.f31470r;
            TPSingleLineItemView tPSingleLineItemView = H1 != null ? H1.f33997f : null;
            f0.m(tPSingleLineItemView);
            tPSingleLineItemView.setActionChecked(z10);
            this.f31483a.X1().c1(this.f31483a.S1(), this.f31483a.R1());
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment$f", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv6SettingFragment f31484a;

        f(InternetIPv6SettingFragment internetIPv6SettingFragment) {
            this.f31484a = internetIPv6SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            this.f31484a.f31471s = z10;
            if (z11) {
                if (z10) {
                    TPConstraintCardView tPConstraintCardView = InternetIPv6SettingFragment.J1(this.f31484a).f33924c;
                    f0.o(tPConstraintCardView, "viewBinding.internetConnectionTypeCard");
                    tPConstraintCardView.setVisibility(0);
                    TPConstraintCardView tPConstraintCardView2 = InternetIPv6SettingFragment.J1(this.f31484a).f33928g;
                    f0.o(tPConstraintCardView2, "viewBinding.ipv6AssignedTypeCard");
                    tPConstraintCardView2.setVisibility(0);
                    TPConstraintCardView tPConstraintCardView3 = InternetIPv6SettingFragment.J1(this.f31484a).f33930i;
                    f0.o(tPConstraintCardView3, "viewBinding.ipv6DnsAddressCard");
                    tPConstraintCardView3.setVisibility(0);
                    InternetIPv6SettingFragment internetIPv6SettingFragment = this.f31484a;
                    internetIPv6SettingFragment.t2(internetIPv6SettingFragment.f31478z);
                } else {
                    TPConstraintCardView tPConstraintCardView4 = InternetIPv6SettingFragment.J1(this.f31484a).f33924c;
                    f0.o(tPConstraintCardView4, "viewBinding.internetConnectionTypeCard");
                    tPConstraintCardView4.setVisibility(8);
                    TPConstraintCardView tPConstraintCardView5 = InternetIPv6SettingFragment.J1(this.f31484a).f33928g;
                    f0.o(tPConstraintCardView5, "viewBinding.ipv6AssignedTypeCard");
                    tPConstraintCardView5.setVisibility(8);
                    TPConstraintCardView tPConstraintCardView6 = InternetIPv6SettingFragment.J1(this.f31484a).f33930i;
                    f0.o(tPConstraintCardView6, "viewBinding.ipv6DnsAddressCard");
                    tPConstraintCardView6.setVisibility(8);
                    t G1 = this.f31484a.f31469q;
                    ConstraintLayout constraintLayout = null;
                    TPConstraintCardView b10 = G1 != null ? G1.getRoot() : null;
                    if (b10 != null) {
                        b10.setVisibility(8);
                    }
                    u H1 = this.f31484a.f31470r;
                    if (H1 != null) {
                        constraintLayout = H1.getRoot();
                    }
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
                this.f31484a.X1().c1(this.f31484a.S1(), this.f31484a.R1());
            }
        }
    }

    public static final /* synthetic */ i J1(InternetIPv6SettingFragment internetIPv6SettingFragment) {
        return (i) internetIPv6SettingFragment.N0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002d, code lost:
        r4 = r4.f33990b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void O1(com.tplink.apps.data.internet.wan.model.IPv6Wan r2, com.tplink.apps.data.internet.wan.model.IPv6Lan r3, com.tplink.apps.data.internet.wan.model.IPInfo r4) {
        /*
            r1 = this;
            java.lang.String r0 = r1.A
            r2.setAddressType(r0)
            boolean r0 = r1.f31476x
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.setEnableAutoDNS(r0)
            boolean r0 = r1.f31476x
            if (r0 != 0) goto L_0x001f
            java.lang.String r0 = r1.f31472t
            r4.setPrimaryDNS(r0)
            java.lang.String r0 = r1.f31473u
            r4.setSecondaryDNS(r0)
            r2.setIpInfo(r4)
        L_0x001f:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r4 = r1.X1()
            boolean r4 = r4.P0()
            if (r4 == 0) goto L_0x0043
            o7.t r4 = r1.f31469q
            if (r4 == 0) goto L_0x003a
            com.tplink.design.list.TPSingleLineItemView r4 = r4.f33990b
            if (r4 == 0) goto L_0x003a
            boolean r4 = r4.I()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L_0x003b
        L_0x003a:
            r4 = 0
        L_0x003b:
            r2.setEnablePrefixDelegation(r4)
            java.lang.String r2 = r1.B
            r3.setAssignedType(r2)
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.O1(com.tplink.apps.data.internet.wan.model.IPv6Wan, com.tplink.apps.data.internet.wan.model.IPv6Lan, com.tplink.apps.data.internet.wan.model.IPInfo):void");
    }

    private final void P1(IPv6Wan iPv6Wan, IPv6Lan iPv6Lan, IPInfo iPInfo) {
        iPv6Wan.setEnableAutoDNS(Boolean.valueOf(this.f31476x));
        if (!this.f31476x) {
            iPInfo.setPrimaryDNS(this.f31472t);
            iPInfo.setSecondaryDNS(this.f31473u);
            iPv6Wan.setIpInfo(iPInfo);
        }
        if (X1().P0()) {
            iPv6Lan.setAssignedType(this.B);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        r7 = r7.f33996e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q1(com.tplink.apps.data.internet.wan.model.IPv6Wan r5, com.tplink.apps.data.internet.wan.model.IPv6Lan r6, com.tplink.apps.data.internet.wan.model.IPInfo r7, com.tplink.apps.data.internet.wan.model.UserInfo r8) {
        /*
            r4 = this;
            java.lang.String r0 = r4.A
            r5.setAddressType(r0)
            boolean r0 = r4.f31476x
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.setEnableAutoDNS(r0)
            boolean r0 = r4.f31476x
            if (r0 != 0) goto L_0x001f
            java.lang.String r0 = r4.f31472t
            r7.setPrimaryDNS(r0)
            java.lang.String r0 = r4.f31473u
            r7.setSecondaryDNS(r0)
            r5.setIpInfo(r7)
        L_0x001f:
            o7.u r7 = r4.f31470r
            r0 = 0
            if (r7 == 0) goto L_0x0031
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33996e
            if (r7 == 0) goto L_0x0031
            boolean r7 = r7.I()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L_0x0032
        L_0x0031:
            r7 = r0
        L_0x0032:
            r5.setEnableShareIPv4UserInfo(r7)
            o7.u r7 = r4.f31470r
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L_0x0047
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33996e
            if (r7 == 0) goto L_0x0047
            boolean r7 = r7.I()
            if (r7 != 0) goto L_0x0047
            r7 = r1
            goto L_0x0048
        L_0x0047:
            r7 = r2
        L_0x0048:
            if (r7 == 0) goto L_0x00da
            java.lang.String r7 = r4.f31477y
            java.lang.String r3 = "pppoev6"
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r3)
            if (r7 == 0) goto L_0x00af
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x0061
            com.tplink.design.text.TPTextField r7 = r7.f33995d
            if (r7 == 0) goto L_0x0061
            java.lang.String r7 = r7.getText()
            goto L_0x0062
        L_0x0061:
            r7 = r0
        L_0x0062:
            java.lang.String r3 = r4.f31474v
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r3)
            if (r7 != 0) goto L_0x007f
            if (r8 != 0) goto L_0x006d
            goto L_0x007e
        L_0x006d:
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x007a
            com.tplink.design.text.TPTextField r7 = r7.f33995d
            if (r7 == 0) goto L_0x007a
            java.lang.String r7 = r7.getText()
            goto L_0x007b
        L_0x007a:
            r7 = r0
        L_0x007b:
            r8.setUsername(r7)
        L_0x007e:
            r2 = r1
        L_0x007f:
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x008c
            com.tplink.design.text.TPTextField r7 = r7.f33994c
            if (r7 == 0) goto L_0x008c
            java.lang.String r7 = r7.getText()
            goto L_0x008d
        L_0x008c:
            r7 = r0
        L_0x008d:
            java.lang.String r3 = r4.f31475w
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r3)
            if (r7 != 0) goto L_0x00aa
            if (r8 != 0) goto L_0x0098
            goto L_0x00ab
        L_0x0098:
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x00a5
            com.tplink.design.text.TPTextField r7 = r7.f33994c
            if (r7 == 0) goto L_0x00a5
            java.lang.String r7 = r7.getText()
            goto L_0x00a6
        L_0x00a5:
            r7 = r0
        L_0x00a6:
            r8.setPassword(r7)
            goto L_0x00ab
        L_0x00aa:
            r1 = r2
        L_0x00ab:
            if (r1 != 0) goto L_0x00d7
            r8 = r0
            goto L_0x00d7
        L_0x00af:
            if (r8 != 0) goto L_0x00b2
            goto L_0x00c3
        L_0x00b2:
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x00bf
            com.tplink.design.text.TPTextField r7 = r7.f33995d
            if (r7 == 0) goto L_0x00bf
            java.lang.String r7 = r7.getText()
            goto L_0x00c0
        L_0x00bf:
            r7 = r0
        L_0x00c0:
            r8.setUsername(r7)
        L_0x00c3:
            if (r8 != 0) goto L_0x00c6
            goto L_0x00d7
        L_0x00c6:
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x00d3
            com.tplink.design.text.TPTextField r7 = r7.f33994c
            if (r7 == 0) goto L_0x00d3
            java.lang.String r7 = r7.getText()
            goto L_0x00d4
        L_0x00d3:
            r7 = r0
        L_0x00d4:
            r8.setPassword(r7)
        L_0x00d7:
            r5.setUserInfo(r8)
        L_0x00da:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r7 = r4.X1()
            boolean r7 = r7.P0()
            if (r7 == 0) goto L_0x00fc
            o7.u r7 = r4.f31470r
            if (r7 == 0) goto L_0x00f4
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33997f
            if (r7 == 0) goto L_0x00f4
            boolean r7 = r7.I()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
        L_0x00f4:
            r5.setEnablePrefixDelegation(r0)
            java.lang.String r5 = r4.B
            r6.setAssignedType(r5)
        L_0x00fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.Q1(com.tplink.apps.data.internet.wan.model.IPv6Wan, com.tplink.apps.data.internet.wan.model.IPv6Lan, com.tplink.apps.data.internet.wan.model.IPInfo, com.tplink.apps.data.internet.wan.model.UserInfo):void");
    }

    /* access modifiers changed from: private */
    public final boolean S1() {
        TPSingleLineItemView tPSingleLineItemView;
        if (f0.g(this.f31478z, "dynamic_ipv6")) {
            t tVar = this.f31469q;
            f0.m(tVar);
            tPSingleLineItemView = tVar.f33990b;
        } else {
            u uVar = this.f31470r;
            f0.m(uVar);
            tPSingleLineItemView = uVar.f33997f;
        }
        boolean I = tPSingleLineItemView.I();
        InternetProfileSettingViewModel X1 = X1();
        boolean z10 = this.f31471s;
        String str = this.f31478z;
        String str2 = this.A;
        u uVar2 = this.f31470r;
        f0.m(uVar2);
        boolean I2 = uVar2.f33996e.I();
        u uVar3 = this.f31470r;
        f0.m(uVar3);
        String text = uVar3.f33995d.getText();
        u uVar4 = this.f31470r;
        f0.m(uVar4);
        return X1.G0(z10, str, str2, I2, text, uVar4.f33994c.getText(), this.f31476x, this.f31472t, this.f31473u, I, this.B);
    }

    private final int T1(String str) {
        switch (str.hashCode()) {
            case -2085177942:
                if (str.equals("stateless")) {
                    return c.d.mp_wl_stateless;
                }
                break;
            case -475279230:
                if (str.equals("non_address")) {
                    return c.d.mp_wl_non_address;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    return c.d.mp_wl_auto;
                }
                break;
            case 1318204236:
                if (str.equals("stateful")) {
                    return c.d.mp_wl_stateful;
                }
                break;
        }
        return 0;
    }

    private final int U1(String str) {
        switch (str.hashCode()) {
            case -1332945359:
                if (str.equals("dhcpv6")) {
                    return c.d.mp_wl_ipv6_assigned_type_dhcpv6;
                }
                break;
            case -181626203:
                if (str.equals("nd_proxy")) {
                    return c.d.mp_wl_ipv6_assigned_type_nd_proxy;
                }
                break;
            case 108369884:
                if (str.equals("rdnss")) {
                    return c.d.mp_wl_ipv6_assigned_type_slaac_rdnss;
                }
                break;
            case 109518666:
                if (str.equals("slaac")) {
                    return c.d.mp_wl_ipv6_assigned_type_slaac_stateless_dhcp;
                }
                break;
        }
        return 0;
    }

    private final ArrayList<Integer> V1() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(c.d.mp_wl_stateful));
        arrayList.add(Integer.valueOf(c.d.mp_wl_stateless));
        if (X1().P0()) {
            arrayList.add(Integer.valueOf(c.d.mp_wl_non_address));
            arrayList.add(Integer.valueOf(c.d.mp_wl_auto));
        }
        return arrayList;
    }

    private final ArrayList<Integer> W1() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(c.d.mp_wl_ipv6_assigned_type_nd_proxy));
        arrayList.add(Integer.valueOf(c.d.mp_wl_ipv6_assigned_type_slaac_stateless_dhcp));
        arrayList.add(Integer.valueOf(c.d.mp_wl_ipv6_assigned_type_dhcpv6));
        arrayList.add(Integer.valueOf(c.d.mp_wl_ipv6_assigned_type_slaac_rdnss));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel X1() {
        return (InternetProfileSettingViewModel) this.f31467o.getValue();
    }

    private final void Z1() {
        InternetConnectionTypeFragment a10 = InternetConnectionTypeFragment.E3.a(c.d.mp_wl_internet_connection_type, X1().V(), this.f31478z);
        a10.B3(new i1(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetConnectionTypeFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void a2(InternetIPv6SettingFragment internetIPv6SettingFragment, String str) {
        f0.p(internetIPv6SettingFragment, "this$0");
        f0.p(str, "connectType");
        internetIPv6SettingFragment.f31478z = str;
        internetIPv6SettingFragment.t2(str);
        internetIPv6SettingFragment.X1().c1(internetIPv6SettingFragment.S1(), internetIPv6SettingFragment.R1());
    }

    private final void b2() {
        InternetDnsAddressFragment a10 = InternetDnsAddressFragment.M4.a(false, this.f31476x, this.f31472t, this.f31473u, X1().H0());
        a10.c4(new b1(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetPPPoEAdvanceFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void c2(InternetIPv6SettingFragment internetIPv6SettingFragment, boolean z10, String str, String str2) {
        f0.p(internetIPv6SettingFragment, "this$0");
        internetIPv6SettingFragment.f31476x = z10;
        int i10 = z10 ? c.d.mp_wl_auto : c.d.mp_wl_manual;
        if (str == null) {
            str = "";
        }
        internetIPv6SettingFragment.f31472t = str;
        if (str2 == null) {
            str2 = "";
        }
        internetIPv6SettingFragment.f31473u = str2;
        ((i) internetIPv6SettingFragment.N0()).f33931j.setContentText(i10);
        internetIPv6SettingFragment.X1().c1(internetIPv6SettingFragment.S1(), internetIPv6SettingFragment.R1());
    }

    private final void d2(int i10, int i11, ArrayList<Integer> arrayList) {
        InternetIPv6InfoSelectFragment a10 = InternetIPv6InfoSelectFragment.E3.a(i10, arrayList, Integer.valueOf(i11));
        a10.C3(new a1(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetIPv6InfoSelectFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void e2(InternetIPv6SettingFragment internetIPv6SettingFragment, int i10) {
        f0.p(internetIPv6SettingFragment, "this$0");
        internetIPv6SettingFragment.f2(i10);
    }

    private final void f2(int i10) {
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        String str;
        String str2;
        if (i10 == c.d.mp_wl_stateful) {
            str2 = "stateful";
        } else if (i10 == c.d.mp_wl_stateless) {
            str2 = "stateless";
        } else if (i10 == c.d.mp_wl_non_address) {
            str2 = "non_address";
        } else if (i10 == c.d.mp_wl_auto) {
            str2 = "auto";
        } else {
            if (i10 == c.d.mp_wl_ipv6_assigned_type_nd_proxy) {
                str = "nd_proxy";
            } else if (i10 == c.d.mp_wl_ipv6_assigned_type_slaac_stateless_dhcp) {
                str = "slaac";
            } else if (i10 == c.d.mp_wl_ipv6_assigned_type_dhcpv6) {
                str = "dhcpv6";
            } else {
                if (i10 == c.d.mp_wl_ipv6_assigned_type_slaac_rdnss) {
                    str = "rdnss";
                }
                t tVar = this.f31469q;
                if (!(tVar == null || (tPTwoLineItemView3 = tVar.f33991c) == null)) {
                    tPTwoLineItemView3.setContentText(r7.a.c(this.A));
                }
                u uVar = this.f31470r;
                if (!(uVar == null || (tPTwoLineItemView2 = uVar.f33998g) == null)) {
                    tPTwoLineItemView2.setContentText(r7.a.c(this.A));
                }
                i iVar = this.f31468p;
                if (!(iVar == null || (tPTwoLineItemView = iVar.f33929h) == null)) {
                    tPTwoLineItemView.setContentText(r7.a.a(this.B));
                }
                X1().c1(S1(), R1());
            }
            this.B = str;
            t tVar2 = this.f31469q;
            tPTwoLineItemView3.setContentText(r7.a.c(this.A));
            u uVar2 = this.f31470r;
            tPTwoLineItemView2.setContentText(r7.a.c(this.A));
            i iVar2 = this.f31468p;
            tPTwoLineItemView.setContentText(r7.a.a(this.B));
            X1().c1(S1(), R1());
        }
        this.A = str2;
        t tVar22 = this.f31469q;
        tPTwoLineItemView3.setContentText(r7.a.c(this.A));
        u uVar22 = this.f31470r;
        tPTwoLineItemView2.setContentText(r7.a.c(this.A));
        i iVar22 = this.f31468p;
        tPTwoLineItemView.setContentText(r7.a.a(this.B));
        X1().c1(S1(), R1());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        r0 = r0.f33990b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void g2(boolean r4) {
        /*
            r3 = this;
            o7.t r0 = r3.f31469q
            if (r0 == 0) goto L_0x0010
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33990b
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$a r1 = new com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$a
            r1.<init>(r3)
            r0.setActionCheckedChangeListener(r1)
        L_0x0010:
            o7.t r0 = r3.f31469q
            r1 = 0
            if (r0 == 0) goto L_0x001e
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33990b
            if (r0 == 0) goto L_0x001e
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            if (r0 != 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            r2 = r4 ^ 1
            r0.setEnabled(r2)
        L_0x0027:
            o7.t r0 = r3.f31469q
            if (r0 == 0) goto L_0x0037
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33991c
            if (r0 == 0) goto L_0x0037
            com.tplink.apps.feature.internet.wan.view.g1 r2 = new com.tplink.apps.feature.internet.wan.view.g1
            r2.<init>(r3)
            r0.setOnClickListener(r2)
        L_0x0037:
            o7.t r0 = r3.f31469q
            if (r0 == 0) goto L_0x003d
            com.tplink.design.list.TPTwoLineItemView r1 = r0.f33991c
        L_0x003d:
            if (r1 != 0) goto L_0x0040
            goto L_0x0045
        L_0x0040:
            r4 = r4 ^ 1
            r1.setEnabled(r4)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.g2(boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void h2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initDynamicIPView$lambda$6", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.d2(c.d.mp_wl_get_ipv6_address, internetIPv6SettingFragment.T1(internetIPv6SettingFragment.A), internetIPv6SettingFragment.V1());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        r0 = r0.f33996e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void i2(boolean r4) {
        /*
            r3 = this;
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x0010
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33996e
            if (r0 == 0) goto L_0x0010
            com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$b r1 = new com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$b
            r1.<init>(r3)
            r0.setActionCheckedChangeListener(r1)
        L_0x0010:
            o7.u r0 = r3.f31470r
            r1 = 0
            if (r0 == 0) goto L_0x001e
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33996e
            if (r0 == 0) goto L_0x001e
            com.tplink.design.switchmaterial.TPSwitch r0 = r0.getActionSwitch()
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            if (r0 != 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            r2 = r4 ^ 1
            r0.setEnabled(r2)
        L_0x0027:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x0037
            com.tplink.design.text.TPTextField r0 = r0.f33995d
            if (r0 == 0) goto L_0x0037
            com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$c r2 = new com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$c
            r2.<init>(r3)
            r0.addTextChangedListener(r2)
        L_0x0037:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x003e
            com.tplink.design.text.TPTextField r0 = r0.f33995d
            goto L_0x003f
        L_0x003e:
            r0 = r1
        L_0x003f:
            if (r0 != 0) goto L_0x0042
            goto L_0x0047
        L_0x0042:
            r2 = r4 ^ 1
            r0.setEnabled(r2)
        L_0x0047:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x0057
            com.tplink.design.text.TPTextField r0 = r0.f33994c
            if (r0 == 0) goto L_0x0057
            com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$d r2 = new com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$d
            r2.<init>(r3)
            r0.addTextChangedListener(r2)
        L_0x0057:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x005e
            com.tplink.design.text.TPTextField r0 = r0.f33994c
            goto L_0x005f
        L_0x005e:
            r0 = r1
        L_0x005f:
            if (r0 != 0) goto L_0x0062
            goto L_0x0067
        L_0x0062:
            r2 = r4 ^ 1
            r0.setEnabled(r2)
        L_0x0067:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x0077
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33998g
            if (r0 == 0) goto L_0x0077
            com.tplink.apps.feature.internet.wan.view.k1 r2 = new com.tplink.apps.feature.internet.wan.view.k1
            r2.<init>(r3)
            r0.setOnClickListener(r2)
        L_0x0077:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x007e
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f33998g
            goto L_0x007f
        L_0x007e:
            r0 = r1
        L_0x007f:
            if (r0 != 0) goto L_0x0082
            goto L_0x0087
        L_0x0082:
            r2 = r4 ^ 1
            r0.setEnabled(r2)
        L_0x0087:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x0097
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33997f
            if (r0 == 0) goto L_0x0097
            com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$e r2 = new com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment$e
            r2.<init>(r3)
            r0.setActionCheckedChangeListener(r2)
        L_0x0097:
            o7.u r0 = r3.f31470r
            if (r0 == 0) goto L_0x00a3
            com.tplink.design.list.TPSingleLineItemView r0 = r0.f33997f
            if (r0 == 0) goto L_0x00a3
            com.tplink.design.switchmaterial.TPSwitch r1 = r0.getActionSwitch()
        L_0x00a3:
            if (r1 != 0) goto L_0x00a6
            goto L_0x00ab
        L_0x00a6:
            r4 = r4 ^ 1
            r1.setEnabled(r4)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.i2(boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void j2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initPPPoEView$lambda$7", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.d2(c.d.mp_wl_get_ipv6_address, internetIPv6SettingFragment.T1(internetIPv6SettingFragment.A), internetIPv6SettingFragment.V1());
        }
    }

    private final void k2() {
        Button button;
        TPSingleLineItemView tPSingleLineItemView;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPSingleLineItemView tPSingleLineItemView2;
        TPSingleLineItemView tPSingleLineItemView3;
        TPSwitch actionSwitch;
        TPTwoLineItemView tPTwoLineItemView5;
        TPTwoLineItemView tPTwoLineItemView6;
        TPTwoLineItemView tPTwoLineItemView7;
        boolean H0 = X1().H0();
        i iVar = this.f31468p;
        if (!(iVar == null || (tPTwoLineItemView7 = iVar.f33925d) == null)) {
            tPTwoLineItemView7.setOnClickListener(new z0(this));
        }
        i iVar2 = this.f31468p;
        TPConstraintCardView tPConstraintCardView = null;
        TPTwoLineItemView tPTwoLineItemView8 = iVar2 != null ? iVar2.f33925d : null;
        if (tPTwoLineItemView8 != null) {
            tPTwoLineItemView8.setEnabled(!H0);
        }
        i iVar3 = this.f31468p;
        if (!(iVar3 == null || (tPTwoLineItemView6 = iVar3.f33931j) == null)) {
            tPTwoLineItemView6.setOnClickListener(new c1(this));
        }
        i iVar4 = this.f31468p;
        if (!(iVar4 == null || (tPTwoLineItemView5 = iVar4.f33929h) == null)) {
            tPTwoLineItemView5.setOnClickListener(new d1(this));
        }
        i iVar5 = this.f31468p;
        TPTwoLineItemView tPTwoLineItemView9 = iVar5 != null ? iVar5.f33929h : null;
        if (tPTwoLineItemView9 != null) {
            tPTwoLineItemView9.setEnabled(!H0);
        }
        i iVar6 = this.f31468p;
        if (!(iVar6 == null || (tPSingleLineItemView3 = iVar6.f33927f) == null || (actionSwitch = tPSingleLineItemView3.getActionSwitch()) == null)) {
            actionSwitch.setOnUserCheckedChangeListener(new f(this));
        }
        i iVar7 = this.f31468p;
        TPSwitch actionSwitch2 = (iVar7 == null || (tPSingleLineItemView2 = iVar7.f33927f) == null) ? null : tPSingleLineItemView2.getActionSwitch();
        if (actionSwitch2 != null) {
            actionSwitch2.setEnabled(!H0);
        }
        g2(H0);
        i2(H0);
        i iVar8 = this.f31468p;
        if (!(iVar8 == null || (tPTwoLineItemView4 = iVar8.f33931j) == null)) {
            tPTwoLineItemView4.setContentText(this.f31476x ? c.d.mp_wl_auto : c.d.mp_wl_manual);
        }
        t tVar = this.f31469q;
        if (!(tVar == null || (tPTwoLineItemView3 = tVar.f33991c) == null)) {
            tPTwoLineItemView3.setContentText(r7.a.c(this.A));
        }
        u uVar = this.f31470r;
        if (!(uVar == null || (tPTwoLineItemView2 = uVar.f33998g) == null)) {
            tPTwoLineItemView2.setContentText(r7.a.c(this.A));
        }
        i iVar9 = this.f31468p;
        if (!(iVar9 == null || (tPTwoLineItemView = iVar9.f33929h) == null)) {
            tPTwoLineItemView.setContentText(r7.a.a(this.B));
        }
        i iVar10 = this.f31468p;
        if (iVar10 != null) {
            tPConstraintCardView = iVar10.f33933l;
        }
        if (tPConstraintCardView != null) {
            int i10 = 0;
            if (!(X1().O0() || X1().C0())) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
        }
        i iVar11 = this.f31468p;
        if (!(iVar11 == null || (tPSingleLineItemView = iVar11.f33934m) == null)) {
            tPSingleLineItemView.setOnClickListener(new e1(this));
        }
        i iVar12 = this.f31468p;
        if (!(iVar12 == null || (button = iVar12.f33932k) == null)) {
            button.setOnClickListener(new f1(this));
        }
        x2(X1().e0());
        X1().c1(S1(), R1());
    }

    /* access modifiers changed from: private */
    public static final void l2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.Z1();
        }
    }

    /* access modifiers changed from: private */
    public static final void m2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.b2();
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.d2(c.d.mp_wl_ipv6_assigned_type, internetIPv6SettingFragment.U1(internetIPv6SettingFragment.B), internetIPv6SettingFragment.W1());
        }
    }

    /* access modifiers changed from: private */
    public static final void o2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            InternetProfileAdvancedFragment.a aVar = InternetProfileAdvancedFragment.f31491w3;
            VlanInfo P = internetIPv6SettingFragment.X1().P();
            MacClone macClone = null;
            VlanInfo copy$default = P != null ? VlanInfo.copy$default(P, (Boolean) null, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, 31, (Object) null) : null;
            MacClone N = internetIPv6SettingFragment.X1().N();
            if (N != null) {
                macClone = MacClone.copy$default(N, (Boolean) null, (String) null, (String) null, 7, (Object) null);
            }
            InternetProfileAdvancedFragment a10 = aVar.a(copy$default, macClone);
            FragmentManager parentFragmentManager = internetIPv6SettingFragment.getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            a10.show(parentFragmentManager, InternetProfileAdvancedFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public static final void p2(InternetIPv6SettingFragment internetIPv6SettingFragment, View view) {
        if (D == null) {
            D = new sb.c();
        }
        if (!D.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv6SettingFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(internetIPv6SettingFragment, "this$0");
            internetIPv6SettingFragment.u2(internetIPv6SettingFragment.X1().g0());
        }
    }

    private final void q2() {
        t tVar = this.f31469q;
        TPConstraintCardView tPConstraintCardView = null;
        TPConstraintCardView b10 = tVar != null ? tVar.getRoot() : null;
        if (b10 != null) {
            b10.setVisibility(8);
        }
        u uVar = this.f31470r;
        ConstraintLayout b11 = uVar != null ? uVar.getRoot() : null;
        if (b11 != null) {
            b11.setVisibility(8);
        }
        i iVar = this.f31468p;
        TPConstraintCardView tPConstraintCardView2 = iVar != null ? iVar.f33930i : null;
        if (tPConstraintCardView2 != null) {
            tPConstraintCardView2.setVisibility(8);
        }
        i iVar2 = this.f31468p;
        if (iVar2 != null) {
            tPConstraintCardView = iVar2.f33928g;
        }
        if (tPConstraintCardView != null) {
            tPConstraintCardView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public final void r2(int i10) {
        int i11;
        TPTextField tPTextField = null;
        if (i10 == 12) {
            u uVar = this.f31470r;
            if (uVar != null) {
                tPTextField = uVar.f33995d;
            }
            if (tPTextField != null) {
                i11 = c.d.mp_wl_pppoe_username_invalid;
            } else {
                return;
            }
        } else if (i10 == 13) {
            u uVar2 = this.f31470r;
            if (uVar2 != null) {
                tPTextField = uVar2.f33994c;
            }
            if (tPTextField != null) {
                i11 = c.d.mp_wl_pppoe_password_invalid;
            } else {
                return;
            }
        } else {
            return;
        }
        tPTextField.setError((CharSequence) getString(i11));
    }

    /* access modifiers changed from: private */
    public final void t2(String str) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        i iVar;
        q2();
        if (str != null) {
            TPConstraintCardView tPConstraintCardView = null;
            switch (str.hashCode()) {
                case -1380801655:
                    if (str.equals("bridge") && (iVar = this.f31468p) != null && (tPTwoLineItemView = iVar.f33925d) != null) {
                        i10 = c.d.mp_wl_bridge;
                        break;
                    } else {
                        return;
                    }
                case -365495994:
                    if (str.equals("pppoev6")) {
                        u uVar = this.f31470r;
                        ConstraintLayout b10 = uVar != null ? uVar.getRoot() : null;
                        if (b10 != null) {
                            b10.setVisibility(0);
                        }
                        u uVar2 = this.f31470r;
                        f0.m(uVar2);
                        if (!f0.g("********", uVar2.f33994c.getText()) || this.f31475w != null) {
                            u uVar3 = this.f31470r;
                            f0.m(uVar3);
                            uVar3.f33994c.setInputType(129);
                            u uVar4 = this.f31470r;
                            f0.m(uVar4);
                            uVar4.f33994c.setPasswordVisibilityToggleEnabled(true);
                        } else {
                            u uVar5 = this.f31470r;
                            f0.m(uVar5);
                            uVar5.f33994c.setInputType(145);
                            u uVar6 = this.f31470r;
                            f0.m(uVar6);
                            uVar6.f33994c.setPasswordVisibilityToggleEnabled(false);
                        }
                        u uVar7 = this.f31470r;
                        f0.m(uVar7);
                        uVar7.f33996e.setActionChecked(X1().v0());
                        i iVar2 = this.f31468p;
                        TPConstraintCardView tPConstraintCardView2 = iVar2 != null ? iVar2.f33930i : null;
                        if (tPConstraintCardView2 != null) {
                            tPConstraintCardView2.setVisibility(0);
                        }
                        i iVar3 = this.f31468p;
                        if (iVar3 != null) {
                            tPConstraintCardView = iVar3.f33928g;
                        }
                        if (tPConstraintCardView != null) {
                            tPConstraintCardView.setVisibility(0);
                        }
                        i iVar4 = this.f31468p;
                        if (iVar4 != null && (tPTwoLineItemView = iVar4.f33925d) != null) {
                            i10 = c.d.mp_wl_pppoe;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                    break;
                case 1723683:
                    if (str.equals("6to4")) {
                        i iVar5 = this.f31468p;
                        TPConstraintCardView tPConstraintCardView3 = iVar5 != null ? iVar5.f33930i : null;
                        if (tPConstraintCardView3 != null) {
                            tPConstraintCardView3.setVisibility(0);
                        }
                        i iVar6 = this.f31468p;
                        if (iVar6 != null) {
                            tPConstraintCardView = iVar6.f33928g;
                        }
                        if (tPConstraintCardView != null) {
                            tPConstraintCardView.setVisibility(0);
                        }
                        i iVar7 = this.f31468p;
                        if (iVar7 != null && (tPTwoLineItemView = iVar7.f33925d) != null) {
                            i10 = c.d.mp_wl_ipv6_to_ipv4;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                    break;
                case 581178855:
                    if (str.equals("dynamic_ipv6")) {
                        t tVar = this.f31469q;
                        TPConstraintCardView b11 = tVar != null ? tVar.getRoot() : null;
                        if (b11 != null) {
                            b11.setVisibility(0);
                        }
                        i iVar8 = this.f31468p;
                        TPConstraintCardView tPConstraintCardView4 = iVar8 != null ? iVar8.f33930i : null;
                        if (tPConstraintCardView4 != null) {
                            tPConstraintCardView4.setVisibility(0);
                        }
                        i iVar9 = this.f31468p;
                        if (iVar9 != null) {
                            tPConstraintCardView = iVar9.f33928g;
                        }
                        if (tPConstraintCardView != null) {
                            tPConstraintCardView.setVisibility(0);
                        }
                        i iVar10 = this.f31468p;
                        if (iVar10 != null && (tPTwoLineItemView = iVar10.f33925d) != null) {
                            i10 = c.d.mp_wl_dynamic_ip;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                    break;
                default:
                    return;
            }
            tPTwoLineItemView.setContentText(i10);
        }
    }

    private final void u2(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new h1(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.d.mp_wl_delete_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void v2(InternetIPv6SettingFragment internetIPv6SettingFragment, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(internetIPv6SettingFragment, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        InternetProfileSettingViewModel X1 = internetIPv6SettingFragment.X1();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        X1.X0(str);
        internetIPv6SettingFragment.X1().U0(false);
    }

    /* access modifiers changed from: private */
    public static final void w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:87:0x012a, code lost:
        if (kotlin.jvm.internal.f0.g(r1, r4) == false) goto L_0x012e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x2(com.tplink.apps.data.internet.wan.model.IPv6Info r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x000e
            java.lang.Boolean r1 = r7.getEnable()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r2)
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            r2 = 1
            r3 = 8
            r4 = 0
            if (r1 != 0) goto L_0x006d
            o7.i r7 = r6.f31468p
            if (r7 == 0) goto L_0x0020
            com.tplink.design.list.TPSingleLineItemView r7 = r7.f33927f
            if (r7 == 0) goto L_0x0020
            r7.setActionChecked(r0)
        L_0x0020:
            o7.i r7 = r6.f31468p
            if (r7 == 0) goto L_0x0027
            com.tplink.design.card.TPConstraintCardView r7 = r7.f33924c
            goto L_0x0028
        L_0x0027:
            r7 = r4
        L_0x0028:
            if (r7 != 0) goto L_0x002b
            goto L_0x002e
        L_0x002b:
            r7.setVisibility(r3)
        L_0x002e:
            o7.i r7 = r6.f31468p
            if (r7 == 0) goto L_0x0035
            com.tplink.design.card.TPConstraintCardView r7 = r7.f33928g
            goto L_0x0036
        L_0x0035:
            r7 = r4
        L_0x0036:
            if (r7 != 0) goto L_0x0039
            goto L_0x003c
        L_0x0039:
            r7.setVisibility(r3)
        L_0x003c:
            o7.i r7 = r6.f31468p
            if (r7 == 0) goto L_0x0043
            com.tplink.design.card.TPConstraintCardView r7 = r7.f33930i
            goto L_0x0044
        L_0x0043:
            r7 = r4
        L_0x0044:
            if (r7 != 0) goto L_0x0047
            goto L_0x004a
        L_0x0047:
            r7.setVisibility(r3)
        L_0x004a:
            o7.t r7 = r6.f31469q
            if (r7 == 0) goto L_0x0053
            com.tplink.design.card.TPConstraintCardView r7 = r7.getRoot()
            goto L_0x0054
        L_0x0053:
            r7 = r4
        L_0x0054:
            if (r7 != 0) goto L_0x0057
            goto L_0x005a
        L_0x0057:
            r7.setVisibility(r3)
        L_0x005a:
            o7.u r7 = r6.f31470r
            if (r7 == 0) goto L_0x0063
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.getRoot()
            goto L_0x0064
        L_0x0063:
            r7 = r4
        L_0x0064:
            if (r7 != 0) goto L_0x0068
            goto L_0x00d8
        L_0x0068:
            r7.setVisibility(r3)
            goto L_0x00d8
        L_0x006d:
            o7.i r1 = r6.f31468p
            if (r1 == 0) goto L_0x0078
            com.tplink.design.list.TPSingleLineItemView r1 = r1.f33927f
            if (r1 == 0) goto L_0x0078
            r1.setActionChecked(r2)
        L_0x0078:
            o7.i r1 = r6.f31468p
            if (r1 == 0) goto L_0x007f
            com.tplink.design.card.TPConstraintCardView r1 = r1.f33924c
            goto L_0x0080
        L_0x007f:
            r1 = r4
        L_0x0080:
            if (r1 != 0) goto L_0x0083
            goto L_0x0086
        L_0x0083:
            r1.setVisibility(r0)
        L_0x0086:
            o7.i r1 = r6.f31468p
            if (r1 == 0) goto L_0x008d
            com.tplink.design.card.TPConstraintCardView r1 = r1.f33928g
            goto L_0x008e
        L_0x008d:
            r1 = r4
        L_0x008e:
            if (r1 != 0) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            r1.setVisibility(r0)
        L_0x0094:
            o7.i r1 = r6.f31468p
            if (r1 == 0) goto L_0x009b
            com.tplink.design.card.TPConstraintCardView r1 = r1.f33930i
            goto L_0x009c
        L_0x009b:
            r1 = r4
        L_0x009c:
            if (r1 != 0) goto L_0x009f
            goto L_0x00a2
        L_0x009f:
            r1.setVisibility(r0)
        L_0x00a2:
            com.tplink.apps.data.internet.wan.model.IPv6Wan r1 = r7.getWanInfo()
            if (r1 == 0) goto L_0x00ad
            java.lang.String r1 = r1.getWanConnectType()
            goto L_0x00ae
        L_0x00ad:
            r1 = r4
        L_0x00ae:
            if (r1 == 0) goto L_0x00d3
            com.tplink.apps.data.internet.wan.model.IPv6Wan r1 = r7.getWanInfo()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getWanConnectType()
            kotlin.jvm.internal.f0.m(r1)
            r6.f31478z = r1
            com.tplink.apps.data.internet.wan.model.IPv6Wan r1 = r7.getWanInfo()
            kotlin.jvm.internal.f0.m(r1)
            java.lang.String r1 = r1.getWanConnectType()
            kotlin.jvm.internal.f0.m(r1)
            r6.f31477y = r1
            r6.y2(r7)
        L_0x00d3:
            java.lang.String r7 = r6.f31478z
            r6.t2(r7)
        L_0x00d8:
            o7.i r7 = r6.f31468p
            kotlin.jvm.internal.f0.m(r7)
            android.widget.Button r7 = r7.f33932k
            java.lang.String r1 = "mBinding!!.mpDeleteProfileBtn"
            kotlin.jvm.internal.f0.o(r7, r1)
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r6.X1()
            boolean r1 = r1.H0()
            if (r1 != 0) goto L_0x012d
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r6.X1()
            boolean r1 = r1.o0()
            if (r1 != 0) goto L_0x012d
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r6.X1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r1.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x010b
            java.lang.String r1 = r1.getProfileId()
            goto L_0x010c
        L_0x010b:
            r1 = r4
        L_0x010c:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r5 = r6.X1()
            com.tplink.apps.data.internet.wan.model.e r5 = r5.f0()
            if (r5 == 0) goto L_0x0126
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r5 = r5.n()
            if (r5 == 0) goto L_0x0126
            com.tplink.apps.data.internet.wan.model.ProfileInfo r5 = r5.getProfileInfo()
            if (r5 == 0) goto L_0x0126
            java.lang.String r4 = r5.getProfileId()
        L_0x0126:
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r4)
            if (r1 != 0) goto L_0x012d
            goto L_0x012e
        L_0x012d:
            r2 = r0
        L_0x012e:
            if (r2 == 0) goto L_0x0131
            goto L_0x0132
        L_0x0131:
            r0 = r3
        L_0x0132:
            r7.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv6SettingFragment.x2(com.tplink.apps.data.internet.wan.model.IPv6Info):void");
    }

    private final void y2(IPv6Info iPv6Info) {
        String str;
        TPTwoLineItemView tPTwoLineItemView;
        TPTwoLineItemView tPTwoLineItemView2;
        TPTwoLineItemView tPTwoLineItemView3;
        TPTwoLineItemView tPTwoLineItemView4;
        TPSingleLineItemView tPSingleLineItemView;
        Boolean enablePrefixDelegation;
        TPSingleLineItemView tPSingleLineItemView2;
        Boolean enablePrefixDelegation2;
        String secondaryDNS;
        Boolean isEnableAutoDNS;
        String str2 = null;
        IPv6Wan wanInfo = iPv6Info != null ? iPv6Info.getWanInfo() : null;
        IPv6Lan lanInfo = iPv6Info != null ? iPv6Info.getLanInfo() : null;
        this.f31476x = (wanInfo == null || (isEnableAutoDNS = wanInfo.isEnableAutoDNS()) == null) ? true : isEnableAutoDNS.booleanValue();
        if ((wanInfo != null ? wanInfo.getAddressType() : null) != null) {
            String addressType = wanInfo.getAddressType();
            f0.m(addressType);
            this.A = addressType;
        }
        IPInfo ipInfo = wanInfo != null ? wanInfo.getIpInfo() : null;
        String str3 = "";
        if (ipInfo == null || (str = ipInfo.getPrimaryDNS()) == null) {
            str = str3;
        }
        this.f31472t = str;
        if (!(ipInfo == null || (secondaryDNS = ipInfo.getSecondaryDNS()) == null)) {
            str3 = secondaryDNS;
        }
        this.f31473u = str3;
        if (X1().P0()) {
            if ((lanInfo != null ? lanInfo.getAssignedType() : null) != null) {
                String assignedType = lanInfo.getAssignedType();
                f0.m(assignedType);
                this.B = assignedType;
            }
            t tVar = this.f31469q;
            boolean z10 = false;
            if (!(tVar == null || (tPSingleLineItemView2 = tVar.f33990b) == null)) {
                tPSingleLineItemView2.setActionChecked((wanInfo == null || (enablePrefixDelegation2 = wanInfo.getEnablePrefixDelegation()) == null) ? false : enablePrefixDelegation2.booleanValue());
            }
            u uVar = this.f31470r;
            if (!(uVar == null || (tPSingleLineItemView = uVar.f33997f) == null)) {
                if (!(wanInfo == null || (enablePrefixDelegation = wanInfo.getEnablePrefixDelegation()) == null)) {
                    z10 = enablePrefixDelegation.booleanValue();
                }
                tPSingleLineItemView.setActionChecked(z10);
            }
        }
        i iVar = this.f31468p;
        if (!(iVar == null || (tPTwoLineItemView4 = iVar.f33931j) == null)) {
            tPTwoLineItemView4.setContentText(this.f31476x ? c.d.mp_wl_auto : c.d.mp_wl_manual);
        }
        t tVar2 = this.f31469q;
        if (!(tVar2 == null || (tPTwoLineItemView3 = tVar2.f33991c) == null)) {
            tPTwoLineItemView3.setContentText(r7.a.c(this.A));
        }
        u uVar2 = this.f31470r;
        if (!(uVar2 == null || (tPTwoLineItemView2 = uVar2.f33998g) == null)) {
            tPTwoLineItemView2.setContentText(r7.a.c(this.A));
        }
        i iVar2 = this.f31468p;
        if (!(iVar2 == null || (tPTwoLineItemView = iVar2.f33929h) == null)) {
            tPTwoLineItemView.setContentText(r7.a.a(this.B));
        }
        if (wanInfo != null) {
            str2 = wanInfo.getWanConnectType();
        }
        if (f0.g(str2, "pppoev6")) {
            z2(wanInfo);
        }
    }

    private final void z2(IPv6Wan iPv6Wan) {
        TPSingleLineItemView tPSingleLineItemView;
        TPSingleLineItemView tPSingleLineItemView2;
        if (f0.g(this.f31478z, "pppoev6")) {
            u uVar = this.f31470r;
            if (!(uVar == null || (tPSingleLineItemView2 = uVar.f33996e) == null)) {
                Boolean isEnableShareIPv4UserInfo = iPv6Wan.isEnableShareIPv4UserInfo();
                tPSingleLineItemView2.setActionChecked(isEnableShareIPv4UserInfo != null ? isEnableShareIPv4UserInfo.booleanValue() : true);
            }
        } else {
            u uVar2 = this.f31470r;
            if (!(uVar2 == null || (tPSingleLineItemView = uVar2.f33996e) == null)) {
                tPSingleLineItemView.setActionChecked(true);
            }
        }
        UserInfo userInfo = iPv6Wan.getUserInfo();
        String str = null;
        this.f31474v = userInfo != null ? userInfo.getUsername() : null;
        if (userInfo != null) {
            str = userInfo.getPassword();
        }
        this.f31475w = str;
        if (TextUtils.isEmpty(this.f31474v) || this.f31475w != null) {
            u uVar3 = this.f31470r;
            f0.m(uVar3);
            uVar3.f33994c.setInputType(129);
            u uVar4 = this.f31470r;
            f0.m(uVar4);
            uVar4.f33994c.setPasswordVisibilityToggleEnabled(true);
        } else {
            u uVar5 = this.f31470r;
            f0.m(uVar5);
            uVar5.f33994c.setInputType(145);
            u uVar6 = this.f31470r;
            f0.m(uVar6);
            uVar6.f33994c.setPasswordVisibilityToggleEnabled(false);
            str = "********";
        }
        u uVar7 = this.f31470r;
        f0.m(uVar7);
        uVar7.f33995d.setText(this.f31474v);
        u uVar8 = this.f31470r;
        f0.m(uVar8);
        uVar8.f33994c.setText(str);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: N1 */
    public i q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i d10 = i.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
        this.f31468p = d10;
        u uVar = null;
        this.f31469q = d10 != null ? d10.f33923b : null;
        if (d10 != null) {
            uVar = d10.f33935n;
        }
        this.f31470r = uVar;
        k2();
        return this.f31468p;
    }

    @NotNull
    public final IPv6Info R1() {
        IPv6Info iPv6Info = new IPv6Info((Boolean) null, (IPv6Wan) null, (IPv6Lan) null, 7, (kotlin.jvm.internal.u) null);
        if (!this.f31471s) {
            iPv6Info.setEnable(Boolean.FALSE);
            return iPv6Info;
        }
        iPv6Info.setEnable(Boolean.TRUE);
        IPv6Wan iPv6Wan = new IPv6Wan((String) null, (IPInfo) null, (String) null, (Boolean) null, (Boolean) null, (UserInfo) null, (Boolean) null, (ServiceInfo) null, 255, (kotlin.jvm.internal.u) null);
        IPInfo iPInfo = new IPInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (kotlin.jvm.internal.u) null);
        UserInfo userInfo = new UserInfo((String) null, (String) null, (String) null, 7, (kotlin.jvm.internal.u) null);
        IPv6Lan iPv6Lan = new IPv6Lan((String) null, (String) null, (String) null, 7, (kotlin.jvm.internal.u) null);
        iPv6Wan.setWanConnectType(this.f31478z);
        String str = this.f31478z;
        switch (str.hashCode()) {
            case -1380801655:
                str.equals("bridge");
                break;
            case -365495994:
                if (str.equals("pppoev6")) {
                    Q1(iPv6Wan, iPv6Lan, iPInfo, userInfo);
                    break;
                }
                break;
            case 1723683:
                if (str.equals("6to4")) {
                    P1(iPv6Wan, iPv6Lan, iPInfo);
                    break;
                }
                break;
            case 581178855:
                if (str.equals("dynamic_ipv6")) {
                    O1(iPv6Wan, iPv6Lan, iPInfo);
                    break;
                }
                break;
        }
        iPv6Info.setWanInfo(iPv6Wan);
        if (X1().P0()) {
            iPv6Info.setLanInfo(iPv6Lan);
        }
        return iPv6Info;
    }

    @NotNull
    public final z Y1() {
        z zVar = this.C;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        k2();
        X1().X().j(getViewLifecycleOwner(), new j1(new InternetIPv6SettingFragment$subscribeViewModel$1(this)));
    }

    public final void s2(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.C = zVar;
    }
}
