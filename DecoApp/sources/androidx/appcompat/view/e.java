package androidx.appcompat.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.g0;
import androidx.core.view.p0;
import d.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import skin.support.b;
import skin.support.content.res.k;
import skin.support.widget.d;

@SuppressLint({"RestrictedApi"})
public class e extends h {

    /* renamed from: l  reason: collision with root package name */
    static final String f601l = "SupportMenuInflater";

    /* renamed from: m  reason: collision with root package name */
    private static final String f602m = "menu";

    /* renamed from: n  reason: collision with root package name */
    private static final String f603n = "group";

    /* renamed from: o  reason: collision with root package name */
    private static final String f604o = "item";

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f605c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f606a;

        /* renamed from: b  reason: collision with root package name */
        private Method f607b;

        public a(Object obj, String str) {
            this.f606a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f607b = cls.getMethod(str, f605c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f607b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f607b.invoke(this.f606a, new Object[]{menuItem})).booleanValue();
                }
                this.f607b.invoke(this.f606a, new Object[]{menuItem});
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private class b {
        private static final int G = 0;
        private static final int H = 0;
        private static final int I = 0;
        private static final int J = 0;
        private static final int K = 0;
        private static final boolean L = false;
        private static final boolean M = true;
        private static final boolean N = true;
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* renamed from: a  reason: collision with root package name */
        private Menu f608a;

        /* renamed from: b  reason: collision with root package name */
        private int f609b;

        /* renamed from: c  reason: collision with root package name */
        private int f610c;

        /* renamed from: d  reason: collision with root package name */
        private int f611d;

        /* renamed from: e  reason: collision with root package name */
        private int f612e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f613f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f614g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f615h;

        /* renamed from: i  reason: collision with root package name */
        private int f616i;

        /* renamed from: j  reason: collision with root package name */
        private int f617j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f618k;

        /* renamed from: l  reason: collision with root package name */
        private CharSequence f619l;

        /* renamed from: m  reason: collision with root package name */
        private int f620m;

        /* renamed from: n  reason: collision with root package name */
        private char f621n;

        /* renamed from: o  reason: collision with root package name */
        private int f622o;

        /* renamed from: p  reason: collision with root package name */
        private char f623p;

        /* renamed from: q  reason: collision with root package name */
        private int f624q;

        /* renamed from: r  reason: collision with root package name */
        private int f625r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f626s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f627t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f628u;

        /* renamed from: v  reason: collision with root package name */
        private int f629v;

        /* renamed from: w  reason: collision with root package name */
        private int f630w;

        /* renamed from: x  reason: collision with root package name */
        private String f631x;

        /* renamed from: y  reason: collision with root package name */
        private String f632y;

        /* renamed from: z  reason: collision with root package name */
        private String f633z;

        public b(Menu menu) {
            this.f608a = menu;
            i();
        }

        private char c(String str) {
            if (str == null) {
                return 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, e.this.f656c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w(e.f601l, "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void f(MenuItem menuItem) {
            if (menuItem instanceof i) {
                try {
                    Field declaredField = i.class.getDeclaredField("x");
                    declaredField.setAccessible(true);
                    declaredField.set(menuItem, Integer.valueOf(this.f620m));
                } catch (IllegalAccessException | NoSuchFieldException e10) {
                    e10.printStackTrace();
                }
            }
        }

        private void j(MenuItem menuItem) {
            Drawable a10;
            boolean z10 = false;
            menuItem.setChecked(this.f626s).setVisible(this.f627t).setEnabled(this.f628u).setCheckable(this.f625r >= 1).setTitleCondensed(this.f619l);
            if (d.b(this.f620m) == 0 || (a10 = k.a(e.this.f656c, this.f620m)) == null) {
                menuItem.setIcon(this.f620m);
            } else {
                menuItem.setIcon(a10);
                f(menuItem);
            }
            int i10 = this.f629v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f633z != null) {
                if (!e.this.f656c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(e.this.b(), this.f633z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f625r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).w(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).j(true);
                }
            }
            String str = this.f631x;
            if (str != null) {
                menuItem.setActionView((View) e(str, h.f652j, e.this.f654a));
                z10 = true;
            }
            int i11 = this.f630w;
            if (i11 > 0) {
                if (!z10) {
                    menuItem.setActionView(i11);
                } else {
                    Log.w(e.f601l, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                p0.l(menuItem, bVar);
            }
            p0.p(menuItem, this.B);
            p0.w(menuItem, this.C);
            p0.o(menuItem, this.f621n, this.f622o);
            p0.s(menuItem, this.f623p, this.f624q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                p0.r(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                p0.q(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f615h = true;
            j(this.f608a.add(this.f609b, this.f616i, this.f617j, this.f618k));
        }

        public SubMenu b() {
            this.f615h = true;
            SubMenu addSubMenu = this.f608a.addSubMenu(this.f609b, this.f616i, this.f617j, this.f618k);
            j(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f615h;
        }

        public void g(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = e.this.f656c.obtainStyledAttributes(attributeSet, b.n.MenuGroup);
            this.f609b = obtainStyledAttributes.getResourceId(b.n.MenuGroup_android_id, 0);
            this.f610c = obtainStyledAttributes.getInt(b.n.MenuGroup_android_menuCategory, 0);
            this.f611d = obtainStyledAttributes.getInt(b.n.MenuGroup_android_orderInCategory, 0);
            this.f612e = obtainStyledAttributes.getInt(b.n.MenuGroup_android_checkableBehavior, 0);
            this.f613f = obtainStyledAttributes.getBoolean(b.n.MenuGroup_android_visible, true);
            this.f614g = obtainStyledAttributes.getBoolean(b.n.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        @SuppressLint({"PrivateResource"})
        public void h(AttributeSet attributeSet) {
            e1 F2 = e1.F(e.this.f656c, attributeSet, b.n.MenuItem);
            this.f616i = F2.u(b.n.MenuItem_android_id, 0);
            this.f617j = (F2.o(b.n.MenuItem_android_menuCategory, this.f610c) & v.a.f16446c) | (F2.o(b.n.MenuItem_android_orderInCategory, this.f611d) & 65535);
            this.f618k = F2.x(b.n.MenuItem_android_title);
            this.f619l = F2.x(b.n.MenuItem_android_titleCondensed);
            this.f620m = F2.u(b.n.MenuItem_android_icon, 0);
            this.f621n = c(F2.w(b.n.MenuItem_android_alphabeticShortcut));
            this.f622o = F2.o(a.m.MenuItem_alphabeticModifiers, 4096);
            this.f623p = c(F2.w(b.n.MenuItem_android_numericShortcut));
            this.f624q = F2.o(a.m.MenuItem_numericModifiers, 4096);
            int i10 = b.n.MenuItem_android_checkable;
            this.f625r = F2.C(i10) ? F2.a(i10, false) : this.f612e;
            this.f626s = F2.a(b.n.MenuItem_android_checked, false);
            this.f627t = F2.a(b.n.MenuItem_android_visible, this.f613f);
            this.f628u = F2.a(b.n.MenuItem_android_enabled, this.f614g);
            this.f629v = F2.o(b.n.MenuItem_showAsAction, -1);
            this.f633z = F2.w(b.n.MenuItem_android_onClick);
            this.f630w = F2.u(b.n.MenuItem_actionLayout, 0);
            this.f631x = F2.w(b.n.MenuItem_actionViewClass);
            String w10 = F2.w(b.n.MenuItem_actionProviderClass);
            this.f632y = w10;
            boolean z10 = w10 != null;
            if (z10 && this.f630w == 0 && this.f631x == null) {
                this.A = (androidx.core.view.b) e(w10, h.f653k, e.this.f655b);
            } else {
                if (z10) {
                    Log.w(e.f601l, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = F2.x(a.m.MenuItem_contentDescription);
            this.C = F2.x(a.m.MenuItem_tooltipText);
            int i11 = b.n.MenuItem_iconTintMode;
            if (F2.C(i11)) {
                this.E = g0.e(F2.o(i11, -1), this.E);
            } else {
                this.E = null;
            }
            int i12 = b.n.MenuItem_iconTint;
            if (F2.C(i12)) {
                this.D = F2.d(i12);
            } else {
                this.D = null;
            }
            F2.I();
            this.f615h = false;
        }

        public void i() {
            this.f609b = 0;
            this.f610c = 0;
            this.f611d = 0;
            this.f612e = 0;
            this.f613f = true;
            this.f614g = true;
        }
    }

    public e(Context context) {
        super(context);
    }

    private void d(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        AttributeSet attributeSet2 = attributeSet;
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals(f602m)) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
                XmlPullParser xmlPullParser2 = xmlPullParser;
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlPullParser.getName();
                        if (z11 && name2.equals(str)) {
                            XmlPullParser xmlPullParser3 = xmlPullParser;
                            z11 = false;
                            str = null;
                            eventType = xmlPullParser.next();
                        } else if (name2.equals(f603n)) {
                            bVar.i();
                        } else if (name2.equals(f604o)) {
                            if (!bVar.d()) {
                                androidx.core.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.b()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals(f602m)) {
                            XmlPullParser xmlPullParser4 = xmlPullParser;
                            z10 = true;
                            eventType = xmlPullParser.next();
                        }
                    }
                } else if (!z11) {
                    String name3 = xmlPullParser.getName();
                    name3.hashCode();
                    char c10 = 65535;
                    switch (name3.hashCode()) {
                        case 3242771:
                            if (name3.equals(f604o)) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 3347807:
                            if (name3.equals(f602m)) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 98629247:
                            if (name3.equals(f603n)) {
                                c10 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            XmlPullParser xmlPullParser5 = xmlPullParser;
                            bVar.h(attributeSet2);
                            continue;
                        case 1:
                            d(xmlPullParser, attributeSet2, bVar.b());
                            continue;
                        case 2:
                            bVar.g(attributeSet2);
                            break;
                        default:
                            XmlPullParser xmlPullParser6 = xmlPullParser;
                            str = name3;
                            z11 = true;
                            continue;
                    }
                }
                XmlPullParser xmlPullParser7 = xmlPullParser;
                eventType = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public void inflate(int i10, Menu menu) {
        XmlResourceParser layout;
        if (!(menu instanceof v.a)) {
            super.inflate(i10, menu);
            return;
        }
        try {
            layout = this.f656c.getResources().getLayout(i10);
            d(layout, Xml.asAttributeSet(layout), menu);
            if (layout != null) {
                layout.close();
                return;
            }
            return;
        } catch (IOException | XmlPullParserException unused) {
            super.inflate(i10, menu);
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
