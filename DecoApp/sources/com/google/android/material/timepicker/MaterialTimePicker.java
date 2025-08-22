package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.timepicker.TimePickerView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.LinkedHashSet;
import java.util.Set;
import v2.a;

public final class MaterialTimePicker extends DialogFragment implements TimePickerView.d {
    static final String A = "TIME_PICKER_TITLE_RES";
    static final String B = "TIME_PICKER_TITLE_TEXT";
    static final String C = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
    static final String D = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
    static final String E = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
    static final String F = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
    static final String G = "TIME_PICKER_OVERRIDE_THEME_RES_ID";

    /* renamed from: w  reason: collision with root package name */
    public static final int f25339w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final int f25340x = 1;

    /* renamed from: y  reason: collision with root package name */
    static final String f25341y = "TIME_PICKER_TIME_MODEL";

    /* renamed from: z  reason: collision with root package name */
    static final String f25342z = "TIME_PICKER_INPUT_MODE";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Set<View.OnClickListener> f25343a = new LinkedHashSet();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Set<View.OnClickListener> f25344b = new LinkedHashSet();

    /* renamed from: c  reason: collision with root package name */
    private final Set<DialogInterface.OnCancelListener> f25345c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    private final Set<DialogInterface.OnDismissListener> f25346d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    private TimePickerView f25347e;

    /* renamed from: f  reason: collision with root package name */
    private ViewStub f25348f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private f f25349g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private j f25350h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private g f25351i;
    @DrawableRes

    /* renamed from: j  reason: collision with root package name */
    private int f25352j;
    @DrawableRes

    /* renamed from: k  reason: collision with root package name */
    private int f25353k;
    @StringRes

    /* renamed from: l  reason: collision with root package name */
    private int f25354l = 0;

    /* renamed from: m  reason: collision with root package name */
    private CharSequence f25355m;
    @StringRes

    /* renamed from: n  reason: collision with root package name */
    private int f25356n = 0;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f25357o;
    @StringRes

    /* renamed from: p  reason: collision with root package name */
    private int f25358p = 0;

    /* renamed from: q  reason: collision with root package name */
    private CharSequence f25359q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public MaterialButton f25360r;

    /* renamed from: s  reason: collision with root package name */
    private Button f25361s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public int f25362t = 0;

    /* renamed from: u  reason: collision with root package name */
    private TimeModel f25363u;

    /* renamed from: v  reason: collision with root package name */
    private int f25364v = 0;

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f25366b;

        a() {
        }

