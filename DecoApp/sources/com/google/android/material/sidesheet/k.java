package com.google.android.material.sidesheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import v2.a;

public class k extends e<j> {

    /* renamed from: o  reason: collision with root package name */
    private static final int f24873o = a.c.sideSheetDialogTheme;

    /* renamed from: p  reason: collision with root package name */
    private static final int f24874p = a.n.Theme_Material3_Light_SideSheetDialog;

    class a extends j {
        a() {
        }

        public void a(@NonNull View view, int i10) {
            if (i10 == 5) {
                k.this.cancel();
            }
        }

        public void b(@NonNull View view, float f10) {
        }
    }

    public k(@NonNull Context context) {
        this(context, 0);
    }

    public k(@NonNull Context context, @StyleRes int i10) {
        super(context, i10, f24873o, f24874p);
    }

    @NonNull
    /* renamed from: B */
    public SideSheetBehavior<? extends View> o() {
        Sheet o10 = super.o();
        if (o10 instanceof SideSheetBehavior) {
            return (SideSheetBehavior) o10;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    /* access modifiers changed from: package-private */
    public void m(Sheet<j> sheet) {
        sheet.a(new a());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Sheet<j> p(@NonNull FrameLayout frameLayout) {
        return SideSheetBehavior.c0(frameLayout);
    }

    /* access modifiers changed from: package-private */
    @IdRes
    public int r() {
        return a.h.m3_side_sheet;
    }

    /* access modifiers changed from: package-private */
    @LayoutRes
    public int s() {
        return a.k.m3_side_sheet_dialog;
    }

    public /* bridge */ /* synthetic */ void setCancelable(boolean z10) {
        super.setCancelable(z10);
    }

    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
    }

    public /* bridge */ /* synthetic */ void setContentView(@LayoutRes int i10) {
        super.setContentView(i10);
    }

    public /* bridge */ /* synthetic */ void setContentView(@Nullable View view) {
        super.setContentView(view);
    }

    public /* bridge */ /* synthetic */ void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    /* access modifiers changed from: package-private */
    public int u() {
        return 3;
    }

    public /* bridge */ /* synthetic */ boolean w() {
        return super.w();
    }

    public /* bridge */ /* synthetic */ void y(boolean z10) {
        super.y(z10);
    }
}
