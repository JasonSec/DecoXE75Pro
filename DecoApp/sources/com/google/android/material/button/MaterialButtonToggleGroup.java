package com.google.android.material.button;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.i0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import v2.a;

public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k  reason: collision with root package name */
    private static final String f22999k = "MButtonToggleGroup";

    /* renamed from: l  reason: collision with root package name */
    private static final int f23000l = a.n.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f23001a;

    /* renamed from: b  reason: collision with root package name */
    private final e f23002b;

    /* renamed from: c  reason: collision with root package name */
    private final LinkedHashSet<d> f23003c;

    /* renamed from: d  reason: collision with root package name */
    private final Comparator<MaterialButton> f23004d;

    /* renamed from: e  reason: collision with root package name */
    private Integer[] f23005e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f23006f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f23007g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f23008h;
    @IdRes

    /* renamed from: i  reason: collision with root package name */
    private final int f23009i;

    /* renamed from: j  reason: collision with root package name */
    private Set<Integer> f23010j;

    class a implements Comparator<MaterialButton> {
        a() {
        }

        /* renamed from: a */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.c1(f0.d.h(0, 1, MaterialButtonToggleGroup.this.k(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private static class c {

        /* renamed from: e  reason: collision with root package name */
        private static final com.google.android.material.shape.d f23013e = new com.google.android.material.shape.a(0.0f);

        /* renamed from: a  reason: collision with root package name */
        com.google.android.material.shape.d f23014a;

        /* renamed from: b  reason: collision with root package name */
        com.google.android.material.shape.d f23015b;

        /* renamed from: c  reason: collision with root package name */
        com.google.android.material.shape.d f23016c;

        /* renamed from: d  reason: collision with root package name */
        com.google.android.material.shape.d f23017d;

        c(com.google.android.material.shape.d dVar, com.google.android.material.shape.d dVar2, com.google.android.material.shape.d dVar3, com.google.android.material.shape.d dVar4) {
            this.f23014a = dVar;
            this.f23015b = dVar3;
            this.f23016c = dVar4;
            this.f23017d = dVar2;
        }

        public static c a(c cVar) {
            com.google.android.material.shape.d dVar = f23013e;
            return new c(dVar, cVar.f23017d, dVar, cVar.f23016c);
        }

        public static c b(c cVar, View view) {
            return j0.q(view) ? c(cVar) : d(cVar);
        }

        public static c c(c cVar) {
            com.google.android.material.shape.d dVar = cVar.f23014a;
            com.google.android.material.shape.d dVar2 = cVar.f23017d;
            com.google.android.material.shape.d dVar3 = f23013e;
            return new c(dVar, dVar2, dVar3, dVar3);
        }

        public static c d(c cVar) {
            com.google.android.material.shape.d dVar = f23013e;
            return new c(dVar, dVar, cVar.f23015b, cVar.f23016c);
        }

        public static c e(c cVar, View view) {
            return j0.q(view) ? d(cVar) : c(cVar);
        }

        public static c f(c cVar) {
            com.google.android.material.shape.d dVar = cVar.f23014a;
            com.google.android.material.shape.d dVar2 = f23013e;
            return new c(dVar, dVar2, cVar.f23015b, dVar2);
        }
    }

    public interface d {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, @IdRes int i10, boolean z10);
    }

    private class e implements MaterialButton.b {
        private e() {
        }

        /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }

        public void a(@NonNull MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialButtonToggleGroupStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialButtonToggleGroup(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = f23000l
            android.content.Context r7 = d3.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f23001a = r7
            com.google.android.material.button.MaterialButtonToggleGroup$e r7 = new com.google.android.material.button.MaterialButtonToggleGroup$e
            r0 = 0
            r7.<init>(r6, r0)
            r6.f23002b = r7
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            r6.f23003c = r7
            com.google.android.material.button.MaterialButtonToggleGroup$a r7 = new com.google.android.material.button.MaterialButtonToggleGroup$a
            r7.<init>()
            r6.f23004d = r7
            r7 = 0
            r6.f23006f = r7
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r6.f23010j = r0
            android.content.Context r0 = r6.getContext()
            int[] r2 = v2.a.o.MaterialButtonToggleGroup
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r9 = v2.a.o.MaterialButtonToggleGroup_singleSelection
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setSingleSelection((boolean) r9)
            int r9 = v2.a.o.MaterialButtonToggleGroup_checkedButton
            r0 = -1
            int r9 = r8.getResourceId(r9, r0)
            r6.f23009i = r9
            int r9 = v2.a.o.MaterialButtonToggleGroup_selectionRequired
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f23008h = r7
            r7 = 1
            r6.setChildrenDrawingOrderEnabled(r7)
            int r9 = v2.a.o.MaterialButtonToggleGroup_android_enabled
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setEnabled(r9)
            r8.recycle()
            androidx.core.view.ViewCompat.R1(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonToggleGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
                MaterialButton j10 = j(i10);
                int min = Math.min(j10.getStrokeWidth(), j(i10 - 1).getStrokeWidth());
                LinearLayout.LayoutParams d10 = d(j10);
                if (getOrientation() == 0) {
                    i0.g(d10, 0);
                    i0.h(d10, -min);
                    d10.topMargin = 0;
                } else {
                    d10.bottomMargin = 0;
                    d10.topMargin = -min;
                    i0.h(d10, 0);
                }
                j10.setLayoutParams(d10);
            }
            r(firstVisibleChildIndex);
        }
    }

    @NonNull
    private LinearLayout.LayoutParams d(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void f(@IdRes int i10, boolean z10) {
        if (i10 == -1) {
            Log.e(f22999k, "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f23010j);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f23007g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else if (!z10 && hashSet.contains(Integer.valueOf(i10))) {
            if (!this.f23008h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        } else {
            return;
        }
        v(hashSet);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && m(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void i(@IdRes int i10, boolean z10) {
        Iterator<d> it2 = this.f23003c.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, i10, z10);
        }
    }

    private MaterialButton j(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* access modifiers changed from: private */
    public int k(@Nullable View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && m(i11)) {
                i10++;
            }
        }
        return -1;
    }

    @Nullable
    private c l(int i10, int i11, int i12) {
        c cVar = this.f23001a.get(i10);
        if (i11 == i12) {
            return cVar;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? c.e(cVar, this) : c.f(cVar);
        }
        if (i10 == i12) {
            return z10 ? c.b(cVar, this) : c.a(cVar);
        }
        return null;
    }

    private boolean m(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    private void r(int i10) {
        if (getChildCount() != 0 && i10 != -1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) j(i10).getLayoutParams();
            if (getOrientation() == 1) {
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
                return;
            }
            i0.g(layoutParams, 0);
            i0.h(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void s(@IdRes int i10, boolean z10) {
        View findViewById = findViewById(i10);
        if (findViewById instanceof MaterialButton) {
            this.f23006f = true;
            ((MaterialButton) findViewById).setChecked(z10);
            this.f23006f = false;
        }
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.D());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f23002b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private static void u(n.b bVar, @Nullable c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.L(cVar.f23014a).y(cVar.f23017d).Q(cVar.f23015b).D(cVar.f23016c);
        }
    }

    private void v(Set<Integer> set) {
        Set<Integer> set2 = this.f23010j;
        this.f23010j = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = j(i10).getId();
            s(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                i(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    private void w() {
        TreeMap treeMap = new TreeMap(this.f23004d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(j(i10), Integer.valueOf(i10));
        }
        this.f23005e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void y() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            j(i10).setA11yClassName((this.f23007g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f22999k, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        f(materialButton.getId(), materialButton.isChecked());
        n shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f23001a.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        ViewCompat.B1(materialButton, new b());
    }

    public void b(@NonNull d dVar) {
        this.f23003c.add(dVar);
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(@NonNull Canvas canvas) {
        w();
        super.dispatchDraw(canvas);
    }

    public void e(@IdRes int i10) {
        f(i10, true);
    }

    public void g() {
        v(new HashSet());
    }

    @IdRes
    public int getCheckedButtonId() {
        if (!this.f23007g || this.f23010j.isEmpty()) {
            return -1;
        }
        return this.f23010j.iterator().next().intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = j(i10).getId();
            if (this.f23010j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f23005e;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w(f22999k, "Child order wasn't updated");
        return i11;
    }

    public void h() {
        this.f23003c.clear();
    }

    public boolean n() {
        return this.f23008h;
    }

    public boolean o() {
        return this.f23007g;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f23009i;
        if (i10 != -1) {
            v(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        f0.c2(accessibilityNodeInfo).b1(f0.c.f(1, getVisibleButtonCount(), false, o() ? 1 : 2));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        x();
        c();
        super.onMeasure(i10, i11);
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal((MaterialButton.b) null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f23001a.remove(indexOfChild);
        }
        x();
        c();
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull MaterialButton materialButton, boolean z10) {
        if (!this.f23006f) {
            f(materialButton.getId(), z10);
        }
    }

    public void q(@NonNull d dVar) {
        this.f23003c.remove(dVar);
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            j(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f23008h = z10;
    }

    public void setSingleSelection(@BoolRes int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    public void setSingleSelection(boolean z10) {
        if (this.f23007g != z10) {
            this.f23007g = z10;
            g();
        }
        y();
    }

    public void t(@IdRes int i10) {
        f(i10, false);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void x() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton j10 = j(i10);
            if (j10.getVisibility() != 8) {
                n.b v10 = j10.getShapeAppearanceModel().v();
                u(v10, l(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                j10.setShapeAppearanceModel(v10.m());
            }
        }
    }
}
