package com.tplink.apps.design.view.flow.template;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.tplink.apps.design.view.flow.template.c;

public abstract class b<T extends c> {

    /* renamed from: a  reason: collision with root package name */
    protected View f29651a;

    public b(View view) {
        b(view);
    }

    /* access modifiers changed from: protected */
    public View a(View view, int i10) {
        ViewGroup viewGroup;
        if (i10 == 0 || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return view;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int id2 = view.getId();
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        int indexOfChild = viewGroup.indexOfChild(view);
        if (indexOfChild == -1) {
            return view;
        }
        viewGroup.removeView(view);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false);
        inflate.setLayoutParams(layoutParams);
        inflate.setId(id2);
        inflate.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        viewGroup.addView(inflate, indexOfChild);
        return inflate;
    }

    /* access modifiers changed from: protected */
    public void b(View view) {
        this.f29651a = view;
    }

    public abstract void c(@NonNull T t10);
}
