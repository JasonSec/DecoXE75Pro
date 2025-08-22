package com.tplink.tpm5.component.more.vpn.adapter.client;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.qh;
import gk.rh;
import gk.sh;
import gk.th;
import gk.uh;
import gk.vh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ub.b;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\nRVY\\^\u0001acfB?\u0012\u0006\u0010T\u001a\u00020Q\u0012\u0006\u0010X\u001a\u00020U\u0012\u0006\u0010[\u001a\u00020I\u0012\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0E\u0012\u0006\u0010`\u001a\u000201\u0012\u0006\u0010b\u001a\u000201¢\u0006\u0006\b\u0001\u0010\u0001J\u0014\u0010\u0006\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u00060\u0007R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\n\u001a\u00060\tR\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\f\u001a\u00060\u000bR\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0014\u0010\u0015\u001a\u00060\u0014R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0014\u0010\u001b\u001a\u00020\u00182\n\u0010\u001a\u001a\u00060\u0007R\u00020\u0000H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020 2\u0006\u0010\"\u001a\u00020!H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0012\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020!2\u0006\u0010+\u001a\u00020!H\u0002J\u0010\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020!H\u0002J\b\u00102\u001a\u000201H\u0002J\b\u00103\u001a\u00020\u0018H\u0002J\b\u00104\u001a\u00020\u0018H\u0002J\u0010\u00106\u001a\u0002052\u0006\u0010\"\u001a\u00020!H\u0016J\b\u00107\u001a\u00020!H\u0016J\u0010\u00108\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0016J\u0018\u0010:\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u00109\u001a\u00020!H\u0016J\u0018\u0010;\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016J\u000e\u0010=\u001a\u00020\u00182\u0006\u0010<\u001a\u00020/J\u000e\u0010?\u001a\u00020\u00182\u0006\u0010>\u001a\u00020/J\u0016\u0010B\u001a\u00020\u00182\u0006\u0010@\u001a\u0002012\u0006\u0010A\u001a\u000201J\u000e\u0010D\u001a\u00020\u00182\u0006\u0010C\u001a\u000201J\u0014\u0010G\u001a\u00020\u00182\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0EJ\u0006\u0010H\u001a\u00020\u000eJ\u0006\u0010J\u001a\u00020IJ\u0006\u0010K\u001a\u00020/J\u0006\u0010L\u001a\u00020/J\u0006\u0010M\u001a\u000201J\u000e\u0010P\u001a\u00020\u00182\u0006\u0010O\u001a\u00020NR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010`\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010b\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010e\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\bf\u0010dR\u0014\u0010i\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010dR\u0014\u0010k\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\bj\u0010dR\u0014\u0010m\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010dR$\u0010r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0nj\b\u0012\u0004\u0012\u00020\u000e`o8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010qR$\u0010t\u001a\u0012\u0012\u0004\u0012\u00020\u000e0nj\b\u0012\u0004\u0012\u00020\u000e`o8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010qR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010dR\u0016\u0010{\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010<\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010zR\u0016\u0010~\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010zR\u0016\u0010>\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010zR\u0017\u0010C\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010_R\u0017\u0010A\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010_R\u0017\u0010@\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010_R \u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$d;", "V", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$h;", "f0", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$a;", "Q", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$b;", "S", "Lub/b;", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "searchAdapter", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$i;", "N", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "G", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$g;", "d0", "Lgk/qh;", "binding", "Lkotlin/d1;", "U", "holder", "e0", "Lgk/vh;", "l0", "Landroid/text/SpannableString;", "C", "Lgk/rh;", "", "position", "a0", "Landroid/graphics/drawable/RotateDrawable;", "M", "Landroid/graphics/drawable/Drawable;", "testDrawable", "Landroid/animation/ObjectAnimator;", "L", "", "pingDelay", "", "I", "J", "", "H", "", "i0", "s0", "n0", "", "getItemId", "getItemCount", "getItemViewType", "viewType", "onCreateViewHolder", "onBindViewHolder", "type", "q0", "fileName", "r0", "isRefreshed", "isRefresh", "o0", "isTesting", "m0", "", "serverList", "p0", "E", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "P", "K", "F", "j0", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$f;", "listener", "k0", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "b", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "c", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "settings", "d", "Ljava/util/List;", "e", "Z", "isAddServer", "f", "isMultiTypeSupported", "g", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "tabView", "h", "configView", "i", "uploadView", "j", "cardSearchView", "k", "commonSearchView", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "itemViewList", "m", "searchServerList", "n", "Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$f;", "o", "server", "p", "Ljava/lang/String;", "name", "q", "r", "protocol", "s", "t", "u", "v", "w", "Lub/b;", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;Ljava/util/List;ZZ)V", "x", "ItemViewType", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartyServerConfigAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull
    private static final String A = "OpenVPN-Config.ovpn";
    private static final int B = 0;
    private static final int C = 100;
    private static final int D = 200;
    private static final int E = 300;
    private static final int F = 400;
    private static final int G = 1000;
    private static sb.c H = null;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final c f69294x = new c((u) null);

    /* renamed from: y  reason: collision with root package name */
    private static final int f69295y = 64;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private static final String f69296z = "^[a-zA-Z0-9`%\\-~!#$^()_'{} @&]{1,64}$";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f69297a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final FragmentManager f69298b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ServerSettingBean f69299c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private List<ThirdPartyServerBean> f69300d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f69301e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f69302f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ThirdPartyServerBean f69303g = new ThirdPartyServerBean(-4, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, v.g.f6263r, (u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ThirdPartyServerBean f69304h = new ThirdPartyServerBean(-1, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, v.g.f6263r, (u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final ThirdPartyServerBean f69305i = new ThirdPartyServerBean(-2, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, v.g.f6263r, (u) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ThirdPartyServerBean f69306j = new ThirdPartyServerBean(-3, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, v.g.f6263r, (u) null);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final ThirdPartyServerBean f69307k = new ThirdPartyServerBean(-5, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, 0, v.g.f6263r, (u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<ThirdPartyServerBean> f69308l = new ArrayList<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final ArrayList<ThirdPartyServerBean> f69309m = new ArrayList<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public f f69310n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public ThirdPartyServerBean f69311o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public String f69312p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private String f69313q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public String f69314r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public String f69315s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public boolean f69316t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f69317u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f69318v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private ub.b<ThirdPartyServerBean> f69319w;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$ItemViewType;", "", "Companion", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    @Retention(RetentionPolicy.RUNTIME)
    private @interface ItemViewType {
        public static final int CARD_SEARCH_VIEW = -3;
        public static final int COMMON_SEARCH_VIEW = -5;
        public static final int CONFIG_VIEW = -1;
        @NotNull
        public static final a Companion = a.f69320a;
        public static final int ITEM_VIEW = 0;
        public static final int TAB_VIEW = -4;
        public static final int UPLOAD_VIEW = -2;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$ItemViewType$a;", "", "", "b", "I", "ITEM_VIEW", "c", "CONFIG_VIEW", "d", "UPLOAD_VIEW", "e", "CARD_SEARCH_VIEW", "f", "TAB_VIEW", "g", "COMMON_SEARCH_VIEW", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f69320a = new a();

            /* renamed from: b  reason: collision with root package name */
            public static final int f69321b = 0;

            /* renamed from: c  reason: collision with root package name */
            public static final int f69322c = -1;

            /* renamed from: d  reason: collision with root package name */
            public static final int f69323d = -2;

            /* renamed from: e  reason: collision with root package name */
            public static final int f69324e = -3;

            /* renamed from: f  reason: collision with root package name */
            public static final int f69325f = -4;

            /* renamed from: g  reason: collision with root package name */
            public static final int f69326g = -5;

            private a() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/sh;", "I", "Lgk/sh;", "S", "()Lgk/sh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/sh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class a extends RecyclerView.a0 {
        @NotNull
        private final sh I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, sh shVar) {
            super(shVar.getRoot());
            f0.p(shVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = shVar;
        }

        @NotNull
        public final sh S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/th;", "I", "Lgk/th;", "S", "()Lgk/th;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/th;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        @NotNull
        private final th I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, th thVar) {
            super(thVar.getRoot());
            f0.p(thVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = thVar;
        }

        @NotNull
        public final th S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$c;", "", "", "FILE_NAME", "Ljava/lang/String;", "NAME_REX", "", "PING_DELAY_0", "I", "PING_DELAY_100", "PING_DELAY_1000", "PING_DELAY_200", "PING_DELAY_300", "PING_DELAY_400", "VALID_LENGTH", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$d;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/qh;", "I", "Lgk/qh;", "S", "()Lgk/qh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/qh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class d extends RecyclerView.a0 {
        @NotNull
        private final qh I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, qh qhVar) {
            super(qhVar.getRoot());
            f0.p(qhVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = qhVar;
        }

        @NotNull
        public final qh S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$e;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/rh;", "I", "Lgk/rh;", "S", "()Lgk/rh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/rh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class e extends RecyclerView.a0 {
        @NotNull
        private final rh I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, rh rhVar) {
            super(rhVar.getRoot());
            f0.p(rhVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = rhVar;
        }

        @NotNull
        public final rh S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0016\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\u0002H&J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH&J\b\u0010\u0012\u001a\u00020\u0002H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$f;", "", "Lkotlin/d1;", "f", "", "isSaveEnable", "a", "", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "serverList", "d", "", "vendors", "type", "g", "b", "server", "e", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface f {
        void a(boolean z10);

        void b();

        void c();

        void d(@NotNull List<ThirdPartyServerBean> list);

        void e(@NotNull ThirdPartyServerBean thirdPartyServerBean);

        void f();

        void g(@NotNull String str, @NotNull String str2);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$g;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/uh;", "I", "Lgk/uh;", "S", "()Lgk/uh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/uh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class g extends RecyclerView.a0 {
        @NotNull
        private final uh I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, uh uhVar) {
            super(uhVar.getRoot());
            f0.p(uhVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = uhVar;
        }

        @NotNull
        public final uh S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$h;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lgk/vh;", "I", "Lgk/vh;", "S", "()Lgk/vh;", "binding", "view", "<init>", "(Lcom/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter;Lgk/vh;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public final class h extends RecyclerView.a0 {
        @NotNull
        private final vh I;
        final /* synthetic */ ThirdPartyServerConfigAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(@NotNull ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, vh vhVar) {
            super(vhVar.getRoot());
            f0.p(vhVar, "view");
            this.J = thirdPartyServerConfigAdapter;
            this.I = vhVar;
        }

        @NotNull
        public final vh S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$i", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class i implements TPMaterialSearchView.f {
        i() {
        }

        public boolean onQueryTextChange(@Nullable String str) {
            return false;
        }

        public boolean onQueryTextSubmit(@Nullable String str) {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J,\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$j", "Lub/b$a;", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "model", "Lub/c;", "viewHolder", "", "type", "position", "Lkotlin/d1;", "d", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class j implements b.a<ThirdPartyServerBean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyServerConfigAdapter f69327a;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$j$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements View.OnAttachStateChangeListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ThirdPartyServerConfigAdapter f69328a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<ObjectAnimator> f69329b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ RotateDrawable f69330c;

            a(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, Ref.ObjectRef<ObjectAnimator> objectRef, RotateDrawable rotateDrawable) {
                this.f69328a = thirdPartyServerConfigAdapter;
                this.f69329b = objectRef;
                this.f69330c = rotateDrawable;
            }

            public void onViewAttachedToWindow(@NotNull View view) {
                f0.p(view, "v");
                if (this.f69328a.f69316t) {
                    this.f69329b.element = this.f69328a.L(this.f69330c);
                    ObjectAnimator objectAnimator = (ObjectAnimator) this.f69329b.element;
                    if (objectAnimator != null) {
                        objectAnimator.start();
                    }
                }
            }

            public void onViewDetachedFromWindow(@NotNull View view) {
                f0.p(view, "v");
                ObjectAnimator objectAnimator = (ObjectAnimator) this.f69329b.element;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.f69329b.element = null;
            }
        }

        j(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter) {
            this.f69327a = thirdPartyServerConfigAdapter;
        }

        public int c(int i10) {
            return R.layout.item_third_party_item_view;
        }

        /* renamed from: d */
        public void b(@Nullable ThirdPartyServerBean thirdPartyServerBean, @Nullable ub.c cVar, int i10, int i11) {
            TPTwoLineItemView tPTwoLineItemView;
            RotateDrawable x10 = this.f69327a.M();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (cVar != null && (tPTwoLineItemView = (TPTwoLineItemView) cVar.T(R.id.line_item)) != null) {
                ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter = this.f69327a;
                tPTwoLineItemView.setActionMode(1);
                tPTwoLineItemView.getActionRadio().setClickable(false);
                if (thirdPartyServerBean != null) {
                    tPTwoLineItemView.setTitleText(thirdPartyServerBean.getDisplayName());
                    tPTwoLineItemView.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(thirdPartyServerConfigAdapter.f69297a, 6.0f));
                    if (thirdPartyServerConfigAdapter.f69316t) {
                        T w10 = thirdPartyServerConfigAdapter.L(x10);
                        objectRef.element = w10;
                        if (w10 != null) {
                            w10.start();
                        }
                        tPTwoLineItemView.setContentText((int) R.string.vpn_client_testing);
                        tPTwoLineItemView.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(x10, (Drawable) null, (Drawable) null, (Drawable) null);
                    } else {
                        ObjectAnimator objectAnimator = (ObjectAnimator) objectRef.element;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        objectRef.element = null;
                        tPTwoLineItemView.setContentText(thirdPartyServerConfigAdapter.I(thirdPartyServerBean.getPingDelay()));
                        tPTwoLineItemView.getContent().setContentDescription(thirdPartyServerConfigAdapter.H((int) thirdPartyServerBean.getPingDelay()));
                        tPTwoLineItemView.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    }
                    tPTwoLineItemView.addOnAttachStateChangeListener(new a(thirdPartyServerConfigAdapter, objectRef, x10));
                    tPTwoLineItemView.setActionChecked(f0.g(thirdPartyServerConfigAdapter.f69311o.getDisplayName(), thirdPartyServerBean.getDisplayName()));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$k", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class k implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyServerConfigAdapter f69331a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ qh f69332b;

        k(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, qh qhVar) {
            this.f69331a = thirdPartyServerConfigAdapter;
            this.f69332b = qhVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x007d  */
        /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(@org.jetbrains.annotations.Nullable android.text.Editable r5) {
            /*
                r4 = this;
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r0 = r4.f69331a
                java.lang.String r1 = java.lang.String.valueOf(r5)
                r0.f69312p = r1
                r0 = 0
                r1 = 1
                if (r5 == 0) goto L_0x0016
                int r5 = r5.length()
                if (r5 != 0) goto L_0x0014
                goto L_0x0016
            L_0x0014:
                r5 = r0
                goto L_0x0017
            L_0x0016:
                r5 = r1
            L_0x0017:
                r2 = 0
                if (r5 == 0) goto L_0x0022
            L_0x001a:
                gk.qh r5 = r4.f69332b
                com.tplink.design.text.TPTextField r5 = r5.f84748f
                r5.setError((java.lang.CharSequence) r2)
                goto L_0x0075
            L_0x0022:
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r5 = r4.f69331a
                java.lang.String r5 = r5.f69312p
                int r5 = r5.length()
                r3 = 64
                if (r5 > r3) goto L_0x0059
                java.lang.String r5 = "^[a-zA-Z0-9`%\\-~!#$^()_'{} @&]{1,64}$"
                java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r0 = r4.f69331a
                java.lang.String r0 = r0.f69312p
                java.util.regex.Matcher r5 = r5.matcher(r0)
                boolean r5 = r5.matches()
                if (r5 == 0) goto L_0x0047
                goto L_0x001a
            L_0x0047:
                gk.qh r5 = r4.f69332b
                com.tplink.design.text.TPTextField r5 = r5.f84748f
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r0 = r4.f69331a
                android.content.Context r0 = r0.f69297a
                r1 = 2131953136(0x7f1305f0, float:1.9542734E38)
                java.lang.String r0 = r0.getString(r1)
                goto L_0x0072
            L_0x0059:
                gk.qh r5 = r4.f69332b
                com.tplink.design.text.TPTextField r5 = r5.f84748f
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r2 = r4.f69331a
                android.content.Context r2 = r2.f69297a
                java.lang.Object[] r1 = new java.lang.Object[r1]
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r1[r0] = r3
                r0 = 2131953138(0x7f1305f2, float:1.9542739E38)
                java.lang.String r0 = r2.getString(r0, r1)
            L_0x0072:
                r5.setError((java.lang.CharSequence) r0)
            L_0x0075:
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r5 = r4.f69331a
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$f r5 = r5.f69310n
                if (r5 == 0) goto L_0x0086
                com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r0 = r4.f69331a
                boolean r0 = r0.j0()
                r5.a(r0)
            L_0x0086:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.k.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$l", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class l implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyServerConfigAdapter f69333a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<ObjectAnimator> f69334b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ RotateDrawable f69335c;

        l(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, Ref.ObjectRef<ObjectAnimator> objectRef, RotateDrawable rotateDrawable) {
            this.f69333a = thirdPartyServerConfigAdapter;
            this.f69334b = objectRef;
            this.f69335c = rotateDrawable;
        }

        public void onViewAttachedToWindow(@NotNull View view) {
            f0.p(view, "v");
            if (this.f69333a.f69316t) {
                this.f69334b.element = this.f69333a.L(this.f69335c);
                ObjectAnimator objectAnimator = (ObjectAnimator) this.f69334b.element;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
            }
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            f0.p(view, "v");
            ObjectAnimator objectAnimator = (ObjectAnimator) this.f69334b.element;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.f69334b.element = null;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter$m", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lkotlin/d1;", "q", "C", "N", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class m implements TabLayout.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ThirdPartyServerConfigAdapter f69336a;

        m(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter) {
            this.f69336a = thirdPartyServerConfigAdapter;
        }

        public void C(@Nullable TabLayout.g gVar) {
        }

        public void N(@Nullable TabLayout.g gVar) {
        }

        public void q(@Nullable TabLayout.g gVar) {
            ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter = this.f69336a;
            boolean z10 = false;
            if (gVar != null && gVar.k() == 1) {
                z10 = true;
            }
            thirdPartyServerConfigAdapter.f69314r = z10 ? "udp" : "tcp";
            f r10 = this.f69336a.f69310n;
            if (r10 != null) {
                r10.a(this.f69336a.j0());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00ca, code lost:
        if (r3 == null) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00e8, code lost:
        if (r3 == null) goto L_0x00ea;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ThirdPartyServerConfigAdapter(@org.jetbrains.annotations.NotNull android.content.Context r35, @org.jetbrains.annotations.NotNull androidx.fragment.app.FragmentManager r36, @org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r37, @org.jetbrains.annotations.NotNull java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r38, boolean r39, boolean r40) {
        /*
            r34 = this;
            r0 = r34
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            java.lang.String r6 = "context"
            kotlin.jvm.internal.f0.p(r1, r6)
            java.lang.String r6 = "fragmentManager"
            kotlin.jvm.internal.f0.p(r2, r6)
            java.lang.String r6 = "settings"
            kotlin.jvm.internal.f0.p(r3, r6)
            java.lang.String r6 = "serverList"
            kotlin.jvm.internal.f0.p(r4, r6)
            r34.<init>()
            r0.f69297a = r1
            r0.f69298b = r2
            r0.f69299c = r3
            r0.f69300d = r4
            r0.f69301e = r5
            r1 = r40
            r0.f69302f = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r7 = -4
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 510(0x1fe, float:7.15E-43)
            r19 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r16, r18, r19)
            r0.f69303g = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r21 = -1
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r32 = 510(0x1fe, float:7.15E-43)
            r33 = 0
            r20 = r1
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r30, r32, r33)
            r0.f69304h = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r7 = -2
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r16, r18, r19)
            r0.f69305i = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r21 = -3
            r20 = r1
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r30, r32, r33)
            r0.f69306j = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r7 = -5
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r16, r18, r19)
            r0.f69307k = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f69308l = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f69309m = r1
            java.lang.String r1 = ""
            r0.f69312p = r1
            java.lang.String r2 = "openvpn"
            r0.f69313q = r2
            java.lang.String r4 = "tcp"
            r0.f69314r = r4
            r0.f69315s = r1
            java.lang.String r6 = r37.getName()
            if (r6 != 0) goto L_0x00a7
            r6 = r1
        L_0x00a7:
            r0.f69312p = r6
            java.lang.String r6 = r37.getType()
            if (r6 != 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r2 = r6
        L_0x00b1:
            r0.f69313q = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r2 = r37.getVpnServerInfo()
            if (r2 == 0) goto L_0x00c1
            java.lang.String r2 = r2.getProtocol()
            if (r2 != 0) goto L_0x00c0
            goto L_0x00c1
        L_0x00c0:
            r4 = r2
        L_0x00c1:
            r0.f69314r = r4
            r2 = 0
            if (r5 == 0) goto L_0x00cf
            java.lang.String r3 = r37.getCert()
            if (r3 != 0) goto L_0x00cd
            goto L_0x00ea
        L_0x00cd:
            r1 = r3
            goto L_0x00ea
        L_0x00cf:
            java.lang.String r4 = r37.getFilename()
            if (r4 == 0) goto L_0x00de
            int r4 = r4.length()
            if (r4 != 0) goto L_0x00dc
            goto L_0x00de
        L_0x00dc:
            r4 = r2
            goto L_0x00df
        L_0x00de:
            r4 = 1
        L_0x00df:
            if (r4 == 0) goto L_0x00e4
            java.lang.String r1 = "OpenVPN-Config.ovpn"
            goto L_0x00ea
        L_0x00e4:
            java.lang.String r3 = r37.getFilename()
            if (r3 != 0) goto L_0x00cd
        L_0x00ea:
            r0.f69315s = r1
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r1 = r0.f69300d
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x010a
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = new com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 511(0x1ff, float:7.16E-43)
            r16 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r16)
            goto L_0x0112
        L_0x010a:
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r1 = r0.f69300d
            java.lang.Object r1 = r1.get(r2)
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r1
        L_0x0112:
            r0.f69311o = r1
            r34.n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.<init>(android.content.Context, androidx.fragment.app.FragmentManager, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean, java.util.List, boolean, boolean):void");
    }

    private final SpannableString C() {
        com.tplink.tpm5.util.spannable.d H2 = com.tplink.tpm5.util.spannable.d.H();
        Context context = this.f69297a;
        SpannableString p10 = H2.p(context, R.string.vpn_client_open_config_file_tip1, context.getString(R.string.common_here), true, nk.b.s(this.f69297a), nk.b.v(this.f69297a), new j(this));
        f0.o(p10, "getInstance().generateSp…toBrowserPage()\n        }");
        return p10;
    }

    /* access modifiers changed from: private */
    public static final void D(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, View view) {
        f0.p(thirdPartyServerConfigAdapter, "this$0");
        f fVar = thirdPartyServerConfigAdapter.f69310n;
        if (fVar != null) {
            fVar.c();
        }
    }

    private final TPMaterialSearchView.f G() {
        return new i();
    }

    /* access modifiers changed from: private */
    public final String H(int i10) {
        if (i10 <= 0 || i10 >= 1000) {
            return "";
        }
        String string = this.f69297a.getString(i10 <= 200 ? R.string.ada_vpn_low_latency : i10 <= 400 ? R.string.ada_vpn_medium_latency : R.string.ada_vpn_high_latency);
        f0.o(string, "context.getString(resId)");
        return string;
    }

    /* access modifiers changed from: private */
    public final CharSequence I(float f10) {
        SpannableStringBuilder y10;
        String str;
        if (f10 <= 0.0f) {
            return "";
        }
        if (f10 >= 1000.0f) {
            com.tplink.tpm5.util.spannable.d H2 = com.tplink.tpm5.util.spannable.d.H();
            Context context = this.f69297a;
            y10 = H2.y(context, context.getString(R.string.vpn_client_timed_out), R.drawable.svg_network_signal_error, true);
            str = "getInstance().generateSp…error, true\n            )";
        } else {
            s0 s0Var = s0.f92571a;
            int i10 = (int) f10;
            String format = String.format(Locale.getDefault(), "%d ms", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
            f0.o(format, "format(locale, format, *args)");
            y10 = com.tplink.tpm5.util.spannable.d.H().y(this.f69297a, format, J(i10), true);
            str = "getInstance().generateSp….toInt()), true\n        )";
        }
        f0.o(y10, str);
        return y10;
    }

    private final int J(int i10) {
        return i10 < 100 ? R.drawable.svg_network_signal_strong : i10 <= 200 ? R.drawable.svg_network_signal_medium_strong : i10 <= 300 ? R.drawable.svg_network_signal_medium : i10 <= 400 ? R.drawable.svg_network_signal_weak_medium : i10 < 1000 ? R.drawable.svg_network_signal_weak : R.drawable.svg_network_signal_error;
    }

    /* access modifiers changed from: private */
    public final ObjectAnimator L(Drawable drawable) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(drawable, "level", new int[]{0, 10000});
        ofInt.setDuration(2000);
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(1);
        ofInt.setInterpolator(new LinearInterpolator());
        f0.o(ofInt, "ofInt(testDrawable, \"lev…rInterpolator()\n        }");
        return ofInt;
    }

    /* access modifiers changed from: private */
    public final RotateDrawable M() {
        Drawable g10 = androidx.core.content.res.h.g(this.f69297a.getResources(), R.drawable.rotate_device_isp_status_binding, (Resources.Theme) null);
        f0.n(g10, "null cannot be cast to non-null type android.graphics.drawable.RotateDrawable");
        RotateDrawable rotateDrawable = (RotateDrawable) g10;
        rotateDrawable.setDrawable(androidx.core.content.res.h.g(this.f69297a.getResources(), R.mipmap.tpds_ic_loading_common, (Resources.Theme) null));
        return rotateDrawable;
    }

    private final TPMaterialSearchView.i N(ub.b<ThirdPartyServerBean> bVar) {
        return new k(bVar, this);
    }

    /* access modifiers changed from: private */
    public static final void O(ub.b bVar, ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, String str) {
        f0.p(bVar, "$searchAdapter");
        f0.p(thirdPartyServerConfigAdapter, "this$0");
        if (str == null || str.length() == 0) {
            bVar.l(thirdPartyServerConfigAdapter.f69309m);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ThirdPartyServerBean> it2 = thirdPartyServerConfigAdapter.f69309m.iterator();
        while (it2.hasNext()) {
            ThirdPartyServerBean next = it2.next();
            String lowerCase = next.getDisplayName().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            f0.o(str, "it");
            if (StringsKt__StringsKt.V2(lowerCase, str, false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        bVar.l(arrayList);
    }

    private final a Q(ViewGroup viewGroup) {
        sh d10 = sh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        ub.b<ThirdPartyServerBean> bVar = new ub.b<>(this.f69309m, new j(this));
        this.f69319w = bVar;
        bVar.k(new g(this, d10));
        d10.f85298b.setSearchViewAdapter(bVar);
        TPSearchBar tPSearchBar = d10.f85298b;
        String string = this.f69297a.getString(R.string.vpn_client_search_country_or_server);
        f0.o(string, "context.getString(R.stri…search_country_or_server)");
        tPSearchBar.setPreSearchViewText(string);
        d10.f85298b.setTextChangeListener(N(bVar));
        d10.f85298b.setOnQueryTextListener(G());
        d10.f85298b.setManager(this.f69298b);
        return new a(this, d10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b9 A[EDGE_INSN: B:59:0x00b9->B:36:0x00b9 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void R(com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r7, gk.sh r8, android.view.View r9, com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r10) {
        /*
            java.lang.String r9 = "this$0"
            kotlin.jvm.internal.f0.p(r7, r9)
            java.lang.String r9 = "$binding"
            kotlin.jvm.internal.f0.p(r8, r9)
            boolean r9 = r7.f69301e
            r0 = 1
            r1 = 0
            r2 = 0
            if (r9 == 0) goto L_0x006f
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69309m
            java.util.Iterator r9 = r9.iterator()
        L_0x0017:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L_0x0046
            java.lang.Object r3 = r9.next()
            r4 = r3
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r4 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r4
            java.lang.String r5 = r4.getCountry()
            java.lang.String r6 = r10.getCountry()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x0042
            java.lang.String r4 = r4.getRegion()
            java.lang.String r5 = r10.getRegion()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x0042
            r4 = r0
            goto L_0x0043
        L_0x0042:
            r4 = r2
        L_0x0043:
            if (r4 == 0) goto L_0x0017
            r1 = r3
        L_0x0046:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r1
            if (r1 == 0) goto L_0x0060
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.clear()
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r10 = r7.f69309m
            r9.addAll(r10)
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.remove(r1)
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.add(r2, r1)
        L_0x0060:
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            java.lang.Object r9 = r9.get(r2)
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r9 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r9
            r7.f69311o = r9
            r7.s0()
            goto L_0x0116
        L_0x006f:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69309m
            java.util.Iterator r9 = r9.iterator()
        L_0x0075:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L_0x00b8
            java.lang.Object r3 = r9.next()
            r4 = r3
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r4 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r4
            java.lang.String r5 = r4.getCountry()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r6 = r7.f69299c
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r6 = r6.getVpnServerInfo()
            if (r6 == 0) goto L_0x0093
            java.lang.String r6 = r6.getCountry()
            goto L_0x0094
        L_0x0093:
            r6 = r1
        L_0x0094:
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x00b4
            java.lang.String r4 = r4.getRegion()
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5 = r7.f69299c
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r5 = r5.getVpnServerInfo()
            if (r5 == 0) goto L_0x00ab
            java.lang.String r5 = r5.getRegion()
            goto L_0x00ac
        L_0x00ab:
            r5 = r1
        L_0x00ac:
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x00b4
            r4 = r0
            goto L_0x00b5
        L_0x00b4:
            r4 = r2
        L_0x00b5:
            if (r4 == 0) goto L_0x0075
            goto L_0x00b9
        L_0x00b8:
            r3 = r1
        L_0x00b9:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r3 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r3
            if (r3 == 0) goto L_0x00d3
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.clear()
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r4 = r7.f69309m
            r9.addAll(r4)
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.remove(r3)
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.add(r2, r3)
        L_0x00d3:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69309m
            java.util.Iterator r9 = r9.iterator()
        L_0x00d9:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L_0x0108
            java.lang.Object r3 = r9.next()
            r4 = r3
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r4 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r4
            java.lang.String r5 = r4.getCountry()
            java.lang.String r6 = r10.getCountry()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x0104
            java.lang.String r4 = r4.getRegion()
            java.lang.String r5 = r10.getRegion()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x0104
            r4 = r0
            goto L_0x0105
        L_0x0104:
            r4 = r2
        L_0x0105:
            if (r4 == 0) goto L_0x00d9
            r1 = r3
        L_0x0108:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r1
            if (r1 == 0) goto L_0x0116
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.remove(r1)
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            r9.add(r2, r1)
        L_0x0116:
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r9 = r7.f69300d
            java.lang.Object r9 = r9.get(r2)
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r9 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r9
            r7.f69311o = r9
            r7.s0()
            com.tplink.design.searchview.TPSearchBar r7 = r8.f85298b
            r7.J()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.R(com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter, gk.sh, android.view.View, com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean):void");
    }

    private final b S(ViewGroup viewGroup) {
        int i10 = 0;
        th d10 = th.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        TextView textView = d10.f85504c;
        if (!f0.g(this.f69299c.getType(), "wireguardvpn") || f0.g(this.f69299c.getVendors(), "nordvpn")) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        d10.f85504c.setOnClickListener(new n(this));
        TextView textView2 = d10.f85504c;
        f0.o(textView2, "binding.serverFunctionTv");
        com.tplink.design.util.accessibility.g.g(textView2).g();
        return new b(this, d10);
    }

    /* access modifiers changed from: private */
    public static final void T(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleCommonSearchViewCreate$lambda$14", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                fVar.d(thirdPartyServerConfigAdapter.f69300d);
            }
        }
    }

    private final void U(qh qhVar) {
        qhVar.f84749g.setContentText(f0.g(this.f69313q, "wireguardvpn") ? R.string.vpn_wire_guard : R.string.vpn_server_open_vpn);
        qhVar.f84745c.setText((!f0.g(this.f69299c.getVendors(), "nordvpn") || !f0.g(this.f69313q, "openvpn")) ? R.string.homecare_network_scanner_type_server : R.string.vpn_client_upload_server_file);
        int i10 = 0;
        if (f0.g(this.f69313q, "openvpn")) {
            qhVar.f84747e.setVisibility(8);
            ImageView imageView = qhVar.f84746d;
            if (f0.g(this.f69299c.getVendors(), "nordvpn")) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        } else if (f0.g(this.f69313q, "wireguardvpn")) {
            qhVar.f84747e.setVisibility(0);
            qhVar.f84746d.setVisibility(8);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.d V(android.view.ViewGroup r6) {
        /*
            r5 = this;
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 0
            gk.qh r6 = gk.qh.d(r0, r6, r1)
            java.lang.String r0 = "inflate(LayoutInflater.f….context), parent, false)"
            kotlin.jvm.internal.f0.o(r6, r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r5.f69299c
            java.lang.String r0 = r0.getVendors()
            if (r0 == 0) goto L_0x005d
            int r2 = r0.hashCode()
            switch(r2) {
                case -1896108446: goto L_0x004e;
                case -220784900: goto L_0x003f;
                case 1472291215: goto L_0x0031;
                case 2127370337: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x005d
        L_0x0022:
            java.lang.String r2 = "nordvpn"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x002b
            goto L_0x005d
        L_0x002b:
            android.content.Context r0 = r5.f69297a
            r2 = 2131960789(0x7f1323d5, float:1.9558257E38)
            goto L_0x0062
        L_0x0031:
            java.lang.String r2 = "surfshark"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x005d
            android.content.Context r0 = r5.f69297a
            r2 = 2131960820(0x7f1323f4, float:1.955832E38)
            goto L_0x0062
        L_0x003f:
            java.lang.String r2 = "purevpn"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0048
            goto L_0x005d
        L_0x0048:
            android.content.Context r0 = r5.f69297a
            r2 = 2131960802(0x7f1323e2, float:1.9558283E38)
            goto L_0x0062
        L_0x004e:
            java.lang.String r2 = "ipvanish"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0057
            goto L_0x005d
        L_0x0057:
            android.content.Context r0 = r5.f69297a
            r2 = 2131960779(0x7f1323cb, float:1.9558236E38)
            goto L_0x0062
        L_0x005d:
            android.content.Context r0 = r5.f69297a
            r2 = 2131952157(0x7f13021d, float:1.9540749E38)
        L_0x0062:
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "when (settings.vendors) …)\n            }\n        }"
            kotlin.jvm.internal.f0.o(r0, r2)
            com.tplink.design.text.TPTextField r2 = r6.f84748f
            android.widget.EditText r2 = r2.getEditText()
            if (r2 != 0) goto L_0x0074
            goto L_0x0077
        L_0x0074:
            r2.setHint(r0)
        L_0x0077:
            com.tplink.design.text.TPTextField r0 = r6.f84748f
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r2 = r5.f69299c
            java.lang.String r2 = r2.getName()
            r0.setText(r2)
            com.tplink.design.text.TPTextField r0 = r6.f84748f
            java.lang.String r0 = r0.getText()
            r5.f69312p = r0
            com.tplink.design.text.TPTextField r0 = r6.f84748f
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$k r2 = new com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$k
            r2.<init>(r5, r6)
            r0.addTextChangedListener(r2)
            com.tplink.design.list.TPTwoLineItemView r0 = r6.f84749g
            boolean r2 = r5.f69302f
            r0.setEnabled(r2)
            com.tplink.design.list.TPTwoLineItemView r0 = r6.f84749g
            com.tplink.tpm5.component.more.vpn.adapter.client.q r2 = new com.tplink.tpm5.component.more.vpn.adapter.client.q
            r2.<init>(r5)
            r0.setOnClickListener(r2)
            android.widget.TextView r0 = r6.f84747e
            com.tplink.tpm5.component.more.vpn.adapter.client.r r2 = new com.tplink.tpm5.component.more.vpn.adapter.client.r
            r2.<init>(r5)
            r0.setOnClickListener(r2)
            r0 = 2
            com.tplink.design.menu.TPSimplePopupMenuItem[] r0 = new com.tplink.design.menu.TPSimplePopupMenuItem[r0]
            com.tplink.design.menu.TPSimplePopupMenuItem r2 = new com.tplink.design.menu.TPSimplePopupMenuItem
            r3 = 2131960784(0x7f1323d0, float:1.9558246E38)
            r4 = 2131233900(0x7f080c6c, float:1.808395E38)
            r2.<init>((int) r3, (int) r4)
            r0[r1] = r2
            com.tplink.design.menu.TPSimplePopupMenuItem r1 = new com.tplink.design.menu.TPSimplePopupMenuItem
            r2 = 2131960801(0x7f1323e1, float:1.955828E38)
            r3 = 2131232393(0x7f080689, float:1.8080894E38)
            r1.<init>((int) r2, (int) r3)
            r2 = 1
            r0[r2] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.M(r0)
            android.widget.ImageView r1 = r6.f84746d
            com.tplink.tpm5.component.more.vpn.adapter.client.h r2 = new com.tplink.tpm5.component.more.vpn.adapter.client.h
            r2.<init>(r5, r6, r0)
            r1.setOnClickListener(r2)
            android.widget.TextView r0 = r6.f84745c
            java.lang.String r1 = "binding.serverConfigTv"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.t()
            android.widget.TextView r0 = r6.f84747e
            java.lang.String r1 = "binding.serverFunctionTv"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.g()
            android.widget.ImageView r0 = r6.f84746d
            java.lang.String r1 = "binding.serverFunctionIv"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$handleConfigViewCreate$5 r1 = new com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$handleConfigViewCreate$5
            r1.<init>(r5)
            r0.r(r1)
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$d r0 = new com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$d
            r0.<init>(r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.V(android.view.ViewGroup):com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$d");
    }

    /* access modifiers changed from: private */
    public static final void W(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleConfigViewCreate$lambda$0", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                String vendors = thirdPartyServerConfigAdapter.f69299c.getVendors();
                if (vendors == null) {
                    vendors = "nordvpn";
                }
                fVar.g(vendors, thirdPartyServerConfigAdapter.f69313q);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleConfigViewCreate$lambda$1", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                fVar.d(thirdPartyServerConfigAdapter.f69300d);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Y(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, qh qhVar, List list, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleConfigViewCreate$lambda$3", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f0.p(qhVar, "$binding");
            f0.p(list, "$list");
            Context context = thirdPartyServerConfigAdapter.f69297a;
            ImageView imageView = qhVar.f84746d;
            f0.o(imageView, "binding.serverFunctionIv");
            new TPListPopupWindow(context, imageView).k(new TPSimplePopupAdapter(thirdPartyServerConfigAdapter.f69297a, list)).l(d0.f9815c).o(new i(thirdPartyServerConfigAdapter)).m(-thirdPartyServerConfigAdapter.f69297a.getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_16)).f().a();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, AdapterView adapterView, View view, int i10, long j10) {
        f fVar;
        f0.p(thirdPartyServerConfigAdapter, "this$0");
        if (i10 == 0) {
            f fVar2 = thirdPartyServerConfigAdapter.f69310n;
            if (fVar2 != null) {
                fVar2.d(thirdPartyServerConfigAdapter.f69300d);
            }
        } else if (i10 == 1 && (fVar = thirdPartyServerConfigAdapter.f69310n) != null) {
            fVar.b();
        }
    }

    private final void a0(rh rhVar, int i10) {
        ThirdPartyServerBean thirdPartyServerBean = this.f69308l.get(i10);
        f0.o(thirdPartyServerBean, "itemViewList[position]");
        ThirdPartyServerBean thirdPartyServerBean2 = thirdPartyServerBean;
        RotateDrawable M = M();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TPTwoLineItemView tPTwoLineItemView = rhVar.f85027b;
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        tPTwoLineItemView.K(z10);
        tPTwoLineItemView.setTitleText(thirdPartyServerBean2.getDisplayName());
        if (this.f69316t) {
            T L = L(M);
            objectRef.element = L;
            if (L != null) {
                L.start();
            }
            tPTwoLineItemView.setContentText((int) R.string.vpn_client_testing);
            tPTwoLineItemView.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds(M, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ObjectAnimator objectAnimator = (ObjectAnimator) objectRef.element;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            objectRef.element = null;
            tPTwoLineItemView.setContentText(I(thirdPartyServerBean2.getPingDelay()));
            tPTwoLineItemView.getContent().setContentDescription(H((int) thirdPartyServerBean2.getPingDelay()));
            tPTwoLineItemView.getContent().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        tPTwoLineItemView.addOnAttachStateChangeListener(new l(this, objectRef, M));
        if (this.f69301e || !f0.g(thirdPartyServerBean2.getDisplayName(), this.f69299c.getThirdPartyDisplayName())) {
            tPTwoLineItemView.setEndIcon((Drawable) null);
            tPTwoLineItemView.getEndIcon().setOnClickListener((View.OnClickListener) null);
        } else {
            if (this.f69317u) {
                tPTwoLineItemView.setEndIcon((Drawable) null);
                tPTwoLineItemView.getActionLoading().setVisibility(0);
            } else {
                tPTwoLineItemView.setEndIcon((int) R.drawable.svg_refresh);
                tPTwoLineItemView.getActionLoading().setVisibility(8);
            }
            tPTwoLineItemView.getEndIcon().setContentDescription(tPTwoLineItemView.getContext().getString(R.string.common_refresh));
            tPTwoLineItemView.getEndIcon().setOnClickListener(new l(this, thirdPartyServerBean2));
            tPTwoLineItemView.setActionLoadingIcon(e.a.b(tPTwoLineItemView.getContext(), R.drawable.svg_refresh));
        }
        tPTwoLineItemView.getActionRadio().setClickable(false);
        tPTwoLineItemView.setActionChecked(f0.g(thirdPartyServerBean2.getDisplayName(), this.f69311o.getDisplayName()));
        tPTwoLineItemView.setOnClickListener(new m(this, thirdPartyServerBean2));
        f fVar = this.f69310n;
        if (fVar != null) {
            fVar.a(j0());
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, ThirdPartyServerBean thirdPartyServerBean, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleItemViewBind$lambda$19$lambda$17", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f0.p(thirdPartyServerBean, "$server");
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                fVar.e(thirdPartyServerBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void c0(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, ThirdPartyServerBean thirdPartyServerBean, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleItemViewBind$lambda$19$lambda$18", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f0.p(thirdPartyServerBean, "$server");
            thirdPartyServerConfigAdapter.f69311o = thirdPartyServerBean;
            thirdPartyServerConfigAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.g d0(android.view.ViewGroup r9) {
        /*
            r8 = this;
            android.content.Context r0 = r9.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 0
            gk.uh r9 = gk.uh.d(r0, r9, r1)
            java.lang.String r0 = "inflate(LayoutInflater.f….context), parent, false)"
            kotlin.jvm.internal.f0.o(r9, r0)
            com.google.android.material.tabs.TabLayout r0 = r9.f85727b
            r0.L()
            com.google.android.material.tabs.TabLayout r0 = r9.f85727b
            r0.t()
            com.google.android.material.tabs.TabLayout r0 = r9.f85727b
            com.google.android.material.tabs.TabLayout$g r0 = r0.I()
            java.lang.String r1 = "binding.serverTab.newTab()"
            kotlin.jvm.internal.f0.o(r0, r1)
            r2 = 2131493669(0x7f0c0325, float:1.8610825E38)
            r0.u(r2)
            android.view.View r3 = r0.g()
            r4 = 2131303054(0x7f091a8e, float:1.8224212E38)
            r5 = 0
            if (r3 == 0) goto L_0x003e
            android.view.View r3 = r3.findViewById(r4)
            android.widget.TextView r3 = (android.widget.TextView) r3
            goto L_0x003f
        L_0x003e:
            r3 = r5
        L_0x003f:
            if (r3 != 0) goto L_0x0042
            goto L_0x004e
        L_0x0042:
            android.content.Context r6 = r8.f69297a
            r7 = 2131958779(0x7f131bfb, float:1.955418E38)
            java.lang.String r6 = r6.getString(r7)
            r3.setText(r6)
        L_0x004e:
            com.google.android.material.tabs.TabLayout r3 = r9.f85727b
            com.google.android.material.tabs.TabLayout$g r3 = r3.I()
            kotlin.jvm.internal.f0.o(r3, r1)
            r3.u(r2)
            android.view.View r1 = r3.g()
            if (r1 == 0) goto L_0x0067
            android.view.View r1 = r1.findViewById(r4)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
        L_0x0067:
            if (r5 != 0) goto L_0x006a
            goto L_0x0076
        L_0x006a:
            android.content.Context r1 = r8.f69297a
            r2 = 2131958781(0x7f131bfd, float:1.9554184E38)
            java.lang.String r1 = r1.getString(r2)
            r5.setText(r1)
        L_0x0076:
            com.google.android.material.tabs.TabLayout r1 = r9.f85727b
            r1.i(r0)
            com.google.android.material.tabs.TabLayout r1 = r9.f85727b
            r1.i(r3)
            com.google.android.material.tabs.TabLayout r1 = r9.f85727b
            java.lang.String r2 = r8.f69314r
            java.lang.String r4 = "tcp"
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r4)
            if (r2 == 0) goto L_0x008d
            goto L_0x008e
        L_0x008d:
            r0 = r3
        L_0x008e:
            r1.R(r0)
            com.google.android.material.tabs.TabLayout r0 = r9.f85727b
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$m r1 = new com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$m
            r1.<init>(r8)
            r0.h(r1)
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$g r0 = new com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$g
            r0.<init>(r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.d0(android.view.ViewGroup):com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter$g");
    }

    private final void e0(h hVar) {
        TPConstraintCardView tPConstraintCardView = hVar.S().f85970b;
        int i10 = 0;
        if (this.f69315s.length() == 0) {
            i10 = 8;
        }
        tPConstraintCardView.setVisibility(i10);
        hVar.S().f85971c.setTitleText(this.f69315s);
        l0(hVar.S());
    }

    private final h f0(ViewGroup viewGroup) {
        vh d10 = vh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        d10.f85974f.setOnClickListener(new o(this));
        d10.f85971c.setEndIcon((int) R.drawable.svg_remove);
        d10.f85971c.getEndIcon().setOnClickListener(new p(this, d10));
        d10.f85972d.setText(C());
        d10.f85972d.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        return new h(this, d10);
    }

    /* access modifiers changed from: private */
    public static final void g0(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleUploadViewCreate$lambda$4", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                fVar.f();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(ThirdPartyServerConfigAdapter thirdPartyServerConfigAdapter, vh vhVar, View view) {
        if (H == null) {
            H = new sb.c();
        }
        if (!H.b(sb.d.b("com/tplink/tpm5/component/more/vpn/adapter/client/ThirdPartyServerConfigAdapter", "handleUploadViewCreate$lambda$5", new Object[]{view}))) {
            f0.p(thirdPartyServerConfigAdapter, "this$0");
            f0.p(vhVar, "$binding");
            thirdPartyServerConfigAdapter.f69315s = "";
            f fVar = thirdPartyServerConfigAdapter.f69310n;
            if (fVar != null) {
                fVar.a(thirdPartyServerConfigAdapter.j0());
            }
            vhVar.f85970b.setVisibility(8);
        }
    }

    private final boolean i0() {
        if (this.f69312p.length() == 0) {
            return true;
        }
        return Pattern.compile(f69296z).matcher(this.f69312p).matches();
    }

    private final void l0(vh vhVar) {
        boolean z10 = false;
        if (com.tplink.design.util.accessibility.g.q(this.f69297a)) {
            vhVar.f85974f.setClickable(false);
            vhVar.f85971c.getEndIcon().setClickable(false);
        } else {
            vhVar.f85974f.setClickable(true);
            vhVar.f85971c.getEndIcon().setClickable(true);
        }
        TPConstraintCardView tPConstraintCardView = vhVar.f85975g;
        f0.o(tPConstraintCardView, "binding.serverOpenCard");
        com.tplink.design.util.accessibility.d g10 = com.tplink.design.util.accessibility.g.g(tPConstraintCardView);
        if (this.f69315s.length() == 0) {
            z10 = true;
        }
        if (z10) {
            g10.r(new ThirdPartyServerConfigAdapter$setUploadViewAccessibility$1(this)).h(ThirdPartyServerConfigAdapter$setUploadViewAccessibility$2.f69337a).p();
            return;
        }
        com.tplink.design.util.accessibility.d h10 = g10.r(new ThirdPartyServerConfigAdapter$setUploadViewAccessibility$3(this, vhVar)).h(new ThirdPartyServerConfigAdapter$setUploadViewAccessibility$4(this));
        String string = this.f69297a.getString(R.string.common_remove);
        f0.o(string, "context.getString(R.string.common_remove)");
        h10.q(R.string.common_remove, string, new ThirdPartyServerConfigAdapter$setUploadViewAccessibility$5(this, vhVar));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        if (kotlin.jvm.internal.f0.g(r4.f69299c.getVendors(), "nordvpn") != false) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n0() {
        /*
            r4 = this;
            boolean r0 = r4.f69301e
            java.lang.String r1 = "nordvpn"
            java.lang.String r2 = "openvpn"
            if (r0 == 0) goto L_0x0024
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r3 = r4.f69304h
            r0.add(r3)
            java.lang.String r0 = r4.f69313q
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0053
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.f69299c
            java.lang.String r0 = r0.getVendors()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0047
            goto L_0x0038
        L_0x0024:
            java.lang.String r0 = r4.f69313q
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x004c
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.f69299c
            java.lang.String r0 = r0.getVendors()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0040
        L_0x0038:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = r4.f69305i
            r0.add(r1)
            goto L_0x0063
        L_0x0040:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = r4.f69307k
            r0.add(r1)
        L_0x0047:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = r4.f69303g
            goto L_0x0050
        L_0x004c:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = r4.f69307k
        L_0x0050:
            r0.add(r1)
        L_0x0053:
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r1 = r4.f69306j
            r0.add(r1)
            java.util.ArrayList<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r0 = r4.f69308l
            java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean> r1 = r4.f69300d
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.n0():void");
    }

    private final void s0() {
        this.f69308l.clear();
        n0();
        f fVar = this.f69310n;
        if (fVar != null) {
            fVar.a(j0());
        }
        notifyDataSetChanged();
    }

    @NotNull
    public final ThirdPartyServerBean E() {
        return this.f69311o;
    }

    @NotNull
    public final String F() {
        return this.f69315s;
    }

    @NotNull
    public final String K() {
        return this.f69314r;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean P() {
        /*
            r33 = this;
            r0 = r33
            java.lang.String r1 = r0.f69312p
            int r2 = r1.length()
            if (r2 != 0) goto L_0x000c
            r2 = 1
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            if (r2 == 0) goto L_0x0068
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = r0.f69299c
            java.lang.String r1 = r1.getVendors()
            if (r1 == 0) goto L_0x005a
            int r2 = r1.hashCode()
            switch(r2) {
                case -1896108446: goto L_0x004b;
                case -220784900: goto L_0x003c;
                case 1472291215: goto L_0x002e;
                case 2127370337: goto L_0x001f;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x005a
        L_0x001f:
            java.lang.String r2 = "nordvpn"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0028
            goto L_0x005a
        L_0x0028:
            android.content.Context r1 = r0.f69297a
            r2 = 2131960789(0x7f1323d5, float:1.9558257E38)
            goto L_0x005f
        L_0x002e:
            java.lang.String r2 = "surfshark"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005a
            android.content.Context r1 = r0.f69297a
            r2 = 2131960820(0x7f1323f4, float:1.955832E38)
            goto L_0x005f
        L_0x003c:
            java.lang.String r2 = "purevpn"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0045
            goto L_0x005a
        L_0x0045:
            android.content.Context r1 = r0.f69297a
            r2 = 2131960802(0x7f1323e2, float:1.9558283E38)
            goto L_0x005f
        L_0x004b:
            java.lang.String r2 = "ipvanish"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            android.content.Context r1 = r0.f69297a
            r2 = 2131960779(0x7f1323cb, float:1.9558236E38)
            goto L_0x005f
        L_0x005a:
            android.content.Context r1 = r0.f69297a
            r2 = 2131952157(0x7f13021d, float:1.9540749E38)
        L_0x005f:
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "when (settings.vendors) …          }\n            }"
            kotlin.jvm.internal.f0.o(r1, r2)
        L_0x0068:
            r7 = r1
            java.lang.String r5 = r0.f69313q
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r1 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r3 = r1
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 134217717(0x7fffff5, float:3.8518574E-34)
            r32 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter.P():com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean");
    }

    public int getItemCount() {
        return this.f69308l.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        return this.f69308l.get(i10).getViewType();
    }

    public final boolean j0() {
        if (this.f69301e) {
            if (f0.g(this.f69313q, "openvpn") && f0.g(this.f69299c.getVendors(), "nordvpn")) {
                if (!(this.f69315s.length() > 0) || !i0()) {
                    return false;
                }
            } else if (!(!this.f69300d.isEmpty())) {
                return false;
            } else {
                String country = this.f69311o.getCountry();
                if ((country == null || country.length() == 0) || !i0()) {
                    return false;
                }
            }
        } else if (!f0.g(this.f69313q, "openvpn") || !f0.g(this.f69299c.getVendors(), "nordvpn")) {
            if (f0.g(this.f69313q, "openvpn")) {
                if (!(!this.f69300d.isEmpty())) {
                    return false;
                }
                if (f0.g(this.f69311o.getDisplayName(), this.f69299c.getThirdPartyDisplayName())) {
                    String str = this.f69314r;
                    VpnServerConfigBean vpnServerInfo = this.f69299c.getVpnServerInfo();
                    if (f0.g(str, vpnServerInfo != null ? vpnServerInfo.getProtocol() : null) && !this.f69318v) {
                        return false;
                    }
                }
            } else if (!(!this.f69300d.isEmpty())) {
                return false;
            } else {
                if (f0.g(this.f69311o.getDisplayName(), this.f69299c.getThirdPartyDisplayName()) && !this.f69318v) {
                    return false;
                }
            }
        } else if (this.f69315s.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void k0(@NotNull f fVar) {
        f0.p(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69310n = fVar;
    }

    public final void m0(boolean z10) {
        this.f69316t = z10;
        s0();
        ub.b<ThirdPartyServerBean> bVar = this.f69319w;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    public final void o0(boolean z10, boolean z11) {
        this.f69318v = this.f69318v || z10;
        this.f69317u = z11;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        int itemViewType = getItemViewType(i10);
        if (itemViewType == -5) {
            ((b) a0Var).f13134a.setBackgroundResource(0);
        } else if (itemViewType == -4 || itemViewType == -3) {
            ExtensionsKt.U(a0Var, i10, getItemCount(), 1);
        } else if (itemViewType == -2) {
            h hVar = (h) a0Var;
            hVar.f13134a.setBackgroundResource(0);
            e0(hVar);
        } else if (itemViewType != -1) {
            ExtensionsKt.U(a0Var, i10, getItemCount(), 1);
            a0(((e) a0Var).S(), i10);
        } else {
            d dVar = (d) a0Var;
            dVar.f13134a.setBackgroundResource(0);
            U(dVar.S());
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == -5) {
            return S(viewGroup);
        }
        if (i10 == -4) {
            return d0(viewGroup);
        }
        if (i10 == -3) {
            return Q(viewGroup);
        }
        if (i10 == -2) {
            return f0(viewGroup);
        }
        if (i10 == -1) {
            return V(viewGroup);
        }
        rh d10 = rh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        d10.f85027b.setActionMode(1);
        d10.f85027b.getContent().setCompoundDrawablePadding(com.tplink.libtputility.platform.a.b(this.f69297a, 6.0f));
        return new e(this, d10);
    }

    public final void p0(@NotNull List<ThirdPartyServerBean> list) {
        Object obj;
        f0.p(list, "serverList");
        if (!list.isEmpty()) {
            this.f69309m.clear();
            this.f69309m.addAll(list);
            this.f69316t = false;
            this.f69300d = list;
            if (this.f69301e) {
                this.f69311o = list.isEmpty() ? this.f69311o : list.get(0);
            } else {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (f0.g(((ThirdPartyServerBean) obj).getDisplayName(), this.f69299c.getThirdPartyDisplayName())) {
                        break;
                    }
                }
                ThirdPartyServerBean thirdPartyServerBean = (ThirdPartyServerBean) obj;
                if (thirdPartyServerBean == null) {
                    thirdPartyServerBean = this.f69311o;
                }
                this.f69311o = thirdPartyServerBean;
                this.f69300d.remove(thirdPartyServerBean);
                this.f69300d.add(0, this.f69311o);
            }
            s0();
        }
    }

    public final void q0(@NotNull String str) {
        f0.p(str, "type");
        this.f69313q = str;
        s0();
    }

    public final void r0(@NotNull String str) {
        f0.p(str, "fileName");
        this.f69315s = str;
        notifyItemChanged(this.f69301e ? 1 : 0);
        f fVar = this.f69310n;
        if (fVar != null) {
            fVar.a(j0());
        }
    }
}
