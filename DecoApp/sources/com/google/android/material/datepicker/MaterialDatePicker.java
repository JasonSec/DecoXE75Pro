package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.n;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.o1;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

public final class MaterialDatePicker<S> extends DialogFragment {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    static final Object CANCEL_BUTTON_TAG = "CANCEL_BUTTON_TAG";
    static final Object CONFIRM_BUTTON_TAG = "CONFIRM_BUTTON_TAG";
    private static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";
    private static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    public static final int INPUT_MODE_CALENDAR = 0;
    private static final String INPUT_MODE_KEY = "INPUT_MODE_KEY";
    public static final int INPUT_MODE_TEXT = 1;
    private static final String NEGATIVE_BUTTON_TEXT_KEY = "NEGATIVE_BUTTON_TEXT_KEY";
    private static final String NEGATIVE_BUTTON_TEXT_RES_ID_KEY = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
    private static final String OVERRIDE_THEME_RES_ID = "OVERRIDE_THEME_RES_ID";
    private static final String POSITIVE_BUTTON_TEXT_KEY = "POSITIVE_BUTTON_TEXT_KEY";
    private static final String POSITIVE_BUTTON_TEXT_RES_ID_KEY = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    private static final String TITLE_TEXT_KEY = "TITLE_TEXT_KEY";
    private static final String TITLE_TEXT_RES_ID_KEY = "TITLE_TEXT_RES_ID_KEY";
    static final Object TOGGLE_BUTTON_TAG = "TOGGLE_BUTTON_TAG";
    @Nullable
    private MaterialShapeDrawable background;
    private MaterialCalendar<S> calendar;
    @Nullable
    private CalendarConstraints calendarConstraints;
    /* access modifiers changed from: private */
    public Button confirmButton;
    @Nullable
    private DateSelector<S> dateSelector;
    @Nullable
    private DayViewDecorator dayViewDecorator;
    private boolean edgeToEdgeEnabled;
    @Nullable
    private CharSequence fullTitleText;
    private boolean fullscreen;
    private TextView headerSelectionText;
    private TextView headerTitleTextView;
    /* access modifiers changed from: private */
    public CheckableImageButton headerToggleButton;
    private int inputMode;
    private CharSequence negativeButtonText;
    @StringRes
    private int negativeButtonTextResId;
    private final LinkedHashSet<DialogInterface.OnCancelListener> onCancelListeners = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> onDismissListeners = new LinkedHashSet<>();
    /* access modifiers changed from: private */
    public final LinkedHashSet<View.OnClickListener> onNegativeButtonClickListeners = new LinkedHashSet<>();
    /* access modifiers changed from: private */
    public final LinkedHashSet<h<? super S>> onPositiveButtonClickListeners = new LinkedHashSet<>();
    @StyleRes
    private int overrideThemeResId;
    private l<S> pickerFragment;
    private CharSequence positiveButtonText;
    @StringRes
    private int positiveButtonTextResId;
    @Nullable
    private CharSequence singleLineTitleText;
    private CharSequence titleText;
    @StringRes
    private int titleTextResId;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputMode {
    }

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f23652b;

        a() {
        }

