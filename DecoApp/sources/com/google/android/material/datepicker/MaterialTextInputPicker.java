package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import java.util.Iterator;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialTextInputPicker<S> extends l<S> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f23675d = "THEME_RES_ID_KEY";

    /* renamed from: e  reason: collision with root package name */
    private static final String f23676e = "DATE_SELECTOR_KEY";

    /* renamed from: f  reason: collision with root package name */
    private static final String f23677f = "CALENDAR_CONSTRAINTS_KEY";
    @StyleRes

    /* renamed from: a  reason: collision with root package name */
    private int f23678a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private DateSelector<S> f23679b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private CalendarConstraints f23680c;

    class a extends k<S> {
        a() {
        }

        public void a() {
            Iterator<k<S>> it2 = MaterialTextInputPicker.this.onSelectionChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }

        public void b(S s10) {
            Iterator<k<S>> it2 = MaterialTextInputPicker.this.onSelectionChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().b(s10);
            }
        }
    }

    @NonNull
    static <T> MaterialTextInputPicker<T> o0(DateSelector<T> dateSelector, @StyleRes int i10, @NonNull CalendarConstraints calendarConstraints) {
        MaterialTextInputPicker<T> materialTextInputPicker = new MaterialTextInputPicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt(f23675d, i10);
        bundle.putParcelable(f23676e, dateSelector);
        bundle.putParcelable(f23677f, calendarConstraints);
        materialTextInputPicker.setArguments(bundle);
        return materialTextInputPicker;
    }

    @NonNull
    public DateSelector<S> getDateSelector() {
        DateSelector<S> dateSelector = this.f23679b;
        if (dateSelector != null) {
            return dateSelector;
        }
        throw new IllegalStateException("dateSelector should not be null. Use MaterialTextInputPicker#newInstance() to create this fragment with a DateSelector, and call this method after the fragment has been created.");
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f23678a = bundle.getInt(f23675d);
        this.f23679b = (DateSelector) bundle.getParcelable(f23676e);
        this.f23680c = (CalendarConstraints) bundle.getParcelable(f23677f);
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return this.f23679b.N2(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f23678a)), viewGroup, bundle, this.f23680c, new a());
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(f23675d, this.f23678a);
        bundle.putParcelable(f23676e, this.f23679b);
        bundle.putParcelable(f23677f, this.f23680c);
    }
}
