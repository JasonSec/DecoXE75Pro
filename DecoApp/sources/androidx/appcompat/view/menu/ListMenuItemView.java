package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.e1;
import androidx.core.view.ViewCompat;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: r  reason: collision with root package name */
    private static final String f750r = "ListMenuItemView";

    /* renamed from: a  reason: collision with root package name */
    private i f751a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f752b;

    /* renamed from: c  reason: collision with root package name */
    private RadioButton f753c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f754d;

    /* renamed from: e  reason: collision with root package name */
    private CheckBox f755e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f756f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f757g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f758h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f759i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f760j;

    /* renamed from: k  reason: collision with root package name */
    private int f761k;

    /* renamed from: l  reason: collision with root package name */
    private Context f762l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f763m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f764n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f765o;

    /* renamed from: p  reason: collision with root package name */
    private LayoutInflater f766p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f767q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        e1 G = e1.G(getContext(), attributeSet, a.m.MenuView, i10, 0);
        this.f760j = G.h(a.m.MenuView_android_itemBackground);
        this.f761k = G.u(a.m.MenuView_android_itemTextAppearance, -1);
        this.f763m = G.a(a.m.MenuView_preserveIconSpacing, false);
        this.f762l = context;
        this.f764n = G.h(a.m.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, new int[]{16843049}, a.b.dropDownListViewStyle, 0);
        this.f765o = obtainStyledAttributes.hasValue(0);
        G.I();
        obtainStyledAttributes.recycle();
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f759i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(a.j.abc_list_menu_item_checkbox, this, false);
        this.f755e = checkBox;
        a(checkBox);
    }

    private void e() {
        ImageView imageView = (ImageView) getInflater().inflate(a.j.abc_list_menu_item_icon, this, false);
        this.f752b = imageView;
        b(imageView, 0);
    }

    private LayoutInflater getInflater() {
        if (this.f766p == null) {
            this.f766p = LayoutInflater.from(getContext());
        }
        return this.f766p;
    }

    private void h() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(a.j.abc_list_menu_item_radio, this, false);
        this.f753c = radioButton;
        a(radioButton);
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f757g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f758h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f758h.getLayoutParams();
            rect.top += this.f758h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    public void d(i iVar, int i10) {
        this.f751a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.l(this));
        setCheckable(iVar.isCheckable());
        setShortcut(iVar.D(), iVar.j());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return this.f767q;
    }

    public i getItemData() {
        return this.f751a;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.I1(this, this.f760j);
        TextView textView = (TextView) findViewById(a.g.title);
        this.f754d = textView;
        int i10 = this.f761k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f762l, i10);
        }
        this.f756f = (TextView) findViewById(a.g.shortcut);
        ImageView imageView = (ImageView) findViewById(a.g.submenuarrow);
        this.f757g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f764n);
        }
        this.f758h = (ImageView) findViewById(a.g.group_divider);
        this.f759i = (LinearLayout) findViewById(a.g.content);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f752b != null && this.f763m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f752b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        View view;
        CompoundButton compoundButton;
        if (z10 || this.f753c != null || this.f755e != null) {
            if (this.f751a.p()) {
                if (this.f753c == null) {
                    h();
                }
                compoundButton = this.f753c;
                view = this.f755e;
            } else {
                if (this.f755e == null) {
                    c();
                }
                compoundButton = this.f755e;
                view = this.f753c;
            }
            if (z10) {
                compoundButton.setChecked(this.f751a.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f755e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f753c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f751a.p()) {
            if (this.f753c == null) {
                h();
            }
            compoundButton = this.f753c;
        } else {
            if (this.f755e == null) {
                c();
            }
            compoundButton = this.f755e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f767q = z10;
        this.f763m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f758h;
        if (imageView != null) {
            imageView.setVisibility((this.f765o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f751a.C() || this.f767q;
        if (z10 || this.f763m) {
            ImageView imageView = this.f752b;
            if (imageView != null || drawable != null || this.f763m) {
                if (imageView == null) {
                    e();
                }
                if (drawable != null || this.f763m) {
                    ImageView imageView2 = this.f752b;
                    if (!z10) {
                        drawable = null;
                    }
                    imageView2.setImageDrawable(drawable);
                    if (this.f752b.getVisibility() != 0) {
                        this.f752b.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.f752b.setVisibility(8);
            }
        }
    }

    public void setShortcut(boolean z10, char c10) {
        int i10 = (!z10 || !this.f751a.D()) ? 8 : 0;
        if (i10 == 0) {
            this.f756f.setText(this.f751a.k());
        }
        if (this.f756f.getVisibility() != i10) {
            this.f756f.setVisibility(i10);
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView;
        int i10;
        if (charSequence != null) {
            this.f754d.setText(charSequence);
            if (this.f754d.getVisibility() != 0) {
                textView = this.f754d;
                i10 = 0;
            } else {
                return;
            }
        } else {
            i10 = 8;
            if (this.f754d.getVisibility() != 8) {
                textView = this.f754d;
            } else {
                return;
            }
        }
        textView.setVisibility(i10);
    }
}
