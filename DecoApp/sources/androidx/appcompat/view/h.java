package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.g0;
import androidx.core.view.p0;
import d.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class h extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    static final String f647e = "SupportMenuInflater";

    /* renamed from: f  reason: collision with root package name */
    private static final String f648f = "menu";

    /* renamed from: g  reason: collision with root package name */
    private static final String f649g = "group";

    /* renamed from: h  reason: collision with root package name */
    private static final String f650h = "item";

    /* renamed from: i  reason: collision with root package name */
    static final int f651i = 0;

    /* renamed from: j  reason: collision with root package name */
    static final Class<?>[] f652j;

    /* renamed from: k  reason: collision with root package name */
    static final Class<?>[] f653k;

    /* renamed from: a  reason: collision with root package name */
    final Object[] f654a;

    /* renamed from: b  reason: collision with root package name */
    final Object[] f655b;

    /* renamed from: c  reason: collision with root package name */
    Context f656c;

    /* renamed from: d  reason: collision with root package name */
    private Object f657d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c  reason: collision with root package name */
        private static final Class<?>[] f658c = {MenuItem.class};

        /* renamed from: a  reason: collision with root package name */
        private Object f659a;

        /* renamed from: b  reason: collision with root package name */
        private Method f660b;

        public a(Object obj, String str) {
            this.f659a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f660b = cls.getMethod(str, f658c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f660b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f660b.invoke(this.f659a, new Object[]{menuItem})).booleanValue();
                }
                this.f660b.invoke(this.f659a, new Object[]{menuItem});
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
        private Menu f661a;

        /* renamed from: b  reason: collision with root package name */
        private int f662b;

        /* renamed from: c  reason: collision with root package name */
        private int f663c;

        /* renamed from: d  reason: collision with root package name */
        private int f664d;

        /* renamed from: e  reason: collision with root package name */
        private int f665e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f666f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f667g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f668h;

        /* renamed from: i  reason: collision with root package name */
        private int f669i;

        /* renamed from: j  reason: collision with root package name */
        private int f670j;

        /* renamed from: k  reason: collision with root package name */
        private CharSequence f671k;

        /* renamed from: l  reason: collision with root package name */
        private CharSequence f672l;

        /* renamed from: m  reason: collision with root package name */
        private int f673m;

        /* renamed from: n  reason: collision with root package name */
        private char f674n;

        /* renamed from: o  reason: collision with root package name */
        private int f675o;

        /* renamed from: p  reason: collision with root package name */
        private char f676p;

        /* renamed from: q  reason: collision with root package name */
        private int f677q;

        /* renamed from: r  reason: collision with root package name */
        private int f678r;

        /* renamed from: s  reason: collision with root package name */
        private boolean f679s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f680t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f681u;

        /* renamed from: v  reason: collision with root package name */
        private int f682v;

        /* renamed from: w  reason: collision with root package name */
        private int f683w;

        /* renamed from: x  reason: collision with root package name */
        private String f684x;

        /* renamed from: y  reason: collision with root package name */
        private String f685y;

        /* renamed from: z  reason: collision with root package name */
        private String f686z;

        public b(Menu menu) {
            this.f661a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, h.this.f656c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w(h.f647e, "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f679s).setVisible(this.f680t).setEnabled(this.f681u).setCheckable(this.f678r >= 1).setTitleCondensed(this.f672l).setIcon(this.f673m);
            int i10 = this.f682v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f686z != null) {
                if (!h.this.f656c.isRestricted()) {
                    menuItem.setOnMenuItemClickListener(new a(h.this.b(), this.f686z));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f678r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).w(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).j(true);
                }
            }
            String str = this.f684x;
            if (str != null) {
                menuItem.setActionView((View) e(str, h.f652j, h.this.f654a));
                z10 = true;
            }
            int i11 = this.f683w;
            if (i11 > 0) {
                if (!z10) {
                    menuItem.setActionView(i11);
                } else {
                    Log.w(h.f647e, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                p0.l(menuItem, bVar);
            }
            p0.p(menuItem, this.B);
            p0.w(menuItem, this.C);
            p0.o(menuItem, this.f674n, this.f675o);
            p0.s(menuItem, this.f676p, this.f677q);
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
            this.f668h = true;
            i(this.f661a.add(this.f662b, this.f669i, this.f670j, this.f671k));
        }

        public SubMenu b() {
            this.f668h = true;
            SubMenu addSubMenu = this.f661a.addSubMenu(this.f662b, this.f669i, this.f670j, this.f671k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f668h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = h.this.f656c.obtainStyledAttributes(attributeSet, a.m.MenuGroup);
            this.f662b = obtainStyledAttributes.getResourceId(a.m.MenuGroup_android_id, 0);
            this.f663c = obtainStyledAttributes.getInt(a.m.MenuGroup_android_menuCategory, 0);
            this.f664d = obtainStyledAttributes.getInt(a.m.MenuGroup_android_orderInCategory, 0);
            this.f665e = obtainStyledAttributes.getInt(a.m.MenuGroup_android_checkableBehavior, 0);
            this.f666f = obtainStyledAttributes.getBoolean(a.m.MenuGroup_android_visible, true);
            this.f667g = obtainStyledAttributes.getBoolean(a.m.MenuGroup_android_enabled, true);
            obtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            e1 F2 = e1.F(h.this.f656c, attributeSet, a.m.MenuItem);
            this.f669i = F2.u(a.m.MenuItem_android_id, 0);
            this.f670j = (F2.o(a.m.MenuItem_android_menuCategory, this.f663c) & v.a.f16446c) | (F2.o(a.m.MenuItem_android_orderInCategory, this.f664d) & 65535);
            this.f671k = F2.x(a.m.MenuItem_android_title);
            this.f672l = F2.x(a.m.MenuItem_android_titleCondensed);
            this.f673m = F2.u(a.m.MenuItem_android_icon, 0);
            this.f674n = c(F2.w(a.m.MenuItem_android_alphabeticShortcut));
            this.f675o = F2.o(a.m.MenuItem_alphabeticModifiers, 4096);
            this.f676p = c(F2.w(a.m.MenuItem_android_numericShortcut));
            this.f677q = F2.o(a.m.MenuItem_numericModifiers, 4096);
            int i10 = a.m.MenuItem_android_checkable;
            this.f678r = F2.C(i10) ? F2.a(i10, false) : this.f665e;
            this.f679s = F2.a(a.m.MenuItem_android_checked, false);
            this.f680t = F2.a(a.m.MenuItem_android_visible, this.f666f);
            this.f681u = F2.a(a.m.MenuItem_android_enabled, this.f667g);
            this.f682v = F2.o(a.m.MenuItem_showAsAction, -1);
            this.f686z = F2.w(a.m.MenuItem_android_onClick);
            this.f683w = F2.u(a.m.MenuItem_actionLayout, 0);
            this.f684x = F2.w(a.m.MenuItem_actionViewClass);
            String w10 = F2.w(a.m.MenuItem_actionProviderClass);
            this.f685y = w10;
            boolean z10 = w10 != null;
            if (z10 && this.f683w == 0 && this.f684x == null) {
                this.A = (androidx.core.view.b) e(w10, h.f653k, h.this.f655b);
            } else {
                if (z10) {
                    Log.w(h.f647e, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = F2.x(a.m.MenuItem_contentDescription);
            this.C = F2.x(a.m.MenuItem_tooltipText);
            int i11 = a.m.MenuItem_iconTintMode;
            if (F2.C(i11)) {
                this.E = g0.e(F2.o(i11, -1), this.E);
            } else {
                this.E = null;
            }
            int i12 = a.m.MenuItem_iconTint;
            if (F2.C(i12)) {
                this.D = F2.d(i12);
            } else {
                this.D = null;
            }
            F2.I();
            this.f668h = false;
        }

        public void h() {
            this.f662b = 0;
            this.f663c = 0;
            this.f664d = 0;
            this.f665e = 0;
            this.f666f = true;
            this.f667g = true;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 1
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            r0[r1] = r2
            f652j = r0
            f653k = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.h.<clinit>():void");
    }

    public h(Context context) {
        super(context);
        this.f656c = context;
        Object[] objArr = {context};
        this.f654a = objArr;
        this.f655b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals(f648f)) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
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
                            z11 = false;
                            str = null;
                        } else if (name2.equals(f649g)) {
                            bVar.h();
                        } else if (name2.equals(f650h)) {
                            if (!bVar.d()) {
                                androidx.core.view.b bVar2 = bVar.A;
                                if (bVar2 == null || !bVar2.b()) {
                                    bVar.a();
                                } else {
                                    bVar.b();
                                }
                            }
                        } else if (name2.equals(f648f)) {
                            z10 = true;
                        }
                    }
                } else if (!z11) {
                    String name3 = xmlPullParser.getName();
                    if (name3.equals(f649g)) {
                        bVar.f(attributeSet);
                    } else if (name3.equals(f650h)) {
                        bVar.g(attributeSet);
                    } else if (name3.equals(f648f)) {
                        c(xmlPullParser, attributeSet, bVar.b());
                    } else {
                        str = name3;
                        z11 = true;
                    }
                }
                eventType = xmlPullParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Object b() {
        if (this.f657d == null) {
            this.f657d = a(this.f656c);
        }
        return this.f657d;
    }

    public void inflate(@LayoutRes int i10, Menu menu) {
        if (!(menu instanceof v.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            xmlResourceParser = this.f656c.getResources().getLayout(i10);
            c(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        } catch (XmlPullParserException e10) {
            throw new InflateException("Error inflating menu XML", e10);
        } catch (IOException e11) {
            throw new InflateException("Error inflating menu XML", e11);
        } catch (Throwable th2) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th2;
        }
    }
}
