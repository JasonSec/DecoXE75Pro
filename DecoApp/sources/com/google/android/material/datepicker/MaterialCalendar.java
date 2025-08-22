package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.n;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialCalendar<S> extends l<S> {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";
    private static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";
    @VisibleForTesting
    static final Object MONTHS_VIEW_GROUP_TAG = "MONTHS_VIEW_GROUP_TAG";
    @VisibleForTesting
    static final Object NAVIGATION_NEXT_TAG = "NAVIGATION_NEXT_TAG";
    @VisibleForTesting
    static final Object NAVIGATION_PREV_TAG = "NAVIGATION_PREV_TAG";
    @VisibleForTesting
    static final Object SELECTOR_TOGGLE_TAG = "SELECTOR_TOGGLE_TAG";
    private static final int SMOOTH_SCROLL_MAX = 3;
    private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
    /* access modifiers changed from: private */
    @Nullable
    public CalendarConstraints calendarConstraints;
    private CalendarSelector calendarSelector;
    /* access modifiers changed from: private */
    public a calendarStyle;
    /* access modifiers changed from: private */
    @Nullable
    public Month current;
    /* access modifiers changed from: private */
    @Nullable
    public DateSelector<S> dateSelector;
    /* access modifiers changed from: private */
    public View dayFrame;
    @Nullable
    private DayViewDecorator dayViewDecorator;
    private View monthNext;
    private View monthPrev;
    /* access modifiers changed from: private */
    public RecyclerView recyclerView;
    @StyleRes
    private int themeResId;
    private View yearFrame;
    /* access modifiers changed from: private */
    public RecyclerView yearSelector;

    enum CalendarSelector {
        DAY,
        YEAR
    }

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MonthsPagerAdapter f23626a;

        /* renamed from: c  reason: collision with root package name */
        private sb.c f23628c;

        a(MonthsPagerAdapter monthsPagerAdapter) {
            this.f23626a = monthsPagerAdapter;
        }

        public void onClick(View view) {
            int findLastVisibleItemPosition;
            if (this.f23628c == null) {
                this.f23628c = new sb.c();
            }
            if (!this.f23628c.b(sb.d.b("com/google/android/material/datepicker/MaterialCalendar$10", "onClick", new Object[]{view})) && (findLastVisibleItemPosition = MaterialCalendar.this.getLayoutManager().findLastVisibleItemPosition() - 1) >= 0) {
                MaterialCalendar.this.setCurrentMonth(this.f23626a.getPageMonth(findLastVisibleItemPosition));
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f23629a;

        b(int i10) {
            this.f23629a = i10;
        }

        public void run() {
            MaterialCalendar.this.recyclerView.smoothScrollToPosition(this.f23629a);
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.b1((Object) null);
        }
    }

    class d extends a0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f23632b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f23632b = i11;
        }

        /* access modifiers changed from: protected */
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.x xVar, @NonNull int[] iArr) {
            if (this.f23632b == 0) {
                iArr[0] = MaterialCalendar.this.recyclerView.getWidth();
                iArr[1] = MaterialCalendar.this.recyclerView.getWidth();
                return;
            }
            iArr[0] = MaterialCalendar.this.recyclerView.getHeight();
            iArr[1] = MaterialCalendar.this.recyclerView.getHeight();
        }
    }

    class e implements l {
        e() {
        }

        public void a(long j10) {
            if (MaterialCalendar.this.calendarConstraints.m().N(j10)) {
                MaterialCalendar.this.dateSelector.R3(j10);
                Iterator<k<S>> it2 = MaterialCalendar.this.onSelectionChangedListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().b(MaterialCalendar.this.dateSelector.F3());
                }
                MaterialCalendar.this.recyclerView.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.yearSelector != null) {
                    MaterialCalendar.this.yearSelector.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    class f extends androidx.core.view.a {
        f() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.I1(false);
        }
    }

    class g extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final Calendar f23636a = c0.v();

        /* renamed from: b  reason: collision with root package name */
        private final Calendar f23637b = c0.v();

        g() {
        }

        public void g(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.x xVar) {
            if ((recyclerView.getAdapter() instanceof d0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                d0 d0Var = (d0) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (n next : MaterialCalendar.this.dateSelector.H1()) {
                    F f10 = next.f9452a;
                    if (!(f10 == null || next.f9453b == null)) {
                        this.f23636a.setTimeInMillis(((Long) f10).longValue());
                        this.f23637b.setTimeInMillis(((Long) next.f9453b).longValue());
                        int g10 = d0Var.g(this.f23636a.get(1));
                        int g11 = d0Var.g(this.f23637b.get(1));
                        View findViewByPosition = gridLayoutManager.findViewByPosition(g10);
                        View findViewByPosition2 = gridLayoutManager.findViewByPosition(g11);
                        int v10 = g10 / gridLayoutManager.v();
                        int v11 = g11 / gridLayoutManager.v();
                        int i10 = v10;
                        while (i10 <= v11) {
                            View findViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.v() * i10);
                            if (findViewByPosition3 != null) {
                                canvas.drawRect((float) ((i10 != v10 || findViewByPosition == null) ? 0 : findViewByPosition.getLeft() + (findViewByPosition.getWidth() / 2)), (float) (findViewByPosition3.getTop() + MaterialCalendar.this.calendarStyle.f23717d.getTopInset()), (float) ((i10 != v11 || findViewByPosition2 == null) ? recyclerView.getWidth() : findViewByPosition2.getLeft() + (findViewByPosition2.getWidth() / 2)), (float) (findViewByPosition3.getBottom() - MaterialCalendar.this.calendarStyle.f23717d.getBottomInset()), MaterialCalendar.this.calendarStyle.f23721h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    class h extends androidx.core.view.a {
        h() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            MaterialCalendar materialCalendar;
            int i10;
            super.C(view, f0Var);
            if (MaterialCalendar.this.dayFrame.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i10 = a.m.mtrl_picker_toggle_to_year_selection;
            } else {
                materialCalendar = MaterialCalendar.this;
                i10 = a.m.mtrl_picker_toggle_to_day_selection;
            }
            f0Var.o1(materialCalendar.getString(i10));
        }
    }

    class i extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MonthsPagerAdapter f23640a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MaterialButton f23641b;

        i(MonthsPagerAdapter monthsPagerAdapter, MaterialButton materialButton) {
            this.f23640a = monthsPagerAdapter;
            this.f23641b = materialButton;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f23641b.getText());
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
            LinearLayoutManager layoutManager = MaterialCalendar.this.getLayoutManager();
            int findFirstVisibleItemPosition = i10 < 0 ? layoutManager.findFirstVisibleItemPosition() : layoutManager.findLastVisibleItemPosition();
            Month unused = MaterialCalendar.this.current = this.f23640a.getPageMonth(findFirstVisibleItemPosition);
            this.f23641b.setText(this.f23640a.getPageTitle(findFirstVisibleItemPosition));
        }
    }

    class j implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f23644b;

        j() {
        }

        public void onClick(View view) {
            if (this.f23644b == null) {
                this.f23644b = new sb.c();
            }
            if (!this.f23644b.b(sb.d.b("com/google/android/material/datepicker/MaterialCalendar$8", "onClick", new Object[]{view}))) {
                MaterialCalendar.this.toggleVisibleSelector();
            }
        }
    }

    class k implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MonthsPagerAdapter f23645a;

        /* renamed from: c  reason: collision with root package name */
        private sb.c f23647c;

        k(MonthsPagerAdapter monthsPagerAdapter) {
            this.f23645a = monthsPagerAdapter;
        }

        public void onClick(View view) {
            int findFirstVisibleItemPosition;
            if (this.f23647c == null) {
                this.f23647c = new sb.c();
            }
            if (!this.f23647c.b(sb.d.b("com/google/android/material/datepicker/MaterialCalendar$9", "onClick", new Object[]{view})) && (findFirstVisibleItemPosition = MaterialCalendar.this.getLayoutManager().findFirstVisibleItemPosition() + 1) < MaterialCalendar.this.recyclerView.getAdapter().getItemCount()) {
                MaterialCalendar.this.setCurrentMonth(this.f23645a.getPageMonth(findFirstVisibleItemPosition));
            }
        }
    }

    interface l {
        void a(long j10);
    }

    private void addActionsToMonthNavigation(@NonNull View view, @NonNull MonthsPagerAdapter monthsPagerAdapter) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(a.h.month_navigation_fragment_toggle);
        materialButton.setTag(SELECTOR_TOGGLE_TAG);
        ViewCompat.B1(materialButton, new h());
        View findViewById = view.findViewById(a.h.month_navigation_previous);
        this.monthPrev = findViewById;
        findViewById.setTag(NAVIGATION_PREV_TAG);
        View findViewById2 = view.findViewById(a.h.month_navigation_next);
        this.monthNext = findViewById2;
        findViewById2.setTag(NAVIGATION_NEXT_TAG);
        this.yearFrame = view.findViewById(a.h.mtrl_calendar_year_selector_frame);
        this.dayFrame = view.findViewById(a.h.mtrl_calendar_day_selector_frame);
        setSelector(CalendarSelector.DAY);
        materialButton.setText(this.current.v());
        this.recyclerView.addOnScrollListener(new i(monthsPagerAdapter, materialButton));
        materialButton.setOnClickListener(new j());
        this.monthNext.setOnClickListener(new k(monthsPagerAdapter));
        this.monthPrev.setOnClickListener(new a(monthsPagerAdapter));
    }

    @NonNull
    private RecyclerView.l createItemDecoration() {
        return new g();
    }

    @Px
    static int getDayHeight(@NonNull Context context) {
        return context.getResources().getDimensionPixelSize(a.f.mtrl_calendar_day_height);
    }

    private static int getDialogPickerHeight(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(a.f.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(a.f.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(a.f.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(a.f.mtrl_calendar_days_of_week_height);
        int i10 = j.MAXIMUM_WEEKS;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(a.f.mtrl_calendar_day_height) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(a.f.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(a.f.mtrl_calendar_bottom_padding);
    }

    @NonNull
    public static <T> MaterialCalendar<T> newInstance(@NonNull DateSelector<T> dateSelector2, @StyleRes int i10, @NonNull CalendarConstraints calendarConstraints2) {
        return newInstance(dateSelector2, i10, calendarConstraints2, (DayViewDecorator) null);
    }

    @NonNull
    public static <T> MaterialCalendar<T> newInstance(@NonNull DateSelector<T> dateSelector2, @StyleRes int i10, @NonNull CalendarConstraints calendarConstraints2, @Nullable DayViewDecorator dayViewDecorator2) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt(THEME_RES_ID_KEY, i10);
        bundle.putParcelable(GRID_SELECTOR_KEY, dateSelector2);
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, calendarConstraints2);
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, dayViewDecorator2);
        bundle.putParcelable(CURRENT_MONTH_KEY, calendarConstraints2.t());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    private void postSmoothRecyclerViewScroll(int i10) {
        this.recyclerView.post(new b(i10));
    }

    private void setUpForAccessibility() {
        ViewCompat.B1(this.recyclerView, new f());
    }

    public boolean addOnSelectionChangedListener(@NonNull k<S> kVar) {
        return super.addOnSelectionChangedListener(kVar);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CalendarConstraints getCalendarConstraints() {
        return this.calendarConstraints;
    }

    /* access modifiers changed from: package-private */
    public a getCalendarStyle() {
        return this.calendarStyle;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Month getCurrentMonth() {
        return this.current;
    }

    @Nullable
    public DateSelector<S> getDateSelector() {
        return this.dateSelector;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LinearLayoutManager getLayoutManager() {
        return (LinearLayoutManager) this.recyclerView.getLayoutManager();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.themeResId = bundle.getInt(THEME_RES_ID_KEY);
        this.dateSelector = (DateSelector) bundle.getParcelable(GRID_SELECTOR_KEY);
        this.calendarConstraints = (CalendarConstraints) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
        this.dayViewDecorator = (DayViewDecorator) bundle.getParcelable(DAY_VIEW_DECORATOR_KEY);
        this.current = (Month) bundle.getParcelable(CURRENT_MONTH_KEY);
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i10;
        int i11;
        g gVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.themeResId);
        this.calendarStyle = new a(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month v10 = this.calendarConstraints.v();
        if (MaterialDatePicker.isFullscreen(contextThemeWrapper)) {
            i11 = a.k.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i11 = a.k.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View inflate = cloneInContext.inflate(i11, viewGroup, false);
        inflate.setMinimumHeight(getDialogPickerHeight(requireContext()));
        GridView gridView = (GridView) inflate.findViewById(a.h.mtrl_calendar_days_of_week);
        ViewCompat.B1(gridView, new c());
        int p10 = this.calendarConstraints.p();
        if (p10 <= 0) {
            gVar = new g();
        }
        gridView.setAdapter(gVar);
        gridView.setNumColumns(v10.f23685d);
        gridView.setEnabled(false);
        this.recyclerView = (RecyclerView) inflate.findViewById(a.h.mtrl_calendar_months);
        this.recyclerView.setLayoutManager(new d(getContext(), i10, false, i10));
        this.recyclerView.setTag(MONTHS_VIEW_GROUP_TAG);
        MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(contextThemeWrapper, this.dateSelector, this.calendarConstraints, this.dayViewDecorator, new e());
        this.recyclerView.setAdapter(monthsPagerAdapter);
        int integer = contextThemeWrapper.getResources().getInteger(a.i.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(a.h.mtrl_calendar_year_selector_frame);
        this.yearSelector = recyclerView2;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
            this.yearSelector.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.yearSelector.setAdapter(new d0(this));
            this.yearSelector.addItemDecoration(createItemDecoration());
        }
        if (inflate.findViewById(a.h.month_navigation_fragment_toggle) != null) {
            addActionsToMonthNavigation(inflate, monthsPagerAdapter);
        }
        if (!MaterialDatePicker.isFullscreen(contextThemeWrapper)) {
            new z().attachToRecyclerView(this.recyclerView);
        }
        this.recyclerView.scrollToPosition(monthsPagerAdapter.getPosition(this.current));
        setUpForAccessibility();
        return inflate;
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(THEME_RES_ID_KEY, this.themeResId);
        bundle.putParcelable(GRID_SELECTOR_KEY, this.dateSelector);
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, this.calendarConstraints);
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, this.dayViewDecorator);
        bundle.putParcelable(CURRENT_MONTH_KEY, this.current);
    }

    /* access modifiers changed from: package-private */
    public void setCurrentMonth(Month month) {
        RecyclerView recyclerView2;
        int i10;
        MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) this.recyclerView.getAdapter();
        int position = monthsPagerAdapter.getPosition(month);
        int position2 = position - monthsPagerAdapter.getPosition(this.current);
        boolean z10 = true;
        boolean z11 = Math.abs(position2) > 3;
        if (position2 <= 0) {
            z10 = false;
        }
        this.current = month;
        if (!z11 || !z10) {
            if (z11) {
                recyclerView2 = this.recyclerView;
                i10 = position + 3;
            }
            postSmoothRecyclerViewScroll(position);
        }
        recyclerView2 = this.recyclerView;
        i10 = position - 3;
        recyclerView2.scrollToPosition(i10);
        postSmoothRecyclerViewScroll(position);
    }

    /* access modifiers changed from: package-private */
    public void setSelector(CalendarSelector calendarSelector2) {
        this.calendarSelector = calendarSelector2;
        if (calendarSelector2 == CalendarSelector.YEAR) {
            this.yearSelector.getLayoutManager().scrollToPosition(((d0) this.yearSelector.getAdapter()).g(this.current.f23684c));
            this.yearFrame.setVisibility(0);
            this.dayFrame.setVisibility(8);
            this.monthPrev.setVisibility(8);
            this.monthNext.setVisibility(8);
        } else if (calendarSelector2 == CalendarSelector.DAY) {
            this.yearFrame.setVisibility(8);
            this.dayFrame.setVisibility(0);
            this.monthPrev.setVisibility(0);
            this.monthNext.setVisibility(0);
            setCurrentMonth(this.current);
        }
    }

    /* access modifiers changed from: package-private */
    public void toggleVisibleSelector() {
        CalendarSelector calendarSelector2 = this.calendarSelector;
        CalendarSelector calendarSelector3 = CalendarSelector.YEAR;
        if (calendarSelector2 == calendarSelector3) {
            setSelector(CalendarSelector.DAY);
        } else if (calendarSelector2 == CalendarSelector.DAY) {
            setSelector(calendarSelector3);
        }
    }
}
