package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class i {

    /* renamed from: b  reason: collision with root package name */
    public static final int f7084b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static final String f7085c = "CustomMethod";

    /* renamed from: d  reason: collision with root package name */
    private static final String f7086d = "CustomAttribute";

    /* renamed from: e  reason: collision with root package name */
    static HashMap<String, Constructor<? extends f>> f7087e = null;

    /* renamed from: f  reason: collision with root package name */
    private static final String f7088f = "KeyFrames";

    /* renamed from: a  reason: collision with root package name */
    private HashMap<Integer, ArrayList<f>> f7089a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends f>> hashMap = new HashMap<>();
        f7087e = hashMap;
        try {
            hashMap.put("KeyAttribute", g.class.getConstructor(new Class[0]));
            f7087e.put(v.g.f6246a, j.class.getConstructor(new Class[0]));
            f7087e.put(v.c.f6165a, h.class.getConstructor(new Class[0]));
            f7087e.put("KeyTimeCycle", l.class.getConstructor(new Class[0]));
            f7087e.put(v.i.f6283a, m.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e10) {
            Log.e(f7088f, "unable to load", e10);
        }
    }

    public i() {
    }

    public i(Context context, XmlPullParser xmlPullParser) {
        HashMap<String, ConstraintAttribute> hashMap;
        f fVar;
        Exception e10;
        try {
            int eventType = xmlPullParser.getEventType();
            f fVar2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f7087e.containsKey(name)) {
                        try {
                            Constructor constructor = f7087e.get(name);
                            if (constructor != null) {
                                fVar = (f) constructor.newInstance(new Object[0]);
                                try {
                                    fVar.f(context, Xml.asAttributeSet(xmlPullParser));
                                    c(fVar);
                                } catch (Exception e11) {
                                    e10 = e11;
                                }
                                fVar2 = fVar;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception e12) {
                            f fVar3 = fVar2;
                            e10 = e12;
                            fVar = fVar3;
                            Log.e(f7088f, "unable to create ", e10);
                            fVar2 = fVar;
                            eventType = xmlPullParser.next();
                        }
                    } else {
                        if (name.equalsIgnoreCase("CustomAttribute")) {
                            if (fVar2 != null) {
                                hashMap = fVar2.f7031e;
                                if (hashMap == null) {
                                }
                            }
                        } else if (!(!name.equalsIgnoreCase("CustomMethod") || fVar2 == null || (hashMap = fVar2.f7031e) == null)) {
                        }
                        ConstraintAttribute.q(context, xmlPullParser, hashMap);
                    }
                } else if (eventType == 3) {
                    if (z.f7378z.equals(xmlPullParser.getName())) {
                        return;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }

    static String f(int i10, Context context) {
        return context.getResources().getResourceEntryName(i10);
    }

    public void a(o oVar) {
        ArrayList arrayList = this.f7089a.get(-1);
        if (arrayList != null) {
            oVar.b(arrayList);
        }
    }

    public void b(o oVar) {
        ArrayList arrayList = this.f7089a.get(Integer.valueOf(oVar.f7204c));
        if (arrayList != null) {
            oVar.b(arrayList);
        }
        ArrayList arrayList2 = this.f7089a.get(-1);
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                f fVar = (f) it2.next();
                if (fVar.g(((ConstraintLayout.b) oVar.f7203b.getLayoutParams()).f7586c0)) {
                    oVar.a(fVar);
                }
            }
        }
    }

    public void c(f fVar) {
        if (!this.f7089a.containsKey(Integer.valueOf(fVar.f7028b))) {
            this.f7089a.put(Integer.valueOf(fVar.f7028b), new ArrayList());
        }
        ArrayList arrayList = this.f7089a.get(Integer.valueOf(fVar.f7028b));
        if (arrayList != null) {
            arrayList.add(fVar);
        }
    }

    public ArrayList<f> d(int i10) {
        return this.f7089a.get(Integer.valueOf(i10));
    }

    public Set<Integer> e() {
        return this.f7089a.keySet();
    }
}
