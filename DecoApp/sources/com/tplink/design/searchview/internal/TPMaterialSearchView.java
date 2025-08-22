package com.tplink.design.searchview.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import pb.b;

public class TPMaterialSearchView<T> extends FrameLayout implements Filter.FilterListener {

    /* renamed from: x  reason: collision with root package name */
    private static final int f46671x = 250;

    /* renamed from: a  reason: collision with root package name */
    private boolean f46672a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f46673b;

    /* renamed from: c  reason: collision with root package name */
    private View f46674c;

    /* renamed from: d  reason: collision with root package name */
    private View f46675d;

    /* renamed from: e  reason: collision with root package name */
    private ConstraintLayout f46676e;

    /* renamed from: f  reason: collision with root package name */
    private RecyclerView f46677f;

    /* renamed from: g  reason: collision with root package name */
    private EditText f46678g;

    /* renamed from: h  reason: collision with root package name */
    private ImageButton f46679h;

    /* renamed from: i  reason: collision with root package name */
    private ImageButton f46680i;

    /* renamed from: j  reason: collision with root package name */
    private TPBlankView f46681j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f46682k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public CharSequence f46683l;

    /* renamed from: m  reason: collision with root package name */
    private int f46684m;

    /* renamed from: n  reason: collision with root package name */
    private com.tplink.design.util.accessibility.h f46685n;

    /* renamed from: o  reason: collision with root package name */
    private f f46686o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public g f46687p;

    /* renamed from: q  reason: collision with root package name */
    private i f46688q;

    /* renamed from: r  reason: collision with root package name */
    private View.OnClickListener f46689r;

    /* renamed from: s  reason: collision with root package name */
    private ub.b<T> f46690s;

    /* renamed from: t  reason: collision with root package name */
    private SavedState f46691t;

    /* renamed from: u  reason: collision with root package name */
    private final RecyclerView.i f46692u;

    /* renamed from: v  reason: collision with root package name */
    private final View.OnClickListener f46693v;

    /* renamed from: w  reason: collision with root package name */
    private sb.c f46694w;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f46695a;

