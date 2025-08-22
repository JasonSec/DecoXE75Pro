package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.a;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.content.res.q;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class i0 {

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?>[] f14612b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    private static final a<String, Constructor<?>> f14613c = new a<>();

    /* renamed from: a  reason: collision with root package name */
    private final Context f14614a;

    private i0(@NonNull Context context) {
        this.f14614a = context;
    }

    private Object a(AttributeSet attributeSet, Class<?> cls, String str) {
        Object newInstance;
        Class<? extends U> asSubclass;
        String attributeValue = attributeSet.getAttributeValue((String) null, "class");
        if (attributeValue != null) {
            try {
                a<String, Constructor<?>> aVar = f14613c;
                synchronized (aVar) {
                    Constructor<? extends U> constructor = aVar.get(attributeValue);
                    if (constructor == null && (asSubclass = Class.forName(attributeValue, false, this.f14614a.getClassLoader()).asSubclass(cls)) != null) {
                        constructor = asSubclass.getConstructor(f14612b);
                        constructor.setAccessible(true);
                        aVar.put(attributeValue, constructor);
                    }
                    newInstance = constructor.newInstance(new Object[]{this.f14614a, attributeSet});
                }
                return newInstance;
            } catch (Exception e10) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e10);
            }
        } else {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
    }

    private Transition b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        Transition transition2;
        z b0Var;
        int depth = xmlPullParser.getDepth();
        m0 m0Var = transition instanceof m0 ? (m0) transition : null;
        loop0:
        while (true) {
            transition2 = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                    if (next == 2) {
                        String name = xmlPullParser.getName();
                        if ("fade".equals(name)) {
                            transition2 = new n(this.f14614a, attributeSet);
                        } else if ("changeBounds".equals(name)) {
                            transition2 = new g(this.f14614a, attributeSet);
                        } else if ("slide".equals(name)) {
                            transition2 = new Slide(this.f14614a, attributeSet);
                        } else if ("explode".equals(name)) {
                            transition2 = new m(this.f14614a, attributeSet);
                        } else if ("changeImageTransform".equals(name)) {
                            transition2 = new i(this.f14614a, attributeSet);
                        } else if ("changeTransform".equals(name)) {
                            transition2 = new k(this.f14614a, attributeSet);
                        } else if ("changeClipBounds".equals(name)) {
                            transition2 = new h(this.f14614a, attributeSet);
                        } else if (v.h.f6270f.equals(name)) {
                            transition2 = new c(this.f14614a, attributeSet);
                        } else if ("changeScroll".equals(name)) {
                            transition2 = new j(this.f14614a, attributeSet);
                        } else if ("transitionSet".equals(name)) {
                            transition2 = new m0(this.f14614a, attributeSet);
                        } else if ("transition".equals(name)) {
                            transition2 = (Transition) a(attributeSet, Transition.class, "transition");
                        } else if ("targets".equals(name)) {
                            e(xmlPullParser, attributeSet, transition);
                        } else {
                            if ("arcMotion".equals(name)) {
                                if (transition != null) {
                                    b0Var = new b(this.f14614a, attributeSet);
                                } else {
                                    throw new RuntimeException("Invalid use of arcMotion element");
                                }
                            } else if ("pathMotion".equals(name)) {
                                if (transition != null) {
                                    b0Var = (z) a(attributeSet, z.class, "pathMotion");
                                } else {
                                    throw new RuntimeException("Invalid use of pathMotion element");
                                }
                            } else if (!"patternPathMotion".equals(name)) {
                                throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                            } else if (transition != null) {
                                b0Var = new b0(this.f14614a, attributeSet);
                            } else {
                                throw new RuntimeException("Invalid use of patternPathMotion element");
                            }
                            transition.z0(b0Var);
                        }
                        if (transition2 == null) {
                            continue;
                        } else {
                            if (!xmlPullParser.isEmptyElementTag()) {
                                b(xmlPullParser, attributeSet, transition2);
                            }
                            if (m0Var != null) {
                                break;
                            } else if (transition != null) {
                                throw new InflateException("Could not add transition to another transition.");
                            }
                        }
                    }
                }
            }
            m0Var.J0(transition2);
        }
        return transition2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0054, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private androidx.transition.k0 c(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r4 = this;
            int r0 = r5.getDepth()
            r1 = 0
        L_0x0005:
            int r2 = r5.next()
            r3 = 3
            if (r2 != r3) goto L_0x0012
            int r3 = r5.getDepth()
            if (r3 <= r0) goto L_0x0054
        L_0x0012:
            r3 = 1
            if (r2 == r3) goto L_0x0054
            r3 = 2
            if (r2 == r3) goto L_0x0019
            goto L_0x0005
        L_0x0019:
            java.lang.String r2 = r5.getName()
            java.lang.String r3 = "transitionManager"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x002b
            androidx.transition.k0 r1 = new androidx.transition.k0
            r1.<init>()
            goto L_0x0005
        L_0x002b:
            java.lang.String r3 = "transition"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0039
            r4.h(r6, r5, r7, r1)
            goto L_0x0005
        L_0x0039:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unknown scene name: "
            r7.append(r0)
            java.lang.String r5 = r5.getName()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            throw r6
        L_0x0054:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.i0.c(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):androidx.transition.k0");
    }

    @NonNull
    public static i0 d(@NonNull Context context) {
        return new i0(context);
    }

    @SuppressLint({"RestrictedApi"})
    private void e(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (xmlPullParser.getName().equals(v.a.M)) {
                    TypedArray obtainStyledAttributes = this.f14614a.obtainStyledAttributes(attributeSet, h0.f14572a);
                    int l10 = q.l(obtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                    if (l10 != 0) {
                        transition.b(l10);
                    } else {
                        int l11 = q.l(obtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                        if (l11 != 0) {
                            transition.A(l11, true);
                        } else {
                            String m10 = q.m(obtainStyledAttributes, xmlPullParser, "targetName", 4);
                            if (m10 != null) {
                                transition.f(m10);
                            } else {
                                String m11 = q.m(obtainStyledAttributes, xmlPullParser, "excludeName", 5);
                                if (m11 != null) {
                                    transition.D(m11, true);
                                } else {
                                    String m12 = q.m(obtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                    if (m12 != null) {
                                        try {
                                            transition.C(Class.forName(m12), true);
                                        } catch (ClassNotFoundException e10) {
                                            obtainStyledAttributes.recycle();
                                            throw new RuntimeException("Could not create " + m12, e10);
                                        }
                                    } else {
                                        String m13 = q.m(obtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                        if (m13 != null) {
                                            transition.e(Class.forName(m13));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    obtainStyledAttributes.recycle();
                } else {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    private void h(AttributeSet attributeSet, XmlPullParser xmlPullParser, ViewGroup viewGroup, k0 k0Var) throws Resources.NotFoundException {
        Transition f10;
        TypedArray obtainStyledAttributes = this.f14614a.obtainStyledAttributes(attributeSet, h0.f14573b);
        int l10 = q.l(obtainStyledAttributes, xmlPullParser, "transition", 2, -1);
        int l11 = q.l(obtainStyledAttributes, xmlPullParser, "fromScene", 0, -1);
        f0 f0Var = null;
        f0 d10 = l11 < 0 ? null : f0.d(viewGroup, l11, this.f14614a);
        int l12 = q.l(obtainStyledAttributes, xmlPullParser, "toScene", 1, -1);
        if (l12 >= 0) {
            f0Var = f0.d(viewGroup, l12, this.f14614a);
        }
        if (l10 >= 0 && (f10 = f(l10)) != null) {
            if (f0Var == null) {
                throw new RuntimeException("No toScene for transition ID " + l10);
            } else if (d10 == null) {
                k0Var.l(f0Var, f10);
            } else {
                k0Var.k(d10, f0Var, f10);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public Transition f(int i10) {
        XmlResourceParser xml = this.f14614a.getResources().getXml(i10);
        try {
            Transition b10 = b(xml, Xml.asAttributeSet(xml), (Transition) null);
            xml.close();
            return b10;
        } catch (XmlPullParserException e10) {
            throw new InflateException(e10.getMessage(), e10);
        } catch (IOException e11) {
            throw new InflateException(xml.getPositionDescription() + kl.a.f87086c + e11.getMessage(), e11);
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }

    public k0 g(int i10, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f14614a.getResources().getXml(i10);
        try {
            k0 c10 = c(xml, Xml.asAttributeSet(xml), viewGroup);
            xml.close();
            return c10;
        } catch (XmlPullParserException e10) {
            InflateException inflateException = new InflateException(e10.getMessage());
            inflateException.initCause(e10);
            throw inflateException;
        } catch (IOException e11) {
            InflateException inflateException2 = new InflateException(xml.getPositionDescription() + kl.a.f87086c + e11.getMessage());
            inflateException2.initCause(e11);
            throw inflateException2;
        } catch (Throwable th2) {
            xml.close();
            throw th2;
        }
    }
}
