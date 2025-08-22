package androidx.core.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class k1 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8746a = "ShortcutXmlParser";

    /* renamed from: b  reason: collision with root package name */
    private static final String f8747b = "android.app.shortcuts";

    /* renamed from: c  reason: collision with root package name */
    private static final String f8748c = "shortcut";

    /* renamed from: d  reason: collision with root package name */
    private static final String f8749d = "shortcutId";

    /* renamed from: e  reason: collision with root package name */
    private static volatile ArrayList<String> f8750e;

    /* renamed from: f  reason: collision with root package name */
    private static final Object f8751f = new Object();

    private k1() {
    }

    private static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue((String) null, str) : attributeValue;
    }

    @WorkerThread
    @NonNull
    public static List<String> b(@NonNull Context context) {
        if (f8750e == null) {
            synchronized (f8751f) {
                if (f8750e == null) {
                    f8750e = new ArrayList<>();
                    f8750e.addAll(e(context));
                }
            }
        }
        return f8750e;
    }

    @NonNull
    private static XmlResourceParser c(Context context, ActivityInfo activityInfo) {
        XmlResourceParser loadXmlMetaData = activityInfo.loadXmlMetaData(context.getPackageManager(), f8747b);
        if (loadXmlMetaData != null) {
            return loadXmlMetaData;
        }
        throw new IllegalArgumentException("Failed to open android.app.shortcuts meta-data resource of " + activityInfo.name);
    }

    @VisibleForTesting
    @NonNull
    public static List<String> d(@NonNull XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        String a10;
        ArrayList arrayList = new ArrayList(1);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= 0)) {
                return arrayList;
            }
            int depth = xmlPullParser.getDepth();
            String name = xmlPullParser.getName();
            if (next == 2 && depth == 2 && "shortcut".equals(name) && (a10 = a(xmlPullParser, f8749d)) != null) {
                arrayList.add(a10);
            }
        }
        return arrayList;
    }

    @NonNull
    private static Set<String> e(@NonNull Context context) {
        XmlResourceParser c10;
        HashSet hashSet = new HashSet();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 128);
        if (!(queryIntentActivities == null || queryIntentActivities.size() == 0)) {
            try {
                for (ResolveInfo resolveInfo : queryIntentActivities) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    Bundle bundle = activityInfo.metaData;
                    if (bundle != null && bundle.containsKey(f8747b)) {
                        c10 = c(context, activityInfo);
                        hashSet.addAll(d(c10));
                        if (c10 != null) {
                            c10.close();
                        }
                    }
                }
            } catch (Exception e10) {
                Log.e(f8746a, "Failed to parse the Xml resource: ", e10);
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        return hashSet;
        throw th;
    }
}
