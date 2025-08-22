package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import com.tplink.libtpinappmessaging.view.TPFunctionRateCardView;
import dd.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import yc.b;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0001/B\t¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\bJ\b\u0010\"\u001a\u00020\u000bH\u0016J\u0018\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020*H\u0016J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,H\u0016R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0018\u00107\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000b0H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b0H8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010JR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000b0L8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010NR\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010?R\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010?R\u0018\u0010Z\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020[8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bi\u0010cR\u0016\u0010k\u001a\u00020e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b(\u0010gR\u0016\u0010m\u001a\u00020a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bl\u0010cR\u0016\u0010p\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bq\u0010cR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\u0006\n\u0004\bw\u0010oR\u0016\u0010|\u001a\u00020y8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bz\u0010{R\u0017\u0010\u0001\u001a\u00020}8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b~\u0010R\u0018\u0010\u0001\u001a\u00020a8\u0002@\u0002X.¢\u0006\u0007\n\u0005\b\u0001\u0010cR\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "Lkotlin/d1;", "P0", "Landroid/view/View;", "view", "F0", "", "satisfied", "U0", "", "E0", "isShow", "Q0", "", "count", "S0", "T0", "C0", "H0", "G0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "Ldd/m;", "listener", "O0", "D0", "W", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "N", "v", "isShowing", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "h0", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "a", "Ljava/lang/String;", "pageId", "b", "titleText", "c", "satisfiedCustomText", "d", "dissatisfiedCustomText", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "e", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "satisfiedContent", "f", "dissatisfiedContent", "g", "Z", "isSatisfiedFromUser", "Lcom/tplink/libtpinappmessaging/view/TPFunctionRateCardView$b;", "h", "Lcom/tplink/libtpinappmessaging/view/TPFunctionRateCardView$b;", "mAdapter", "i", "Ldd/m;", "mOnSubmitClickListener", "", "j", "Ljava/util/List;", "mSatisfiedStrList", "", "k", "Ljava/util/Set;", "mSatisfiedSelectedSet", "l", "mDissatisfiedStrList", "m", "mDissatisfiedSelectedSet", "n", "isSatisfiedFeedbackAllowed", "o", "isDissatisfiedFeedbackAllowed", "p", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "onWindowDismissListener", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "startIv", "r", "endIv", "Landroid/widget/TextView;", "s", "Landroid/widget/TextView;", "ratingTitle", "Lcom/google/android/material/card/MaterialCardView;", "t", "Lcom/google/android/material/card/MaterialCardView;", "satisfiedCard", "u", "satisfiedTitle", "dissatisfiedCard", "w", "dissatisfiedTitle", "x", "Landroid/view/View;", "feedbackView", "y", "subtitle", "Landroidx/recyclerview/widget/RecyclerView;", "z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "A", "editTextCard", "Landroid/widget/EditText;", "B", "Landroid/widget/EditText;", "editText", "Landroid/widget/Button;", "C", "Landroid/widget/Button;", "submitBtn", "D", "errorText", "Landroidx/core/widget/NestedScrollView;", "E", "Landroidx/core/widget/NestedScrollView;", "scrollView", "<init>", "()V", "G", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class RatingDialogFragment extends DialogFragment implements com.tplink.libtpinappmessaging.windowmanager.a {
    @NotNull
    public static final a G = new a((u) null);
    @NotNull
    private static final String H = "page_id";
    @NotNull
    private static final String I = "title";
    @NotNull
    private static final String J = "satisfied_content";
    @NotNull
    private static final String K = "dissatisfied_content";
    @NotNull
    public static final String L = "Other";
    private static c M;
    private View A;
    private EditText B;
    /* access modifiers changed from: private */
    public Button C;
    private TextView D;
    private NestedScrollView E;
    @NotNull
    public Map<Integer, View> F = new LinkedHashMap();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f55743a = "";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f55744b = "";
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public String f55745c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public String f55746d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private RatingContext.SatisfiedContent f55747e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private RatingContext.SatisfiedContent f55748f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f55749g = true;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final TPFunctionRateCardView.b f55750h = new TPFunctionRateCardView.b();
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private m f55751i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final List<String> f55752j = new ArrayList();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Set<String> f55753k = new HashSet();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final List<String> f55754l = new ArrayList();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Set<String> f55755m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    private boolean f55756n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f55757o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private com.tplink.libtpinappmessaging.windowmanager.b f55758p;

    /* renamed from: q  reason: collision with root package name */
    private ImageView f55759q;

    /* renamed from: r  reason: collision with root package name */
    private ImageView f55760r;

    /* renamed from: s  reason: collision with root package name */
    private TextView f55761s;

    /* renamed from: t  reason: collision with root package name */
    private MaterialCardView f55762t;

    /* renamed from: u  reason: collision with root package name */
    private TextView f55763u;

    /* renamed from: v  reason: collision with root package name */
    private MaterialCardView f55764v;

    /* renamed from: w  reason: collision with root package name */
    private TextView f55765w;

    /* renamed from: x  reason: collision with root package name */
    private View f55766x;

    /* renamed from: y  reason: collision with root package name */
    private TextView f55767y;

    /* renamed from: z  reason: collision with root package name */
    private RecyclerView f55768z;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment$a;", "", "", "pageId", "title", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "satisfiedContent", "dissatisfiedContent", "Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment;", "a", "DISSATISFIED_CONTENT", "Ljava/lang/String;", "OTHER", "PAGE_ID", "SATISFIED_CONTENT", "TITLE", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final RatingDialogFragment a(@Nullable String str, @Nullable String str2, @Nullable RatingContext.SatisfiedContent satisfiedContent, @Nullable RatingContext.SatisfiedContent satisfiedContent2) {
            RatingDialogFragment ratingDialogFragment = new RatingDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("page_id", str);
            bundle.putString("title", str2);
            bundle.putSerializable(RatingDialogFragment.J, satisfiedContent);
            bundle.putSerializable(RatingDialogFragment.K, satisfiedContent2);
            ratingDialogFragment.setArguments(bundle);
            return ratingDialogFragment;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/libtpinappmessaging/view/RatingDialogFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RatingDialogFragment f55769a;

        b(RatingDialogFragment ratingDialogFragment) {
            this.f55769a = ratingDialogFragment;
        }

        public void afterTextChanged(@Nullable Editable editable) {
            if (this.f55769a.f55749g) {
                this.f55769a.f55745c = String.valueOf(editable);
            } else {
                this.f55769a.f55746d = String.valueOf(editable);
            }
            this.f55769a.S0(String.valueOf(editable).length());
            Button x02 = this.f55769a.C;
            if (x02 == null) {
                f0.S("submitBtn");
                x02 = null;
            }
            x02.setEnabled(this.f55769a.D0());
        }

        public void beforeTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@Nullable CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private final void C0() {
        m mVar = this.f55751i;
        if (mVar != null) {
            mVar.a(this.f55743a, "satisfy");
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final String E0() {
        boolean z10 = this.f55749g;
        if (z10 && this.f55756n) {
            return this.f55745c;
        }
        if (z10 || !this.f55757o) {
            return null;
        }
        return this.f55746d;
    }

    private final void F0(View view) {
        View findViewById = view.findViewById(b.h.start_iv);
        f0.o(findViewById, "view.findViewById(R.id.start_iv)");
        this.f55759q = (ImageView) findViewById;
        View findViewById2 = view.findViewById(b.h.end_iv);
        f0.o(findViewById2, "view.findViewById(R.id.end_iv)");
        this.f55760r = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(b.h.rating_title);
        f0.o(findViewById3, "view.findViewById(R.id.rating_title)");
        this.f55761s = (TextView) findViewById3;
        View findViewById4 = view.findViewById(b.h.satisfied_card);
        f0.o(findViewById4, "view.findViewById(R.id.satisfied_card)");
        this.f55762t = (MaterialCardView) findViewById4;
        View findViewById5 = view.findViewById(b.h.satisfied_title);
        f0.o(findViewById5, "view.findViewById(R.id.satisfied_title)");
        this.f55763u = (TextView) findViewById5;
        View findViewById6 = view.findViewById(b.h.dissatisfied_card);
        f0.o(findViewById6, "view.findViewById(R.id.dissatisfied_card)");
        this.f55764v = (MaterialCardView) findViewById6;
        View findViewById7 = view.findViewById(b.h.dissatisfied_title);
        f0.o(findViewById7, "view.findViewById(R.id.dissatisfied_title)");
        this.f55765w = (TextView) findViewById7;
        View findViewById8 = view.findViewById(b.h.rate_detail_card);
        f0.o(findViewById8, "view.findViewById(R.id.rate_detail_card)");
        this.f55766x = findViewById8;
        View findViewById9 = view.findViewById(b.h.rate_subtitle_text);
        f0.o(findViewById9, "view.findViewById(R.id.rate_subtitle_text)");
        this.f55767y = (TextView) findViewById9;
        View findViewById10 = view.findViewById(b.h.rate_parts_rv);
        f0.o(findViewById10, "view.findViewById(R.id.rate_parts_rv)");
        this.f55768z = (RecyclerView) findViewById10;
        View findViewById11 = view.findViewById(b.h.suggestions_card);
        f0.o(findViewById11, "view.findViewById(R.id.suggestions_card)");
        this.A = findViewById11;
        View findViewById12 = view.findViewById(b.h.suggestions_text);
        f0.o(findViewById12, "view.findViewById(R.id.suggestions_text)");
        this.B = (EditText) findViewById12;
        View findViewById13 = view.findViewById(b.h.rate_submit_btn);
        f0.o(findViewById13, "view.findViewById(R.id.rate_submit_btn)");
        this.C = (Button) findViewById13;
        View findViewById14 = view.findViewById(b.h.error_text);
        f0.o(findViewById14, "view.findViewById(R.id.error_text)");
        this.D = (TextView) findViewById14;
        View findViewById15 = view.findViewById(b.h.scroll_view);
        f0.o(findViewById15, "view.findViewById(R.id.scroll_view)");
        this.E = (NestedScrollView) findViewById15;
        MaterialCardView materialCardView = this.f55762t;
        MaterialCardView materialCardView2 = null;
        if (materialCardView == null) {
            f0.S("satisfiedCard");
            materialCardView = null;
        }
        Context requireContext = requireContext();
        int i10 = b.g.iac_shape_rect_rating_bg;
        materialCardView.setBackground(ContextCompat.getDrawable(requireContext, i10));
        MaterialCardView materialCardView3 = this.f55764v;
        if (materialCardView3 == null) {
            f0.S("dissatisfiedCard");
        } else {
            materialCardView2 = materialCardView3;
        }
        materialCardView2.setBackground(ContextCompat.getDrawable(requireContext(), i10));
    }

    private final boolean G0() {
        if (!TextUtils.isEmpty(this.f55746d)) {
            String str = this.f55746d;
            f0.m(str);
            return str.length() <= 500;
        }
    }

    private final boolean H0() {
        if (!TextUtils.isEmpty(this.f55745c)) {
            String str = this.f55745c;
            f0.m(str);
            return str.length() <= 500;
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(RatingDialogFragment ratingDialogFragment, View view) {
        if (M == null) {
            M = new c();
        }
        if (!M.b(d.b("com/tplink/libtpinappmessaging/view/RatingDialogFragment", "onCreateView$lambda-2", new Object[]{view}))) {
            f0.p(ratingDialogFragment, "this$0");
            ratingDialogFragment.U0(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void J0(RatingDialogFragment ratingDialogFragment, View view) {
        if (M == null) {
            M = new c();
        }
        if (!M.b(d.b("com/tplink/libtpinappmessaging/view/RatingDialogFragment", "onCreateView$lambda-3", new Object[]{view}))) {
            f0.p(ratingDialogFragment, "this$0");
            ratingDialogFragment.U0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean K0(RatingDialogFragment ratingDialogFragment, TextView textView, int i10, KeyEvent keyEvent) {
        f0.p(ratingDialogFragment, "this$0");
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(ratingDialogFragment.requireActivity());
        return false;
    }

    /* access modifiers changed from: private */
    public static final void L0(RatingDialogFragment ratingDialogFragment, View view) {
        if (M == null) {
            M = new c();
        }
        boolean z10 = true;
        if (!M.b(d.b("com/tplink/libtpinappmessaging/view/RatingDialogFragment", "onCreateView$lambda-7", new Object[]{view}))) {
            f0.p(ratingDialogFragment, "this$0");
            if ((!ratingDialogFragment.f55749g || !ratingDialogFragment.f55756n || !ratingDialogFragment.f55753k.contains("Other")) && (ratingDialogFragment.f55749g || !ratingDialogFragment.f55757o || !ratingDialogFragment.f55755m.contains("Other"))) {
                z10 = false;
            }
            ratingDialogFragment.Q0(z10);
            Button button = ratingDialogFragment.C;
            if (button == null) {
                f0.S("submitBtn");
                button = null;
            }
            button.setEnabled(ratingDialogFragment.D0());
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(RatingDialogFragment ratingDialogFragment, View view) {
        if (M == null) {
            M = new c();
        }
        if (!M.b(d.b("com/tplink/libtpinappmessaging/view/RatingDialogFragment", "onCreateView$lambda-8", new Object[]{view}))) {
            f0.p(ratingDialogFragment, "this$0");
            ratingDialogFragment.T0();
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(RatingDialogFragment ratingDialogFragment, View view) {
        if (M == null) {
            M = new c();
        }
        if (!M.b(d.b("com/tplink/libtpinappmessaging/view/RatingDialogFragment", "onCreateView$lambda-9", new Object[]{view}))) {
            f0.p(ratingDialogFragment, "this$0");
            ratingDialogFragment.C0();
        }
    }

    private final void P0() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        Dialog dialog3 = getDialog();
        Window window = dialog3 != null ? dialog3.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    private final void Q0(boolean z10) {
        EditText editText;
        String str;
        NestedScrollView nestedScrollView = null;
        if (z10) {
            View view = this.A;
            if (view == null) {
                f0.S("editTextCard");
                view = null;
            }
            view.setVisibility(0);
            EditText editText2 = this.B;
            if (editText2 == null) {
                f0.S("editText");
                editText2 = null;
            }
            editText2.setVisibility(0);
            if (this.f55749g) {
                EditText editText3 = this.B;
                if (editText3 == null) {
                    f0.S("editText");
                    editText3 = null;
                }
                RatingContext.SatisfiedContent satisfiedContent = this.f55747e;
                editText3.setHint(satisfiedContent != null ? satisfiedContent.getPlaceHolder() : null);
                editText = this.B;
                if (editText == null) {
                    f0.S("editText");
                    editText = null;
                }
                str = this.f55745c;
            } else {
                EditText editText4 = this.B;
                if (editText4 == null) {
                    f0.S("editText");
                    editText4 = null;
                }
                RatingContext.SatisfiedContent satisfiedContent2 = this.f55748f;
                editText4.setHint(satisfiedContent2 != null ? satisfiedContent2.getPlaceHolder() : null);
                EditText editText5 = this.B;
                if (editText5 == null) {
                    f0.S("editText");
                    editText5 = null;
                }
                str = this.f55746d;
            }
            editText.setText(str);
            NestedScrollView nestedScrollView2 = this.E;
            if (nestedScrollView2 == null) {
                f0.S("scrollView");
            } else {
                nestedScrollView = nestedScrollView2;
            }
            nestedScrollView.post(new l(this));
            return;
        }
        View view2 = this.A;
        if (view2 == null) {
            f0.S("editTextCard");
            view2 = null;
        }
        view2.setVisibility(8);
        EditText editText6 = this.B;
        if (editText6 == null) {
            f0.S("editText");
        } else {
            nestedScrollView = editText6;
        }
        nestedScrollView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void R0(RatingDialogFragment ratingDialogFragment) {
        f0.p(ratingDialogFragment, "this$0");
        NestedScrollView nestedScrollView = ratingDialogFragment.E;
        View view = null;
        if (nestedScrollView == null) {
            f0.S("scrollView");
            nestedScrollView = null;
        }
        View view2 = ratingDialogFragment.f55766x;
        if (view2 == null) {
            f0.S("feedbackView");
        } else {
            view = view2;
        }
        nestedScrollView.scrollTo(0, view.getBottom());
    }

    /* access modifiers changed from: private */
    public final void S0(int i10) {
        int i11;
        View view = null;
        if (i10 > 500) {
            TextView textView = this.D;
            if (textView == null) {
                f0.S("errorText");
                textView = null;
            }
            textView.setText(getString(b.n.character_limit_exceeded, Integer.valueOf(i10), 500));
            TextView textView2 = this.D;
            if (textView2 == null) {
                f0.S("errorText");
                textView2 = null;
            }
            textView2.setVisibility(0);
            View view2 = this.A;
            if (view2 == null) {
                f0.S("editTextCard");
            } else {
                view = view2;
            }
            i11 = b.g.tpds_shape_rect_error;
        } else {
            TextView textView3 = this.D;
            if (textView3 == null) {
                f0.S("errorText");
                textView3 = null;
            }
            textView3.setVisibility(8);
            View view3 = this.A;
            if (view3 == null) {
                f0.S("editTextCard");
            } else {
                view = view3;
            }
            i11 = b.g.iac_shape_rect_gray_dark_alpha_24;
        }
        view.setBackgroundResource(i11);
    }

    private final void T0() {
        m mVar = this.f55751i;
        if (mVar != null) {
            String str = this.f55743a;
            boolean z10 = this.f55749g;
            mVar.b(str, "satisfy", 0, z10 ? "satisfied" : "dissatisfied", z10 ? this.f55753k : this.f55755m, E0());
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a3, code lost:
        if (r8.f55753k.contains("Other") != false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00fd, code lost:
        if (r8.f55755m.contains("Other") != false) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void U0(boolean r9) {
        /*
            r8 = this;
            r8.f55749g = r9
            com.google.android.material.card.MaterialCardView r0 = r8.f55762t
            r1 = 0
            if (r0 != 0) goto L_0x000d
            java.lang.String r0 = "satisfiedCard"
            kotlin.jvm.internal.f0.S(r0)
            r0 = r1
        L_0x000d:
            r0.setChecked(r9)
            com.google.android.material.card.MaterialCardView r0 = r8.f55764v
            if (r0 != 0) goto L_0x001a
            java.lang.String r0 = "dissatisfiedCard"
            kotlin.jvm.internal.f0.S(r0)
            r0 = r1
        L_0x001a:
            r2 = 1
            r9 = r9 ^ r2
            r0.setChecked(r9)
            android.view.View r9 = r8.f55766x
            java.lang.String r0 = "feedbackView"
            if (r9 != 0) goto L_0x0029
            kotlin.jvm.internal.f0.S(r0)
            r9 = r1
        L_0x0029:
            r3 = 8
            r9.setVisibility(r3)
            android.view.View r9 = r8.A
            if (r9 != 0) goto L_0x0038
            java.lang.String r9 = "editTextCard"
            kotlin.jvm.internal.f0.S(r9)
            r9 = r1
        L_0x0038:
            r9.setVisibility(r3)
            android.widget.EditText r9 = r8.B
            if (r9 != 0) goto L_0x0045
            java.lang.String r9 = "editText"
            kotlin.jvm.internal.f0.S(r9)
            r9 = r1
        L_0x0045:
            r9.setVisibility(r3)
            boolean r9 = r8.f55749g
            java.lang.String r4 = "Other"
            r5 = 0
            java.lang.String r6 = "subtitle"
            if (r9 == 0) goto L_0x00a9
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext$SatisfiedContent r7 = r8.f55747e
            if (r7 == 0) goto L_0x00a9
            android.view.View r9 = r8.f55766x
            if (r9 != 0) goto L_0x005d
            kotlin.jvm.internal.f0.S(r0)
            r9 = r1
        L_0x005d:
            r9.setVisibility(r5)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext$SatisfiedContent r9 = r8.f55747e
            if (r9 == 0) goto L_0x0100
            boolean r0 = r9.isHasSubTitle()
            if (r0 == 0) goto L_0x0085
            android.widget.TextView r0 = r8.f55767y
            if (r0 != 0) goto L_0x0072
            kotlin.jvm.internal.f0.S(r6)
            r0 = r1
        L_0x0072:
            r0.setVisibility(r5)
            android.widget.TextView r0 = r8.f55767y
            if (r0 != 0) goto L_0x007d
            kotlin.jvm.internal.f0.S(r6)
            r0 = r1
        L_0x007d:
            java.lang.String r9 = r9.getSubTitle()
            r0.setText(r9)
            goto L_0x0090
        L_0x0085:
            android.widget.TextView r9 = r8.f55767y
            if (r9 != 0) goto L_0x008d
            kotlin.jvm.internal.f0.S(r6)
            r9 = r1
        L_0x008d:
            r9.setVisibility(r3)
        L_0x0090:
            com.tplink.libtpinappmessaging.view.TPFunctionRateCardView$b r9 = r8.f55750h
            java.util.List<java.lang.String> r0 = r8.f55752j
            java.util.Set<java.lang.String> r3 = r8.f55753k
            r9.k(r0, r3)
            boolean r9 = r8.f55756n
            if (r9 == 0) goto L_0x0100
            java.util.Set<java.lang.String> r9 = r8.f55753k
            boolean r9 = r9.contains(r4)
            if (r9 == 0) goto L_0x0100
        L_0x00a5:
            r8.Q0(r2)
            goto L_0x0100
        L_0x00a9:
            if (r9 != 0) goto L_0x0100
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext$SatisfiedContent r9 = r8.f55748f
            if (r9 == 0) goto L_0x0100
            android.view.View r9 = r8.f55766x
            if (r9 != 0) goto L_0x00b7
            kotlin.jvm.internal.f0.S(r0)
            r9 = r1
        L_0x00b7:
            r9.setVisibility(r5)
            com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext$SatisfiedContent r9 = r8.f55748f
            if (r9 == 0) goto L_0x0100
            boolean r0 = r9.isHasSubTitle()
            if (r0 == 0) goto L_0x00df
            android.widget.TextView r0 = r8.f55767y
            if (r0 != 0) goto L_0x00cc
            kotlin.jvm.internal.f0.S(r6)
            r0 = r1
        L_0x00cc:
            r0.setVisibility(r5)
            android.widget.TextView r0 = r8.f55767y
            if (r0 != 0) goto L_0x00d7
            kotlin.jvm.internal.f0.S(r6)
            r0 = r1
        L_0x00d7:
            java.lang.String r9 = r9.getSubTitle()
            r0.setText(r9)
            goto L_0x00ea
        L_0x00df:
            android.widget.TextView r9 = r8.f55767y
            if (r9 != 0) goto L_0x00e7
            kotlin.jvm.internal.f0.S(r6)
            r9 = r1
        L_0x00e7:
            r9.setVisibility(r3)
        L_0x00ea:
            com.tplink.libtpinappmessaging.view.TPFunctionRateCardView$b r9 = r8.f55750h
            java.util.List<java.lang.String> r0 = r8.f55754l
            java.util.Set<java.lang.String> r3 = r8.f55755m
            r9.k(r0, r3)
            boolean r9 = r8.f55757o
            if (r9 == 0) goto L_0x0100
            java.util.Set<java.lang.String> r9 = r8.f55755m
            boolean r9 = r9.contains(r4)
            if (r9 == 0) goto L_0x0100
            goto L_0x00a5
        L_0x0100:
            android.widget.Button r9 = r8.C
            if (r9 != 0) goto L_0x010a
            java.lang.String r9 = "submitBtn"
            kotlin.jvm.internal.f0.S(r9)
            goto L_0x010b
        L_0x010a:
            r1 = r9
        L_0x010b:
            boolean r9 = r8.D0()
            r1.setEnabled(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.RatingDialogFragment.U0(boolean):void");
    }

    public final boolean D0() {
        if (this.f55749g) {
            return H0();
        }
        if (this.f55754l.isEmpty()) {
            return true;
        }
        if (!(!this.f55755m.isEmpty())) {
            return false;
        }
        if (!this.f55755m.contains("Other")) {
            return true;
        }
        return G0();
    }

    public void N(@NotNull Activity activity, @NotNull FragmentManager fragmentManager) {
        f0.p(activity, "activity");
        f0.p(fragmentManager, "manager");
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            show(fragmentManager, W());
        }
    }

    public final void O0(@NotNull m mVar) {
        f0.p(mVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55751i = mVar;
    }

    @NotNull
    public String W() {
        String simpleName = ModalDialogFragment.class.getSimpleName();
        f0.o(simpleName, "ModalDialogFragment::class.java.simpleName");
        return simpleName;
    }

    public void h0(@NotNull com.tplink.libtpinappmessaging.windowmanager.b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55758p = bVar;
    }

    public boolean isShowing() {
        return true;
    }

    public void onCreate(@Nullable Bundle bundle) {
        Serializable serializable;
        Serializable serializable2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString("page_id") : null;
        String str2 = "";
        if (string == null) {
            string = str2;
        }
        this.f55743a = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("title");
        }
        if (str != null) {
            str2 = str;
        }
        this.f55744b = str2;
        Bundle arguments3 = getArguments();
        boolean z10 = false;
        if (!(arguments3 == null || (serializable2 = arguments3.getSerializable(J)) == null)) {
            RatingContext.SatisfiedContent satisfiedContent = (RatingContext.SatisfiedContent) serializable2;
            this.f55747e = satisfiedContent;
            this.f55756n = satisfiedContent.isEnableCustomEditing();
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (serializable = arguments4.getSerializable(K)) != null) {
            RatingContext.SatisfiedContent satisfiedContent2 = (RatingContext.SatisfiedContent) serializable;
            this.f55748f = satisfiedContent2;
            if (satisfiedContent2.isEnableCustomEditing()) {
                z10 = true;
            }
            this.f55757o = z10;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        List<String> ratingOptions;
        List<String> ratingOptions2;
        f0.p(layoutInflater, "inflater");
        P0();
        View inflate = layoutInflater.inflate(b.k.iac_layout_bottomsheet_rate_card_dialog, viewGroup, false);
        f0.o(inflate, "view");
        F0(inflate);
        TextView textView = this.f55761s;
        ImageView imageView = null;
        if (textView == null) {
            f0.S("ratingTitle");
            textView = null;
        }
        textView.setText(this.f55744b);
        TextView textView2 = this.f55763u;
        if (textView2 == null) {
            f0.S("satisfiedTitle");
            textView2 = null;
        }
        RatingContext.SatisfiedContent satisfiedContent = this.f55747e;
        textView2.setText(satisfiedContent != null ? satisfiedContent.getUserAttitude() : null);
        TextView textView3 = this.f55765w;
        if (textView3 == null) {
            f0.S("dissatisfiedTitle");
            textView3 = null;
        }
        RatingContext.SatisfiedContent satisfiedContent2 = this.f55748f;
        textView3.setText(satisfiedContent2 != null ? satisfiedContent2.getUserAttitude() : null);
        MaterialCardView materialCardView = this.f55762t;
        if (materialCardView == null) {
            f0.S("satisfiedCard");
            materialCardView = null;
        }
        materialCardView.setOnClickListener(new f(this));
        MaterialCardView materialCardView2 = this.f55764v;
        if (materialCardView2 == null) {
            f0.S("dissatisfiedCard");
            materialCardView2 = null;
        }
        materialCardView2.setOnClickListener(new g(this));
        RecyclerView recyclerView = this.f55768z;
        if (recyclerView == null) {
            f0.S("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new FlexboxLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.f55768z;
        if (recyclerView2 == null) {
            f0.S("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.f55750h);
        RatingContext.SatisfiedContent satisfiedContent3 = this.f55747e;
        if (!(satisfiedContent3 == null || (ratingOptions2 = satisfiedContent3.getRatingOptions()) == null)) {
            this.f55752j.addAll(ratingOptions2);
        }
        RatingContext.SatisfiedContent satisfiedContent4 = this.f55748f;
        if (!(satisfiedContent4 == null || (ratingOptions = satisfiedContent4.getRatingOptions()) == null)) {
            this.f55754l.addAll(ratingOptions);
        }
        EditText editText = this.B;
        if (editText == null) {
            f0.S("editText");
            editText = null;
        }
        editText.addTextChangedListener(new b(this));
        EditText editText2 = this.B;
        if (editText2 == null) {
            f0.S("editText");
            editText2 = null;
        }
        editText2.setImeActionLabel(getString(b.n.submit), 6);
        EditText editText3 = this.B;
        if (editText3 == null) {
            f0.S("editText");
            editText3 = null;
        }
        editText3.setOnEditorActionListener(new h(this));
        this.f55750h.j(new i(this));
        Button button = this.C;
        if (button == null) {
            f0.S("submitBtn");
            button = null;
        }
        button.setOnClickListener(new j(this));
        ImageView imageView2 = this.f55760r;
        if (imageView2 == null) {
            f0.S("endIv");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new k(this));
        return inflate;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        v0();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        f0.p(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        com.tplink.libtpinappmessaging.windowmanager.b bVar = this.f55758p;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }

    public void v() {
        dismiss();
    }

    public void v0() {
        this.F.clear();
    }

    @Nullable
    public View w0(int i10) {
        View findViewById;
        Map<Integer, View> map = this.F;
        View view = map.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (findViewById = view2.findViewById(i10)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }
}
