package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.g0;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.transition.k0;
import androidx.transition.n;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

public class TextInputLayout extends LinearLayout {
    public static final int BOX_BACKGROUND_FILLED = 1;
    public static final int BOX_BACKGROUND_NONE = 0;
    public static final int BOX_BACKGROUND_OUTLINE = 2;
    private static final int DEFAULT_PLACEHOLDER_FADE_DURATION = 87;
    private static final int DEF_STYLE_RES = a.n.Widget_Design_TextInputLayout;
    private static final int[][] EDIT_TEXT_BACKGROUND_RIPPLE_STATE = {new int[]{16842919}, new int[0]};
    public static final int END_ICON_CLEAR_TEXT = 2;
    public static final int END_ICON_CUSTOM = -1;
    public static final int END_ICON_DROPDOWN_MENU = 3;
    public static final int END_ICON_NONE = 0;
    public static final int END_ICON_PASSWORD_TOGGLE = 1;
    private static final int INVALID_MAX_LENGTH = -1;
    private static final int LABEL_SCALE_ANIMATION_DURATION = 167;
    private static final String LOG_TAG = "TextInputLayout";
    private static final int NO_WIDTH = -1;
    private static final int PLACEHOLDER_START_DELAY = 67;
    private ValueAnimator animator;
    private boolean areCornerRadiiRtl;
    @Nullable
    private MaterialShapeDrawable boxBackground;
    private boolean boxBackgroundApplied;
    @ColorInt
    private int boxBackgroundColor;
    private int boxBackgroundMode;
    private int boxCollapsedPaddingTopPx;
    private final int boxLabelCutoutPaddingPx;
    @ColorInt
    private int boxStrokeColor;
    private int boxStrokeWidthDefaultPx;
    private int boxStrokeWidthFocusedPx;
    private int boxStrokeWidthPx;
    @Nullable
    private MaterialShapeDrawable boxUnderlineDefault;
    @Nullable
    private MaterialShapeDrawable boxUnderlineFocused;
    final com.google.android.material.internal.b collapsingTextHelper;
    boolean counterEnabled;
    private int counterMaxLength;
    private int counterOverflowTextAppearance;
    @Nullable
    private ColorStateList counterOverflowTextColor;
    private boolean counterOverflowed;
    private int counterTextAppearance;
    @Nullable
    private ColorStateList counterTextColor;
    @Nullable
    private TextView counterView;
    @ColorInt
    private int defaultFilledBackgroundColor;
    private ColorStateList defaultHintTextColor;
    @ColorInt
    private int defaultStrokeColor;
    @ColorInt
    private int disabledColor;
    @ColorInt
    private int disabledFilledBackgroundColor;
    EditText editText;
    private final LinkedHashSet<g> editTextAttachedListeners;
    @Nullable
    private Drawable endDummyDrawable;
    private int endDummyDrawableWidth;
    /* access modifiers changed from: private */
    @NonNull
    public final s endLayout;
    private boolean expandedHintEnabled;
    private StateListDrawable filledDropDownMenuBackground;
    @ColorInt
    private int focusedFilledBackgroundColor;
    @ColorInt
    private int focusedStrokeColor;
    private ColorStateList focusedTextColor;
    private CharSequence hint;
    private boolean hintAnimationEnabled;
    private boolean hintEnabled;
    private boolean hintExpanded;
    @ColorInt
    private int hoveredFilledBackgroundColor;
    @ColorInt
    private int hoveredStrokeColor;
    private boolean inDrawableStateChanged;
    /* access modifiers changed from: private */
    public final v indicatorViewController;
    @NonNull
    private final FrameLayout inputFrame;
    private boolean isProvidingHint;
    @NonNull
    private f lengthCounter;
    private int maxEms;
    private int maxWidth;
    private int minEms;
    private int minWidth;
    private Drawable originalEditTextEndDrawable;
    private CharSequence originalHint;
    private MaterialShapeDrawable outlinedDropDownMenuBackground;
    /* access modifiers changed from: private */
    public boolean placeholderEnabled;
    @Nullable
    private n placeholderFadeIn;
    @Nullable
    private n placeholderFadeOut;
    private CharSequence placeholderText;
    private int placeholderTextAppearance;
    @Nullable
    private ColorStateList placeholderTextColor;
    private TextView placeholderTextView;
    /* access modifiers changed from: private */
    public boolean restoringSavedState;
    @NonNull
    private com.google.android.material.shape.n shapeAppearanceModel;
    @Nullable
    private Drawable startDummyDrawable;
    private int startDummyDrawableWidth;
    /* access modifiers changed from: private */
    @NonNull
    public final z startLayout;
    private ColorStateList strokeErrorColor;
    private final Rect tmpBoundsRect;
    private final Rect tmpRect;
    private final RectF tmpRectF;
    private Typeface typeface;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BoxBackgroundMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EndIconMode {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        CharSequence f25160c;

        /* renamed from: d  reason: collision with root package name */
        boolean f25161d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Nullable
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @NonNull
            /* renamed from: b */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @NonNull
            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f25160c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f25161d = parcel.readInt() != 1 ? false : true;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.f25160c + "}";
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f25160c, parcel, i10);
            parcel.writeInt(this.f25161d ? 1 : 0);
        }
    }

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.updateLabelState(!textInputLayout.restoringSavedState);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.counterEnabled) {
                textInputLayout2.updateCounter(editable);
            }
            if (TextInputLayout.this.placeholderEnabled) {
                TextInputLayout.this.updatePlaceholderText(editable);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            TextInputLayout.this.endLayout.i();
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            TextInputLayout.this.editText.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.collapsingTextHelper.A0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        private final TextInputLayout f25166d;

        public e(@NonNull TextInputLayout textInputLayout) {
            this.f25166d = textInputLayout;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x008c, code lost:
            if (r3 != null) goto L_0x008e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void C(@androidx.annotation.NonNull android.view.View r14, @androidx.annotation.NonNull androidx.core.view.accessibility.f0 r15) {
            /*
                r13 = this;
                super.C(r14, r15)
                com.google.android.material.textfield.TextInputLayout r0 = r13.f25166d
                android.widget.EditText r0 = r0.getEditText()
                if (r0 == 0) goto L_0x0010
                android.text.Editable r0 = r0.getText()
                goto L_0x0011
            L_0x0010:
                r0 = 0
            L_0x0011:
                com.google.android.material.textfield.TextInputLayout r1 = r13.f25166d
                java.lang.CharSequence r1 = r1.getHint()
                com.google.android.material.textfield.TextInputLayout r2 = r13.f25166d
                java.lang.CharSequence r2 = r2.getError()
                com.google.android.material.textfield.TextInputLayout r3 = r13.f25166d
                java.lang.CharSequence r3 = r3.getPlaceholderText()
                com.google.android.material.textfield.TextInputLayout r4 = r13.f25166d
                int r4 = r4.getCounterMaxLength()
                com.google.android.material.textfield.TextInputLayout r5 = r13.f25166d
                java.lang.CharSequence r5 = r5.getCounterOverflowDescription()
                boolean r6 = android.text.TextUtils.isEmpty(r0)
                r7 = 1
                r6 = r6 ^ r7
                boolean r8 = android.text.TextUtils.isEmpty(r1)
                r8 = r8 ^ r7
                com.google.android.material.textfield.TextInputLayout r9 = r13.f25166d
                boolean r9 = r9.isHintExpanded()
                r9 = r9 ^ r7
                boolean r10 = android.text.TextUtils.isEmpty(r2)
                r10 = r10 ^ r7
                if (r10 != 0) goto L_0x0051
                boolean r11 = android.text.TextUtils.isEmpty(r5)
                if (r11 != 0) goto L_0x004f
                goto L_0x0051
            L_0x004f:
                r11 = 0
                goto L_0x0052
            L_0x0051:
                r11 = r7
            L_0x0052:
                if (r8 == 0) goto L_0x0059
                java.lang.String r1 = r1.toString()
                goto L_0x005b
            L_0x0059:
                java.lang.String r1 = ""
            L_0x005b:
                com.google.android.material.textfield.TextInputLayout r8 = r13.f25166d
                com.google.android.material.textfield.z r8 = r8.startLayout
                r8.A(r15)
                java.lang.String r8 = ", "
                if (r6 == 0) goto L_0x006c
                r15.O1(r0)
                goto L_0x0091
            L_0x006c:
                boolean r12 = android.text.TextUtils.isEmpty(r1)
                if (r12 != 0) goto L_0x008c
                r15.O1(r1)
                if (r9 == 0) goto L_0x0091
                if (r3 == 0) goto L_0x0091
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r1)
                r9.append(r8)
                r9.append(r3)
                java.lang.String r3 = r9.toString()
                goto L_0x008e
            L_0x008c:
                if (r3 == 0) goto L_0x0091
            L_0x008e:
                r15.O1(r3)
            L_0x0091:
                boolean r3 = android.text.TextUtils.isEmpty(r1)
                if (r3 != 0) goto L_0x00bd
                int r3 = android.os.Build.VERSION.SDK_INT
                r9 = 26
                if (r3 < r9) goto L_0x00a1
                r15.o1(r1)
                goto L_0x00b8
            L_0x00a1:
                if (r6 == 0) goto L_0x00b5
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r0)
                r3.append(r8)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
            L_0x00b5:
                r15.O1(r1)
            L_0x00b8:
                r1 = r6 ^ 1
                r15.K1(r1)
            L_0x00bd:
                if (r0 == 0) goto L_0x00c6
                int r0 = r0.length()
                if (r0 != r4) goto L_0x00c6
                goto L_0x00c7
            L_0x00c6:
                r4 = -1
            L_0x00c7:
                r15.x1(r4)
                if (r11 == 0) goto L_0x00d3
                if (r10 == 0) goto L_0x00cf
                goto L_0x00d0
            L_0x00cf:
                r2 = r5
            L_0x00d0:
                r15.k1(r2)
            L_0x00d3:
                com.google.android.material.textfield.TextInputLayout r0 = r13.f25166d
                com.google.android.material.textfield.v r0 = r0.indicatorViewController
                android.view.View r0 = r0.u()
                if (r0 == 0) goto L_0x00e2
                r15.r1(r0)
            L_0x00e2:
                com.google.android.material.textfield.TextInputLayout r0 = r13.f25166d
                com.google.android.material.textfield.s r0 = r0.endLayout
                com.google.android.material.textfield.t r0 = r0.o()
                r0.o(r14, r15)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.e.C(android.view.View, androidx.core.view.accessibility.f0):void");
        }

        public void D(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.D(view, accessibilityEvent);
            this.f25166d.endLayout.o().p(view, accessibilityEvent);
        }
    }

    public interface f {
        int a(@Nullable Editable editable);
    }

    public interface g {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    public interface h {
        void a(@NonNull TextInputLayout textInputLayout, int i10);
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.textInputStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInputLayout(@androidx.annotation.NonNull android.content.Context r21, @androidx.annotation.Nullable android.util.AttributeSet r22, int r23) {
        /*
            r20 = this;
            r0 = r20
            r7 = r22
            r8 = r23
            int r9 = DEF_STYLE_RES
            r1 = r21
            android.content.Context r1 = d3.a.c(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            r10 = -1
            r0.minEms = r10
            r0.maxEms = r10
            r0.minWidth = r10
            r0.maxWidth = r10
            com.google.android.material.textfield.v r1 = new com.google.android.material.textfield.v
            r1.<init>(r0)
            r0.indicatorViewController = r1
            com.google.android.material.textfield.d0 r1 = new com.google.android.material.textfield.d0
            r1.<init>()
            r0.lengthCounter = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.tmpRect = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.tmpBoundsRect = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.tmpRectF = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.editTextAttachedListeners = r1
            com.google.android.material.internal.b r1 = new com.google.android.material.internal.b
            r1.<init>(r0)
            r0.collapsingTextHelper = r1
            android.content.Context r11 = r20.getContext()
            r12 = 1
            r0.setOrientation(r12)
            r13 = 0
            r0.setWillNotDraw(r13)
            r0.setAddStatesFromChildren(r12)
            android.widget.FrameLayout r14 = new android.widget.FrameLayout
            r14.<init>(r11)
            r0.inputFrame = r14
            r14.setAddStatesFromChildren(r12)
            android.animation.TimeInterpolator r2 = com.google.android.material.animation.b.f22511a
            r1.N0(r2)
            r1.I0(r2)
            r2 = 8388659(0x800033, float:1.1755015E-38)
            r1.l0(r2)
            int[] r3 = v2.a.o.TextInputLayout
            r1 = 5
            int[] r6 = new int[r1]
            int r15 = v2.a.o.TextInputLayout_counterTextAppearance
            r6[r13] = r15
            int r5 = v2.a.o.TextInputLayout_counterOverflowTextAppearance
            r6[r12] = r5
            int r4 = v2.a.o.TextInputLayout_errorTextAppearance
            r2 = 2
            r6[r2] = r4
            int r1 = v2.a.o.TextInputLayout_helperTextTextAppearance
            r16 = 3
            r6[r16] = r1
            int r13 = v2.a.o.TextInputLayout_hintTextAppearance
            r16 = 4
            r6[r16] = r13
            r17 = r1
            r1 = r11
            r2 = r22
            r18 = r4
            r4 = r23
            r19 = r5
            r5 = r9
            androidx.appcompat.widget.e1 r1 = com.google.android.material.internal.b0.l(r1, r2, r3, r4, r5, r6)
            com.google.android.material.textfield.z r2 = new com.google.android.material.textfield.z
            r2.<init>(r0, r1)
            r0.startLayout = r2
            int r3 = v2.a.o.TextInputLayout_hintEnabled
            boolean r3 = r1.a(r3, r12)
            r0.hintEnabled = r3
            int r3 = v2.a.o.TextInputLayout_android_hint
            java.lang.CharSequence r3 = r1.x(r3)
            r0.setHint((java.lang.CharSequence) r3)
            int r3 = v2.a.o.TextInputLayout_hintAnimationEnabled
            boolean r3 = r1.a(r3, r12)
            r0.hintAnimationEnabled = r3
            int r3 = v2.a.o.TextInputLayout_expandedHintEnabled
            boolean r3 = r1.a(r3, r12)
            r0.expandedHintEnabled = r3
            int r3 = v2.a.o.TextInputLayout_android_minEms
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x00d8
            int r3 = r1.o(r3, r10)
            r0.setMinEms(r3)
            goto L_0x00e7
        L_0x00d8:
            int r3 = v2.a.o.TextInputLayout_android_minWidth
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x00e7
            int r3 = r1.g(r3, r10)
            r0.setMinWidth(r3)
        L_0x00e7:
            int r3 = v2.a.o.TextInputLayout_android_maxEms
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x00f7
            int r3 = r1.o(r3, r10)
            r0.setMaxEms(r3)
            goto L_0x0106
        L_0x00f7:
            int r3 = v2.a.o.TextInputLayout_android_maxWidth
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x0106
            int r3 = r1.g(r3, r10)
            r0.setMaxWidth(r3)
        L_0x0106:
            com.google.android.material.shape.n$b r3 = com.google.android.material.shape.n.e(r11, r7, r8, r9)
            com.google.android.material.shape.n r3 = r3.m()
            r0.shapeAppearanceModel = r3
            android.content.res.Resources r3 = r11.getResources()
            int r4 = v2.a.f.mtrl_textinput_box_label_cutout_padding
            int r3 = r3.getDimensionPixelOffset(r4)
            r0.boxLabelCutoutPaddingPx = r3
            int r3 = v2.a.o.TextInputLayout_boxCollapsedPaddingTop
            r4 = 0
            int r3 = r1.f(r3, r4)
            r0.boxCollapsedPaddingTopPx = r3
            int r3 = v2.a.o.TextInputLayout_boxStrokeWidth
            android.content.res.Resources r4 = r11.getResources()
            int r5 = v2.a.f.mtrl_textinput_box_stroke_width_default
            int r4 = r4.getDimensionPixelSize(r5)
            int r3 = r1.g(r3, r4)
            r0.boxStrokeWidthDefaultPx = r3
            int r3 = v2.a.o.TextInputLayout_boxStrokeWidthFocused
            android.content.res.Resources r4 = r11.getResources()
            int r5 = v2.a.f.mtrl_textinput_box_stroke_width_focused
            int r4 = r4.getDimensionPixelSize(r5)
            int r3 = r1.g(r3, r4)
            r0.boxStrokeWidthFocusedPx = r3
            int r3 = r0.boxStrokeWidthDefaultPx
            r0.boxStrokeWidthPx = r3
            int r3 = v2.a.o.TextInputLayout_boxCornerRadiusTopStart
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r3 = r1.e(r3, r4)
            int r5 = v2.a.o.TextInputLayout_boxCornerRadiusTopEnd
            float r5 = r1.e(r5, r4)
            int r6 = v2.a.o.TextInputLayout_boxCornerRadiusBottomEnd
            float r6 = r1.e(r6, r4)
            int r7 = v2.a.o.TextInputLayout_boxCornerRadiusBottomStart
            float r4 = r1.e(r7, r4)
            com.google.android.material.shape.n r7 = r0.shapeAppearanceModel
            com.google.android.material.shape.n$b r7 = r7.v()
            r8 = 0
            int r9 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r9 < 0) goto L_0x0175
            r7.K(r3)
        L_0x0175:
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x017c
            r7.P(r5)
        L_0x017c:
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0183
            r7.C(r6)
        L_0x0183:
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x018a
            r7.x(r4)
        L_0x018a:
            com.google.android.material.shape.n r3 = r7.m()
            r0.shapeAppearanceModel = r3
            int r3 = v2.a.o.TextInputLayout_boxBackgroundColor
            android.content.res.ColorStateList r3 = com.google.android.material.resources.c.b(r11, r1, r3)
            if (r3 == 0) goto L_0x01ee
            int r4 = r3.getDefaultColor()
            r0.defaultFilledBackgroundColor = r4
            r0.boxBackgroundColor = r4
            boolean r4 = r3.isStateful()
            r5 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            if (r4 == 0) goto L_0x01ca
            int[] r4 = new int[r12]
            r6 = 0
            r4[r6] = r5
            int r4 = r3.getColorForState(r4, r10)
            r0.disabledFilledBackgroundColor = r4
            r4 = 2
            int[] r5 = new int[r4]
            r5 = {16842908, 16842910} // fill-array
            int r5 = r3.getColorForState(r5, r10)
            r0.focusedFilledBackgroundColor = r5
            int[] r5 = new int[r4]
            r5 = {16843623, 16842910} // fill-array
            int r3 = r3.getColorForState(r5, r10)
            goto L_0x01eb
        L_0x01ca:
            r4 = 2
            int r3 = r0.defaultFilledBackgroundColor
            r0.focusedFilledBackgroundColor = r3
            int r3 = v2.a.e.mtrl_filled_background_color
            android.content.res.ColorStateList r3 = e.a.a(r11, r3)
            int[] r6 = new int[r12]
            r7 = 0
            r6[r7] = r5
            int r5 = r3.getColorForState(r6, r10)
            r0.disabledFilledBackgroundColor = r5
            int[] r5 = new int[r12]
            r6 = 16843623(0x1010367, float:2.3696E-38)
            r5[r7] = r6
            int r3 = r3.getColorForState(r5, r10)
        L_0x01eb:
            r0.hoveredFilledBackgroundColor = r3
            goto L_0x01fa
        L_0x01ee:
            r4 = 2
            r7 = 0
            r0.boxBackgroundColor = r7
            r0.defaultFilledBackgroundColor = r7
            r0.disabledFilledBackgroundColor = r7
            r0.focusedFilledBackgroundColor = r7
            r0.hoveredFilledBackgroundColor = r7
        L_0x01fa:
            int r3 = v2.a.o.TextInputLayout_android_textColorHint
            boolean r5 = r1.C(r3)
            if (r5 == 0) goto L_0x020a
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.focusedTextColor = r3
            r0.defaultHintTextColor = r3
        L_0x020a:
            int r3 = v2.a.o.TextInputLayout_boxStrokeColor
            android.content.res.ColorStateList r5 = com.google.android.material.resources.c.b(r11, r1, r3)
            r6 = 0
            int r3 = r1.c(r3, r6)
            r0.focusedStrokeColor = r3
            int r3 = v2.a.e.mtrl_textinput_default_box_stroke_color
            int r3 = androidx.core.content.ContextCompat.getColor(r11, r3)
            r0.defaultStrokeColor = r3
            int r3 = v2.a.e.mtrl_textinput_disabled_color
            int r3 = androidx.core.content.ContextCompat.getColor(r11, r3)
            r0.disabledColor = r3
            int r3 = v2.a.e.mtrl_textinput_hovered_box_stroke_color
            int r3 = androidx.core.content.ContextCompat.getColor(r11, r3)
            r0.hoveredStrokeColor = r3
            if (r5 == 0) goto L_0x0234
            r0.setBoxStrokeColorStateList(r5)
        L_0x0234:
            int r3 = v2.a.o.TextInputLayout_boxStrokeErrorColor
            boolean r5 = r1.C(r3)
            if (r5 == 0) goto L_0x0243
            android.content.res.ColorStateList r3 = com.google.android.material.resources.c.b(r11, r1, r3)
            r0.setBoxStrokeErrorColor(r3)
        L_0x0243:
            int r3 = r1.u(r13, r10)
            if (r3 == r10) goto L_0x0252
            r3 = 0
            int r5 = r1.u(r13, r3)
            r0.setHintTextAppearance(r5)
            goto L_0x0253
        L_0x0252:
            r3 = 0
        L_0x0253:
            r5 = r18
            int r5 = r1.u(r5, r3)
            int r6 = v2.a.o.TextInputLayout_errorContentDescription
            java.lang.CharSequence r6 = r1.x(r6)
            int r7 = v2.a.o.TextInputLayout_errorAccessibilityLiveRegion
            int r7 = r1.o(r7, r12)
            int r8 = v2.a.o.TextInputLayout_errorEnabled
            boolean r8 = r1.a(r8, r3)
            r9 = r17
            int r9 = r1.u(r9, r3)
            int r11 = v2.a.o.TextInputLayout_helperTextEnabled
            boolean r11 = r1.a(r11, r3)
            int r13 = v2.a.o.TextInputLayout_helperText
            java.lang.CharSequence r13 = r1.x(r13)
            int r4 = v2.a.o.TextInputLayout_placeholderTextAppearance
            int r4 = r1.u(r4, r3)
            int r12 = v2.a.o.TextInputLayout_placeholderText
            java.lang.CharSequence r12 = r1.x(r12)
            int r10 = v2.a.o.TextInputLayout_counterEnabled
            boolean r10 = r1.a(r10, r3)
            int r3 = v2.a.o.TextInputLayout_counterMaxLength
            r22 = r13
            r13 = -1
            int r3 = r1.o(r3, r13)
            r0.setCounterMaxLength(r3)
            r3 = 0
            int r13 = r1.u(r15, r3)
            r0.counterTextAppearance = r13
            r13 = r19
            int r13 = r1.u(r13, r3)
            r0.counterOverflowTextAppearance = r13
            int r13 = v2.a.o.TextInputLayout_boxBackgroundMode
            int r3 = r1.o(r13, r3)
            r0.setBoxBackgroundMode(r3)
            r0.setErrorContentDescription(r6)
            r0.setErrorAccessibilityLiveRegion(r7)
            int r3 = r0.counterOverflowTextAppearance
            r0.setCounterOverflowTextAppearance(r3)
            r0.setHelperTextTextAppearance(r9)
            r0.setErrorTextAppearance(r5)
            int r3 = r0.counterTextAppearance
            r0.setCounterTextAppearance(r3)
            r0.setPlaceholderText(r12)
            r0.setPlaceholderTextAppearance(r4)
            int r3 = v2.a.o.TextInputLayout_errorTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x02de
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setErrorTextColor(r3)
        L_0x02de:
            int r3 = v2.a.o.TextInputLayout_helperTextTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x02ed
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setHelperTextColor(r3)
        L_0x02ed:
            int r3 = v2.a.o.TextInputLayout_hintTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x02fc
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setHintTextColor(r3)
        L_0x02fc:
            int r3 = v2.a.o.TextInputLayout_counterTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x030b
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setCounterTextColor(r3)
        L_0x030b:
            int r3 = v2.a.o.TextInputLayout_counterOverflowTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x031a
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setCounterOverflowTextColor(r3)
        L_0x031a:
            int r3 = v2.a.o.TextInputLayout_placeholderTextColor
            boolean r4 = r1.C(r3)
            if (r4 == 0) goto L_0x0329
            android.content.res.ColorStateList r3 = r1.d(r3)
            r0.setPlaceholderTextColor(r3)
        L_0x0329:
            com.google.android.material.textfield.s r3 = new com.google.android.material.textfield.s
            r3.<init>(r0, r1)
            r0.endLayout = r3
            int r4 = v2.a.o.TextInputLayout_android_enabled
            r5 = 1
            boolean r4 = r1.a(r4, r5)
            r1.I()
            r1 = 2
            androidx.core.view.ViewCompat.R1(r0, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r6 = 26
            if (r1 < r6) goto L_0x0347
            androidx.core.view.ViewCompat.S1(r0, r5)
        L_0x0347:
            r14.addView(r2)
            r14.addView(r3)
            r0.addView(r14)
            r0.setEnabled(r4)
            r0.setHelperTextEnabled(r11)
            r0.setErrorEnabled(r8)
            r0.setCounterEnabled(r10)
            r1 = r22
            r0.setHelperText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void addPlaceholderTextView() {
        TextView textView = this.placeholderTextView;
        if (textView != null) {
            this.inputFrame.addView(textView);
            this.placeholderTextView.setVisibility(0);
        }
    }

    private void adjustFilledEditTextPaddingForLargeFont() {
        EditText editText2;
        int k02;
        int dimensionPixelSize;
        int j02;
        Resources resources;
        int i10;
        if (this.editText != null && this.boxBackgroundMode == 1) {
            if (com.google.android.material.resources.c.j(getContext())) {
                editText2 = this.editText;
                k02 = ViewCompat.k0(editText2);
                dimensionPixelSize = getResources().getDimensionPixelSize(a.f.material_filled_edittext_font_2_0_padding_top);
                j02 = ViewCompat.j0(this.editText);
                resources = getResources();
                i10 = a.f.material_filled_edittext_font_2_0_padding_bottom;
            } else if (com.google.android.material.resources.c.i(getContext())) {
                editText2 = this.editText;
                k02 = ViewCompat.k0(editText2);
                dimensionPixelSize = getResources().getDimensionPixelSize(a.f.material_filled_edittext_font_1_3_padding_top);
                j02 = ViewCompat.j0(this.editText);
                resources = getResources();
                i10 = a.f.material_filled_edittext_font_1_3_padding_bottom;
            } else {
                return;
            }
            ViewCompat.d2(editText2, k02, dimensionPixelSize, j02, resources.getDimensionPixelSize(i10));
        }
    }

    private void applyBoxAttributes() {
        MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
        if (materialShapeDrawable != null) {
            com.google.android.material.shape.n shapeAppearanceModel2 = materialShapeDrawable.getShapeAppearanceModel();
            com.google.android.material.shape.n nVar = this.shapeAppearanceModel;
            if (shapeAppearanceModel2 != nVar) {
                this.boxBackground.setShapeAppearanceModel(nVar);
            }
            if (canDrawOutlineStroke()) {
                this.boxBackground.D0((float) this.boxStrokeWidthPx, this.boxStrokeColor);
            }
            int calculateBoxBackgroundColor = calculateBoxBackgroundColor();
            this.boxBackgroundColor = calculateBoxBackgroundColor;
            this.boxBackground.o0(ColorStateList.valueOf(calculateBoxBackgroundColor));
            applyBoxUnderlineAttributes();
            updateEditTextBoxBackgroundIfNeeded();
        }
    }

    private void applyBoxUnderlineAttributes() {
        if (this.boxUnderlineDefault != null && this.boxUnderlineFocused != null) {
            if (canDrawStroke()) {
                this.boxUnderlineDefault.o0(ColorStateList.valueOf(this.editText.isFocused() ? this.defaultStrokeColor : this.boxStrokeColor));
                this.boxUnderlineFocused.o0(ColorStateList.valueOf(this.boxStrokeColor));
            }
            invalidate();
        }
    }

    private void applyCutoutPadding(@NonNull RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.boxLabelCutoutPaddingPx;
        rectF.left = f10 - ((float) i10);
        rectF.right += (float) i10;
    }

    private void assignBoxBackgroundByMode() {
        int i10 = this.boxBackgroundMode;
        if (i10 == 0) {
            this.boxBackground = null;
        } else if (i10 == 1) {
            this.boxBackground = new MaterialShapeDrawable(this.shapeAppearanceModel);
            this.boxUnderlineDefault = new MaterialShapeDrawable();
            this.boxUnderlineFocused = new MaterialShapeDrawable();
            return;
        } else if (i10 == 2) {
            this.boxBackground = (!this.hintEnabled || (this.boxBackground instanceof h)) ? new MaterialShapeDrawable(this.shapeAppearanceModel) : h.Q0(this.shapeAppearanceModel);
        } else {
            throw new IllegalArgumentException(this.boxBackgroundMode + " is illegal; only @BoxBackgroundMode constants are supported.");
        }
        this.boxUnderlineDefault = null;
        this.boxUnderlineFocused = null;
    }

    private int calculateBoxBackgroundColor() {
        return this.boxBackgroundMode == 1 ? com.google.android.material.color.n.n(com.google.android.material.color.n.e(this, a.c.colorSurface, 0), this.boxBackgroundColor) : this.boxBackgroundColor;
    }

    @NonNull
    private Rect calculateCollapsedTextBounds(@NonNull Rect rect) {
        int i10;
        int i11;
        if (this.editText != null) {
            Rect rect2 = this.tmpBoundsRect;
            boolean q10 = j0.q(this);
            rect2.bottom = rect.bottom;
            int i12 = this.boxBackgroundMode;
            if (i12 == 1) {
                rect2.left = getLabelLeftBoundAlightWithPrefix(rect.left, q10);
                i10 = rect.top + this.boxCollapsedPaddingTopPx;
            } else if (i12 != 2) {
                rect2.left = getLabelLeftBoundAlightWithPrefix(rect.left, q10);
                i10 = getPaddingTop();
            } else {
                rect2.left = rect.left + this.editText.getPaddingLeft();
                rect2.top = rect.top - calculateLabelMarginTop();
                i11 = rect.right - this.editText.getPaddingRight();
                rect2.right = i11;
                return rect2;
            }
            rect2.top = i10;
            i11 = getLabelRightBoundAlignedWithSuffix(rect.right, q10);
            rect2.right = i11;
            return rect2;
        }
        throw new IllegalStateException();
    }

    private int calculateExpandedLabelBottom(@NonNull Rect rect, @NonNull Rect rect2, float f10) {
        return isSingleLineFilledTextField() ? (int) (((float) rect2.top) + f10) : rect.bottom - this.editText.getCompoundPaddingBottom();
    }

    private int calculateExpandedLabelTop(@NonNull Rect rect, float f10) {
        return isSingleLineFilledTextField() ? (int) (((float) rect.centerY()) - (f10 / 2.0f)) : rect.top + this.editText.getCompoundPaddingTop();
    }

    @NonNull
    private Rect calculateExpandedTextBounds(@NonNull Rect rect) {
        if (this.editText != null) {
            Rect rect2 = this.tmpBoundsRect;
            float D = this.collapsingTextHelper.D();
            rect2.left = rect.left + this.editText.getCompoundPaddingLeft();
            rect2.top = calculateExpandedLabelTop(rect, D);
            rect2.right = rect.right - this.editText.getCompoundPaddingRight();
            rect2.bottom = calculateExpandedLabelBottom(rect, rect2, D);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private int calculateLabelMarginTop() {
        float r10;
        if (!this.hintEnabled) {
            return 0;
        }
        int i10 = this.boxBackgroundMode;
        if (i10 == 0) {
            r10 = this.collapsingTextHelper.r();
        } else if (i10 != 2) {
            return 0;
        } else {
            r10 = this.collapsingTextHelper.r() / 2.0f;
        }
        return (int) r10;
    }

    private boolean canDrawOutlineStroke() {
        return this.boxBackgroundMode == 2 && canDrawStroke();
    }

    private boolean canDrawStroke() {
        return this.boxStrokeWidthPx > -1 && this.boxStrokeColor != 0;
    }

    private void closeCutout() {
        if (cutoutEnabled()) {
            ((h) this.boxBackground).T0();
        }
    }

    private void collapseHint(boolean z10) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.animator.cancel();
        }
        if (!z10 || !this.hintAnimationEnabled) {
            this.collapsingTextHelper.A0(1.0f);
        } else {
            animateToExpansionFraction(1.0f);
        }
        this.hintExpanded = false;
        if (cutoutEnabled()) {
            openCutout();
        }
        updatePlaceholderText();
        this.startLayout.l(false);
        this.endLayout.K(false);
    }

    private n createPlaceholderFadeTransition() {
        n nVar = new n();
        nVar.u0((long) c3.a.f(getContext(), a.c.motionDurationShort2, 87));
        nVar.w0(c3.a.g(getContext(), a.c.motionEasingLinearInterpolator, com.google.android.material.animation.b.f22511a));
        return nVar;
    }

    private boolean cutoutEnabled() {
        return this.hintEnabled && !TextUtils.isEmpty(this.hint) && (this.boxBackground instanceof h);
    }

    private void dispatchOnEditTextAttached() {
        Iterator<g> it2 = this.editTextAttachedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().a(this);
        }
    }

    private void drawBoxUnderline(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        if (this.boxUnderlineFocused != null && (materialShapeDrawable = this.boxUnderlineDefault) != null) {
            materialShapeDrawable.draw(canvas);
            if (this.editText.isFocused()) {
                Rect bounds = this.boxUnderlineFocused.getBounds();
                Rect bounds2 = this.boxUnderlineDefault.getBounds();
                float G = this.collapsingTextHelper.G();
                int centerX = bounds2.centerX();
                bounds.left = com.google.android.material.animation.b.c(centerX, bounds2.left, G);
                bounds.right = com.google.android.material.animation.b.c(centerX, bounds2.right, G);
                this.boxUnderlineFocused.draw(canvas);
            }
        }
    }

    private void drawHint(@NonNull Canvas canvas) {
        if (this.hintEnabled) {
            this.collapsingTextHelper.l(canvas);
        }
    }

    private void expandHint(boolean z10) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.animator.cancel();
        }
        if (!z10 || !this.hintAnimationEnabled) {
            this.collapsingTextHelper.A0(0.0f);
        } else {
            animateToExpansionFraction(0.0f);
        }
        if (cutoutEnabled() && ((h) this.boxBackground).S0()) {
            closeCutout();
        }
        this.hintExpanded = true;
        hidePlaceholderText();
        this.startLayout.l(true);
        this.endLayout.K(true);
    }

    private MaterialShapeDrawable getDropDownMaterialShapeDrawable(boolean z10) {
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(a.f.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText2 = this.editText;
        float popupElevation = editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getPopupElevation() : (float) getResources().getDimensionPixelOffset(a.f.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(a.f.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        com.google.android.material.shape.n m10 = com.google.android.material.shape.n.a().K(f10).P(f10).x(dimensionPixelOffset).C(dimensionPixelOffset).m();
        MaterialShapeDrawable n10 = MaterialShapeDrawable.n(getContext(), popupElevation);
        n10.setShapeAppearanceModel(m10);
        n10.q0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return n10;
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText2 = this.editText;
        if (!(editText2 instanceof AutoCompleteTextView) || r.a(editText2)) {
            return this.boxBackground;
        }
        int d10 = com.google.android.material.color.n.d(this.editText, a.c.colorControlHighlight);
        int i10 = this.boxBackgroundMode;
        if (i10 == 2) {
            return getOutlinedBoxBackgroundWithRipple(getContext(), this.boxBackground, d10, EDIT_TEXT_BACKGROUND_RIPPLE_STATE);
        }
        if (i10 == 1) {
            return getFilledBoxBackgroundWithRipple(this.boxBackground, this.boxBackgroundColor, d10, EDIT_TEXT_BACKGROUND_RIPPLE_STATE);
        }
        return null;
    }

    private static Drawable getFilledBoxBackgroundWithRipple(MaterialShapeDrawable materialShapeDrawable, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{com.google.android.material.color.n.o(i11, i10, 0.1f), i10}), materialShapeDrawable, materialShapeDrawable);
    }

    private int getLabelLeftBoundAlightWithPrefix(int i10, boolean z10) {
        int compoundPaddingLeft = i10 + this.editText.getCompoundPaddingLeft();
        return (getPrefixText() == null || z10) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    private int getLabelRightBoundAlignedWithSuffix(int i10, boolean z10) {
        int compoundPaddingRight = i10 - this.editText.getCompoundPaddingRight();
        return (getPrefixText() == null || !z10) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.filledDropDownMenuBackground == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.filledDropDownMenuBackground = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.filledDropDownMenuBackground.addState(new int[0], getDropDownMaterialShapeDrawable(false));
        }
        return this.filledDropDownMenuBackground;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.outlinedDropDownMenuBackground == null) {
            this.outlinedDropDownMenuBackground = getDropDownMaterialShapeDrawable(true);
        }
        return this.outlinedDropDownMenuBackground;
    }

    private static Drawable getOutlinedBoxBackgroundWithRipple(Context context, MaterialShapeDrawable materialShapeDrawable, int i10, int[][] iArr) {
        int c10 = com.google.android.material.color.n.c(context, a.c.colorSurface, LOG_TAG);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        int o10 = com.google.android.material.color.n.o(i10, c10, 0.1f);
        materialShapeDrawable2.o0(new ColorStateList(iArr, new int[]{o10, 0}));
        materialShapeDrawable2.setTint(c10);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{o10, c10});
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        materialShapeDrawable3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
    }

    private void hidePlaceholderText() {
        TextView textView = this.placeholderTextView;
        if (textView != null && this.placeholderEnabled) {
            textView.setText((CharSequence) null);
            k0.b(this.inputFrame, this.placeholderFadeOut);
            this.placeholderTextView.setVisibility(4);
        }
    }

    private boolean isSingleLineFilledTextField() {
        return this.boxBackgroundMode == 1 && this.editText.getMinLines() <= 1;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private void onApplyBoxBackgroundMode() {
        assignBoxBackgroundByMode();
        updateEditTextBoxBackgroundIfNeeded();
        updateTextInputBoxState();
        updateBoxCollapsedPaddingTop();
        adjustFilledEditTextPaddingForLargeFont();
        if (this.boxBackgroundMode != 0) {
            updateInputLayoutMargins();
        }
        setDropDownMenuBackgroundIfNeeded();
    }

    private void openCutout() {
        if (cutoutEnabled()) {
            RectF rectF = this.tmpRectF;
            this.collapsingTextHelper.o(rectF, this.editText.getWidth(), this.editText.getGravity());
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                applyCutoutPadding(rectF);
                rectF.offset((float) (-getPaddingLeft()), (((float) (-getPaddingTop())) - (rectF.height() / 2.0f)) + ((float) this.boxStrokeWidthPx));
                ((h) this.boxBackground).V0(rectF);
            }
        }
    }

    private void recalculateCutout() {
        if (cutoutEnabled() && !this.hintExpanded) {
            closeCutout();
            openCutout();
        }
    }

    private static void recursiveSetEnabled(@NonNull ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                recursiveSetEnabled((ViewGroup) childAt, z10);
            }
        }
    }

    private void removePlaceholderTextView() {
        TextView textView = this.placeholderTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void setDropDownMenuBackgroundIfNeeded() {
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText2 = this.editText;
        if (editText2 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.boxBackgroundMode;
                if (i10 == 2) {
                    orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                } else if (i10 == 1) {
                    orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                } else {
                    return;
                }
                autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
            }
        }
    }

    private void setEditText(EditText editText2) {
        if (this.editText == null) {
            if (getEndIconMode() != 3 && !(editText2 instanceof TextInputEditText)) {
                Log.i(LOG_TAG, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.editText = editText2;
            int i10 = this.minEms;
            if (i10 != -1) {
                setMinEms(i10);
            } else {
                setMinWidth(this.minWidth);
            }
            int i11 = this.maxEms;
            if (i11 != -1) {
                setMaxEms(i11);
            } else {
                setMaxWidth(this.maxWidth);
            }
            this.boxBackgroundApplied = false;
            onApplyBoxBackgroundMode();
            setTextInputAccessibilityDelegate(new e(this));
            this.collapsingTextHelper.P0(this.editText.getTypeface());
            this.collapsingTextHelper.x0(this.editText.getTextSize());
            this.collapsingTextHelper.s0(this.editText.getLetterSpacing());
            int gravity = this.editText.getGravity();
            this.collapsingTextHelper.l0((gravity & -113) | 48);
            this.collapsingTextHelper.w0(gravity);
            this.editText.addTextChangedListener(new a());
            if (this.defaultHintTextColor == null) {
                this.defaultHintTextColor = this.editText.getHintTextColors();
            }
            if (this.hintEnabled) {
                if (TextUtils.isEmpty(this.hint)) {
                    CharSequence hint2 = this.editText.getHint();
                    this.originalHint = hint2;
                    setHint(hint2);
                    this.editText.setHint((CharSequence) null);
                }
                this.isProvidingHint = true;
            }
            if (this.counterView != null) {
                updateCounter(this.editText.getText());
            }
            updateEditTextBackground();
            this.indicatorViewController.f();
            this.startLayout.bringToFront();
            this.endLayout.bringToFront();
            dispatchOnEditTextAttached();
            this.endLayout.C0();
            if (!isEnabled()) {
                editText2.setEnabled(false);
            }
            updateLabelState(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.hint)) {
            this.hint = charSequence;
            this.collapsingTextHelper.M0(charSequence);
            if (!this.hintExpanded) {
                openCutout();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.placeholderEnabled != z10) {
            if (z10) {
                addPlaceholderTextView();
            } else {
                removePlaceholderTextView();
                this.placeholderTextView = null;
            }
            this.placeholderEnabled = z10;
        }
    }

    private boolean shouldUpdateEndDummyDrawable() {
        return (this.endLayout.I() || ((this.endLayout.B() && isEndIconVisible()) || this.endLayout.y() != null)) && this.endLayout.getMeasuredWidth() > 0;
    }

    private boolean shouldUpdateStartDummyDrawable() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.startLayout.getMeasuredWidth() > 0;
    }

    private void showPlaceholderText() {
        if (this.placeholderTextView != null && this.placeholderEnabled && !TextUtils.isEmpty(this.placeholderText)) {
            this.placeholderTextView.setText(this.placeholderText);
            k0.b(this.inputFrame, this.placeholderFadeIn);
            this.placeholderTextView.setVisibility(0);
            this.placeholderTextView.bringToFront();
            announceForAccessibility(this.placeholderText);
        }
    }

    private void updateBoxCollapsedPaddingTop() {
        Resources resources;
        int i10;
        if (this.boxBackgroundMode == 1) {
            if (com.google.android.material.resources.c.j(getContext())) {
                resources = getResources();
                i10 = a.f.material_font_2_0_box_collapsed_padding_top;
            } else if (com.google.android.material.resources.c.i(getContext())) {
                resources = getResources();
                i10 = a.f.material_font_1_3_box_collapsed_padding_top;
            } else {
                return;
            }
            this.boxCollapsedPaddingTopPx = resources.getDimensionPixelSize(i10);
        }
    }

    private void updateBoxUnderlineBounds(@NonNull Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.boxUnderlineDefault;
        if (materialShapeDrawable != null) {
            int i10 = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i10 - this.boxStrokeWidthDefaultPx, rect.right, i10);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.boxUnderlineFocused;
        if (materialShapeDrawable2 != null) {
            int i11 = rect.bottom;
            materialShapeDrawable2.setBounds(rect.left, i11 - this.boxStrokeWidthFocusedPx, rect.right, i11);
        }
    }

    private void updateCounter() {
        if (this.counterView != null) {
            EditText editText2 = this.editText;
            updateCounter(editText2 == null ? null : editText2.getText());
        }
    }

    private static void updateCounterContentDescription(@NonNull Context context, @NonNull TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? a.m.character_counter_overflowed_content_description : a.m.character_counter_content_description, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}));
    }

    private void updateCounterTextAppearanceAndColor() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.counterView;
        if (textView != null) {
            setTextAppearanceCompatWithErrorFallback(textView, this.counterOverflowed ? this.counterOverflowTextAppearance : this.counterTextAppearance);
            if (!this.counterOverflowed && (colorStateList2 = this.counterTextColor) != null) {
                this.counterView.setTextColor(colorStateList2);
            }
            if (this.counterOverflowed && (colorStateList = this.counterOverflowTextColor) != null) {
                this.counterView.setTextColor(colorStateList);
            }
        }
    }

    @TargetApi(29)
    private void updateCursorColor(boolean z10) {
        ColorStateList j10 = com.google.android.material.color.n.j(getContext(), a.c.colorControlActivated);
        EditText editText2 = this.editText;
        if (editText2 != null && editText2.getTextCursorDrawable() != null && j10 != null) {
            Drawable a10 = this.editText.getTextCursorDrawable();
            if (z10) {
                ColorStateList colorStateList = this.strokeErrorColor;
                if (colorStateList == null) {
                    colorStateList = ColorStateList.valueOf(this.boxStrokeColor);
                }
                j10 = colorStateList;
            }
            androidx.core.graphics.drawable.d.o(a10, j10);
        }
    }

    private boolean updateEditTextHeightBasedOnIcon() {
        int max;
        if (this.editText == null || this.editText.getMeasuredHeight() >= (max = Math.max(this.endLayout.getMeasuredHeight(), this.startLayout.getMeasuredHeight()))) {
            return false;
        }
        this.editText.setMinimumHeight(max);
        return true;
    }

    private void updateInputLayoutMargins() {
        if (this.boxBackgroundMode != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.inputFrame.getLayoutParams();
            int calculateLabelMarginTop = calculateLabelMarginTop();
            if (calculateLabelMarginTop != layoutParams.topMargin) {
                layoutParams.topMargin = calculateLabelMarginTop;
                this.inputFrame.requestLayout();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void updateLabelState(boolean r8, boolean r9) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            android.widget.EditText r1 = r7.editText
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0016
            android.text.Editable r1 = r1.getText()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0016
            r1 = r2
            goto L_0x0017
        L_0x0016:
            r1 = r3
        L_0x0017:
            android.widget.EditText r4 = r7.editText
            if (r4 == 0) goto L_0x0023
            boolean r4 = r4.hasFocus()
            if (r4 == 0) goto L_0x0023
            r4 = r2
            goto L_0x0024
        L_0x0023:
            r4 = r3
        L_0x0024:
            android.content.res.ColorStateList r5 = r7.defaultHintTextColor
            if (r5 == 0) goto L_0x002d
            com.google.android.material.internal.b r6 = r7.collapsingTextHelper
            r6.f0(r5)
        L_0x002d:
            if (r0 != 0) goto L_0x004d
            android.content.res.ColorStateList r0 = r7.defaultHintTextColor
            if (r0 == 0) goto L_0x0041
            int[] r2 = new int[r2]
            r5 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            r2[r3] = r5
            int r3 = r7.disabledColor
            int r0 = r0.getColorForState(r2, r3)
            goto L_0x0043
        L_0x0041:
            int r0 = r7.disabledColor
        L_0x0043:
            com.google.android.material.internal.b r2 = r7.collapsingTextHelper
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L_0x0049:
            r2.f0(r0)
            goto L_0x0079
        L_0x004d:
            boolean r0 = r7.shouldShowError()
            if (r0 == 0) goto L_0x005f
            com.google.android.material.internal.b r0 = r7.collapsingTextHelper
            com.google.android.material.textfield.v r2 = r7.indicatorViewController
            android.content.res.ColorStateList r2 = r2.s()
            r0.f0(r2)
            goto L_0x0079
        L_0x005f:
            boolean r0 = r7.counterOverflowed
            if (r0 == 0) goto L_0x006e
            android.widget.TextView r0 = r7.counterView
            if (r0 == 0) goto L_0x006e
            com.google.android.material.internal.b r2 = r7.collapsingTextHelper
            android.content.res.ColorStateList r0 = r0.getTextColors()
            goto L_0x0049
        L_0x006e:
            if (r4 == 0) goto L_0x0079
            android.content.res.ColorStateList r0 = r7.focusedTextColor
            if (r0 == 0) goto L_0x0079
            com.google.android.material.internal.b r2 = r7.collapsingTextHelper
            r2.k0(r0)
        L_0x0079:
            if (r1 != 0) goto L_0x0092
            boolean r0 = r7.expandedHintEnabled
            if (r0 == 0) goto L_0x0092
            boolean r0 = r7.isEnabled()
            if (r0 == 0) goto L_0x0088
            if (r4 == 0) goto L_0x0088
            goto L_0x0092
        L_0x0088:
            if (r9 != 0) goto L_0x008e
            boolean r9 = r7.hintExpanded
            if (r9 != 0) goto L_0x009b
        L_0x008e:
            r7.expandHint(r8)
            goto L_0x009b
        L_0x0092:
            if (r9 != 0) goto L_0x0098
            boolean r9 = r7.hintExpanded
            if (r9 == 0) goto L_0x009b
        L_0x0098:
            r7.collapseHint(r8)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.updateLabelState(boolean, boolean):void");
    }

    private void updatePlaceholderMeasurementsBasedOnEditText() {
        EditText editText2;
        if (this.placeholderTextView != null && (editText2 = this.editText) != null) {
            this.placeholderTextView.setGravity(editText2.getGravity());
            this.placeholderTextView.setPadding(this.editText.getCompoundPaddingLeft(), this.editText.getCompoundPaddingTop(), this.editText.getCompoundPaddingRight(), this.editText.getCompoundPaddingBottom());
        }
    }

    private void updatePlaceholderText() {
        EditText editText2 = this.editText;
        updatePlaceholderText(editText2 == null ? null : editText2.getText());
    }

    /* access modifiers changed from: private */
    public void updatePlaceholderText(@Nullable Editable editable) {
        if (this.lengthCounter.a(editable) != 0 || this.hintExpanded) {
            hidePlaceholderText();
        } else {
            showPlaceholderText();
        }
    }

    private void updateStrokeErrorColor(boolean z10, boolean z11) {
        int defaultColor = this.strokeErrorColor.getDefaultColor();
        int colorForState = this.strokeErrorColor.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.strokeErrorColor.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z10) {
            this.boxStrokeColor = colorForState2;
        } else if (z11) {
            this.boxStrokeColor = colorForState;
        } else {
            this.boxStrokeColor = defaultColor;
        }
    }

    public void addOnEditTextAttachedListener(@NonNull g gVar) {
        this.editTextAttachedListeners.add(gVar);
        if (this.editText != null) {
            gVar.a(this);
        }
    }

    public void addOnEndIconChangedListener(@NonNull h hVar) {
        this.endLayout.g(hVar);
    }

    public void addView(@NonNull View view, int i10, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & -113) | 16;
            this.inputFrame.addView(view, layoutParams2);
            this.inputFrame.setLayoutParams(layoutParams);
            updateInputLayoutMargins();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i10, layoutParams);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void animateToExpansionFraction(float f10) {
        if (this.collapsingTextHelper.G() != f10) {
            if (this.animator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.animator = valueAnimator;
                valueAnimator.setInterpolator(c3.a.g(getContext(), a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22512b));
                this.animator.setDuration((long) c3.a.f(getContext(), a.c.motionDurationMedium4, LABEL_SCALE_ANIMATION_DURATION));
                this.animator.addUpdateListener(new d());
            }
            this.animator.setFloatValues(new float[]{this.collapsingTextHelper.G(), f10});
            this.animator.start();
        }
    }

    public void clearOnEditTextAttachedListeners() {
        this.editTextAttachedListeners.clear();
    }

    public void clearOnEndIconChangedListeners() {
        this.endLayout.j();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean cutoutIsOpen() {
        return cutoutEnabled() && ((h) this.boxBackground).S0();
    }

    @TargetApi(26)
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i10) {
        EditText editText2 = this.editText;
        if (editText2 == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.originalHint != null) {
            boolean z10 = this.isProvidingHint;
            this.isProvidingHint = false;
            CharSequence hint2 = editText2.getHint();
            this.editText.setHint(this.originalHint);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
            } finally {
                this.editText.setHint(hint2);
                this.isProvidingHint = z10;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i10);
            onProvideAutofillVirtualStructure(viewStructure, i10);
            viewStructure.setChildCount(this.inputFrame.getChildCount());
            for (int i11 = 0; i11 < this.inputFrame.getChildCount(); i11++) {
                View childAt = this.inputFrame.getChildAt(i11);
                ViewStructure newChild = viewStructure.newChild(i11);
                childAt.dispatchProvideAutofillStructure(newChild, i10);
                if (childAt == this.editText) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.restoringSavedState = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.restoringSavedState = false;
    }

    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        drawHint(canvas);
        drawBoxUnderline(canvas);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        if (!this.inDrawableStateChanged) {
            boolean z10 = true;
            this.inDrawableStateChanged = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            com.google.android.material.internal.b bVar = this.collapsingTextHelper;
            boolean K0 = bVar != null ? bVar.K0(drawableState) | false : false;
            if (this.editText != null) {
                if (!ViewCompat.U0(this) || !isEnabled()) {
                    z10 = false;
                }
                updateLabelState(z10);
            }
            updateEditTextBackground();
            updateTextInputBoxState();
            if (K0) {
                invalidate();
            }
            this.inDrawableStateChanged = false;
        }
    }

    public int getBaseline() {
        EditText editText2 = this.editText;
        return editText2 != null ? editText2.getBaseline() + getPaddingTop() + calculateLabelMarginTop() : super.getBaseline();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i10 = this.boxBackgroundMode;
        if (i10 == 1 || i10 == 2) {
            return this.boxBackground;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.boxBackgroundColor;
    }

    public int getBoxBackgroundMode() {
        return this.boxBackgroundMode;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.boxCollapsedPaddingTopPx;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return (j0.q(this) ? this.shapeAppearanceModel.j() : this.shapeAppearanceModel.l()).a(this.tmpRectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        return (j0.q(this) ? this.shapeAppearanceModel.l() : this.shapeAppearanceModel.j()).a(this.tmpRectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        return (j0.q(this) ? this.shapeAppearanceModel.r() : this.shapeAppearanceModel.t()).a(this.tmpRectF);
    }

    public float getBoxCornerRadiusTopStart() {
        return (j0.q(this) ? this.shapeAppearanceModel.t() : this.shapeAppearanceModel.r()).a(this.tmpRectF);
    }

    public int getBoxStrokeColor() {
        return this.focusedStrokeColor;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.strokeErrorColor;
    }

    public int getBoxStrokeWidth() {
        return this.boxStrokeWidthDefaultPx;
    }

    public int getBoxStrokeWidthFocused() {
        return this.boxStrokeWidthFocusedPx;
    }

    public int getCounterMaxLength() {
        return this.counterMaxLength;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.counterEnabled || !this.counterOverflowed || (textView = this.counterView) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.counterOverflowTextColor;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.counterTextColor;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.defaultHintTextColor;
    }

    @Nullable
    public EditText getEditText() {
        return this.editText;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.endLayout.n();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.endLayout.p();
    }

    public int getEndIconMinSize() {
        return this.endLayout.q();
    }

    public int getEndIconMode() {
        return this.endLayout.r();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.endLayout.s();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.endLayout.t();
    }

    @Nullable
    public CharSequence getError() {
        if (this.indicatorViewController.F()) {
            return this.indicatorViewController.q();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.indicatorViewController.o();
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.indicatorViewController.p();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.indicatorViewController.r();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.endLayout.u();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.indicatorViewController.G()) {
            return this.indicatorViewController.t();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.indicatorViewController.w();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.hintEnabled) {
            return this.hint;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.collapsingTextHelper.r();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        return this.collapsingTextHelper.w();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.focusedTextColor;
    }

    @NonNull
    public f getLengthCounter() {
        return this.lengthCounter;
    }

    public int getMaxEms() {
        return this.maxEms;
    }

    @Px
    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getMinEms() {
        return this.minEms;
    }

    @Px
    public int getMinWidth() {
        return this.minWidth;
    }

    @Deprecated
    @Nullable
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.endLayout.w();
    }

    @Deprecated
    @Nullable
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.endLayout.x();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.placeholderEnabled) {
            return this.placeholderText;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.placeholderTextAppearance;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.placeholderTextColor;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.startLayout.a();
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.startLayout.b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.startLayout.c();
    }

    @NonNull
    public com.google.android.material.shape.n getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.startLayout.d();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.startLayout.e();
    }

    public int getStartIconMinSize() {
        return this.startLayout.f();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.startLayout.g();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.endLayout.y();
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.endLayout.z();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.endLayout.A();
    }

    @Nullable
    public Typeface getTypeface() {
        return this.typeface;
    }

    public boolean isCounterEnabled() {
        return this.counterEnabled;
    }

    public boolean isEndIconCheckable() {
        return this.endLayout.F();
    }

    public boolean isEndIconVisible() {
        return this.endLayout.H();
    }

    public boolean isErrorEnabled() {
        return this.indicatorViewController.F();
    }

    public boolean isExpandedHintEnabled() {
        return this.expandedHintEnabled;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final boolean isHelperTextDisplayed() {
        return this.indicatorViewController.y();
    }

    public boolean isHelperTextEnabled() {
        return this.indicatorViewController.G();
    }

    public boolean isHintAnimationEnabled() {
        return this.hintAnimationEnabled;
    }

    public boolean isHintEnabled() {
        return this.hintEnabled;
    }

    /* access modifiers changed from: package-private */
    public final boolean isHintExpanded() {
        return this.hintExpanded;
    }

    @Deprecated
    public boolean isPasswordVisibilityToggleEnabled() {
        return this.endLayout.J();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isProvidingHint() {
        return this.isProvidingHint;
    }

    public boolean isStartIconCheckable() {
        return this.startLayout.j();
    }

    public boolean isStartIconVisible() {
        return this.startLayout.k();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.collapsingTextHelper.a0(configuration);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText2 = this.editText;
        if (editText2 != null) {
            Rect rect = this.tmpRect;
            com.google.android.material.internal.d.a(this, editText2, rect);
            updateBoxUnderlineBounds(rect);
            if (this.hintEnabled) {
                this.collapsingTextHelper.x0(this.editText.getTextSize());
                int gravity = this.editText.getGravity();
                this.collapsingTextHelper.l0((gravity & -113) | 48);
                this.collapsingTextHelper.w0(gravity);
                this.collapsingTextHelper.h0(calculateCollapsedTextBounds(rect));
                this.collapsingTextHelper.r0(calculateExpandedTextBounds(rect));
                this.collapsingTextHelper.c0();
                if (cutoutEnabled() && !this.hintExpanded) {
                    openCutout();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        boolean updateEditTextHeightBasedOnIcon = updateEditTextHeightBasedOnIcon();
        boolean updateDummyDrawables = updateDummyDrawables();
        if (updateEditTextHeightBasedOnIcon || updateDummyDrawables) {
            this.editText.post(new c());
        }
        updatePlaceholderMeasurementsBasedOnEditText();
        this.endLayout.C0();
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        setError(savedState.f25160c);
        if (savedState.f25161d) {
            post(new b());
        }
        requestLayout();
    }

    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        if (z10 != this.areCornerRadiiRtl) {
            float a10 = this.shapeAppearanceModel.r().a(this.tmpRectF);
            float a11 = this.shapeAppearanceModel.t().a(this.tmpRectF);
            float a12 = this.shapeAppearanceModel.j().a(this.tmpRectF);
            float a13 = this.shapeAppearanceModel.l().a(this.tmpRectF);
            com.google.android.material.shape.e q10 = this.shapeAppearanceModel.q();
            com.google.android.material.shape.e s10 = this.shapeAppearanceModel.s();
            com.google.android.material.shape.n m10 = com.google.android.material.shape.n.a().J(s10).O(q10).w(this.shapeAppearanceModel.k()).B(this.shapeAppearanceModel.i()).K(a11).P(a10).x(a13).C(a12).m();
            this.areCornerRadiiRtl = z10;
            setShapeAppearanceModel(m10);
        }
    }

    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (shouldShowError()) {
            savedState.f25160c = getError();
        }
        savedState.f25161d = this.endLayout.G();
        return savedState;
    }

    @Deprecated
    public void passwordVisibilityToggleRequested(boolean z10) {
        this.endLayout.z0(z10);
    }

    public void refreshEndIconDrawableState() {
        this.endLayout.M();
    }

    public void refreshErrorIconDrawableState() {
        this.endLayout.N();
    }

    public void refreshStartIconDrawableState() {
        this.startLayout.m();
    }

    public void removeOnEditTextAttachedListener(@NonNull g gVar) {
        this.editTextAttachedListeners.remove(gVar);
    }

    public void removeOnEndIconChangedListener(@NonNull h hVar) {
        this.endLayout.P(hVar);
    }

    public void setBoxBackgroundColor(@ColorInt int i10) {
        if (this.boxBackgroundColor != i10) {
            this.boxBackgroundColor = i10;
            this.defaultFilledBackgroundColor = i10;
            this.focusedFilledBackgroundColor = i10;
            this.hoveredFilledBackgroundColor = i10;
            applyBoxAttributes();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i10) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.defaultFilledBackgroundColor = defaultColor;
        this.boxBackgroundColor = defaultColor;
        this.disabledFilledBackgroundColor = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.focusedFilledBackgroundColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.hoveredFilledBackgroundColor = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        applyBoxAttributes();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 != this.boxBackgroundMode) {
            this.boxBackgroundMode = i10;
            if (this.editText != null) {
                onApplyBoxBackgroundMode();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.boxCollapsedPaddingTopPx = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.shapeAppearanceModel = this.shapeAppearanceModel.v().I(i10, this.shapeAppearanceModel.r()).N(i10, this.shapeAppearanceModel.t()).v(i10, this.shapeAppearanceModel.j()).A(i10, this.shapeAppearanceModel.l()).m();
        applyBoxAttributes();
    }

    public void setBoxCornerRadii(float f10, float f11, float f12, float f13) {
        boolean q10 = j0.q(this);
        this.areCornerRadiiRtl = q10;
        float f14 = q10 ? f11 : f10;
        if (!q10) {
            f10 = f11;
        }
        float f15 = q10 ? f13 : f12;
        if (!q10) {
            f12 = f13;
        }
        MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
        if (materialShapeDrawable == null || materialShapeDrawable.S() != f14 || this.boxBackground.T() != f10 || this.boxBackground.t() != f15 || this.boxBackground.u() != f12) {
            this.shapeAppearanceModel = this.shapeAppearanceModel.v().K(f14).P(f10).x(f15).C(f12).m();
            applyBoxAttributes();
        }
    }

    public void setBoxCornerRadiiResources(@DimenRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13) {
        setBoxCornerRadii(getContext().getResources().getDimension(i10), getContext().getResources().getDimension(i11), getContext().getResources().getDimension(i13), getContext().getResources().getDimension(i12));
    }

    public void setBoxStrokeColor(@ColorInt int i10) {
        if (this.focusedStrokeColor != i10) {
            this.focusedStrokeColor = i10;
            updateTextInputBoxState();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor;
        if (colorStateList.isStateful()) {
            this.defaultStrokeColor = colorStateList.getDefaultColor();
            this.disabledColor = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.hoveredStrokeColor = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else {
            if (this.focusedStrokeColor != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            updateTextInputBoxState();
        }
        this.focusedStrokeColor = defaultColor;
        updateTextInputBoxState();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.strokeErrorColor != colorStateList) {
            this.strokeErrorColor = colorStateList;
            updateTextInputBoxState();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.boxStrokeWidthDefaultPx = i10;
        updateTextInputBoxState();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.boxStrokeWidthFocusedPx = i10;
        updateTextInputBoxState();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.counterEnabled != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.counterView = appCompatTextView;
                appCompatTextView.setId(a.h.textinput_counter);
                Typeface typeface2 = this.typeface;
                if (typeface2 != null) {
                    this.counterView.setTypeface(typeface2);
                }
                this.counterView.setMaxLines(1);
                this.indicatorViewController.e(this.counterView, 2);
                i0.h((ViewGroup.MarginLayoutParams) this.counterView.getLayoutParams(), getResources().getDimensionPixelOffset(a.f.mtrl_textinput_counter_margin_start));
                updateCounterTextAppearanceAndColor();
                updateCounter();
            } else {
                this.indicatorViewController.H(this.counterView, 2);
                this.counterView = null;
            }
            this.counterEnabled = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.counterMaxLength != i10) {
            if (i10 <= 0) {
                i10 = -1;
            }
            this.counterMaxLength = i10;
            if (this.counterEnabled) {
                updateCounter();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.counterOverflowTextAppearance != i10) {
            this.counterOverflowTextAppearance = i10;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.counterOverflowTextColor != colorStateList) {
            this.counterOverflowTextColor = colorStateList;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.counterTextAppearance != i10) {
            this.counterTextAppearance = i10;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.counterTextColor != colorStateList) {
            this.counterTextColor = colorStateList;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.defaultHintTextColor = colorStateList;
        this.focusedTextColor = colorStateList;
        if (this.editText != null) {
            updateLabelState(false);
        }
    }

    public void setEnabled(boolean z10) {
        recursiveSetEnabled(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.endLayout.R(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.endLayout.S(z10);
    }

    public void setEndIconContentDescription(@StringRes int i10) {
        this.endLayout.T(i10);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        this.endLayout.U(charSequence);
    }

    public void setEndIconDrawable(@DrawableRes int i10) {
        this.endLayout.V(i10);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.endLayout.W(drawable);
    }

    public void setEndIconMinSize(@IntRange(from = 0) int i10) {
        this.endLayout.X(i10);
    }

    public void setEndIconMode(int i10) {
        this.endLayout.Y(i10);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.endLayout.Z(onClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.endLayout.a0(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.endLayout.b0(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.c0(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.d0(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.endLayout.e0(z10);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.indicatorViewController.F()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.indicatorViewController.V(charSequence);
        } else {
            this.indicatorViewController.A();
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.indicatorViewController.J(i10);
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.indicatorViewController.K(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.indicatorViewController.L(z10);
    }

    public void setErrorIconDrawable(@DrawableRes int i10) {
        this.endLayout.f0(i10);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.endLayout.g0(drawable);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.endLayout.h0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.endLayout.i0(onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.j0(colorStateList);
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.k0(mode);
    }

    public void setErrorTextAppearance(@StyleRes int i10) {
        this.indicatorViewController.M(i10);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.indicatorViewController.N(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.expandedHintEnabled != z10) {
            this.expandedHintEnabled = z10;
            updateLabelState(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!isHelperTextEnabled()) {
                setHelperTextEnabled(true);
            }
            this.indicatorViewController.W(charSequence);
        } else if (isHelperTextEnabled()) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.indicatorViewController.Q(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.indicatorViewController.P(z10);
    }

    public void setHelperTextTextAppearance(@StyleRes int i10) {
        this.indicatorViewController.O(i10);
    }

    public void setHint(@StringRes int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.hintEnabled) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.hintAnimationEnabled = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.hintEnabled) {
            this.hintEnabled = z10;
            if (!z10) {
                this.isProvidingHint = false;
                if (!TextUtils.isEmpty(this.hint) && TextUtils.isEmpty(this.editText.getHint())) {
                    this.editText.setHint(this.hint);
                }
                setHintInternal((CharSequence) null);
            } else {
                CharSequence hint2 = this.editText.getHint();
                if (!TextUtils.isEmpty(hint2)) {
                    if (TextUtils.isEmpty(this.hint)) {
                        setHint(hint2);
                    }
                    this.editText.setHint((CharSequence) null);
                }
                this.isProvidingHint = true;
            }
            if (this.editText != null) {
                updateInputLayoutMargins();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i10) {
        this.collapsingTextHelper.i0(i10);
        this.focusedTextColor = this.collapsingTextHelper.p();
        if (this.editText != null) {
            updateLabelState(false);
            updateInputLayoutMargins();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.focusedTextColor != colorStateList) {
            if (this.defaultHintTextColor == null) {
                this.collapsingTextHelper.k0(colorStateList);
            }
            this.focusedTextColor = colorStateList;
            if (this.editText != null) {
                updateLabelState(false);
            }
        }
    }

    public void setLengthCounter(@NonNull f fVar) {
        this.lengthCounter = fVar;
    }

    public void setMaxEms(int i10) {
        this.maxEms = i10;
        EditText editText2 = this.editText;
        if (editText2 != null && i10 != -1) {
            editText2.setMaxEms(i10);
        }
    }

    public void setMaxWidth(@Px int i10) {
        this.maxWidth = i10;
        EditText editText2 = this.editText;
        if (editText2 != null && i10 != -1) {
            editText2.setMaxWidth(i10);
        }
    }

    public void setMaxWidthResource(@DimenRes int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.minEms = i10;
        EditText editText2 = this.editText;
        if (editText2 != null && i10 != -1) {
            editText2.setMinEms(i10);
        }
    }

    public void setMinWidth(@Px int i10) {
        this.minWidth = i10;
        EditText editText2 = this.editText;
        if (editText2 != null && i10 != -1) {
            editText2.setMinWidth(i10);
        }
    }

    public void setMinWidthResource(@DimenRes int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i10) {
        this.endLayout.m0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.endLayout.n0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i10) {
        this.endLayout.o0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.endLayout.p0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.endLayout.q0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.r0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.s0(mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.placeholderTextView == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.placeholderTextView = appCompatTextView;
            appCompatTextView.setId(a.h.textinput_placeholder);
            ViewCompat.R1(this.placeholderTextView, 2);
            n createPlaceholderFadeTransition = createPlaceholderFadeTransition();
            this.placeholderFadeIn = createPlaceholderFadeTransition;
            createPlaceholderFadeTransition.B0(67);
            this.placeholderFadeOut = createPlaceholderFadeTransition();
            setPlaceholderTextAppearance(this.placeholderTextAppearance);
            setPlaceholderTextColor(this.placeholderTextColor);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.placeholderEnabled) {
                setPlaceholderTextEnabled(true);
            }
            this.placeholderText = charSequence;
        }
        updatePlaceholderText();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i10) {
        this.placeholderTextAppearance = i10;
        TextView textView = this.placeholderTextView;
        if (textView != null) {
            TextViewCompat.E(textView, i10);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.placeholderTextColor != colorStateList) {
            this.placeholderTextColor = colorStateList;
            TextView textView = this.placeholderTextView;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.startLayout.n(charSequence);
    }

    public void setPrefixTextAppearance(@StyleRes int i10) {
        this.startLayout.o(i10);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.startLayout.p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull com.google.android.material.shape.n nVar) {
        MaterialShapeDrawable materialShapeDrawable = this.boxBackground;
        if (materialShapeDrawable != null && materialShapeDrawable.getShapeAppearanceModel() != nVar) {
            this.shapeAppearanceModel = nVar;
            applyBoxAttributes();
        }
    }

    public void setStartIconCheckable(boolean z10) {
        this.startLayout.q(z10);
    }

    public void setStartIconContentDescription(@StringRes int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        this.startLayout.r(charSequence);
    }

    public void setStartIconDrawable(@DrawableRes int i10) {
        setStartIconDrawable(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.startLayout.s(drawable);
    }

    public void setStartIconMinSize(@IntRange(from = 0) int i10) {
        this.startLayout.t(i10);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.startLayout.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.startLayout.v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.startLayout.w(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        this.startLayout.x(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.startLayout.y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.startLayout.z(z10);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.endLayout.t0(charSequence);
    }

    public void setSuffixTextAppearance(@StyleRes int i10) {
        this.endLayout.u0(i10);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.endLayout.v0(colorStateList);
    }

    /* access modifiers changed from: package-private */
    public void setTextAppearanceCompatWithErrorFallback(@NonNull TextView textView, @StyleRes int i10) {
        boolean z10 = true;
        try {
            TextViewCompat.E(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        if (z10) {
            TextViewCompat.E(textView, a.n.TextAppearance_AppCompat_Caption);
            textView.setTextColor(ContextCompat.getColor(getContext(), a.e.design_error));
        }
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText2 = this.editText;
        if (editText2 != null) {
            ViewCompat.B1(editText2, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface2) {
        if (typeface2 != this.typeface) {
            this.typeface = typeface2;
            this.collapsingTextHelper.P0(typeface2);
            this.indicatorViewController.S(typeface2);
            TextView textView = this.counterView;
            if (textView != null) {
                textView.setTypeface(typeface2);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean shouldShowError() {
        return this.indicatorViewController.m();
    }

    /* access modifiers changed from: package-private */
    public void updateCounter(@Nullable Editable editable) {
        int a10 = this.lengthCounter.a(editable);
        boolean z10 = this.counterOverflowed;
        int i10 = this.counterMaxLength;
        if (i10 == -1) {
            this.counterView.setText(String.valueOf(a10));
            this.counterView.setContentDescription((CharSequence) null);
            this.counterOverflowed = false;
        } else {
            this.counterOverflowed = a10 > i10;
            updateCounterContentDescription(getContext(), this.counterView, a10, this.counterMaxLength, this.counterOverflowed);
            if (z10 != this.counterOverflowed) {
                updateCounterTextAppearanceAndColor();
            }
            this.counterView.setText(androidx.core.text.a.c().q(getContext().getString(a.m.character_counter_pattern, new Object[]{Integer.valueOf(a10), Integer.valueOf(this.counterMaxLength)})));
        }
        if (this.editText != null && z10 != this.counterOverflowed) {
            updateLabelState(false);
            updateTextInputBoxState();
            updateEditTextBackground();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean updateDummyDrawables() {
        /*
            r10 = this;
            android.widget.EditText r0 = r10.editText
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r10.shouldUpdateStartDummyDrawable()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            if (r0 == 0) goto L_0x0049
            com.google.android.material.textfield.z r0 = r10.startLayout
            int r0 = r0.getMeasuredWidth()
            android.widget.EditText r6 = r10.editText
            int r6 = r6.getPaddingLeft()
            int r0 = r0 - r6
            android.graphics.drawable.Drawable r6 = r10.startDummyDrawable
            if (r6 == 0) goto L_0x0025
            int r6 = r10.startDummyDrawableWidth
            if (r6 == r0) goto L_0x0031
        L_0x0025:
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.startDummyDrawable = r6
            r10.startDummyDrawableWidth = r0
            r6.setBounds(r1, r1, r0, r5)
        L_0x0031:
            android.widget.EditText r0 = r10.editText
            android.graphics.drawable.Drawable[] r0 = androidx.core.widget.TextViewCompat.h(r0)
            r6 = r0[r1]
            android.graphics.drawable.Drawable r7 = r10.startDummyDrawable
            if (r6 == r7) goto L_0x0062
            android.widget.EditText r6 = r10.editText
            r8 = r0[r5]
            r9 = r0[r3]
            r0 = r0[r4]
            androidx.core.widget.TextViewCompat.w(r6, r7, r8, r9, r0)
            goto L_0x0060
        L_0x0049:
            android.graphics.drawable.Drawable r0 = r10.startDummyDrawable
            if (r0 == 0) goto L_0x0062
            android.widget.EditText r0 = r10.editText
            android.graphics.drawable.Drawable[] r0 = androidx.core.widget.TextViewCompat.h(r0)
            android.widget.EditText r6 = r10.editText
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r4]
            androidx.core.widget.TextViewCompat.w(r6, r2, r7, r8, r0)
            r10.startDummyDrawable = r2
        L_0x0060:
            r0 = r5
            goto L_0x0063
        L_0x0062:
            r0 = r1
        L_0x0063:
            boolean r6 = r10.shouldUpdateEndDummyDrawable()
            if (r6 == 0) goto L_0x00d4
            com.google.android.material.textfield.s r2 = r10.endLayout
            android.widget.TextView r2 = r2.A()
            int r2 = r2.getMeasuredWidth()
            android.widget.EditText r6 = r10.editText
            int r6 = r6.getPaddingRight()
            int r2 = r2 - r6
            com.google.android.material.textfield.s r6 = r10.endLayout
            com.google.android.material.internal.CheckableImageButton r6 = r6.m()
            if (r6 == 0) goto L_0x0092
            int r7 = r6.getMeasuredWidth()
            int r2 = r2 + r7
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            int r6 = androidx.core.view.i0.c(r6)
            int r2 = r2 + r6
        L_0x0092:
            android.widget.EditText r6 = r10.editText
            android.graphics.drawable.Drawable[] r6 = androidx.core.widget.TextViewCompat.h(r6)
            android.graphics.drawable.Drawable r7 = r10.endDummyDrawable
            if (r7 == 0) goto L_0x00b3
            int r8 = r10.endDummyDrawableWidth
            if (r8 == r2) goto L_0x00b3
            r10.endDummyDrawableWidth = r2
            r7.setBounds(r1, r1, r2, r5)
            android.widget.EditText r0 = r10.editText
            r1 = r6[r1]
            r2 = r6[r5]
            android.graphics.drawable.Drawable r3 = r10.endDummyDrawable
            r4 = r6[r4]
        L_0x00af:
            androidx.core.widget.TextViewCompat.w(r0, r1, r2, r3, r4)
            goto L_0x00f5
        L_0x00b3:
            if (r7 != 0) goto L_0x00c1
            android.graphics.drawable.ColorDrawable r7 = new android.graphics.drawable.ColorDrawable
            r7.<init>()
            r10.endDummyDrawable = r7
            r10.endDummyDrawableWidth = r2
            r7.setBounds(r1, r1, r2, r5)
        L_0x00c1:
            r2 = r6[r3]
            android.graphics.drawable.Drawable r3 = r10.endDummyDrawable
            if (r2 == r3) goto L_0x00d2
            r10.originalEditTextEndDrawable = r2
            android.widget.EditText r0 = r10.editText
            r1 = r6[r1]
            r2 = r6[r5]
            r4 = r6[r4]
            goto L_0x00af
        L_0x00d2:
            r5 = r0
            goto L_0x00f5
        L_0x00d4:
            android.graphics.drawable.Drawable r6 = r10.endDummyDrawable
            if (r6 == 0) goto L_0x00f6
            android.widget.EditText r6 = r10.editText
            android.graphics.drawable.Drawable[] r6 = androidx.core.widget.TextViewCompat.h(r6)
            r3 = r6[r3]
            android.graphics.drawable.Drawable r7 = r10.endDummyDrawable
            if (r3 != r7) goto L_0x00f2
            android.widget.EditText r0 = r10.editText
            r1 = r6[r1]
            r3 = r6[r5]
            android.graphics.drawable.Drawable r7 = r10.originalEditTextEndDrawable
            r4 = r6[r4]
            androidx.core.widget.TextViewCompat.w(r0, r1, r3, r7, r4)
            goto L_0x00f3
        L_0x00f2:
            r5 = r0
        L_0x00f3:
            r10.endDummyDrawable = r2
        L_0x00f5:
            r0 = r5
        L_0x00f6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.updateDummyDrawables():boolean");
    }

    /* access modifiers changed from: package-private */
    public void updateEditTextBackground() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText2 = this.editText;
        if (editText2 != null && this.boxBackgroundMode == 0 && (background = editText2.getBackground()) != null) {
            if (g0.a(background)) {
                background = background.mutate();
            }
            if (shouldShowError()) {
                currentTextColor = getErrorCurrentTextColors();
            } else if (!this.counterOverflowed || (textView = this.counterView) == null) {
                androidx.core.graphics.drawable.d.c(background);
                this.editText.refreshDrawableState();
                return;
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            background.setColorFilter(androidx.appcompat.widget.g.e(currentTextColor, PorterDuff.Mode.SRC_IN));
        }
    }

    /* access modifiers changed from: package-private */
    public void updateEditTextBoxBackgroundIfNeeded() {
        EditText editText2 = this.editText;
        if (editText2 != null && this.boxBackground != null) {
            if ((this.boxBackgroundApplied || editText2.getBackground() == null) && this.boxBackgroundMode != 0) {
                ViewCompat.I1(this.editText, getEditTextBoxBackground());
                this.boxBackgroundApplied = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void updateLabelState(boolean z10) {
        updateLabelState(z10, false);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = r6.editText;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void updateTextInputBoxState() {
        /*
            r6 = this;
            com.google.android.material.shape.MaterialShapeDrawable r0 = r6.boxBackground
            if (r0 == 0) goto L_0x00cf
            int r0 = r6.boxBackgroundMode
            if (r0 != 0) goto L_0x000a
            goto L_0x00cf
        L_0x000a:
            boolean r0 = r6.isFocused()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x001f
            android.widget.EditText r0 = r6.editText
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.hasFocus()
            if (r0 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r0 = r1
            goto L_0x0020
        L_0x001f:
            r0 = r2
        L_0x0020:
            boolean r3 = r6.isHovered()
            if (r3 != 0) goto L_0x0033
            android.widget.EditText r3 = r6.editText
            if (r3 == 0) goto L_0x0031
            boolean r3 = r3.isHovered()
            if (r3 == 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r3 = r1
            goto L_0x0034
        L_0x0033:
            r3 = r2
        L_0x0034:
            boolean r4 = r6.shouldShowError()
            if (r4 != 0) goto L_0x0042
            android.widget.TextView r4 = r6.counterView
            if (r4 == 0) goto L_0x0043
            boolean r4 = r6.counterOverflowed
            if (r4 == 0) goto L_0x0043
        L_0x0042:
            r1 = r2
        L_0x0043:
            boolean r4 = r6.isEnabled()
            if (r4 != 0) goto L_0x004e
            int r4 = r6.disabledColor
        L_0x004b:
            r6.boxStrokeColor = r4
            goto L_0x0080
        L_0x004e:
            boolean r4 = r6.shouldShowError()
            if (r4 == 0) goto L_0x0061
            android.content.res.ColorStateList r4 = r6.strokeErrorColor
            if (r4 == 0) goto L_0x005c
        L_0x0058:
            r6.updateStrokeErrorColor(r0, r3)
            goto L_0x0080
        L_0x005c:
            int r4 = r6.getErrorCurrentTextColors()
            goto L_0x004b
        L_0x0061:
            boolean r4 = r6.counterOverflowed
            if (r4 == 0) goto L_0x0073
            android.widget.TextView r4 = r6.counterView
            if (r4 == 0) goto L_0x0073
            android.content.res.ColorStateList r5 = r6.strokeErrorColor
            if (r5 == 0) goto L_0x006e
            goto L_0x0058
        L_0x006e:
            int r4 = r4.getCurrentTextColor()
            goto L_0x004b
        L_0x0073:
            if (r0 == 0) goto L_0x0078
            int r4 = r6.focusedStrokeColor
            goto L_0x004b
        L_0x0078:
            if (r3 == 0) goto L_0x007d
            int r4 = r6.hoveredStrokeColor
            goto L_0x004b
        L_0x007d:
            int r4 = r6.defaultStrokeColor
            goto L_0x004b
        L_0x0080:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r4 < r5) goto L_0x0089
            r6.updateCursorColor(r1)
        L_0x0089:
            com.google.android.material.textfield.s r1 = r6.endLayout
            r1.L()
            r6.refreshStartIconDrawableState()
            int r1 = r6.boxBackgroundMode
            r4 = 2
            if (r1 != r4) goto L_0x00ae
            int r1 = r6.boxStrokeWidthPx
            if (r0 == 0) goto L_0x00a3
            boolean r4 = r6.isEnabled()
            if (r4 == 0) goto L_0x00a3
            int r4 = r6.boxStrokeWidthFocusedPx
            goto L_0x00a5
        L_0x00a3:
            int r4 = r6.boxStrokeWidthDefaultPx
        L_0x00a5:
            r6.boxStrokeWidthPx = r4
            int r4 = r6.boxStrokeWidthPx
            if (r4 == r1) goto L_0x00ae
            r6.recalculateCutout()
        L_0x00ae:
            int r1 = r6.boxBackgroundMode
            if (r1 != r2) goto L_0x00cc
            boolean r1 = r6.isEnabled()
            if (r1 != 0) goto L_0x00bd
            int r0 = r6.disabledFilledBackgroundColor
        L_0x00ba:
            r6.boxBackgroundColor = r0
            goto L_0x00cc
        L_0x00bd:
            if (r3 == 0) goto L_0x00c4
            if (r0 != 0) goto L_0x00c4
            int r0 = r6.hoveredFilledBackgroundColor
            goto L_0x00ba
        L_0x00c4:
            if (r0 == 0) goto L_0x00c9
            int r0 = r6.focusedFilledBackgroundColor
            goto L_0x00ba
        L_0x00c9:
            int r0 = r6.defaultFilledBackgroundColor
            goto L_0x00ba
        L_0x00cc:
            r6.applyBoxAttributes()
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState():void");
    }
}
