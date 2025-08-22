package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import dd.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import sb.d;
import yc.b;

public class TPFunctionRateCardView extends ConstraintLayout {
    public static final int S4 = 500;
    /* access modifiers changed from: private */
    public String E3;
    private boolean E4;
    private final List<ImageView> I;
    private final List<String> J;
    private final Set<String> K;
    private final List<String> L;
    private final Set<String> M;
    /* access modifiers changed from: private */
    public String M3;
    private sb.c M4;
    private TextView O2;
    private b P;
    private m Q;
    private c S;
    private View V1;
    private View V2;
    private boolean W;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f55775b1;

    /* renamed from: b2  reason: collision with root package name */
    private EditText f55776b2;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public int f55777i1;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public Button f55778i2;

    /* renamed from: v1  reason: collision with root package name */
    private ImageView f55779v1;

    /* renamed from: v2  reason: collision with root package name */
    private ConstraintLayout f55780v2;

    /* renamed from: w2  reason: collision with root package name */
    private TextView f55781w2;

    /* renamed from: w3  reason: collision with root package name */
    private String f55782w3;

    /* renamed from: x1  reason: collision with root package name */
    private TextView f55783x1;

    /* renamed from: x2  reason: collision with root package name */
    private TextView f55784x2;

    /* renamed from: y1  reason: collision with root package name */
    private TextView f55785y1;

    /* renamed from: y2  reason: collision with root package name */
    private RatingContext f55786y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (TPFunctionRateCardView.this.f55777i1 == 5) {
                String unused = TPFunctionRateCardView.this.E3 = editable.toString();
            } else {
                String unused2 = TPFunctionRateCardView.this.M3 = editable.toString();
            }
            TPFunctionRateCardView.this.m0(editable.toString().length());
            TPFunctionRateCardView.this.f55778i2.setEnabled(TPFunctionRateCardView.this.Z());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    static class b extends RecyclerView.Adapter<a> {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f55788a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private Set<String> f55789b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private View.OnClickListener f55790c;

        /* renamed from: d  reason: collision with root package name */
        private sb.c f55791d;

        static class a extends RecyclerView.a0 {
            /* access modifiers changed from: private */
            public final TextView I;

            public a(@NonNull View view) {
                super(view);
                this.I = (TextView) view.findViewById(b.h.rate_text);
            }
        }

        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(String str, int i10, View view) {
            if (this.f55791d == null) {
                this.f55791d = new sb.c();
            }
            if (!this.f55791d.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView$FunctionRateAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
                if (this.f55789b.contains(str)) {
                    this.f55789b.remove(str);
                } else {
                    this.f55789b.add(str);
                }
                notifyItemChanged(i10);
                View.OnClickListener onClickListener = this.f55790c;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }

        public int f() {
            return this.f55789b.size();
        }

        public int getItemCount() {
            return this.f55788a.size();
        }

        /* renamed from: h */
        public void onBindViewHolder(@NonNull a aVar, int i10) {
            String str = this.f55788a.get(i10);
            aVar.I.setText(str);
            aVar.I.setSelected(this.f55789b.contains(str));
            aVar.I.setOnClickListener(new w(this, str, i10));
        }

        @NonNull
        /* renamed from: i */
        public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(b.k.iac_item_function_rate, viewGroup, false));
        }

        public void j(View.OnClickListener onClickListener) {
            this.f55790c = onClickListener;
        }