        /* renamed from: b  reason: collision with root package name */
        boolean f46696b;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (a) null);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f46695a = parcel.readString();
            this.f46696b = parcel.readInt() != 1 ? false : true;
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f46695a);
            parcel.writeInt(this.f46696b ? 1 : 0);
        }
    }

    class a extends RecyclerView.i {
        a() {
        }

        public void onChanged() {
            super.onChanged();
            TPMaterialSearchView.this.B();
        }

        public void onItemRangeChanged(int i10, int i11) {
            super.onItemRangeChanged(i10, i11);
            TPMaterialSearchView.this.B();
        }

        public void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            super.onItemRangeChanged(i10, i11, obj);
            TPMaterialSearchView.this.B();
        }

        public void onItemRangeInserted(int i10, int i11) {
            super.onItemRangeInserted(i10, i11);
            TPMaterialSearchView.this.B();
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
            super.onItemRangeMoved(i10, i11, i12);
            TPMaterialSearchView.this.B();
        }

        public void onItemRangeRemoved(int i10, int i11) {
            super.onItemRangeRemoved(i10, i11);
            TPMaterialSearchView.this.B();
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            if (editable != null && editable.toString().isEmpty()) {
                TPMaterialSearchView.this.setEditTextListener(editable.toString());
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CharSequence unused = TPMaterialSearchView.this.f46683l = charSequence;
            if (charSequence != null && !charSequence.toString().isEmpty()) {
                TPMaterialSearchView.this.setEditTextListener(charSequence.toString());
            }
            TPMaterialSearchView.this.v(charSequence);
        }
    }

    class c implements e {
        c() {
        }

        public void a(View view) {
        }

        public void b(View view) {
            if (TPMaterialSearchView.this.f46687p != null) {
                TPMaterialSearchView.this.f46687p.b();
            }
        }

        public void c(View view) {
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f46700a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f46701b;

        d(e eVar, View view) {
            this.f46700a = eVar;
            this.f46701b = view;
        }

        public void onAnimationCancel(Animator animator) {
            this.f46700a.a(this.f46701b);
        }

        public void onAnimationEnd(Animator animator) {
            this.f46700a.b(this.f46701b);
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
            this.f46700a.c(this.f46701b);
        }
    }

    public interface e {
        void a(View view);

        void b(View view);

        void c(View view);
    }

    public interface f {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public interface g {
        void a();

        void b();
    }

    private static class h extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final EditText f46702d;

        public h(EditText editText) {
            this.f46702d = editText;
        }

        public void C(@NonNull View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            if (this.f46702d.getText() != null) {
                CharSequence obj = this.f46702d.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    obj = this.f46702d.getHint();
                }
                f0Var.O1(obj);
            }
            f0Var.o1((CharSequence) null);
            f0Var.d1((CharSequence) null);
        }
    }

    public interface i {
        void a(String str);
    }

    public TPMaterialSearchView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPMaterialSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPMaterialSearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        this.f46672a = false;
        this.f46685n = null;
        this.f46693v = new d(this);
        this.f46692u = new a();
        n(context);
        m(context, attributeSet, i10);
    }

    private void A(boolean z10) {
        if (z10) {
            this.f46677f.setVisibility(0);
            this.f46681j.setVisibility(8);
            return;
        }
        this.f46677f.setVisibility(8);
        this.f46681j.setVisibility(0);
        View firstChildByBlankView = getFirstChildByBlankView();
        if (firstChildByBlankView != null) {
            com.tplink.design.util.accessibility.g.B(firstChildByBlankView, this.f46680i.getId());
        }
    }

    private View getFirstChildByBlankView() {
        for (int i10 = 0; i10 < this.f46681j.getChildCount(); i10++) {
            View childAt = this.f46681j.getChildAt(i10);
            if (childAt.getVisibility() == 0 && childAt.getImportantForAccessibility() == 1) {
                return childAt;
            }
        }
        return null;
    }

    private void i(CharSequence charSequence) {
        if (com.tplink.design.util.accessibility.g.q(getContext())) {
            com.tplink.design.util.accessibility.h hVar = this.f46685n;
            if (hVar == null) {
                this.f46685n = new com.tplink.design.util.accessibility.h(this, charSequence);
            } else {
                removeCallbacks(hVar);
                this.f46685n.a(charSequence);
            }
            postDelayed(this.f46685n, 250);
        }
    }

    private void l() {
        this.f46678g.setOnEditorActionListener(new b(this));
        this.f46678g.addTextChangedListener(new b());
        this.f46678g.setOnFocusChangeListener(new c(this));
    }

    private void m(Context context, AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPMaterialSearchView, i10, 0);
        int i11 = b.q.TPMaterialSearchView_searchBackground;
        if (obtainStyledAttributes.hasValue(i11)) {
            setBackgroundResource(obtainStyledAttributes.getResourceId(i11, 0));
        }
        int i12 = b.q.TPMaterialSearchView_android_textColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            setTextColor(obtainStyledAttributes.getColor(i12, 0));
        }
        int i13 = b.q.TPMaterialSearchView_android_textColorHint;
        if (obtainStyledAttributes.hasValue(i13)) {
            setHintTextColor(obtainStyledAttributes.getColor(i13, 0));
        }
        int i14 = b.q.TPMaterialSearchView_android_hint;
        if (obtainStyledAttributes.hasValue(i14)) {
            setHint(obtainStyledAttributes.getString(i14));
        }
        int i15 = b.q.TPMaterialSearchView_searchCloseIcon;
        if (obtainStyledAttributes.hasValue(i15)) {
            setCloseIconResource(obtainStyledAttributes.getResourceId(i15, 0));
        }
        int i16 = b.q.TPMaterialSearchView_searchBackIcon;
        if (obtainStyledAttributes.hasValue(i16)) {
            setBackIconResource(obtainStyledAttributes.getResourceId(i16, 0));
        }
        int i17 = b.q.TPMaterialSearchView_searchEmptyIcon;
        if (obtainStyledAttributes.hasValue(i17)) {
            setEmptyIconResource(obtainStyledAttributes.getResourceId(i17, 0));
        }
        int i18 = b.q.TPMaterialSearchView_searchEmptyText;
        if (obtainStyledAttributes.hasValue(i18)) {
            setEmptyText(obtainStyledAttributes.getString(i18));
        }
        obtainStyledAttributes.recycle();
    }

    private void n(Context context) {
        LayoutInflater.from(context).inflate(b.k.tpds_search_view_material, this, true);
        View findViewById = findViewById(b.h.search_layout);
        this.f46674c = findViewById;
        this.f46676e = (ConstraintLayout) findViewById.findViewById(b.h.search_top_bar);
        this.f46678g = (EditText) this.f46674c.findViewById(b.h.searchTextView);
        this.f46677f = (RecyclerView) this.f46674c.findViewById(b.h.suggestion_list);
        this.f46679h = (ImageButton) this.f46674c.findViewById(b.h.action_up_btn);
        this.f46680i = (ImageButton) this.f46674c.findViewById(b.h.action_empty_btn);
        this.f46675d = this.f46674c.findViewById(b.h.transparent_view);
        this.f46681j = (TPBlankView) this.f46674c.findViewById(b.h.empty_blank_view);
        this.f46678g.setOnClickListener(this.f46693v);
        this.f46679h.setOnClickListener(this.f46693v);
        this.f46680i.setOnClickListener(this.f46693v);
        this.f46675d.setOnClickListener(this.f46693v);
        this.f46681j.setBlankActionClickListener(new a(this));
        l();
        ViewCompat.B1(this.f46678g, new h(this.f46678g));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p(TextView textView, int i10, KeyEvent keyEvent) {
        u();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(View view, boolean z10) {
        if (z10) {
            y(this.f46678g);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        View.OnClickListener onClickListener;
        if (this.f46694w == null) {
            this.f46694w = new sb.c();
        }
        if (!this.f46694w.b(sb.d.b("com/tplink/design/searchview/internal/TPMaterialSearchView", "lambda$initiateView$1", new Object[]{view})) && (onClickListener = this.f46689r) != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        if (this.f46694w == null) {
            this.f46694w = new sb.c();
        }
        if (!this.f46694w.b(sb.d.b("com/tplink/design/searchview/internal/TPMaterialSearchView", "lambda$new$0", new Object[]{view}))) {
            if (view != this.f46679h) {
                if (view == this.f46680i) {
                    this.f46678g.setText("");
                    return;
                } else if (view == this.f46678g) {
                    B();
                    return;
                } else if (view != this.f46675d) {
                    return;
                }
            }
            j();
        }
    }

    /* access modifiers changed from: private */
    public void setEditTextListener(String str) {
        i iVar = this.f46688q;
        if (iVar != null) {
            iVar.a(str);
        }
    }

    private void u() {
        Editable text = this.f46678g.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            f fVar = this.f46686o;
            if (fVar == null || !fVar.onQueryTextSubmit(text.toString())) {
                j();
                this.f46678g.setText("");
            }
        }
    }

    /* access modifiers changed from: private */
    public void v(CharSequence charSequence) {
        int i10;
        ImageButton imageButton;
        Editable text = this.f46678g.getText();
        this.f46683l = text;
        if (!TextUtils.isEmpty(text)) {
            imageButton = this.f46680i;
            i10 = 0;
        } else {
            imageButton = this.f46680i;
            i10 = 8;
        }
        imageButton.setVisibility(i10);
        String str = null;
        if (this.f46686o != null && !TextUtils.equals(charSequence, this.f46682k)) {
            this.f46686o.onQueryTextChange(charSequence == null ? null : charSequence.toString());
        }
        if (charSequence != null) {
            str = charSequence.toString();
        }
        this.f46682k = str;
    }

    private static void w(View view, e eVar) {
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, view.getWidth() - ((int) TypedValue.applyDimension(1, 24.0f, view.getResources().getDisplayMetrics())), view.getHeight() / 2, 0.0f, (float) Math.max(view.getWidth(), view.getHeight()));
        view.setVisibility(0);
        createCircularReveal.addListener(new d(eVar, view));
        createCircularReveal.start();
    }

    private void x() {
        c cVar = new c();
        this.f46674c.setVisibility(0);
        w(this.f46676e, cVar);
    }

    public void B() {
        CharSequence charSequence;
        Context context;
        int i10;
        ub.b<T> bVar = this.f46690s;
        boolean z10 = false;
        int itemCount = bVar != null ? bVar.getItemCount() : 0;
        if (this.f46684m != itemCount) {
            this.f46684m = itemCount;
            if (itemCount <= 0) {
                charSequence = this.f46681j.getBlankLabel();
                if (TextUtils.isEmpty(charSequence)) {
                    context = getContext();
                    i10 = b.o.tpds_search_result_empty;
                }
                i(charSequence);
            } else if (itemCount > 1) {
                charSequence = getContext().getString(b.o.tpds_search_results, new Object[]{Integer.valueOf(this.f46684m)});
                i(charSequence);
            } else {
                context = getContext();
                i10 = b.o.tpds_search_result;
            }
            charSequence = context.getString(i10);
            i(charSequence);
        }
        if (this.f46684m > 0) {
            z10 = true;
        }
        A(z10);
    }

    public void clearFocus() {
        this.f46673b = true;
        k(this);
        super.clearFocus();
        this.f46678g.clearFocus();
        this.f46673b = false;
    }

    public void j() {
        if (o()) {
            this.f46678g.setText("");
            A(false);
            clearFocus();
            this.f46674c.setVisibility(8);
            g gVar = this.f46687p;
            if (gVar != null) {
                gVar.a();
            }
            this.f46672a = false;
        }
    }

    public void k(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public boolean o() {
        return this.f46672a;
    }

    public void onFilterComplete(int i10) {
        B();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f46691t = savedState;
        if (savedState.f46696b) {
            z(false);
            setQuery(this.f46691t.f46695a, false);
        }
        super.onRestoreInstanceState(this.f46691t.getSuperState());
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        this.f46691t = savedState;
        CharSequence charSequence = this.f46683l;
        savedState.f46695a = charSequence != null ? charSequence.toString() : null;
        SavedState savedState2 = this.f46691t;
        savedState2.f46696b = this.f46672a;
        return savedState2;
    }

    public boolean requestFocus(int i10, Rect rect) {
        if (!this.f46673b && isFocusable()) {
            return this.f46678g.requestFocus(i10, rect);
        }
        return false;
    }

    public void setBackDescResource(CharSequence charSequence) {
        this.f46679h.setContentDescription(charSequence);
    }

    public void setBackIcon(Drawable drawable) {
        this.f46679h.setImageDrawable(drawable);
    }

    public void setBackIconResource(@DrawableRes int i10) {
        this.f46679h.setImageResource(i10);
    }

    public void setBackOnClickListener(View.OnClickListener onClickListener) {
        this.f46679h.setOnClickListener(onClickListener);
    }

    public void setBackground(Drawable drawable) {
        this.f46676e.setBackground(drawable);
    }

    public void setBackgroundColor(int i10) {
        this.f46676e.setBackgroundColor(i10);
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        this.f46676e.setBackgroundResource(i10);
    }

    public void setClearDescResource(CharSequence charSequence) {
        this.f46680i.setContentDescription(charSequence);
    }

    public void setCloseIcon(Drawable drawable) {
        this.f46680i.setImageDrawable(drawable);
    }

    public void setCloseIconResource(@DrawableRes int i10) {
        this.f46680i.setImageResource(i10);
    }

    public void setEmptyActionBtnClickListener(View.OnClickListener onClickListener) {
        this.f46689r = onClickListener;
    }

    public void setEmptyActionBtnText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f46681j.setBlankActionTextVisibility(false);
            return;
        }
        this.f46681j.setBlankActionTextVisibility(true);
        this.f46681j.setBlankActionText(charSequence);
    }

    public void setEmptyIcon(Drawable drawable) {
        this.f46681j.setBlankImage(drawable);
    }

    public void setEmptyIconResource(@DrawableRes int i10) {
        this.f46681j.setBlankImage(i10);
    }

    public void setEmptyText(CharSequence charSequence) {
        this.f46681j.setBlankLabelVisibility(true);
        this.f46681j.setBlankLabel(charSequence);
    }

    public void setHint(CharSequence charSequence) {
        this.f46678g.setHint(charSequence);
    }

    public void setHintTextColor(int i10) {
        this.f46678g.setHintTextColor(i10);
    }

    public void setIsTextChangeListener(i iVar) {
        this.f46688q = iVar;
    }

    public void setMaxLength(int i10) {
        if (i10 > -1) {
            this.f46678g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
        }
    }

    public void setOnQueryTextListener(f fVar) {
        this.f46686o = fVar;
    }

    public void setOnSearchViewListener(g gVar) {
        this.f46687p = gVar;
    }

    public void setQuery(CharSequence charSequence, boolean z10) {
        this.f46678g.setText(charSequence);
        if (charSequence != null) {
            EditText editText = this.f46678g;
            editText.setSelection(editText.length());
            this.f46683l = charSequence;
        }
        if (z10 && !TextUtils.isEmpty(charSequence)) {
            u();
        }
    }

    public void setSearchViewAdapter(ub.b<T> bVar) {
        bVar.registerAdapterDataObserver(this.f46692u);
        this.f46690s = bVar;
        this.f46677f.setAdapter(bVar);
        B();
    }

    public void setSuggestionAnimatorEnable(boolean z10) {
        if (z10) {
            androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i();
            iVar.y(120);
            iVar.z(250);
            iVar.B(250);
            iVar.C(120);
            iVar.Y(true);
            this.f46677f.setItemAnimator(iVar);
        } else {
            this.f46677f.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        B();
    }

    public void setSuggestionBackground(Drawable drawable) {
        this.f46677f.setBackground(drawable);
    }

    public void setSuggestionBackgroundResource(@DrawableRes int i10) {
        this.f46677f.setBackgroundResource(i10);
    }

    public void setSuggestionLayoutManager(@Nullable RecyclerView.LayoutManager layoutManager) {
        this.f46677f.setLayoutManager(layoutManager);
        B();
    }

    public void setSuggestionLayoutMargin(int i10, int i11, int i12, int i13) {
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.f46677f.getLayoutParams();
        bVar.setMargins(i10, i11, i12, i13);
        this.f46677f.setLayoutParams(bVar);
        B();
    }

    public void setTextColor(int i10) {
        this.f46678g.setTextColor(i10);
    }

    public void t(boolean z10) {
        this.f46681j.setActionAsLink(z10);
    }

    public void y(View view) {
        view.requestFocus();
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    public void z(boolean z10) {
        if (!o()) {
            this.f46678g.setText("");
            this.f46678g.requestFocus();
            if (z10) {
                x();
            } else {
                this.f46674c.setVisibility(0);
                g gVar = this.f46687p;
                if (gVar != null) {
                    gVar.b();
                }
            }
            this.f46672a = true;
        }
    }
}
