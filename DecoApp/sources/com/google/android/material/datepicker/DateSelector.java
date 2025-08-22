package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.util.n;
import com.google.android.material.internal.j0;
import java.text.SimpleDateFormat;
import java.util.Collection;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface DateSelector<S> extends Parcelable {
    static void K2(@NonNull EditText... editTextArr) {
        if (editTextArr.length != 0) {
            e eVar = new e(editTextArr);
            for (EditText onFocusChangeListener : editTextArr) {
                onFocusChangeListener.setOnFocusChangeListener(eVar);
            }
            j0.v(editTextArr[0]);
        }
    }

    /* access modifiers changed from: private */
    static /* synthetic */ void L0(EditText[] editTextArr, View view, boolean z10) {
        int length = editTextArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (!editTextArr[i10].hasFocus()) {
                i10++;
            } else {
                return;
            }
        }
        j0.o(view);
    }

    @StringRes
    int B();

    @NonNull
    String F(@NonNull Context context);

    @Nullable
    S F3();

    @NonNull
    Collection<n<Long, Long>> H1();

    @StyleRes
    int M(Context context);

    @NonNull
    View N2(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, @NonNull CalendarConstraints calendarConstraints, @NonNull k<S> kVar);

    void R3(long j10);

    void W1(@NonNull S s10);

    @NonNull
    String a1(Context context);

    void f3(@Nullable SimpleDateFormat simpleDateFormat);

    @Nullable
    String g();

    boolean m3();

    @NonNull
    Collection<Long> z3();
}