        public void k(List<String> list, Set<String> set) {
            if (list != null && set != null) {
                this.f55788a.clear();
                this.f55788a.addAll(list);
                this.f55789b = set;
                notifyDataSetChanged();
            }
        }
    }

    public interface c {
        void a(int i10);
    }

    public TPFunctionRateCardView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public TPFunctionRateCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPFunctionRateCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new HashSet();
        this.L = new ArrayList();
        this.M = new HashSet();
        this.E3 = null;
        this.M3 = null;
        this.E4 = true;
        W(LayoutInflater.from(context).inflate(b.k.iac_layout_function_rate, this));
    }

    private void V() {
        InputMethodManager inputMethodManager = getInputMethodManager();
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    private void W(View view) {
        ImageView imageView = (ImageView) view.findViewById(b.h.rate_close_btn);
        this.f55779v1 = imageView;
        imageView.setOnClickListener(new m(this));
        this.f55783x1 = (TextView) view.findViewById(b.h.rate_title_text);
        this.f55785y1 = (TextView) view.findViewById(b.h.rate_subtitle_text);
        this.V1 = view.findViewById(b.h.suggestions_card);
        this.f55776b2 = (EditText) view.findViewById(b.h.suggestions_text);
        this.f55778i2 = (Button) view.findViewById(b.h.rate_submit_btn);
        this.f55780v2 = (ConstraintLayout) view.findViewById(b.h.rate_detail_card);
        this.f55781w2 = (TextView) view.findViewById(b.h.rate_satisfied);
        this.f55784x2 = (TextView) view.findViewById(b.h.rate_dissatisfied);
        this.O2 = (TextView) view.findViewById(b.h.error_text);
        ImageView imageView2 = (ImageView) view.findViewById(b.h.rate_star_1);
        imageView2.setOnClickListener(new n(this));
        this.I.add(imageView2);
        ImageView imageView3 = (ImageView) view.findViewById(b.h.rate_star_2);
        imageView3.setOnClickListener(new o(this));
        this.I.add(imageView3);
        ImageView imageView4 = (ImageView) view.findViewById(b.h.rate_star_3);
        imageView4.setOnClickListener(new p(this));
        this.I.add(imageView4);
        ImageView imageView5 = (ImageView) view.findViewById(b.h.rate_star_4);
        imageView5.setOnClickListener(new q(this));
        this.I.add(imageView5);
        ImageView imageView6 = (ImageView) view.findViewById(b.h.rate_star_5);
        imageView6.setOnClickListener(new r(this));
        this.I.add(imageView6);
        b bVar = new b();
        this.P = bVar;
        bVar.j(new s(this));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(b.h.rate_parts_rv);
        recyclerView.setAdapter(this.P);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(getContext()));
        this.f55778i2.setEnabled(false);
        this.f55778i2.setOnClickListener(new t(this));
        this.f55776b2.addTextChangedListener(new a());
        this.f55776b2.setImeActionLabel(getContext().getString(b.n.submit), 6);
        this.f55776b2.setOnEditorActionListener(new u(this));
    }

    private boolean X() {
        return TextUtils.isEmpty(this.M3) || this.M3.length() <= 500;
    }

    private boolean Y() {
        return TextUtils.isEmpty(this.E3) || this.E3.length() <= 500;
    }

    /* access modifiers changed from: private */
    public boolean Z() {
        if (this.f55777i1 == 5) {
            return Y();
        }
        if (this.L.isEmpty()) {
            return true;
        }
        if (this.M.isEmpty()) {
            return false;
        }
        if (!this.M.contains("Other")) {
            return true;
        }
        return X();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(View view) {
        m mVar;
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$0", new Object[]{view})) && (mVar = this.Q) != null) {
            mVar.a(this.f55782w3, "star");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$1", new Object[]{view}))) {
            k0(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$2", new Object[]{view}))) {
            k0(2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$3", new Object[]{view}))) {
            k0(3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$4", new Object[]{view}))) {
            k0(4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$5", new Object[]{view}))) {
            k0(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(View view) {
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        boolean z10 = true;
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$6", new Object[]{view}))) {
            if ((this.f55777i1 != 5 || !this.W || !this.K.contains("Other")) && (this.f55777i1 == 5 || !this.f55775b1 || !this.M.contains("Other"))) {
                z10 = false;
            }
            l0(z10);
            this.f55778i2.setEnabled(Z());
        }
    }

    private InputMethodManager getInputMethodManager() {
        return (InputMethodManager) getContext().getSystemService("input_method");
    }

    @Nullable
    private String getUserSuggestion() {
        int i10 = this.f55777i1;
        if (i10 == 5 && this.W) {
            return this.E3;
        }
        if (i10 == 5 || !this.f55775b1) {
            return null;
        }
        return this.M3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(View view) {
        m mVar;
        if (this.M4 == null) {
            this.M4 = new sb.c();
        }
        boolean z10 = true;
        if (!this.M4.b(d.b("com/tplink/libtpinappmessaging/view/TPFunctionRateCardView", "lambda$initView$7", new Object[]{view})) && (mVar = this.Q) != null) {
            int i10 = this.f55777i1;
            if (i10 != 5) {
                z10 = false;
            }
            mVar.b(this.f55782w3, "star", i10, (String) null, z10 ? this.K : this.M, getUserSuggestion());
            V();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i0(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        V();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(NestedScrollView nestedScrollView, boolean z10) {
        nestedScrollView.scrollTo(0, z10 ? this.V2.getTop() : this.V2.getBottom());
    }

    private void k0(int i10) {
        setUserRatePoint(i10);
        this.f55780v2.setVisibility(0);
        this.f55778i2.setVisibility(0);
        this.f55778i2.setEnabled(Z());
        s0();
        if (this.E4) {
            n0(true);
            this.E4 = false;
        }
    }

    private void l0(boolean z10) {
        EditText editText;
        String str;
        if (z10) {
            this.V1.setVisibility(0);
            this.f55776b2.setVisibility(0);
            if (this.f55777i1 == 5) {
                this.f55776b2.setHint(this.f55786y2.getSatisfiedContent().getPlaceHolder());
                editText = this.f55776b2;
                str = this.E3;
            } else {
                this.f55776b2.setHint(this.f55786y2.getUnsatisfiedContent().getPlaceHolder());
                editText = this.f55776b2;
                str = this.M3;
            }
            editText.setText(str);
            n0(false);
            return;
        }
        V();
        this.V1.setVisibility(8);
        this.f55776b2.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void m0(int i10) {
        View view;
        int i11;
        if (i10 > 500) {
            this.O2.setText(getContext().getString(b.n.character_limit_exceeded, new Object[]{Integer.valueOf(i10), 500}));
            this.O2.setVisibility(0);
            view = this.V1;
            i11 = b.g.tpds_shape_rect_error;
        } else {
            this.O2.setVisibility(8);
            view = this.V1;
            i11 = b.g.iac_shape_rect_gray_dark_alpha_24;
        }
        view.setBackgroundResource(i11);
    }

    private void n0(boolean z10) {
        View view = this.V2;
        if (view != null) {
            try {
                NestedScrollView nestedScrollView = (NestedScrollView) view.getParent().getParent();
                nestedScrollView.post(new v(this, nestedScrollView, z10));
            } catch (Exception unused) {
            }
        }
    }

    private void p0() {
        View view;
        if (this.f55786y2.getUnsatisfiedContent() == null || this.L.isEmpty()) {
            view = this.f55780v2;
        } else {
            this.f55780v2.setVisibility(0);
            this.f55785y1.setText(this.f55786y2.getUnsatisfiedContent().getSubTitle());
            this.P.k(this.L, this.M);
            if (this.M.contains("Other")) {
                this.f55776b2.setVisibility(0);
                this.V1.setVisibility(0);
                this.f55776b2.setHint(this.f55786y2.getUnsatisfiedContent().getPlaceHolder());
                this.f55776b2.setText(this.M3);
                return;
            }
            this.f55776b2.setVisibility(8);
            view = this.V1;
        }
        view.setVisibility(8);
    }

    private void s0() {
        if (this.f55777i1 == 5) {
            t0();
        } else {
            p0();
        }
    }

    private void setUserRatePoint(int i10) {
        this.f55777i1 = i10;
        int i11 = 0;
        while (i11 < this.I.size()) {
            this.I.get(i11).setImageResource(i11 < this.f55777i1 ? b.g.iac_svg_star_selected : b.g.iac_svg_star_unselected);
            i11++;
        }
        c cVar = this.S;
        if (cVar != null) {
            cVar.a(this.f55777i1);
        }
    }

    private void t0() {
        View view;
        if (this.f55786y2.getSatisfiedContent() == null || this.J.isEmpty()) {
            view = this.f55780v2;
        } else {
            this.f55780v2.setVisibility(0);
            this.f55785y1.setText(this.f55786y2.getSatisfiedContent().getSubTitle());
            this.P.k(this.J, this.K);
            if (this.K.contains("Other")) {
                this.f55776b2.setVisibility(0);
                this.V1.setVisibility(0);
                this.f55776b2.setHint(this.f55786y2.getSatisfiedContent().getPlaceHolder());
                this.f55776b2.setText(this.E3);
                return;
            }
            this.f55776b2.setVisibility(8);
            view = this.V1;
        }
        view.setVisibility(8);
    }

    public int getUserRate() {
        return this.f55777i1;
    }

    public List<String> getUserRateItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f55777i1 == 5 ? this.K : this.M);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public void setCloseIcon(int i10) {
        this.f55779v1.setImageResource(i10);
    }

    public void setDissatisfiedDescriptionText(@StringRes int i10) {
        this.f55784x2.setText(i10);
    }

    public void setDissatisfiedStrList(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.L.clear();
            this.L.addAll(list);
        }
    }

    public void setOnRateChangedListener(c cVar) {
        this.S = cVar;
    }

    public void setParentView(View view) {
        this.V2 = view;
    }

    public void setRatingContext(RatingContext ratingContext, String str) {
        if (ratingContext != null) {
            this.f55782w3 = str;
            this.f55786y2 = ratingContext;
            this.f55783x1.setText(ratingContext.getTitle());
            this.f55781w2.setText(ratingContext.getSatisfiedContent().getUserAttitude());
            this.f55784x2.setText(ratingContext.getUnsatisfiedContent().getUserAttitude());
            setSatisfiedStrList(ratingContext.getSatisfiedContent().getRatingOptions());
            setDissatisfiedStrList(ratingContext.getUnsatisfiedContent().getRatingOptions());
            this.W = ratingContext.getSatisfiedContent().isEnableCustomEditing();
            this.f55775b1 = ratingContext.getUnsatisfiedContent().isEnableCustomEditing();
        }
    }

    public void setRatingSubmitListener(m mVar) {
        this.Q = mVar;
    }

    public void setSatisfiedDescriptionText(@StringRes int i10) {
        this.f55781w2.setText(i10);
    }

    public void setSatisfiedStrList(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.J.clear();
            this.J.addAll(list);
        }
    }

    public void setSubTitleText(@StringRes int i10) {
        this.f55785y1.setText(i10);
    }

    public void setSubmitButtonText(@StringRes int i10) {
        this.f55778i2.setText(i10);
    }

    public void setSuggestionHintText(@StringRes int i10) {
        this.f55776b2.setHint(i10);
    }

    public void setTitleText(@StringRes int i10) {
        this.f55783x1.setText(i10);
    }
}
