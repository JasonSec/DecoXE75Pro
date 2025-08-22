package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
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
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o7.v;
import o7.w;
import o7.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\t¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u001a\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0002J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002J\u0018\u0010+\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0003H\u0002J\b\u0010,\u001a\u00020\u0005H\u0002J\u0018\u0010/\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H\u0002J\b\u00100\u001a\u00020\u0010H\u0002J\u0010\u00101\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u00102\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u00103\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u001a\u00104\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u00105\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u00020$H\u0002J\u0018\u00109\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u00108\u001a\u00020&H\u0002J\b\u0010:\u001a\u00020&H\u0002J\b\u0010;\u001a\u00020&H\u0002J\u0019\u0010=\u001a\u0004\u0018\u00010!2\u0006\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b=\u0010>J\n\u0010?\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010B\u001a\u00020\u00052\u0006\u0010A\u001a\u00020@H\u0002J&\u0010I\u001a\u0004\u0018\u00010\u00022\u0006\u0010D\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010H\u001a\u0004\u0018\u00010GH\u0014J\u0012\u0010J\u001a\u00020\u00052\b\u0010H\u001a\u0004\u0018\u00010GH\u0014R\u001b\u0010P\u001a\u00020K8BX\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u0018\u0010o\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010nR\u0016\u0010w\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010iR\u0018\u0010y\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010nR\u0018\u0010{\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0018\u0010}\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010nR\u0018\u0010\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010nR\u0018\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0017\u0010)\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0017\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010iR\u0018\u0010\u0001\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010iR\u0018\u0010\u0001\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010iR\u001b\u0010\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X.¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/h;", "", "z2", "Lkotlin/d1;", "v2", "isReadOnly", "q2", "u2", "m2", "r2", "Lo7/v;", "viewBinding", "o2", "l2", "Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "iPv4WanBean", "M2", "O2", "", "type", "F2", "isLast", "N2", "A2", "L2", "R2", "Q2", "P2", "K2", "secondaryInetConnType", "I2", "", "inputInvalid", "C2", "Lcom/tplink/design/text/TPTextField;", "tpTextField", "Landroid/text/SpannableString;", "spannableString", "X1", "inetConnType", "isFirstConnectType", "f2", "j2", "isDynamic", "isAutoDns", "h2", "W1", "S1", "V1", "U1", "T1", "R1", "textField", "D2", "clickText", "B2", "d2", "b2", "s", "P1", "(Ljava/lang/String;)Ljava/lang/Integer;", "Z1", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "profile", "G2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Q1", "l1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "o", "Lkotlin/p;", "Y1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "p", "Lo7/h;", "mBinding", "Lo7/s;", "q", "Lo7/s;", "mDynamicIPBinding", "Lo7/x;", "r", "Lo7/x;", "mStaticIPBinding", "Lo7/w;", "Lo7/w;", "mPPPoEBinding", "t", "Lo7/v;", "mL2tpBinding", "u", "mPPtPBinding", "Lo7/r;", "v", "Lo7/r;", "mDSLiteBinding", "w", "Z", "mDynamicAutoDNS", "x", "mPPPoEAutoDNS", "y", "Ljava/lang/String;", "mDynamicInetPDns", "z", "mDynamicInetSDns", "A", "mPPPoEInetPDns", "B", "mPPPoEInetSDns", "C", "advancedEnable", "D", "cacheUsername", "E", "cachePassword", "F", "cacheVpnUsername", "G", "cacheVpnPassword", "H", "serviceName", "I", "serverName", "J", "cacheType", "K", "L", "M", "mIgnorePing", "P", "supportIgnorePing", "Q", "supportMtuSize", "S", "Ljava/lang/Integer;", "mtuSize", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "W", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "a2", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "E2", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "a", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class InternetIPv4SettingFragment extends Hilt_InternetIPv4SettingFragment<o7.h> {
    private static sb.c X;
    @Nullable
    private String A;
    @Nullable
    private String B;
    private boolean C;
    @Nullable
    private String D;
    @Nullable
    private String E;
    @Nullable
    private String F;
    @Nullable
    private String G;
    @NotNull
    private String H = "";
    @NotNull
    private String I = "";
    @Nullable
    private String J;
    @NotNull
    private String K = "dynamic_ip";
    @NotNull
    private String L = "dynamic_ip";
    /* access modifiers changed from: private */
    public boolean M = true;
    private boolean P;
    private boolean Q;
    @Nullable
    private Integer S;
    @Inject
    public z W;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final kotlin.p f31422o = r.a(new InternetIPv4SettingFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public o7.h f31423p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private o7.s f31424q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public x f31425r;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    public w f31426s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private v f31427t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private v f31428u;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    public o7.r f31429v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f31430w = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f31431x = true;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private String f31432y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private String f31433z;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/TextWatcher;", "", "charSequence", "", "i", "i1", "i2", "Lkotlin/d1;", "beforeTextChanged", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
    private static class a implements TextWatcher {
        public void afterTextChanged(@Nullable Editable editable) {
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "charSequence");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31434a;

        b(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31434a = internetIPv4SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            o7.r I1 = this.f31434a.f31429v;
            f0.m(I1);
            int i10 = 0;
            I1.f33985f.setVisibility(z10 ? 0 : 8);
            o7.r I12 = this.f31434a.f31429v;
            f0.m(I12);
            TPConstraintCardView tPConstraintCardView = I12.f33981b;
            if (z10) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
            this.f31434a.Y1().b1(this.f31434a.z2(), this.f31434a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$c", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31435a;

        c(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31435a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            o7.r I1 = this.f31435a.f31429v;
            f0.m(I1);
            I1.f33982c.setError((CharSequence) null);
            this.f31435a.Y1().b1(this.f31435a.z2(), this.f31435a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$d", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class d extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31436a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31437b;

        d(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31436a = vVar;
            this.f31437b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(String.valueOf(editable)) > 255) {
                tPTextField = this.f31436a.f34010l;
                str = this.f31437b.getString(c.d.mp_wl_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = this.f31436a.f34010l;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            this.f31437b.Y1().b1(this.f31437b.z2(), this.f31437b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$e", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31438a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31439b;

        e(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31438a = vVar;
            this.f31439b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(String.valueOf(editable)) > 255) {
                tPTextField = this.f31438a.f34004f;
                str = this.f31439b.getString(c.d.mp_wl_invalid_params_exceed_limit, 255);
            } else {
                tPTextField = this.f31438a.f34004f;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            this.f31439b.Y1().b1(this.f31439b.z2(), this.f31439b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$f", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class f extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31440a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31441b;

        f(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31440a = vVar;
            this.f31441b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31440a.f34011m.setError((CharSequence) null);
            this.f31441b.Y1().b1(this.f31441b.z2(), this.f31441b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$g", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class g extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31442a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31443b;

        g(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31442a = vVar;
            this.f31443b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31442a.f34003e.setError((CharSequence) null);
            this.f31443b.Y1().b1(this.f31443b.z2(), this.f31443b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$h", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class h extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31444a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31445b;

        h(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31444a = vVar;
            this.f31445b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31444a.f34009k.setError((CharSequence) null);
            this.f31445b.Y1().b1(this.f31445b.z2(), this.f31445b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$i", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class i extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31446a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31447b;

        i(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31446a = vVar;
            this.f31447b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31446a.f34001c.setError((CharSequence) null);
            this.f31447b.Y1().b1(this.f31447b.z2(), this.f31447b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$j", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class j extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31448a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31449b;

        j(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31448a = vVar;
            this.f31449b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31448a.f34002d.setError((CharSequence) null);
            if (f0.g(this.f31448a.f34005g.getError(), this.f31449b.getString(c.d.mp_wl_ipv4_pri_dns_conflict_with_sec_dns))) {
                this.f31448a.f34005g.setError((CharSequence) null);
            }
            this.f31449b.Y1().b1(this.f31449b.z2(), this.f31449b.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$k", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class k extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f31450a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31451b;

        k(v vVar, InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31450a = vVar;
            this.f31451b = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            this.f31450a.f34005g.setError((CharSequence) null);
            this.f31451b.Y1().b1(this.f31451b.z2(), this.f31451b.W1());
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$l", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class l implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31452a;

        l(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31452a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@NotNull Editable editable) {
            f0.p(editable, "s");
            o7.h H1 = this.f31452a.f31423p;
            f0.m(H1);
            H1.f33917n.setError((CharSequence) null);
            this.f31452a.Y1().b1(this.f31452a.z2(), this.f31452a.W1());
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            f0.p(charSequence, "s");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$m", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class m extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31453a;

        m(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31453a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(String.valueOf(editable)) > 255) {
                w J1 = this.f31453a.f31426s;
                f0.m(J1);
                tPTextField = J1.f34020i;
                str = this.f31453a.getString(c.d.mp_wl_invalid_params_exceed_limit, 255);
            } else {
                w J12 = this.f31453a.f31426s;
                f0.m(J12);
                tPTextField = J12.f34020i;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            this.f31453a.Y1().b1(this.f31453a.z2(), this.f31453a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$n", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class n extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31454a;

        n(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31454a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            TPTextField tPTextField;
            String str;
            if (xd.b.d(String.valueOf(editable)) > 255) {
                w J1 = this.f31454a.f31426s;
                f0.m(J1);
                tPTextField = J1.f34019h;
                str = this.f31454a.getString(c.d.mp_wl_invalid_params_exceed_limit, 255);
            } else {
                w J12 = this.f31454a.f31426s;
                f0.m(J12);
                tPTextField = J12.f34019h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            this.f31454a.Y1().b1(this.f31454a.z2(), this.f31454a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$o", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class o extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31455a;

        o(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31455a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            x K1 = this.f31455a.f31425r;
            f0.m(K1);
            K1.f34024d.setError((CharSequence) null);
            this.f31455a.Y1().b1(this.f31455a.z2(), this.f31455a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$p", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class p extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31456a;

        p(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31456a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            x K1 = this.f31456a.f31425r;
            f0.m(K1);
            K1.f34022b.setError((CharSequence) null);
            this.f31456a.Y1().b1(this.f31456a.z2(), this.f31456a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$q", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class q extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31457a;

        q(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31457a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            x K1 = this.f31457a.f31425r;
            f0.m(K1);
            K1.f34026f.setError((CharSequence) null);
            this.f31457a.Y1().b1(this.f31457a.z2(), this.f31457a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$r", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class r extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31458a;

        r(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31458a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            x K1 = this.f31458a.f31425r;
            f0.m(K1);
            K1.f34023c.setError((CharSequence) null);
            x K12 = this.f31458a.f31425r;
            f0.m(K12);
            if (f0.g(K12.f34025e.getError(), this.f31458a.getString(c.d.mp_wl_ipv4_pri_dns_conflict_with_sec_dns))) {
                x K13 = this.f31458a.f31425r;
                f0.m(K13);
                K13.f34025e.setError((CharSequence) null);
            }
            this.f31458a.Y1().b1(this.f31458a.z2(), this.f31458a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$s", "Lcom/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$a;", "Landroid/text/Editable;", "editable", "Lkotlin/d1;", "afterTextChanged", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class s extends a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31459a;

        s(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31459a = internetIPv4SettingFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            x K1 = this.f31459a.f31425r;
            f0.m(K1);
            K1.f34025e.setError((CharSequence) null);
            this.f31459a.Y1().b1(this.f31459a.z2(), this.f31459a.W1());
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment$t", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class t implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetIPv4SettingFragment f31460a;

        t(InternetIPv4SettingFragment internetIPv4SettingFragment) {
            this.f31460a = internetIPv4SettingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            this.f31460a.M = z10;
            this.f31460a.Y1().b1(this.f31460a.z2(), this.f31460a.W1());
        }
    }

    private final void A2() {
        o7.s sVar = this.f31424q;
        f0.m(sVar);
        sVar.getRoot().setVisibility(8);
        x xVar = this.f31425r;
        f0.m(xVar);
        xVar.getRoot().setVisibility(8);
        w wVar = this.f31426s;
        f0.m(wVar);
        wVar.getRoot().setVisibility(8);
        v vVar = this.f31427t;
        f0.m(vVar);
        vVar.getRoot().setVisibility(8);
        v vVar2 = this.f31428u;
        f0.m(vVar2);
        vVar2.getRoot().setVisibility(8);
        o7.r rVar = this.f31429v;
        f0.m(rVar);
        rVar.getRoot().setVisibility(8);
    }

    private final void B2(TPTextField tPTextField, SpannableString spannableString) {
        TextView textView = (TextView) tPTextField.findViewById(b.h.textinput_error);
        if (textView != null) {
            tPTextField.setError((CharSequence) spannableString);
            textView.setClickable(true);
            textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x03d4, code lost:
        r5.setError((java.lang.CharSequence) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003a, code lost:
        r0 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_pri_dns_conflict_with_sec_dns;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0099, code lost:
        kotlin.jvm.internal.f0.o(r5, r0);
        X1(r5, b2());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x014b, code lost:
        kotlin.jvm.internal.f0.o(r5, r0);
        B2(r5, d2());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0357, code lost:
        r0 = getString(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C2(int r5) {
        /*
            r4 = this;
            java.lang.String r0 = "pptp"
            java.lang.String r1 = "l2tp"
            r2 = 0
            r3 = 1
            switch(r5) {
                case 3: goto L_0x03bd;
                case 4: goto L_0x03a5;
                case 5: goto L_0x038d;
                case 6: goto L_0x0375;
                case 7: goto L_0x035d;
                case 8: goto L_0x034e;
                case 9: goto L_0x0344;
                case 10: goto L_0x0009;
                case 11: goto L_0x0009;
                case 12: goto L_0x0009;
                case 13: goto L_0x0009;
                case 14: goto L_0x0320;
                case 15: goto L_0x02fc;
                case 16: goto L_0x02ba;
                case 17: goto L_0x0278;
                case 18: goto L_0x0236;
                case 19: goto L_0x01f4;
                case 20: goto L_0x01b2;
                case 21: goto L_0x0170;
                case 22: goto L_0x0138;
                case 23: goto L_0x00c8;
                case 24: goto L_0x00a5;
                case 25: goto L_0x0090;
                case 26: goto L_0x0086;
                case 27: goto L_0x0009;
                case 28: goto L_0x0009;
                case 29: goto L_0x0062;
                case 30: goto L_0x003e;
                case 31: goto L_0x0033;
                case 32: goto L_0x0009;
                case 33: goto L_0x0018;
                case 34: goto L_0x000b;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x03d7
        L_0x000b:
            o7.h r5 = r4.f31423p
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f33917n
            java.lang.String r0 = r4.Z1()
            goto L_0x03d4
        L_0x0018:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0028
            o7.v r5 = r4.f31427t
        L_0x0022:
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34005g
            goto L_0x003a
        L_0x0028:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            goto L_0x0022
        L_0x0033:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34025e
        L_0x003a:
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_pri_dns_conflict_with_sec_dns
            goto L_0x0357
        L_0x003e:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0050
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34005g
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpSDnsInput"
            goto L_0x0099
        L_0x0050:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34005g
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpSDnsInput"
            goto L_0x0099
        L_0x0062:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0074
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34002d
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpFDnsInput"
            goto L_0x0099
        L_0x0074:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34002d
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpFDnsInput"
            goto L_0x0099
        L_0x0086:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34025e
            java.lang.String r0 = "mStaticIPBinding!!.staticIpSDnsInput"
            goto L_0x0099
        L_0x0090:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34023c
            java.lang.String r0 = "mStaticIPBinding!!.staticIpFDnsInput"
        L_0x0099:
            kotlin.jvm.internal.f0.o(r5, r0)
            android.text.SpannableString r0 = r4.b2()
            r4.X1(r5, r0)
            goto L_0x03d7
        L_0x00a5:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r5 = r4.Y1()
            boolean r5 = r5.q0()
            if (r5 == 0) goto L_0x03d7
            o7.r r5 = r4.f31429v
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f33982c
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_ds_lite_aftr_name
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x00c8:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r5 = r4.Y1()
            boolean r5 = r5.z0()
            if (r5 == 0) goto L_0x00f6
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x00e4
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpIpInput"
            goto L_0x014b
        L_0x00e4:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpIpInput"
            goto L_0x014b
        L_0x00f6:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0117
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0117:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0138:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r5 = r4.Y1()
            boolean r5 = r5.z0()
            if (r5 == 0) goto L_0x0157
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34024d
            java.lang.String r0 = "mStaticIPBinding!!.staticIpIpInput"
        L_0x014b:
            kotlin.jvm.internal.f0.o(r5, r0)
            android.text.SpannableString r0 = r4.d2()
            r4.B2(r5, r0)
            goto L_0x03d7
        L_0x0157:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34024d
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0170:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0191
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34005g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0191:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34005g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x01b2:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x01d3
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34002d
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x01d3:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34002d
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x01f4:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0215
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34001c
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0215:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34001c
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0236:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0257
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34009k
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0257:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34009k
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0278:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0299
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0299:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34003e
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x02ba:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x02db
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34011m
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_vpn_server
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x02db:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34011m
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_vpn_server
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x02fc:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x030e
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34004f
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_l2tp_password_invalid
            goto L_0x0357
        L_0x030e:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34004f
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pptp_password_invalid
            goto L_0x0357
        L_0x0320:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0332
            o7.v r5 = r4.f31427t
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34010l
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_l2tp_username_invalid
            goto L_0x0357
        L_0x0332:
            java.lang.String r5 = r4.K
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r0)
            if (r5 == 0) goto L_0x03d7
            o7.v r5 = r4.f31428u
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34010l
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pptp_username_invalid
            goto L_0x0357
        L_0x0344:
            o7.w r5 = r4.f31426s
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34019h
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pppoe_password_invalid
            goto L_0x0357
        L_0x034e:
            o7.w r5 = r4.f31426s
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34020i
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pppoe_username_invalid
        L_0x0357:
            java.lang.String r0 = r4.getString(r0)
            goto L_0x03d4
        L_0x035d:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34025e
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x0375:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34023c
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x038d:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34022b
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x03a5:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34026f
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
            goto L_0x03d4
        L_0x03bd:
            o7.x r5 = r4.f31425r
            kotlin.jvm.internal.f0.m(r5)
            com.tplink.design.text.TPTextField r5 = r5.f34024d
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_invaild_notice
            java.lang.Object[] r1 = new java.lang.Object[r3]
            int r3 = com.tplink.apps.feature.internet.c.d.mp_wl_common_ip_address
            java.lang.String r3 = r4.getString(r3)
            r1[r2] = r3
            java.lang.String r0 = r4.getString(r0, r1)
        L_0x03d4:
            r5.setError((java.lang.CharSequence) r0)
        L_0x03d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.C2(int):void");
    }

    private final void D2(TPTextField tPTextField) {
        if (tPTextField.getEditText() != null) {
            EditText editText = tPTextField.getEditText();
            f0.m(editText);
            editText.setSelection(tPTextField.getText().length());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:80:0x03fa, code lost:
        r9.setContentText(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x042f, code lost:
        r9 = r8.f31423p;
        kotlin.jvm.internal.f0.m(r9);
        r9.f33906c.setVisibility(8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x04f5, code lost:
        r9.setText(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F2(java.lang.String r9) {
        /*
            r8 = this;
            r8.A2()
            if (r9 == 0) goto L_0x04f8
            int r0 = r9.hashCode()
            r1 = 145(0x91, float:2.03E-43)
            r2 = 129(0x81, float:1.81E-43)
            java.lang.String r3 = "********"
            r4 = 1500(0x5dc, float:2.102E-42)
            r5 = 1
            r6 = 8
            r7 = 0
            switch(r0) {
                case -2081758056: goto L_0x043b;
                case -1322525251: goto L_0x03fe;
                case -1011595271: goto L_0x03e7;
                case -285428441: goto L_0x0363;
                case 109850: goto L_0x034e;
                case 3269186: goto L_0x0225;
                case 3447932: goto L_0x00fc;
                case 106882118: goto L_0x001a;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x04f8
        L_0x001a:
            java.lang.String r0 = "pppoe"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x0024
            goto L_0x04f8
        L_0x0024:
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pppoe
            r9.setContentText((int) r0)
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            java.lang.String r9 = r9.getText()
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L_0x0066
            java.lang.String r9 = r8.E
            if (r9 != 0) goto L_0x0066
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            r9.setInputType(r1)
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            r9.setPasswordVisibilityToggleEnabled(r7)
            goto L_0x007a
        L_0x0066:
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            r9.setInputType(r2)
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            r9.setPasswordVisibilityToggleEnabled(r5)
        L_0x007a:
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f34018g
            boolean r0 = r8.f31431x
            if (r0 == 0) goto L_0x0088
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_auto
            goto L_0x008a
        L_0x0088:
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_manual
        L_0x008a:
            r9.setContentText((int) r0)
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34020i
            java.lang.String r0 = "mPPPoEBinding!!.pppoeUsernameInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.w r9 = r8.f31426s
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34019h
            java.lang.String r0 = "mPPPoEBinding!!.pppoePasswordInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            boolean r9 = r8.Q
            if (r9 == 0) goto L_0x042f
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r7)
            java.lang.String r9 = r8.K
            java.lang.String r0 = r8.J
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r0)
            r0 = 1480(0x5c8, float:2.074E-42)
            if (r9 == 0) goto L_0x00d7
            java.lang.Integer r9 = r8.S
            if (r9 == 0) goto L_0x00d7
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.Integer r1 = r8.S
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L_0x00e2
        L_0x00d7:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L_0x00e2:
            r9.setText(r1)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            android.widget.TextView r9 = r9.f33918o
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_mtu_size_tip
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r7] = r0
            java.lang.String r0 = r8.getString(r1, r2)
            goto L_0x04f5
        L_0x00fc:
            java.lang.String r0 = "pptp"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x0106
            goto L_0x04f8
        L_0x0106:
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            android.widget.LinearLayout r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_pptp
            r9.setContentText((int) r0)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            java.lang.String r9 = r9.getText()
            boolean r9 = kotlin.jvm.internal.f0.g(r3, r9)
            if (r9 == 0) goto L_0x0148
            java.lang.String r9 = r8.G
            if (r9 != 0) goto L_0x0148
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setInputType(r1)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setPasswordVisibilityToggleEnabled(r7)
            goto L_0x015c
        L_0x0148:
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setInputType(r2)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setPasswordVisibilityToggleEnabled(r5)
        L_0x015c:
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34010l
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpUsernameInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpPasswordInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34011m
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpVpnInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34003e
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpIpInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34009k
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpSubnetMaskInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34001c
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpDefaultGatewayInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34002d
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpFDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31428u
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34005g
            java.lang.String r0 = "mPPtPBinding!!.l2tpPptpSDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            boolean r9 = r8.Q
            if (r9 == 0) goto L_0x042f
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r7)
            java.lang.String r9 = r8.K
            java.lang.String r0 = r8.J
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r0)
            r0 = 1420(0x58c, float:1.99E-42)
            if (r9 == 0) goto L_0x0200
            java.lang.Integer r9 = r8.S
            if (r9 == 0) goto L_0x0200
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.Integer r1 = r8.S
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L_0x020b
        L_0x0200:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L_0x020b:
            r9.setText(r1)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            android.widget.TextView r9 = r9.f33918o
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_mtu_size_tip
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r7] = r0
            java.lang.String r0 = r8.getString(r1, r2)
            goto L_0x04f5
        L_0x0225:
            java.lang.String r0 = "l2tp"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x022f
            goto L_0x04f8
        L_0x022f:
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            android.widget.LinearLayout r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_l2tp
            r9.setContentText((int) r0)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            java.lang.String r9 = r9.getText()
            boolean r9 = r3.equals(r9)
            if (r9 == 0) goto L_0x0271
            java.lang.String r9 = r8.G
            if (r9 != 0) goto L_0x0271
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setInputType(r1)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setPasswordVisibilityToggleEnabled(r7)
            goto L_0x0285
        L_0x0271:
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setInputType(r2)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            r9.setPasswordVisibilityToggleEnabled(r5)
        L_0x0285:
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34010l
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpUsernameInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34004f
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpPasswordInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34011m
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpVpnInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34003e
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpIpInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34009k
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpSubnetMaskInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34001c
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpDefaultGatewayInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34002d
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpFDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.v r9 = r8.f31427t
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34005g
            java.lang.String r0 = "mL2tpBinding!!.l2tpPptpSDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            boolean r9 = r8.Q
            if (r9 == 0) goto L_0x042f
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r7)
            java.lang.String r9 = r8.K
            java.lang.String r0 = r8.J
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r0)
            r0 = 1460(0x5b4, float:2.046E-42)
            if (r9 == 0) goto L_0x0329
            java.lang.Integer r9 = r8.S
            if (r9 == 0) goto L_0x0329
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.Integer r1 = r8.S
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L_0x0334
        L_0x0329:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L_0x0334:
            r9.setText(r1)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            android.widget.TextView r9 = r9.f33918o
            int r1 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_mtu_size_tip
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2[r7] = r0
            java.lang.String r0 = r8.getString(r1, r2)
            goto L_0x04f5
        L_0x034e:
            java.lang.String r0 = "ocn"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x0358
            goto L_0x04f8
        L_0x0358:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_ocn
            goto L_0x03fa
        L_0x0363:
            java.lang.String r0 = "dynamic_ip"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x036d
            goto L_0x04f8
        L_0x036d:
            o7.s r9 = r8.f31424q
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.card.TPConstraintCardView r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_dynamic_ip
            r9.setContentText((int) r0)
            o7.s r9 = r8.f31424q
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33988c
            boolean r0 = r8.f31430w
            if (r0 == 0) goto L_0x0393
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_auto
            goto L_0x0395
        L_0x0393:
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_manual
        L_0x0395:
            r9.setContentText((int) r0)
            boolean r9 = r8.Q
            if (r9 == 0) goto L_0x042f
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r7)
            java.lang.String r9 = r8.K
            java.lang.String r0 = r8.J
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r0)
            if (r9 == 0) goto L_0x03c2
            java.lang.Integer r9 = r8.S
            if (r9 == 0) goto L_0x03c2
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.Integer r0 = r8.S
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L_0x03cd
        L_0x03c2:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.String r0 = java.lang.String.valueOf(r4)
        L_0x03cd:
            r9.setText(r0)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            android.widget.TextView r9 = r9.f33918o
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_mtu_size_tip
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1[r7] = r2
            java.lang.String r0 = r8.getString(r0, r1)
            goto L_0x04f5
        L_0x03e7:
            java.lang.String r0 = "v6_plus"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x03f1
            goto L_0x04f8
        L_0x03f1:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_v6_plus
        L_0x03fa:
            r9.setContentText((int) r0)
            goto L_0x042f
        L_0x03fe:
            java.lang.String r0 = "dslite"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x0408
            goto L_0x04f8
        L_0x0408:
            o7.r r9 = r8.f31429v
            kotlin.jvm.internal.f0.m(r9)
            android.widget.LinearLayout r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_dslite
            r9.setContentText((int) r0)
            o7.r r9 = r8.f31429v
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33982c
            java.lang.String r0 = "mDSLiteBinding!!.dsLiteAftpNameInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
        L_0x042f:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r6)
            goto L_0x04f8
        L_0x043b:
            java.lang.String r0 = "static_ip"
            boolean r9 = r9.equals(r0)
            if (r9 != 0) goto L_0x0445
            goto L_0x04f8
        L_0x0445:
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.getRoot()
            r9.setVisibility(r7)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f33910g
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_static_ip
            r9.setContentText((int) r0)
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34024d
            java.lang.String r0 = "mStaticIPBinding!!.staticIpIpInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34022b
            java.lang.String r0 = "mStaticIPBinding!!.staticIpDefaultGatewayInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34026f
            java.lang.String r0 = "mStaticIPBinding!!.staticIpSubnetMaskInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34023c
            java.lang.String r0 = "mStaticIPBinding!!.staticIpFDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            o7.x r9 = r8.f31425r
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f34025e
            java.lang.String r0 = "mStaticIPBinding!!.staticIpSDnsInput"
            kotlin.jvm.internal.f0.o(r9, r0)
            r8.D2(r9)
            boolean r9 = r8.Q
            if (r9 == 0) goto L_0x042f
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f33906c
            r9.setVisibility(r7)
            java.lang.String r9 = r8.K
            java.lang.String r0 = r8.J
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r0)
            if (r9 == 0) goto L_0x04d2
            java.lang.Integer r9 = r8.S
            if (r9 == 0) goto L_0x04d2
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.Integer r0 = r8.S
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L_0x04dd
        L_0x04d2:
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            com.tplink.design.text.TPTextField r9 = r9.f33917n
            java.lang.String r0 = java.lang.String.valueOf(r4)
        L_0x04dd:
            r9.setText(r0)
            o7.h r9 = r8.f31423p
            kotlin.jvm.internal.f0.m(r9)
            android.widget.TextView r9 = r9.f33918o
            int r0 = com.tplink.apps.feature.internet.c.d.mp_wl_ipv4_mtu_size_tip
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1[r7] = r2
            java.lang.String r0 = r8.getString(r0, r1)
        L_0x04f5:
            r9.setText(r0)
        L_0x04f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.F2(java.lang.String):void");
    }

    private final void G2(InternetMultiWanProfile internetMultiWanProfile) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).B(c.k.common_delete, new f0(this, internetMultiWanProfile)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.d.mp_wl_delete_profile_warning)).O();
    }

    /* access modifiers changed from: private */
    public static final void H2(InternetIPv4SettingFragment internetIPv4SettingFragment, InternetMultiWanProfile internetMultiWanProfile, DialogInterface dialogInterface, int i10) {
        String str;
        f0.p(internetIPv4SettingFragment, "this$0");
        f0.p(internetMultiWanProfile, "$profile");
        InternetProfileSettingViewModel Y1 = internetIPv4SettingFragment.Y1();
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        if (profileInfo == null || (str = profileInfo.getProfileId()) == null) {
            str = "";
        }
        Y1.X0(str);
        internetIPv4SettingFragment.Y1().U0(false);
    }

    private final void I2(String str) {
        int i10;
        TPConstraintCardView tPConstraintCardView;
        int i11 = 8;
        if (f0.g(str, "dynamic_ip")) {
            v vVar = this.f31427t;
            f0.m(vVar);
            TPTwoLineItemView tPTwoLineItemView = vVar.f34008j;
            i10 = c.d.mp_wl_dynamic_ip;
            tPTwoLineItemView.setContentText(i10);
            v vVar2 = this.f31427t;
            f0.m(vVar2);
            tPConstraintCardView = vVar2.f34006h;
        } else if (f0.g(str, "static_ip")) {
            v vVar3 = this.f31427t;
            f0.m(vVar3);
            TPTwoLineItemView tPTwoLineItemView2 = vVar3.f34008j;
            i10 = c.d.mp_wl_static_ip;
            tPTwoLineItemView2.setContentText(i10);
            v vVar4 = this.f31427t;
            f0.m(vVar4);
            tPConstraintCardView = vVar4.f34006h;
            i11 = 0;
        } else {
            v vVar5 = this.f31427t;
            f0.m(vVar5);
            vVar5.f34008j.setContentText("");
            v vVar6 = this.f31427t;
            f0.m(vVar6);
            vVar6.f34006h.setVisibility(8);
            v vVar7 = this.f31428u;
            f0.m(vVar7);
            vVar7.f34008j.setContentText("");
            v vVar8 = this.f31428u;
            f0.m(vVar8);
            vVar8.f34006h.setVisibility(i11);
        }
        tPConstraintCardView.setVisibility(i11);
        v vVar9 = this.f31428u;
        f0.m(vVar9);
        vVar9.f34008j.setContentText(i10);
        v vVar82 = this.f31428u;
        f0.m(vVar82);
        vVar82.f34006h.setVisibility(i11);
    }

    /* access modifiers changed from: private */
    public static final void J2(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void K2(IPv4Wan iPv4Wan) {
        o7.r rVar = this.f31429v;
        f0.m(rVar);
        TPTextField tPTextField = rVar.f33982c;
        String aftrName = iPv4Wan.getAftrName();
        if (aftrName == null) {
            aftrName = "";
        }
        tPTextField.setText(aftrName);
        if (Y1().p0()) {
            o7.r rVar2 = this.f31429v;
            f0.m(rVar2);
            rVar2.f33984e.setActionChecked(iPv4Wan.getAftrName() == null || f0.g("auto", iPv4Wan.getAftrName()));
            o7.r rVar3 = this.f31429v;
            f0.m(rVar3);
            rVar3.f33984e.setVisibility(0);
            return;
        }
        o7.r rVar4 = this.f31429v;
        f0.m(rVar4);
        rVar4.f33984e.setVisibility(8);
    }

    private final void L2(IPv4Wan iPv4Wan) {
        o7.s sVar = this.f31424q;
        f0.m(sVar);
        sVar.f33988c.setContentText(f0.g(iPv4Wan.isEnableAutoDNS(), Boolean.TRUE) ? c.d.mp_wl_auto : c.d.mp_wl_manual);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M2(com.tplink.apps.data.internet.wan.model.IPv4Wan r6) {
        /*
            r5 = this;
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r0 = r5.Y1()
            boolean r0 = r0.M0()
            r5.Q = r0
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r0 = r5.Y1()
            boolean r0 = r0.J0()
            r5.P = r0
            r0 = 0
            if (r6 == 0) goto L_0x001c
            java.lang.String r1 = r6.getWanConnectType()
            goto L_0x001d
        L_0x001c:
            r1 = r0
        L_0x001d:
            r2 = 0
            if (r1 == 0) goto L_0x0026
            r5.O2(r6)
            r5.N2(r6, r2)
        L_0x0026:
            java.lang.String r6 = r5.K
            r5.F2(r6)
            java.lang.String r6 = r5.L
            r5.I2(r6)
            java.lang.Integer r6 = r5.S
            if (r6 == 0) goto L_0x0044
            o7.h r6 = r5.f31423p
            kotlin.jvm.internal.f0.m(r6)
            com.tplink.design.text.TPTextField r6 = r6.f33917n
            java.lang.Integer r1 = r5.S
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r6.setText(r1)
        L_0x0044:
            o7.h r6 = r5.f31423p
            kotlin.jvm.internal.f0.m(r6)
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33912i
            java.lang.String r1 = "mBinding!!.internetIgnorePingItem"
            kotlin.jvm.internal.f0.o(r6, r1)
            boolean r1 = r5.P
            r3 = 8
            if (r1 == 0) goto L_0x0058
            r1 = r2
            goto L_0x0059
        L_0x0058:
            r1 = r3
        L_0x0059:
            r6.setVisibility(r1)
            o7.h r6 = r5.f31423p
            kotlin.jvm.internal.f0.m(r6)
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f33912i
            boolean r1 = r5.M
            r6.setActionChecked(r1)
            o7.h r6 = r5.f31423p
            kotlin.jvm.internal.f0.m(r6)
            android.widget.Button r6 = r6.f33914k
            java.lang.String r1 = "mBinding!!.mpDeleteProfileBtn"
            kotlin.jvm.internal.f0.o(r6, r1)
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r5.Y1()
            boolean r1 = r1.H0()
            if (r1 != 0) goto L_0x00be
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r5.Y1()
            boolean r1 = r1.o0()
            if (r1 != 0) goto L_0x00be
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r1 = r5.Y1()
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r1 = r1.g0()
            com.tplink.apps.data.internet.wan.model.ProfileInfo r1 = r1.getProfileInfo()
            if (r1 == 0) goto L_0x009b
            java.lang.String r1 = r1.getProfileId()
            goto L_0x009c
        L_0x009b:
            r1 = r0
        L_0x009c:
            com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel r4 = r5.Y1()
            com.tplink.apps.data.internet.wan.model.e r4 = r4.f0()
            if (r4 == 0) goto L_0x00b6
            com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile r4 = r4.n()
            if (r4 == 0) goto L_0x00b6
            com.tplink.apps.data.internet.wan.model.ProfileInfo r4 = r4.getProfileInfo()
            if (r4 == 0) goto L_0x00b6
            java.lang.String r0 = r4.getProfileId()
        L_0x00b6:
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 != 0) goto L_0x00be
            r0 = 1
            goto L_0x00bf
        L_0x00be:
            r0 = r2
        L_0x00bf:
            if (r0 == 0) goto L_0x00c2
            goto L_0x00c3
        L_0x00c2:
            r2 = r3
        L_0x00c3:
            r6.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.M2(com.tplink.apps.data.internet.wan.model.IPv4Wan):void");
    }

    private final void N2(IPv4Wan iPv4Wan, boolean z10) {
        v vVar;
        String wanConnectType = iPv4Wan.getWanConnectType();
        if (wanConnectType != null) {
            switch (wanConnectType.hashCode()) {
                case -2081758056:
                    if (wanConnectType.equals("static_ip")) {
                        R2(iPv4Wan);
                        return;
                    }
                    return;
                case -1322525251:
                    if (wanConnectType.equals("dslite")) {
                        K2(iPv4Wan);
                        return;
                    }
                    return;
                case -1011595271:
                    wanConnectType.equals("v6_plus");
                    return;
                case -285428441:
                    if (wanConnectType.equals("dynamic_ip")) {
                        L2(iPv4Wan);
                        return;
                    }
                    return;
                case 3269186:
                    if (wanConnectType.equals("l2tp")) {
                        vVar = this.f31427t;
                        break;
                    } else {
                        return;
                    }
                case 3447932:
                    if (wanConnectType.equals("pptp")) {
                        vVar = this.f31428u;
                        break;
                    } else {
                        return;
                    }
                case 106882118:
                    if (wanConnectType.equals("pppoe")) {
                        Q2(iPv4Wan, z10);
                        return;
                    }
                    return;
                default:
                    return;
            }
            P2(iPv4Wan, vVar);
        }
    }

    private final void O2(IPv4Wan iPv4Wan) {
        String str;
        String secondaryDNS;
        Boolean isEnableAutoDNS = iPv4Wan.isEnableAutoDNS();
        boolean booleanValue = isEnableAutoDNS != null ? isEnableAutoDNS.booleanValue() : true;
        Boolean isEnablePing = iPv4Wan.isEnablePing();
        this.M = isEnablePing != null ? isEnablePing.booleanValue() : true;
        String wanConnectType = iPv4Wan.getWanConnectType();
        String str2 = "";
        if (wanConnectType == null) {
            wanConnectType = str2;
        }
        this.K = wanConnectType;
        String wanConnectType2 = iPv4Wan.getWanConnectType();
        if (wanConnectType2 == null) {
            wanConnectType2 = str2;
        }
        this.J = wanConnectType2;
        this.S = iPv4Wan.getMtuSize();
        IPInfo ipInfo = iPv4Wan.getIpInfo();
        if (ipInfo == null || (str = ipInfo.getPrimaryDNS()) == null) {
            str = str2;
        }
        if (!(ipInfo == null || (secondaryDNS = ipInfo.getSecondaryDNS()) == null)) {
            str2 = secondaryDNS;
        }
        if (f0.g(this.K, "static_ip")) {
            this.f31430w = true;
            this.f31431x = true;
        } else if (f0.g(this.K, "dynamic_ip")) {
            this.f31430w = booleanValue;
            this.f31432y = str;
            this.f31433z = str2;
        } else if (f0.g(this.K, "pppoe")) {
            this.f31431x = booleanValue;
            this.A = str;
            this.B = str2;
        }
        if (iPv4Wan.getSecondaryConnection() != null) {
            String secondaryConnection = iPv4Wan.getSecondaryConnection();
            f0.m(secondaryConnection);
            this.L = secondaryConnection;
        }
    }

    private final Integer P1(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
        if (r0 == null) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void P2(com.tplink.apps.data.internet.wan.model.IPv4Wan r6, o7.v r7) {
        /*
            r5 = this;
            com.tplink.apps.data.internet.wan.model.UserInfo r0 = r6.getUserInfo()
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x000e
            r5.F = r1
            r5.G = r1
        L_0x000c:
            r0 = r1
            goto L_0x0021
        L_0x000e:
            java.lang.String r2 = r0.getUsername()
            r5.F = r2
            java.lang.String r2 = r0.getPassword()
            r5.G = r2
            java.lang.String r0 = r0.getVpnServer()
            if (r0 != 0) goto L_0x0021
            goto L_0x000c
        L_0x0021:
            java.lang.String r2 = r5.G
            java.lang.String r3 = r5.F
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0042
            java.lang.String r3 = r5.G
            if (r3 != 0) goto L_0x0042
            kotlin.jvm.internal.f0.m(r7)
            com.tplink.design.text.TPTextField r2 = r7.f34004f
            r3 = 145(0x91, float:2.03E-43)
            r2.setInputType(r3)
            com.tplink.design.text.TPTextField r2 = r7.f34004f
            r3 = 0
            r2.setPasswordVisibilityToggleEnabled(r3)
            java.lang.String r2 = "********"
            goto L_0x0052
        L_0x0042:
            kotlin.jvm.internal.f0.m(r7)
            com.tplink.design.text.TPTextField r3 = r7.f34004f
            r4 = 129(0x81, float:1.81E-43)
            r3.setInputType(r4)
            com.tplink.design.text.TPTextField r3 = r7.f34004f
            r4 = 1
            r3.setPasswordVisibilityToggleEnabled(r4)
        L_0x0052:
            com.tplink.design.text.TPTextField r3 = r7.f34010l
            java.lang.String r4 = r5.F
            r3.setText(r4)
            com.tplink.design.text.TPTextField r3 = r7.f34004f
            r3.setText(r2)
            com.tplink.design.text.TPTextField r2 = r7.f34011m
            r2.setText(r0)
            com.tplink.apps.data.internet.wan.model.IPInfo r6 = r6.getIpInfo2()
            if (r6 != 0) goto L_0x0083
            com.tplink.design.text.TPTextField r6 = r7.f34003e
            r6.setText(r1)
            com.tplink.design.text.TPTextField r6 = r7.f34009k
            r6.setText(r1)
            com.tplink.design.text.TPTextField r6 = r7.f34001c
            r6.setText(r1)
            com.tplink.design.text.TPTextField r6 = r7.f34002d
            r6.setText(r1)
            com.tplink.design.text.TPTextField r6 = r7.f34005g
            r6.setText(r1)
            goto L_0x00c0
        L_0x0083:
            com.tplink.design.text.TPTextField r0 = r7.f34003e
            java.lang.String r2 = r6.getIp()
            if (r2 != 0) goto L_0x008c
            r2 = r1
        L_0x008c:
            r0.setText(r2)
            com.tplink.design.text.TPTextField r0 = r7.f34009k
            java.lang.String r2 = r6.getMask()
            if (r2 != 0) goto L_0x0098
            r2 = r1
        L_0x0098:
            r0.setText(r2)
            com.tplink.design.text.TPTextField r0 = r7.f34001c
            java.lang.String r2 = r6.getGateway()
            if (r2 != 0) goto L_0x00a4
            r2 = r1
        L_0x00a4:
            r0.setText(r2)
            com.tplink.design.text.TPTextField r0 = r7.f34002d
            java.lang.String r2 = r6.getPrimaryDNS()
            if (r2 != 0) goto L_0x00b0
            r2 = r1
        L_0x00b0:
            r0.setText(r2)
            com.tplink.design.text.TPTextField r7 = r7.f34005g
            java.lang.String r6 = r6.getSecondaryDNS()
            if (r6 != 0) goto L_0x00bc
            goto L_0x00bd
        L_0x00bc:
            r1 = r6
        L_0x00bd:
            r7.setText(r1)
        L_0x00c0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.P2(com.tplink.apps.data.internet.wan.model.IPv4Wan, o7.v):void");
    }

    private final void Q2(IPv4Wan iPv4Wan, boolean z10) {
        String str;
        String serverName;
        UserInfo userInfo = iPv4Wan.getUserInfo();
        String str2 = null;
        this.D = userInfo != null ? userInfo.getUsername() : null;
        if (userInfo != null) {
            str2 = userInfo.getPassword();
        }
        this.E = str2;
        boolean z11 = false;
        if (TextUtils.isEmpty(this.D) || this.E != null) {
            w wVar = this.f31426s;
            f0.m(wVar);
            wVar.f34019h.setInputType(129);
            w wVar2 = this.f31426s;
            f0.m(wVar2);
            wVar2.f34019h.setPasswordVisibilityToggleEnabled(true);
        } else {
            w wVar3 = this.f31426s;
            f0.m(wVar3);
            wVar3.f34019h.setInputType(145);
            w wVar4 = this.f31426s;
            f0.m(wVar4);
            wVar4.f34019h.setPasswordVisibilityToggleEnabled(false);
            str2 = "********";
        }
        w wVar5 = this.f31426s;
        f0.m(wVar5);
        wVar5.f34020i.setText(this.D);
        w wVar6 = this.f31426s;
        f0.m(wVar6);
        wVar6.f34019h.setText(str2);
        w wVar7 = this.f31426s;
        f0.m(wVar7);
        TPTwoLineItemView tPTwoLineItemView = wVar7.f34018g;
        Boolean isEnableAutoDNS = iPv4Wan.isEnableAutoDNS();
        Boolean bool = Boolean.TRUE;
        tPTwoLineItemView.setContentText(f0.g(isEnableAutoDNS, bool) ? c.d.mp_wl_auto : c.d.mp_wl_manual);
        if (Y1().F0()) {
            ServiceInfo serviceInfo = iPv4Wan.getServiceInfo();
            if (serviceInfo != null && f0.g(serviceInfo.getEnable(), bool)) {
                z11 = true;
            }
            this.C = z11;
            String str3 = "";
            if (serviceInfo == null || (str = serviceInfo.getServiceName()) == null) {
                str = str3;
            }
            this.H = str;
            if (!(serviceInfo == null || (serverName = serviceInfo.getServerName()) == null)) {
                str3 = serverName;
            }
            this.I = str3;
        }
    }

    private final void R1(IPv4Wan iPv4Wan) {
        o7.r rVar = this.f31429v;
        f0.m(rVar);
        if (rVar.f33984e.getVisibility() == 0) {
            o7.r rVar2 = this.f31429v;
            f0.m(rVar2);
            if (rVar2.f33984e.I()) {
                iPv4Wan.setAftrType("auto");
                return;
            }
        }
        iPv4Wan.setAftrType("manual");
        o7.r rVar3 = this.f31429v;
        f0.m(rVar3);
        iPv4Wan.setAftrName(rVar3.f33982c.getText());
    }

    private final void R2(IPv4Wan iPv4Wan) {
        IPInfo ipInfo = iPv4Wan.getIpInfo();
        String str = "";
        if (ipInfo == null) {
            x xVar = this.f31425r;
            f0.m(xVar);
            xVar.f34024d.setText(str);
            x xVar2 = this.f31425r;
            f0.m(xVar2);
            xVar2.f34026f.setText(str);
            x xVar3 = this.f31425r;
            f0.m(xVar3);
            xVar3.f34022b.setText(str);
            x xVar4 = this.f31425r;
            f0.m(xVar4);
            xVar4.f34023c.setText(str);
            x xVar5 = this.f31425r;
            f0.m(xVar5);
            xVar5.f34025e.setText(str);
            return;
        }
        x xVar6 = this.f31425r;
        f0.m(xVar6);
        TPTextField tPTextField = xVar6.f34024d;
        String ip2 = ipInfo.getIp();
        if (ip2 == null) {
            ip2 = str;
        }
        tPTextField.setText(ip2);
        x xVar7 = this.f31425r;
        f0.m(xVar7);
        TPTextField tPTextField2 = xVar7.f34026f;
        String mask = ipInfo.getMask();
        if (mask == null) {
            mask = str;
        }
        tPTextField2.setText(mask);
        x xVar8 = this.f31425r;
        f0.m(xVar8);
        TPTextField tPTextField3 = xVar8.f34022b;
        String gateway = ipInfo.getGateway();
        if (gateway == null) {
            gateway = str;
        }
        tPTextField3.setText(gateway);
        x xVar9 = this.f31425r;
        f0.m(xVar9);
        TPTextField tPTextField4 = xVar9.f34023c;
        String primaryDNS = ipInfo.getPrimaryDNS();
        if (primaryDNS == null) {
            primaryDNS = str;
        }
        tPTextField4.setText(primaryDNS);
        x xVar10 = this.f31425r;
        f0.m(xVar10);
        TPTextField tPTextField5 = xVar10.f34025e;
        String secondaryDNS = ipInfo.getSecondaryDNS();
        if (secondaryDNS != null) {
            str = secondaryDNS;
        }
        tPTextField5.setText(str);
    }

    private final void S1(IPv4Wan iPv4Wan) {
        iPv4Wan.setEnableAutoDNS(Boolean.valueOf(this.f31430w));
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        iPv4Wan.setMtuSize(P1(hVar.f33917n.getText()));
        if (f0.g(iPv4Wan.isEnableAutoDNS(), Boolean.FALSE)) {
            IPInfo iPInfo = new IPInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
            iPInfo.setPrimaryDNS(this.f31432y);
            iPInfo.setSecondaryDNS(this.f31433z);
            iPv4Wan.setIpInfo(iPInfo);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (kotlin.jvm.internal.f0.g(r2, r1) == false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
        if (r11.G == null) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0055, code lost:
        if (android.text.TextUtils.isEmpty(r11.F) != false) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005d, code lost:
        if (kotlin.jvm.internal.f0.g(r2, "********") != false) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0065, code lost:
        if (android.text.TextUtils.isEmpty(r11.F) == false) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006b, code lost:
        if (android.text.TextUtils.isEmpty(r2) != false) goto L_0x0074;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void T1(com.tplink.apps.data.internet.wan.model.IPv4Wan r12, o7.v r13) {
        /*
            r11 = this;
            kotlin.jvm.internal.f0.m(r13)
            com.tplink.design.text.TPTextField r0 = r13.f34011m
            java.lang.String r0 = r0.getText()
            com.tplink.design.text.TPTextField r1 = r13.f34010l
            java.lang.String r1 = r1.getText()
            com.tplink.design.text.TPTextField r2 = r13.f34004f
            java.lang.String r2 = r2.getText()
            com.tplink.apps.data.internet.wan.model.UserInfo r9 = new com.tplink.apps.data.internet.wan.model.UserInfo
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 7
            r8 = 0
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.String r3 = r11.K
            java.lang.String r4 = r11.J
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x006e
            java.lang.String r3 = r11.F
            if (r3 == 0) goto L_0x0034
            boolean r3 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r3 == 0) goto L_0x003e
        L_0x0034:
            java.lang.String r3 = r11.F
            if (r3 != 0) goto L_0x0041
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L_0x0041
        L_0x003e:
            r9.setUsername(r1)
        L_0x0041:
            java.lang.String r1 = r11.G
            if (r1 == 0) goto L_0x004b
            boolean r1 = kotlin.jvm.internal.f0.g(r2, r1)
            if (r1 == 0) goto L_0x004f
        L_0x004b:
            java.lang.String r1 = r11.G
            if (r1 != 0) goto L_0x0074
        L_0x004f:
            java.lang.String r1 = r11.F
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x005f
            java.lang.String r1 = "********"
            boolean r1 = kotlin.jvm.internal.f0.g(r2, r1)
            if (r1 == 0) goto L_0x0067
        L_0x005f:
            java.lang.String r1 = r11.F
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x0074
        L_0x0067:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto L_0x0074
            goto L_0x0071
        L_0x006e:
            r9.setUsername(r1)
        L_0x0071:
            r9.setPassword(r2)
        L_0x0074:
            r9.setVpnServer(r0)
            r12.setUserInfo(r9)
            o7.h r0 = r11.f31423p
            kotlin.jvm.internal.f0.m(r0)
            com.tplink.design.text.TPTextField r0 = r0.f33917n
            java.lang.String r0 = r0.getText()
            java.lang.Integer r0 = r11.P1(r0)
            r12.setMtuSize(r0)
            java.lang.String r0 = r11.L
            r12.setSecondaryConnection(r0)
            java.lang.String r0 = r11.L
            java.lang.String r1 = "static_ip"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x00db
            com.tplink.apps.data.internet.wan.model.IPInfo r0 = new com.tplink.apps.data.internet.wan.model.IPInfo
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 127(0x7f, float:1.78E-43)
            r10 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.tplink.design.text.TPTextField r1 = r13.f34003e
            java.lang.String r1 = r1.getText()
            r0.setIp(r1)
            com.tplink.design.text.TPTextField r1 = r13.f34009k
            java.lang.String r1 = r1.getText()
            r0.setMask(r1)
            com.tplink.design.text.TPTextField r1 = r13.f34001c
            java.lang.String r1 = r1.getText()
            r0.setGateway(r1)
            com.tplink.design.text.TPTextField r1 = r13.f34002d
            java.lang.String r1 = r1.getText()
            r0.setPrimaryDNS(r1)
            com.tplink.design.text.TPTextField r13 = r13.f34005g
            java.lang.String r13 = r13.getText()
            r0.setSecondaryDNS(r13)
            r12.setConnectionInfo(r0)
        L_0x00db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.T1(com.tplink.apps.data.internet.wan.model.IPv4Wan, o7.v):void");
    }

    private final void U1(IPv4Wan iPv4Wan) {
        boolean z10;
        iPv4Wan.setEnableAutoDNS(Boolean.valueOf(this.f31431x));
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        iPv4Wan.setMtuSize(P1(hVar.f33917n.getText()));
        if (f0.g(iPv4Wan.isEnableAutoDNS(), Boolean.FALSE)) {
            IPInfo iPInfo = new IPInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
            iPInfo.setPrimaryDNS(this.A);
            iPInfo.setSecondaryDNS(this.B);
            iPv4Wan.setIpInfo(iPInfo);
        }
        w wVar = this.f31426s;
        f0.m(wVar);
        String text = wVar.f34020i.getText();
        w wVar2 = this.f31426s;
        f0.m(wVar2);
        String text2 = wVar2.f34019h.getText();
        UserInfo userInfo = new UserInfo((String) null, (String) null, (String) null, 7, (u) null);
        if (f0.g(this.J, "pppoe")) {
            String str = this.D;
            boolean z11 = true;
            if ((str == null || f0.g(text, str)) && (this.D != null || TextUtils.isEmpty(text))) {
                z10 = false;
            } else {
                userInfo.setUsername(text);
                z10 = true;
            }
            String str2 = this.E;
            if ((str2 == null || f0.g(text2, str2)) && (this.E != null || (((TextUtils.isEmpty(this.D) || f0.g(text2, "********")) && !TextUtils.isEmpty(this.D)) || TextUtils.isEmpty(text2)))) {
                z11 = z10;
            } else {
                userInfo.setPassword(text2);
            }
            if (!z11) {
                userInfo = null;
            }
        } else {
            userInfo.setUsername(text);
            userInfo.setPassword(text2);
        }
        if (Y1().F0()) {
            ServiceInfo serviceInfo = new ServiceInfo((Boolean) null, (String) null, (String) null, 7, (u) null);
            serviceInfo.setEnable(Boolean.valueOf(this.C));
            serviceInfo.setServiceName(this.I);
            serviceInfo.setServerName(this.H);
            iPv4Wan.setServiceInfo(serviceInfo);
        }
        iPv4Wan.setUserInfo(userInfo);
    }

    private final void V1(IPv4Wan iPv4Wan) {
        IPInfo iPInfo = new IPInfo((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
        x xVar = this.f31425r;
        f0.m(xVar);
        iPInfo.setIp(xVar.f34024d.getText());
        x xVar2 = this.f31425r;
        f0.m(xVar2);
        iPInfo.setMask(xVar2.f34026f.getText());
        x xVar3 = this.f31425r;
        f0.m(xVar3);
        iPInfo.setGateway(xVar3.f34022b.getText());
        x xVar4 = this.f31425r;
        f0.m(xVar4);
        iPInfo.setPrimaryDNS(xVar4.f34023c.getText());
        x xVar5 = this.f31425r;
        f0.m(xVar5);
        iPInfo.setSecondaryDNS(xVar5.f34025e.getText());
        iPv4Wan.setIpInfo(iPInfo);
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        iPv4Wan.setMtuSize(P1(hVar.f33917n.getText()));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0061, code lost:
        T1(r2, r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.internet.wan.model.IPv4Wan W1() {
        /*
            r19 = this;
            r0 = r19
            com.tplink.apps.data.internet.wan.model.IPv4Wan r15 = new com.tplink.apps.data.internet.wan.model.IPv4Wan
            r1 = r15
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = r15
            r15 = r16
            r16 = 16383(0x3fff, float:2.2957E-41)
            r17 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r1 = r0.K
            r2 = r18
            r2.setWanConnectType(r1)
            boolean r1 = r0.P
            if (r1 == 0) goto L_0x0033
            boolean r1 = r0.M
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setEnablePing(r1)
        L_0x0033:
            java.lang.String r1 = r0.K
            int r3 = r1.hashCode()
            switch(r3) {
                case -2081758056: goto L_0x0088;
                case -1322525251: goto L_0x007b;
                case -1011595271: goto L_0x0078;
                case -285428441: goto L_0x006b;
                case 109850: goto L_0x0065;
                case 3269186: goto L_0x0056;
                case 3447932: goto L_0x004a;
                case 106882118: goto L_0x003d;
                default: goto L_0x003c;
            }
        L_0x003c:
            goto L_0x0094
        L_0x003d:
            java.lang.String r3 = "pppoe"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0046
            goto L_0x0094
        L_0x0046:
            r0.U1(r2)
            goto L_0x0094
        L_0x004a:
            java.lang.String r3 = "pptp"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0053
            goto L_0x0094
        L_0x0053:
            o7.v r1 = r0.f31428u
            goto L_0x0061
        L_0x0056:
            java.lang.String r3 = "l2tp"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x005f
            goto L_0x0094
        L_0x005f:
            o7.v r1 = r0.f31427t
        L_0x0061:
            r0.T1(r2, r1)
            goto L_0x0094
        L_0x0065:
            java.lang.String r3 = "ocn"
        L_0x0067:
            r1.equals(r3)
            goto L_0x0094
        L_0x006b:
            java.lang.String r3 = "dynamic_ip"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0074
            goto L_0x0094
        L_0x0074:
            r0.S1(r2)
            goto L_0x0094
        L_0x0078:
            java.lang.String r3 = "v6_plus"
            goto L_0x0067
        L_0x007b:
            java.lang.String r3 = "dslite"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0084
            goto L_0x0094
        L_0x0084:
            r0.R1(r2)
            goto L_0x0094
        L_0x0088:
            java.lang.String r3 = "static_ip"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            r0.V1(r2)
        L_0x0094:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.internet.wan.view.InternetIPv4SettingFragment.W1():com.tplink.apps.data.internet.wan.model.IPv4Wan");
    }

    private final void X1(TPTextField tPTextField, SpannableString spannableString) {
        if (Y1().r0()) {
            B2(tPTextField, spannableString);
            return;
        }
        tPTextField.setError((CharSequence) getString(c.d.mp_wl_invaild_notice, getString(c.d.mp_wl_common_ip_address)));
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel Y1() {
        return (InternetProfileSettingViewModel) this.f31422o.getValue();
    }

    private final String Z1() {
        String str = this.K;
        switch (str.hashCode()) {
            case -2081758056:
                if (!str.equals("static_ip")) {
                    return null;
                }
                break;
            case -285428441:
                if (!str.equals("dynamic_ip")) {
                    return null;
                }
                break;
            case 3269186:
                if (!str.equals("l2tp")) {
                    return null;
                }
                return getString(c.d.mp_wl_mtu_invalid_params_with_range, 576, 1460);
            case 3447932:
                if (!str.equals("pptp")) {
                    return null;
                }
                return getString(c.d.mp_wl_mtu_invalid_params_with_range, 576, 1420);
            case 106882118:
                if (!str.equals("pppoe")) {
                    return null;
                }
                return getString(c.d.mp_wl_mtu_invalid_params_with_range, 576, 1492);
            default:
                return null;
        }
        return getString(c.d.mp_wl_mtu_invalid_params_with_range, 576, 1500);
    }

    private final SpannableString b2() {
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.d.mp_wl_ipv4_wan_dns_conflict_with_lan_dns;
        String string = getString(c.d.mp_wl_dhcp_server);
        f0.o(string, "getString(R.string.mp_wl_dhcp_server)");
        return H2.q(requireContext, i10, string, "sans-serif-medium", true, b.e.tpds_color_error, c.d.mp_color_error_alpha_70, new b0(this));
    }

    /* access modifiers changed from: private */
    public static final void c2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        f0.p(internetIPv4SettingFragment, "this$0");
        BaseMvvmFragment.W0(internetIPv4SettingFragment, "tplink://modular.platform/feature/lan/ip/dhcp", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    private final SpannableString d2() {
        com.tplink.apps.extensions.spannable.a H2 = com.tplink.apps.extensions.spannable.a.H();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        int i10 = c.d.mp_wl_ipv4_wan_ip_conflict_with_lan_ip;
        String string = getString(c.d.mp_wl_lan_ip);
        f0.o(string, "getString(R.string.mp_wl_lan_ip)");
        return H2.q(requireContext, i10, string, "sans-serif-medium", true, b.e.tpds_color_error, c.d.mp_color_error_alpha_70, new j0(this));
    }

    /* access modifiers changed from: private */
    public static final void e2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        f0.p(internetIPv4SettingFragment, "this$0");
        BaseMvvmFragment.W0(internetIPv4SettingFragment, "tplink://modular.platform/feature/more/lan/ip/lanip", (Bundle) null, (Integer) null, 6, (Object) null);
    }

    private final void f2(String str, boolean z10) {
        InternetConnectionTypeFragment a10 = InternetConnectionTypeFragment.E3.a(z10 ? c.d.mp_wl_internet_connection_type : c.d.mp_wl_secondary_connection, Y1().S(z10), str);
        a10.B3(new k0(z10, this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetConnectionTypeFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void g2(boolean z10, InternetIPv4SettingFragment internetIPv4SettingFragment, String str) {
        f0.p(internetIPv4SettingFragment, "this$0");
        f0.p(str, "connectType");
        if (z10) {
            internetIPv4SettingFragment.K = str;
            internetIPv4SettingFragment.F2(str);
        } else {
            internetIPv4SettingFragment.L = str;
            internetIPv4SettingFragment.I2(str);
        }
        internetIPv4SettingFragment.Y1().b1(internetIPv4SettingFragment.z2(), internetIPv4SettingFragment.W1());
    }

    private final void h2(boolean z10, boolean z11) {
        InternetDnsAddressFragment a10 = InternetDnsAddressFragment.M4.a(true, z11, z10 ? this.f31432y : this.A, z10 ? this.f31433z : this.B, Y1().H0());
        a10.c4(new d0(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetDnsAddressFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void i2(InternetIPv4SettingFragment internetIPv4SettingFragment, boolean z10, String str, String str2) {
        TPTwoLineItemView tPTwoLineItemView;
        f0.p(internetIPv4SettingFragment, "this$0");
        int i10 = z10 ? c.d.mp_wl_auto : c.d.mp_wl_manual;
        if (f0.g(internetIPv4SettingFragment.K, "dynamic_ip")) {
            internetIPv4SettingFragment.f31430w = z10;
            if (str == null) {
                str = "";
            }
            internetIPv4SettingFragment.f31432y = str;
            if (str2 == null) {
                str2 = "";
            }
            internetIPv4SettingFragment.f31433z = str2;
            o7.s sVar = internetIPv4SettingFragment.f31424q;
            f0.m(sVar);
            tPTwoLineItemView = sVar.f33988c;
        } else {
            if (f0.g(internetIPv4SettingFragment.K, "pppoe")) {
                internetIPv4SettingFragment.f31431x = z10;
                if (str == null) {
                    str = "";
                }
                internetIPv4SettingFragment.A = str;
                if (str2 == null) {
                    str2 = "";
                }
                internetIPv4SettingFragment.B = str2;
                w wVar = internetIPv4SettingFragment.f31426s;
                f0.m(wVar);
                tPTwoLineItemView = wVar.f34018g;
            }
            internetIPv4SettingFragment.Y1().b1(internetIPv4SettingFragment.z2(), internetIPv4SettingFragment.W1());
        }
        tPTwoLineItemView.setContentText(i10);
        internetIPv4SettingFragment.Y1().b1(internetIPv4SettingFragment.z2(), internetIPv4SettingFragment.W1());
    }

    private final void j2() {
        InternetPPPoEAdvanceFragment a10 = InternetPPPoEAdvanceFragment.E3.a(this.C, this.H, this.I, Y1().H0());
        a10.F3(new c0(this));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        f0.o(parentFragmentManager, "parentFragmentManager");
        a10.show(parentFragmentManager, InternetPPPoEAdvanceFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void k2(InternetIPv4SettingFragment internetIPv4SettingFragment, boolean z10, String str, String str2) {
        f0.p(internetIPv4SettingFragment, "this$0");
        internetIPv4SettingFragment.C = z10;
        if (str == null) {
            str = "";
        }
        internetIPv4SettingFragment.H = str;
        if (str2 == null) {
            str2 = "";
        }
        internetIPv4SettingFragment.I = str2;
        internetIPv4SettingFragment.Y1().b1(internetIPv4SettingFragment.z2(), internetIPv4SettingFragment.W1());
    }

    private final void l2(boolean z10) {
        o7.r rVar = this.f31429v;
        f0.m(rVar);
        rVar.f33983d.setVisibility(Y1().p0() ? 0 : 8);
        o7.r rVar2 = this.f31429v;
        f0.m(rVar2);
        rVar2.f33984e.setActionCheckedChangeListener(new b(this));
        o7.r rVar3 = this.f31429v;
        f0.m(rVar3);
        rVar3.f33984e.setEnabled(!z10);
        o7.r rVar4 = this.f31429v;
        f0.m(rVar4);
        rVar4.f33982c.addTextChangedListener(new c(this));
        o7.r rVar5 = this.f31429v;
        f0.m(rVar5);
        rVar5.f33982c.setEnabled(!z10);
    }

    private final void m2(boolean z10) {
        o7.s sVar = this.f31424q;
        f0.m(sVar);
        sVar.f33988c.setContentText(this.f31430w ? c.d.mp_wl_auto : c.d.mp_wl_manual);
        o7.s sVar2 = this.f31424q;
        f0.m(sVar2);
        sVar2.f33988c.setOnClickListener(new a0(this));
    }

    /* access modifiers changed from: private */
    public static final void n2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initDynamicIPView$lambda$4", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.h2(true, internetIPv4SettingFragment.f31430w);
        }
    }

    private final void o2(v vVar, boolean z10) {
        f0.m(vVar);
        vVar.f34010l.addTextChangedListener(new d(vVar, this));
        vVar.f34010l.setEnabled(!z10);
        vVar.f34004f.addTextChangedListener(new e(vVar, this));
        vVar.f34004f.setEnabled(!z10);
        vVar.f34011m.addTextChangedListener(new f(vVar, this));
        vVar.f34011m.setEnabled(!z10);
        vVar.f34008j.setOnClickListener(new e0(this));
        vVar.f34008j.setEnabled(!z10);
        vVar.f34003e.addTextChangedListener(new g(vVar, this));
        vVar.f34003e.setEnabled(!z10);
        vVar.f34009k.addTextChangedListener(new h(vVar, this));
        vVar.f34009k.setEnabled(!z10);
        vVar.f34001c.addTextChangedListener(new i(vVar, this));
        vVar.f34001c.setEnabled(!z10);
        vVar.f34002d.addTextChangedListener(new j(vVar, this));
        vVar.f34002d.setEnabled(!z10);
        vVar.f34005g.addTextChangedListener(new k(vVar, this));
        vVar.f34005g.setEnabled(!z10);
    }

    /* access modifiers changed from: private */
    public static final void p2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initL2tpPptpView$lambda$7", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.f2(internetIPv4SettingFragment.L, false);
        }
    }

    private final void q2(boolean z10) {
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        hVar.f33917n.addTextChangedListener(new l(this));
        o7.h hVar2 = this.f31423p;
        f0.m(hVar2);
        hVar2.f33917n.setEnabled(!z10);
    }

    private final void r2(boolean z10) {
        w wVar = this.f31426s;
        f0.m(wVar);
        wVar.f34020i.addTextChangedListener(new m(this));
        w wVar2 = this.f31426s;
        f0.m(wVar2);
        wVar2.f34020i.setEnabled(!z10);
        w wVar3 = this.f31426s;
        f0.m(wVar3);
        wVar3.f34019h.addTextChangedListener(new n(this));
        w wVar4 = this.f31426s;
        f0.m(wVar4);
        wVar4.f34019h.setEnabled(!z10);
        w wVar5 = this.f31426s;
        f0.m(wVar5);
        wVar5.f34018g.setOnClickListener(new g0(this));
        w wVar6 = this.f31426s;
        f0.m(wVar6);
        wVar6.f34016e.setOnClickListener(new h0(this));
        w wVar7 = this.f31426s;
        f0.m(wVar7);
        wVar7.f34015d.setVisibility(Y1().F0() ? 0 : 8);
        w wVar8 = this.f31426s;
        f0.m(wVar8);
        wVar8.f34018g.setContentText(this.f31431x ? c.d.mp_wl_auto : c.d.mp_wl_manual);
    }

    /* access modifiers changed from: private */
    public static final void s2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initPPPoEView$lambda$5", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.h2(false, internetIPv4SettingFragment.f31431x);
        }
    }

    /* access modifiers changed from: private */
    public static final void t2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initPPPoEView$lambda$6", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.j2();
        }
    }

    private final void u2(boolean z10) {
        x xVar = this.f31425r;
        f0.m(xVar);
        xVar.f34024d.addTextChangedListener(new o(this));
        x xVar2 = this.f31425r;
        f0.m(xVar2);
        xVar2.f34024d.setEnabled(!z10);
        x xVar3 = this.f31425r;
        f0.m(xVar3);
        xVar3.f34022b.addTextChangedListener(new p(this));
        x xVar4 = this.f31425r;
        f0.m(xVar4);
        xVar4.f34022b.setEnabled(!z10);
        x xVar5 = this.f31425r;
        f0.m(xVar5);
        xVar5.f34026f.addTextChangedListener(new q(this));
        x xVar6 = this.f31425r;
        f0.m(xVar6);
        xVar6.f34026f.setEnabled(!z10);
        x xVar7 = this.f31425r;
        f0.m(xVar7);
        xVar7.f34023c.addTextChangedListener(new r(this));
        x xVar8 = this.f31425r;
        f0.m(xVar8);
        xVar8.f34023c.setEnabled(!z10);
        x xVar9 = this.f31425r;
        f0.m(xVar9);
        xVar9.f34025e.addTextChangedListener(new s(this));
        x xVar10 = this.f31425r;
        f0.m(xVar10);
        xVar10.f34025e.setEnabled(!z10);
    }

    private final void v2() {
        Button button;
        TPSingleLineItemView tPSingleLineItemView;
        TPSingleLineItemView tPSingleLineItemView2;
        TPSwitch actionSwitch;
        boolean H0 = Y1().H0();
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        hVar.f33910g.setOnClickListener(new l0(this));
        u2(H0);
        m2(H0);
        r2(H0);
        o2(this.f31427t, H0);
        o2(this.f31428u, H0);
        l2(H0);
        q2(H0);
        o7.h hVar2 = this.f31423p;
        f0.m(hVar2);
        hVar2.f33912i.getActionSwitch().setEnabled(!H0);
        o7.h hVar3 = this.f31423p;
        f0.m(hVar3);
        boolean z10 = true;
        hVar3.f33910g.setEnabled(!H0);
        o7.h hVar4 = this.f31423p;
        if (!(hVar4 == null || (tPSingleLineItemView2 = hVar4.f33912i) == null || (actionSwitch = tPSingleLineItemView2.getActionSwitch()) == null)) {
            actionSwitch.setOnUserCheckedChangeListener(new t(this));
        }
        o7.h hVar5 = this.f31423p;
        TPConstraintCardView tPConstraintCardView = hVar5 != null ? hVar5.f33915l : null;
        if (tPConstraintCardView != null) {
            int i10 = 0;
            if (!Y1().O0() && !Y1().C0()) {
                z10 = false;
            }
            if (!z10) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
        }
        o7.h hVar6 = this.f31423p;
        if (!(hVar6 == null || (tPSingleLineItemView = hVar6.f33916m) == null)) {
            tPSingleLineItemView.setOnClickListener(new m0(this));
        }
        o7.h hVar7 = this.f31423p;
        if (!(hVar7 == null || (button = hVar7.f33914k) == null)) {
            button.setOnClickListener(new n0(this));
        }
        M2(Y1().d0());
        Y1().b1(z2(), W1());
    }

    /* access modifiers changed from: private */
    public static final void w2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.f2(internetIPv4SettingFragment.K, true);
        }
    }

    /* access modifiers changed from: private */
    public static final void x2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            InternetProfileAdvancedFragment.a aVar = InternetProfileAdvancedFragment.f31491w3;
            VlanInfo P2 = internetIPv4SettingFragment.Y1().P();
            MacClone macClone = null;
            VlanInfo copy$default = P2 != null ? VlanInfo.copy$default(P2, (Boolean) null, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, 31, (Object) null) : null;
            MacClone N = internetIPv4SettingFragment.Y1().N();
            if (N != null) {
                macClone = MacClone.copy$default(N, (Boolean) null, (String) null, (String) null, 7, (Object) null);
            }
            InternetProfileAdvancedFragment a10 = aVar.a(copy$default, macClone);
            FragmentManager parentFragmentManager = internetIPv4SettingFragment.getParentFragmentManager();
            f0.o(parentFragmentManager, "parentFragmentManager");
            a10.show(parentFragmentManager, InternetProfileAdvancedFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public static final void y2(InternetIPv4SettingFragment internetIPv4SettingFragment, View view) {
        if (X == null) {
            X = new sb.c();
        }
        if (!X.b(sb.d.b("com/tplink/apps/feature/internet/wan/view/InternetIPv4SettingFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(internetIPv4SettingFragment, "this$0");
            internetIPv4SettingFragment.G2(internetIPv4SettingFragment.Y1().g0());
        }
    }

    /* access modifiers changed from: private */
    public final boolean z2() {
        if (Y1().n0(this.K) || Y1().x0(((o7.h) N0()).f33912i.I())) {
            return true;
        }
        if (f0.g(this.K, "dynamic_ip")) {
            InternetProfileSettingViewModel Y1 = Y1();
            boolean z10 = this.f31430w;
            String str = this.f31432y;
            String str2 = this.f31433z;
            o7.h hVar = this.f31423p;
            f0.m(hVar);
            return Y1.t0(z10, str, str2, P1(hVar.f33917n.getText()));
        } else if (f0.g(this.K, "pppoe")) {
            InternetProfileSettingViewModel Y12 = Y1();
            boolean z11 = this.f31431x;
            String str3 = this.A;
            String str4 = this.B;
            o7.h hVar2 = this.f31423p;
            f0.m(hVar2);
            if (Y12.t0(z11, str3, str4, P1(hVar2.f33917n.getText()))) {
                return true;
            }
            InternetProfileSettingViewModel Y13 = Y1();
            w wVar = this.f31426s;
            f0.m(wVar);
            String text = wVar.f34020i.getText();
            w wVar2 = this.f31426s;
            f0.m(wVar2);
            String text2 = wVar2.f34019h.getText();
            boolean z12 = this.C;
            String str5 = this.I;
            String str6 = this.H;
            o7.h hVar3 = this.f31423p;
            f0.m(hVar3);
            return Y13.E0(text, text2, z12, str5, str6, P1(hVar3.f33917n.getText()));
        } else if (f0.g(this.K, "static_ip")) {
            InternetProfileSettingViewModel Y14 = Y1();
            x xVar = this.f31425r;
            f0.m(xVar);
            String text3 = xVar.f34024d.getText();
            x xVar2 = this.f31425r;
            f0.m(xVar2);
            String text4 = xVar2.f34026f.getText();
            x xVar3 = this.f31425r;
            f0.m(xVar3);
            String text5 = xVar3.f34022b.getText();
            x xVar4 = this.f31425r;
            f0.m(xVar4);
            String text6 = xVar4.f34023c.getText();
            x xVar5 = this.f31425r;
            f0.m(xVar5);
            String text7 = xVar5.f34025e.getText();
            o7.h hVar4 = this.f31423p;
            f0.m(hVar4);
            return Y14.K0(text3, text4, text5, text6, text7, P1(hVar4.f33917n.getText()));
        } else if (f0.g(this.K, "l2tp")) {
            InternetProfileSettingViewModel Y15 = Y1();
            v vVar = this.f31427t;
            f0.m(vVar);
            String text8 = vVar.f34010l.getText();
            v vVar2 = this.f31427t;
            f0.m(vVar2);
            String text9 = vVar2.f34004f.getText();
            v vVar3 = this.f31427t;
            f0.m(vVar3);
            String text10 = vVar3.f34011m.getText();
            String str7 = this.L;
            v vVar4 = this.f31427t;
            f0.m(vVar4);
            String text11 = vVar4.f34003e.getText();
            v vVar5 = this.f31427t;
            f0.m(vVar5);
            String text12 = vVar5.f34009k.getText();
            v vVar6 = this.f31427t;
            f0.m(vVar6);
            String text13 = vVar6.f34001c.getText();
            v vVar7 = this.f31427t;
            f0.m(vVar7);
            String text14 = vVar7.f34002d.getText();
            v vVar8 = this.f31427t;
            f0.m(vVar8);
            String text15 = vVar8.f34005g.getText();
            o7.h hVar5 = this.f31423p;
            f0.m(hVar5);
            return Y15.y0(text8, text9, text10, str7, text11, text12, text13, text14, text15, P1(hVar5.f33917n.getText()));
        } else if (f0.g(this.K, "pptp")) {
            InternetProfileSettingViewModel Y16 = Y1();
            v vVar9 = this.f31428u;
            f0.m(vVar9);
            String text16 = vVar9.f34010l.getText();
            v vVar10 = this.f31428u;
            f0.m(vVar10);
            String text17 = vVar10.f34004f.getText();
            v vVar11 = this.f31428u;
            f0.m(vVar11);
            String text18 = vVar11.f34011m.getText();
            String str8 = this.L;
            v vVar12 = this.f31428u;
            f0.m(vVar12);
            String text19 = vVar12.f34003e.getText();
            v vVar13 = this.f31428u;
            f0.m(vVar13);
            String text20 = vVar13.f34009k.getText();
            v vVar14 = this.f31428u;
            f0.m(vVar14);
            String text21 = vVar14.f34001c.getText();
            v vVar15 = this.f31428u;
            f0.m(vVar15);
            String text22 = vVar15.f34002d.getText();
            v vVar16 = this.f31428u;
            f0.m(vVar16);
            String text23 = vVar16.f34005g.getText();
            o7.h hVar6 = this.f31423p;
            f0.m(hVar6);
            return Y16.y0(text16, text17, text18, str8, text19, text20, text21, text22, text23, P1(hVar6.f33917n.getText()));
        } else if (!f0.g(this.K, "dslite")) {
            return true;
        } else {
            InternetProfileSettingViewModel Y17 = Y1();
            o7.r rVar = this.f31429v;
            f0.m(rVar);
            boolean I2 = rVar.f33984e.I();
            o7.r rVar2 = this.f31429v;
            f0.m(rVar2);
            return Y17.s0(I2, rVar2.f33982c.getText());
        }
    }

    public final void E2(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.W = zVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: Q1 */
    public o7.h q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        o7.h d10 = o7.h.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
        this.f31423p = d10;
        f0.m(d10);
        this.f31424q = d10.f33908e;
        o7.h hVar = this.f31423p;
        f0.m(hVar);
        this.f31425r = hVar.f33921r;
        o7.h hVar2 = this.f31423p;
        f0.m(hVar2);
        this.f31426s = hVar2.f33919p;
        o7.h hVar3 = this.f31423p;
        f0.m(hVar3);
        this.f31427t = hVar3.f33913j;
        o7.h hVar4 = this.f31423p;
        f0.m(hVar4);
        this.f31428u = hVar4.f33920q;
        o7.h hVar5 = this.f31423p;
        f0.m(hVar5);
        this.f31429v = hVar5.f33907d;
        return this.f31423p;
    }

    @NotNull
    public final z a2() {
        z zVar = this.W;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        v2();
        Y1().T().j(getViewLifecycleOwner(), new i0(new InternetIPv4SettingFragment$subscribeViewModel$1(this)));
    }
}