        public void onClick(View view) {
            if (this.f23652b == null) {
                this.f23652b = new sb.c();
            }
            if (!this.f23652b.b(sb.d.b("com/google/android/material/datepicker/MaterialDatePicker$1", "onClick", new Object[]{view}))) {
                Iterator it2 = MaterialDatePicker.this.onPositiveButtonClickListeners.iterator();
                while (it2.hasNext()) {
                    ((h) it2.next()).a(MaterialDatePicker.this.getSelection());
                }
                MaterialDatePicker.this.dismiss();
            }
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void C(@NonNull View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(MaterialDatePicker.this.getDateSelector().g() + ", " + f0Var.V());
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f23655b;

        c() {
        }

        public void onClick(View view) {
            if (this.f23655b == null) {
                this.f23655b = new sb.c();
            }
            if (!this.f23655b.b(sb.d.b("com/google/android/material/datepicker/MaterialDatePicker$3", "onClick", new Object[]{view}))) {
                Iterator it2 = MaterialDatePicker.this.onNegativeButtonClickListeners.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                MaterialDatePicker.this.dismiss();
            }
        }
    }

    class d implements o1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f23656a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f23657b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f23658c;

        d(int i10, View view, int i11) {
            this.f23656a = i10;
            this.f23657b = view;
            this.f23658c = i11;
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            int i10 = windowInsetsCompat.f(WindowInsetsCompat.Type.i()).f8997b;
            if (this.f23656a >= 0) {
                this.f23657b.getLayoutParams().height = this.f23656a + i10;
                View view2 = this.f23657b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f23657b;
            view3.setPadding(view3.getPaddingLeft(), this.f23658c + i10, this.f23657b.getPaddingRight(), this.f23657b.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    class e extends k<S> {
        e() {
        }

        public void a() {
            MaterialDatePicker.this.confirmButton.setEnabled(false);
        }

        public void b(S s10) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.updateHeader(materialDatePicker.getHeaderText());
            MaterialDatePicker.this.confirmButton.setEnabled(MaterialDatePicker.this.getDateSelector().m3());
        }
    }

    class f implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f23662b;

        f() {
        }

        public void onClick(View view) {
            if (this.f23662b == null) {
                this.f23662b = new sb.c();
            }
            if (!this.f23662b.b(sb.d.b("com/google/android/material/datepicker/MaterialDatePicker$6", "onClick", new Object[]{view}))) {
                MaterialDatePicker.this.confirmButton.setEnabled(MaterialDatePicker.this.getDateSelector().m3());
                MaterialDatePicker.this.headerToggleButton.toggle();
                MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
                materialDatePicker.updateToggleContentDescription(materialDatePicker.headerToggleButton);
                MaterialDatePicker.this.startPickerFragment();
            }
        }
    }

    public static final class g<S> {

        /* renamed from: a  reason: collision with root package name */
        final DateSelector<S> f23663a;

        /* renamed from: b  reason: collision with root package name */
        int f23664b = 0;

        /* renamed from: c  reason: collision with root package name */
        CalendarConstraints f23665c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        DayViewDecorator f23666d;

        /* renamed from: e  reason: collision with root package name */
        int f23667e = 0;

        /* renamed from: f  reason: collision with root package name */
        CharSequence f23668f = null;

        /* renamed from: g  reason: collision with root package name */
        int f23669g = 0;

        /* renamed from: h  reason: collision with root package name */
        CharSequence f23670h = null;

        /* renamed from: i  reason: collision with root package name */
        int f23671i = 0;

        /* renamed from: j  reason: collision with root package name */
        CharSequence f23672j = null;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        S f23673k = null;

        /* renamed from: l  reason: collision with root package name */
        int f23674l = 0;

        private g(DateSelector<S> dateSelector) {
            this.f23663a = dateSelector;
        }

        private Month b() {
            if (!this.f23663a.z3().isEmpty()) {
                Month m10 = Month.m(this.f23663a.z3().iterator().next().longValue());
                if (f(m10, this.f23665c)) {
                    return m10;
                }
            }
            Month p10 = Month.p();
            return f(p10, this.f23665c) ? p10 : this.f23665c.v();
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static <S> g<S> c(@NonNull DateSelector<S> dateSelector) {
            return new g<>(dateSelector);
        }

        @NonNull
        public static g<Long> d() {
            return new g<>(new SingleDateSelector());
        }

        @NonNull
        public static g<n<Long, Long>> e() {
            return new g<>(new RangeDateSelector());
        }

        private static boolean f(Month month, CalendarConstraints calendarConstraints) {
            return month.compareTo(calendarConstraints.v()) >= 0 && month.compareTo(calendarConstraints.n()) <= 0;
        }

        @NonNull
        public MaterialDatePicker<S> a() {
            if (this.f23665c == null) {
                this.f23665c = new CalendarConstraints.b().a();
            }
            if (this.f23667e == 0) {
                this.f23667e = this.f23663a.B();
            }
            S s10 = this.f23673k;
            if (s10 != null) {
                this.f23663a.W1(s10);
            }
            if (this.f23665c.t() == null) {
                this.f23665c.H(b());
            }
            return MaterialDatePicker.newInstance(this);
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> g(CalendarConstraints calendarConstraints) {
            this.f23665c = calendarConstraints;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> h(@Nullable DayViewDecorator dayViewDecorator) {
            this.f23666d = dayViewDecorator;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> i(int i10) {
            this.f23674l = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> j(@StringRes int i10) {
            this.f23671i = i10;
            this.f23672j = null;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> k(@Nullable CharSequence charSequence) {
            this.f23672j = charSequence;
            this.f23671i = 0;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> l(@StringRes int i10) {
            this.f23669g = i10;
            this.f23670h = null;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> m(@Nullable CharSequence charSequence) {
            this.f23670h = charSequence;
            this.f23669g = 0;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> n(S s10) {
            this.f23673k = s10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> o(@Nullable SimpleDateFormat simpleDateFormat) {
            this.f23663a.f3(simpleDateFormat);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> p(@StyleRes int i10) {
            this.f23664b = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> q(@StringRes int i10) {
            this.f23667e = i10;
            this.f23668f = null;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public g<S> r(@Nullable CharSequence charSequence) {
            this.f23668f = charSequence;
            this.f23667e = 0;
            return this;
        }
    }

    @NonNull
    private static Drawable createHeaderToggleDrawable(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, e.a.b(context, a.g.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], e.a.b(context, a.g.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void enableEdgeToEdgeIfNeeded(Window window) {
        if (!this.edgeToEdgeEnabled) {
            View findViewById = requireView().findViewById(a.h.fullscreen_header);
            com.google.android.material.internal.e.b(window, true, j0.h(findViewById), (Integer) null);
            ViewCompat.a2(findViewById, new d(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
            this.edgeToEdgeEnabled = true;
        }
    }

    /* access modifiers changed from: private */
    public DateSelector<S> getDateSelector() {
        if (this.dateSelector == null) {
            this.dateSelector = (DateSelector) getArguments().getParcelable(DATE_SELECTOR_KEY);
        }
        return this.dateSelector;
    }

    @Nullable
    private static CharSequence getFirstLineBySeparator(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
        return split.length > 1 ? split[0] : charSequence;
    }

    private String getHeaderContentDescription() {
        return getDateSelector().F(requireContext());
    }

    private static int getPaddedPickerWidth(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.f.mtrl_calendar_content_padding);
        int i10 = Month.p().f23685d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(a.f.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(a.f.mtrl_calendar_month_horizontal_padding));
    }

    private int getThemeResId(Context context) {
        int i10 = this.overrideThemeResId;
        return i10 != 0 ? i10 : getDateSelector().M(context);
    }

    private void initHeaderToggle(Context context) {
        this.headerToggleButton.setTag(TOGGLE_BUTTON_TAG);
        this.headerToggleButton.setImageDrawable(createHeaderToggleDrawable(context));
        this.headerToggleButton.setChecked(this.inputMode != 0);
        ViewCompat.B1(this.headerToggleButton, (androidx.core.view.a) null);
        updateToggleContentDescription(this.headerToggleButton);
        this.headerToggleButton.setOnClickListener(new f());
    }

    static boolean isFullscreen(@NonNull Context context) {
        return readMaterialCalendarStyleBoolean(context, 16843277);
    }

    private boolean isLandscape() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean isNestedScrollable(@NonNull Context context) {
        return readMaterialCalendarStyleBoolean(context, a.c.nestedScrollable);
    }

    @NonNull
    static <S> MaterialDatePicker<S> newInstance(@NonNull g<S> gVar) {
        MaterialDatePicker<S> materialDatePicker = new MaterialDatePicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt(OVERRIDE_THEME_RES_ID, gVar.f23664b);
        bundle.putParcelable(DATE_SELECTOR_KEY, gVar.f23663a);
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, gVar.f23665c);
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, gVar.f23666d);
        bundle.putInt(TITLE_TEXT_RES_ID_KEY, gVar.f23667e);
        bundle.putCharSequence(TITLE_TEXT_KEY, gVar.f23668f);
        bundle.putInt(INPUT_MODE_KEY, gVar.f23674l);
        bundle.putInt(POSITIVE_BUTTON_TEXT_RES_ID_KEY, gVar.f23669g);
        bundle.putCharSequence(POSITIVE_BUTTON_TEXT_KEY, gVar.f23670h);
        bundle.putInt(NEGATIVE_BUTTON_TEXT_RES_ID_KEY, gVar.f23671i);
        bundle.putCharSequence(NEGATIVE_BUTTON_TEXT_KEY, gVar.f23672j);
        materialDatePicker.setArguments(bundle);
        return materialDatePicker;
    }

    static boolean readMaterialCalendarStyleBoolean(@NonNull Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(com.google.android.material.resources.b.g(context, a.c.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i10});
        boolean z10 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z10;
    }

    /* access modifiers changed from: private */
    public void startPickerFragment() {
        int themeResId = getThemeResId(requireContext());
        this.calendar = MaterialCalendar.newInstance(getDateSelector(), themeResId, this.calendarConstraints, this.dayViewDecorator);
        boolean isChecked = this.headerToggleButton.isChecked();
        this.pickerFragment = isChecked ? MaterialTextInputPicker.o0(getDateSelector(), themeResId, this.calendarConstraints) : this.calendar;
        updateTitle(isChecked);
        updateHeader(getHeaderText());
        androidx.fragment.app.f0 u10 = getChildFragmentManager().u();
        u10.C(a.h.mtrl_calendar_frame, this.pickerFragment);
        u10.s();
        this.pickerFragment.addOnSelectionChangedListener(new e());
    }

    public static long thisMonthInUtcMilliseconds() {
        return Month.p().f23687f;
    }

    public static long todayInUtcMilliseconds() {
        return c0.t().getTimeInMillis();
    }

    private void updateTitle(boolean z10) {
        this.headerTitleTextView.setText((!z10 || !isLandscape()) ? this.fullTitleText : this.singleLineTitleText);
    }

    /* access modifiers changed from: private */
    public void updateToggleContentDescription(@NonNull CheckableImageButton checkableImageButton) {
        this.headerToggleButton.setContentDescription(checkableImageButton.getContext().getString(this.headerToggleButton.isChecked() ? a.m.mtrl_picker_toggle_to_calendar_input_mode : a.m.mtrl_picker_toggle_to_text_input_mode));
    }

    public boolean addOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return this.onCancelListeners.add(onCancelListener);
    }

    public boolean addOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return this.onDismissListeners.add(onDismissListener);
    }

    public boolean addOnNegativeButtonClickListener(View.OnClickListener onClickListener) {
        return this.onNegativeButtonClickListeners.add(onClickListener);
    }

    public boolean addOnPositiveButtonClickListener(h<? super S> hVar) {
        return this.onPositiveButtonClickListeners.add(hVar);
    }

    public void clearOnCancelListeners() {
        this.onCancelListeners.clear();
    }

    public void clearOnDismissListeners() {
        this.onDismissListeners.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.onNegativeButtonClickListeners.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.onPositiveButtonClickListeners.clear();
    }

    public String getHeaderText() {
        return getDateSelector().a1(getContext());
    }

    @Nullable
    public final S getSelection() {
        return getDateSelector().F3();
    }

    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it2 = this.onCancelListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.overrideThemeResId = bundle.getInt(OVERRIDE_THEME_RES_ID);
        this.dateSelector = (DateSelector) bundle.getParcelable(DATE_SELECTOR_KEY);
        this.calendarConstraints = (CalendarConstraints) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
        this.dayViewDecorator = (DayViewDecorator) bundle.getParcelable(DAY_VIEW_DECORATOR_KEY);
        this.titleTextResId = bundle.getInt(TITLE_TEXT_RES_ID_KEY);
        this.titleText = bundle.getCharSequence(TITLE_TEXT_KEY);
        this.inputMode = bundle.getInt(INPUT_MODE_KEY);
        this.positiveButtonTextResId = bundle.getInt(POSITIVE_BUTTON_TEXT_RES_ID_KEY);
        this.positiveButtonText = bundle.getCharSequence(POSITIVE_BUTTON_TEXT_KEY);
        this.negativeButtonTextResId = bundle.getInt(NEGATIVE_BUTTON_TEXT_RES_ID_KEY);
        this.negativeButtonText = bundle.getCharSequence(NEGATIVE_BUTTON_TEXT_KEY);
        CharSequence charSequence = this.titleText;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.titleTextResId);
        }
        this.fullTitleText = charSequence;
        this.singleLineTitleText = getFirstLineBySeparator(charSequence);
    }

    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), getThemeResId(requireContext()));
        Context context = dialog.getContext();
        this.fullscreen = isFullscreen(context);
        int g10 = com.google.android.material.resources.b.g(context, a.c.colorSurface, MaterialDatePicker.class.getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, (AttributeSet) null, a.c.materialCalendarStyle, a.n.Widget_MaterialComponents_MaterialCalendar);
        this.background = materialShapeDrawable;
        materialShapeDrawable.Z(context);
        this.background.o0(ColorStateList.valueOf(g10));
        this.background.n0(ViewCompat.R(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View view;
        LinearLayout.LayoutParams layoutParams;
        View inflate = layoutInflater.inflate(this.fullscreen ? a.k.mtrl_picker_fullscreen : a.k.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
        if (dayViewDecorator2 != null) {
            dayViewDecorator2.m(context);
        }
        if (this.fullscreen) {
            view = inflate.findViewById(a.h.mtrl_calendar_frame);
            layoutParams = new LinearLayout.LayoutParams(getPaddedPickerWidth(context), -2);
        } else {
            view = inflate.findViewById(a.h.mtrl_calendar_main_pane);
            layoutParams = new LinearLayout.LayoutParams(getPaddedPickerWidth(context), -1);
        }
        view.setLayoutParams(layoutParams);
        TextView textView = (TextView) inflate.findViewById(a.h.mtrl_picker_header_selection_text);
        this.headerSelectionText = textView;
        ViewCompat.D1(textView, 1);
        this.headerToggleButton = (CheckableImageButton) inflate.findViewById(a.h.mtrl_picker_header_toggle);
        this.headerTitleTextView = (TextView) inflate.findViewById(a.h.mtrl_picker_title_text);
        initHeaderToggle(context);
        this.confirmButton = (Button) inflate.findViewById(a.h.confirm_button);
        if (getDateSelector().m3()) {
            this.confirmButton.setEnabled(true);
        } else {
            this.confirmButton.setEnabled(false);
        }
        this.confirmButton.setTag(CONFIRM_BUTTON_TAG);
        CharSequence charSequence = this.positiveButtonText;
        if (charSequence != null) {
            this.confirmButton.setText(charSequence);
        } else {
            int i10 = this.positiveButtonTextResId;
            if (i10 != 0) {
                this.confirmButton.setText(i10);
            }
        }
        this.confirmButton.setOnClickListener(new a());
        ViewCompat.B1(this.confirmButton, new b());
        Button button = (Button) inflate.findViewById(a.h.cancel_button);
        button.setTag(CANCEL_BUTTON_TAG);
        CharSequence charSequence2 = this.negativeButtonText;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i11 = this.negativeButtonTextResId;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        button.setOnClickListener(new c());
        return inflate;
    }

    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it2 = this.onDismissListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(OVERRIDE_THEME_RES_ID, this.overrideThemeResId);
        bundle.putParcelable(DATE_SELECTOR_KEY, this.dateSelector);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.calendarConstraints);
        MaterialCalendar<S> materialCalendar = this.calendar;
        Month currentMonth = materialCalendar == null ? null : materialCalendar.getCurrentMonth();
        if (currentMonth != null) {
            bVar.d(currentMonth.f23687f);
        }
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, bVar.a());
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, this.dayViewDecorator);
        bundle.putInt(TITLE_TEXT_RES_ID_KEY, this.titleTextResId);
        bundle.putCharSequence(TITLE_TEXT_KEY, this.titleText);
        bundle.putInt(POSITIVE_BUTTON_TEXT_RES_ID_KEY, this.positiveButtonTextResId);
        bundle.putCharSequence(POSITIVE_BUTTON_TEXT_KEY, this.positiveButtonText);
        bundle.putInt(NEGATIVE_BUTTON_TEXT_RES_ID_KEY, this.negativeButtonTextResId);
        bundle.putCharSequence(NEGATIVE_BUTTON_TEXT_KEY, this.negativeButtonText);
    }

    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.fullscreen) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.background);
            enableEdgeToEdgeIfNeeded(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable(this.background, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new x2.a(requireDialog(), rect));
        }
        startPickerFragment();
    }

    public void onStop() {
        this.pickerFragment.clearOnSelectionChangedListeners();
        super.onStop();
    }

    public boolean removeOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        return this.onCancelListeners.remove(onCancelListener);
    }

    public boolean removeOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return this.onDismissListeners.remove(onDismissListener);
    }

    public boolean removeOnNegativeButtonClickListener(View.OnClickListener onClickListener) {
        return this.onNegativeButtonClickListeners.remove(onClickListener);
    }

    public boolean removeOnPositiveButtonClickListener(h<? super S> hVar) {
        return this.onPositiveButtonClickListeners.remove(hVar);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void updateHeader(String str) {
        this.headerSelectionText.setContentDescription(getHeaderContentDescription());
        this.headerSelectionText.setText(str);
    }
}