        public void onClick(View view) {
            if (this.f25366b == null) {
                this.f25366b = new sb.c();
            }
            if (!this.f25366b.b(sb.d.b("com/google/android/material/timepicker/MaterialTimePicker$1", "onClick", new Object[]{view}))) {
                for (View.OnClickListener onClick : MaterialTimePicker.this.f25343a) {
                    onClick.onClick(view);
                }
                MaterialTimePicker.this.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f25368b;

        b() {
        }

        public void onClick(View view) {
            if (this.f25368b == null) {
                this.f25368b = new sb.c();
            }
            if (!this.f25368b.b(sb.d.b("com/google/android/material/timepicker/MaterialTimePicker$2", "onClick", new Object[]{view}))) {
                for (View.OnClickListener onClick : MaterialTimePicker.this.f25344b) {
                    onClick.onClick(view);
                }
                MaterialTimePicker.this.dismiss();
            }
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f25370b;

        c() {
        }

        public void onClick(View view) {
            if (this.f25370b == null) {
                this.f25370b = new sb.c();
            }
            int i10 = 1;
            if (!this.f25370b.b(sb.d.b("com/google/android/material/timepicker/MaterialTimePicker$3", "onClick", new Object[]{view}))) {
                MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
                if (materialTimePicker.f25362t != 0) {
                    i10 = 0;
                }
                int unused = materialTimePicker.f25362t = i10;
                MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
                materialTimePicker2.M0(materialTimePicker2.f25360r);
            }
        }
    }

    public static final class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public TimeModel f25371a = new TimeModel();
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public Integer f25372b;
        /* access modifiers changed from: private */
        @StringRes

        /* renamed from: c  reason: collision with root package name */
        public int f25373c = 0;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public CharSequence f25374d;
        /* access modifiers changed from: private */
        @StringRes

        /* renamed from: e  reason: collision with root package name */
        public int f25375e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public CharSequence f25376f;
        /* access modifiers changed from: private */
        @StringRes

        /* renamed from: g  reason: collision with root package name */
        public int f25377g = 0;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public CharSequence f25378h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f25379i = 0;

        @NonNull
        public MaterialTimePicker j() {
            return MaterialTimePicker.F0(this);
        }

        @NonNull
        @CanIgnoreReturnValue
        public d k(@IntRange(from = 0, to = 23) int i10) {
            this.f25371a.o(i10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d l(int i10) {
            this.f25372b = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d m(@IntRange(from = 0, to = 59) int i10) {
            this.f25371a.p(i10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d n(@StringRes int i10) {
            this.f25377g = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d o(@Nullable CharSequence charSequence) {
            this.f25378h = charSequence;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d p(@StringRes int i10) {
            this.f25375e = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d q(@Nullable CharSequence charSequence) {
            this.f25376f = charSequence;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d r(@StyleRes int i10) {
            this.f25379i = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d s(int i10) {
            TimeModel timeModel = this.f25371a;
            int i11 = timeModel.f25387d;
            int i12 = timeModel.f25388e;
            TimeModel timeModel2 = new TimeModel(i10);
            this.f25371a = timeModel2;
            timeModel2.p(i12);
            this.f25371a.o(i11);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d t(@StringRes int i10) {
            this.f25373c = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public d u(@Nullable CharSequence charSequence) {
            this.f25374d = charSequence;
            return this;
        }
    }

    private int B0() {
        int i10 = this.f25364v;
        if (i10 != 0) {
            return i10;
        }
        TypedValue a10 = com.google.android.material.resources.b.a(requireContext(), a.c.materialTimePickerTheme);
        if (a10 == null) {
            return 0;
        }
        return a10.data;
    }

    private g D0(int i10, @NonNull TimePickerView timePickerView, @NonNull ViewStub viewStub) {
        if (i10 == 0) {
            f fVar = this.f25349g;
            if (fVar == null) {
                fVar = new f(timePickerView, this.f25363u);
            }
            this.f25349g = fVar;
            return fVar;
        }
        if (this.f25350h == null) {
            this.f25350h = new j((LinearLayout) viewStub.inflate(), this.f25363u);
        }
        this.f25350h.h();
        return this.f25350h;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0() {
        g gVar = this.f25351i;
        if (gVar instanceof j) {
            ((j) gVar).k();
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public static MaterialTimePicker F0(@NonNull d dVar) {
        MaterialTimePicker materialTimePicker = new MaterialTimePicker();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f25341y, dVar.f25371a);
        if (dVar.f25372b != null) {
            bundle.putInt(f25342z, dVar.f25372b.intValue());
        }
        bundle.putInt(A, dVar.f25373c);
        if (dVar.f25374d != null) {
            bundle.putCharSequence(B, dVar.f25374d);
        }
        bundle.putInt(C, dVar.f25375e);
        if (dVar.f25376f != null) {
            bundle.putCharSequence(D, dVar.f25376f);
        }
        bundle.putInt(E, dVar.f25377g);
        if (dVar.f25378h != null) {
            bundle.putCharSequence(F, dVar.f25378h);
        }
        bundle.putInt(G, dVar.f25379i);
        materialTimePicker.setArguments(bundle);
        return materialTimePicker;
    }

    private void H0(@Nullable Bundle bundle) {
        if (bundle != null) {
            TimeModel timeModel = (TimeModel) bundle.getParcelable(f25341y);
            this.f25363u = timeModel;
            if (timeModel == null) {
                this.f25363u = new TimeModel();
            }
            int i10 = 1;
            if (this.f25363u.f25386c != 1) {
                i10 = 0;
            }
            this.f25362t = bundle.getInt(f25342z, i10);
            this.f25354l = bundle.getInt(A, 0);
            this.f25355m = bundle.getCharSequence(B);
            this.f25356n = bundle.getInt(C, 0);
            this.f25357o = bundle.getCharSequence(D);
            this.f25358p = bundle.getInt(E, 0);
            this.f25359q = bundle.getCharSequence(F);
            this.f25364v = bundle.getInt(G, 0);
        }
    }

    private void L0() {
        Button button = this.f25361s;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public void M0(MaterialButton materialButton) {
        if (materialButton != null && this.f25347e != null && this.f25348f != null) {
            g gVar = this.f25351i;
            if (gVar != null) {
                gVar.g();
            }
            g D0 = D0(this.f25362t, this.f25347e, this.f25348f);
            this.f25351i = D0;
            D0.a();
            this.f25351i.invalidate();
            Pair<Integer, Integer> x02 = x0(this.f25362t);
            materialButton.setIconResource(((Integer) x02.first).intValue());
            materialButton.setContentDescription(getResources().getString(((Integer) x02.second).intValue()));
            materialButton.sendAccessibilityEvent(4);
        }
    }

    private Pair<Integer, Integer> x0(int i10) {
        if (i10 == 0) {
            return new Pair<>(Integer.valueOf(this.f25352j), Integer.valueOf(a.m.material_timepicker_text_input_mode_description));
        }
        if (i10 == 1) {
            return new Pair<>(Integer.valueOf(this.f25353k), Integer.valueOf(a.m.material_timepicker_clock_mode_description));
        }
        throw new IllegalArgumentException("no icon for mode: " + i10);
    }

    @IntRange(from = 0, to = 59)
    public int A0() {
        return this.f25363u.f25388e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public f C0() {
        return this.f25349g;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void E() {
        this.f25362t = 1;
        M0(this.f25360r);
        this.f25350h.k();
    }

    public boolean G0(@NonNull View.OnClickListener onClickListener) {
        return this.f25343a.remove(onClickListener);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void I0(@Nullable g gVar) {
        this.f25351i = gVar;
    }

    public void J0(@IntRange(from = 0, to = 23) int i10) {
        this.f25363u.n(i10);
        g gVar = this.f25351i;
        if (gVar != null) {
            gVar.invalidate();
        }
    }

    public void K0(@IntRange(from = 0, to = 59) int i10) {
        this.f25363u.p(i10);
        g gVar = this.f25351i;
        if (gVar != null) {
            gVar.invalidate();
        }
    }

    public boolean addOnCancelListener(@NonNull DialogInterface.OnCancelListener onCancelListener) {
        return this.f25345c.add(onCancelListener);
    }

    public boolean addOnDismissListener(@NonNull DialogInterface.OnDismissListener onDismissListener) {
        return this.f25346d.add(onDismissListener);
    }

    public boolean addOnNegativeButtonClickListener(@NonNull View.OnClickListener onClickListener) {
        return this.f25344b.add(onClickListener);
    }

    public void clearOnCancelListeners() {
        this.f25345c.clear();
    }

    public void clearOnDismissListeners() {
        this.f25346d.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.f25344b.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.f25343a.clear();
    }

    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        for (DialogInterface.OnCancelListener onCancel : this.f25345c) {
            onCancel.onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        H0(bundle);
    }

    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), B0());
        Context context = dialog.getContext();
        int g10 = com.google.android.material.resources.b.g(context, a.c.colorSurface, MaterialTimePicker.class.getCanonicalName());
        int i10 = a.c.materialTimePickerStyle;
        int i11 = a.n.Widget_MaterialComponents_TimePicker;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, (AttributeSet) null, i10, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, a.o.MaterialTimePicker, i10, i11);
        this.f25353k = obtainStyledAttributes.getResourceId(a.o.MaterialTimePicker_clockIcon, 0);
        this.f25352j = obtainStyledAttributes.getResourceId(a.o.MaterialTimePicker_keyboardIcon, 0);
        obtainStyledAttributes.recycle();
        materialShapeDrawable.Z(context);
        materialShapeDrawable.o0(ColorStateList.valueOf(g10));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(materialShapeDrawable);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        materialShapeDrawable.n0(ViewCompat.R(window.getDecorView()));
        return dialog;
    }

    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(a.k.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(a.h.material_timepicker_view);
        this.f25347e = timePickerView;
        timePickerView.R(this);
        this.f25348f = (ViewStub) viewGroup2.findViewById(a.h.material_textinput_timepicker);
        this.f25360r = (MaterialButton) viewGroup2.findViewById(a.h.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(a.h.header_title);
        int i10 = this.f25354l;
        if (i10 != 0) {
            textView.setText(i10);
        } else if (!TextUtils.isEmpty(this.f25355m)) {
            textView.setText(this.f25355m);
        }
        M0(this.f25360r);
        Button button = (Button) viewGroup2.findViewById(a.h.material_timepicker_ok_button);
        button.setOnClickListener(new a());
        int i11 = this.f25356n;
        if (i11 != 0) {
            button.setText(i11);
        } else if (!TextUtils.isEmpty(this.f25357o)) {
            button.setText(this.f25357o);
        }
        Button button2 = (Button) viewGroup2.findViewById(a.h.material_timepicker_cancel_button);
        this.f25361s = button2;
        button2.setOnClickListener(new b());
        int i12 = this.f25358p;
        if (i12 != 0) {
            this.f25361s.setText(i12);
        } else if (!TextUtils.isEmpty(this.f25359q)) {
            this.f25361s.setText(this.f25359q);
        }
        L0();
        this.f25360r.setOnClickListener(new c());
        return viewGroup2;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f25351i = null;
        this.f25349g = null;
        this.f25350h = null;
        TimePickerView timePickerView = this.f25347e;
        if (timePickerView != null) {
            timePickerView.R((TimePickerView.d) null);
            this.f25347e = null;
        }
    }

    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        for (DialogInterface.OnDismissListener onDismiss : this.f25346d) {
            onDismiss.onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(f25341y, this.f25363u);
        bundle.putInt(f25342z, this.f25362t);
        bundle.putInt(A, this.f25354l);
        bundle.putCharSequence(B, this.f25355m);
        bundle.putInt(C, this.f25356n);
        bundle.putCharSequence(D, this.f25357o);
        bundle.putInt(E, this.f25358p);
        bundle.putCharSequence(F, this.f25359q);
        bundle.putInt(G, this.f25364v);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f25351i instanceof j) {
            view.postDelayed(new c(this), 100);
        }
    }

    public boolean removeOnCancelListener(@NonNull DialogInterface.OnCancelListener onCancelListener) {
        return this.f25345c.remove(onCancelListener);
    }

    public boolean removeOnDismissListener(@NonNull DialogInterface.OnDismissListener onDismissListener) {
        return this.f25346d.remove(onDismissListener);
    }

    public boolean removeOnNegativeButtonClickListener(@NonNull View.OnClickListener onClickListener) {
        return this.f25344b.remove(onClickListener);
    }

    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        L0();
    }

    public boolean w0(@NonNull View.OnClickListener onClickListener) {
        return this.f25343a.add(onClickListener);
    }

    @IntRange(from = 0, to = 23)
    public int y0() {
        return this.f25363u.f25387d % 24;
    }

    public int z0() {
        return this.f25362t;
    }
}
