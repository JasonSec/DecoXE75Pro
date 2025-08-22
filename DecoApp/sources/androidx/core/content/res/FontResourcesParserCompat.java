package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.ArrayRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.provider.f;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import t.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class FontResourcesParserCompat {

    /* renamed from: a  reason: collision with root package name */
    private static final int f8760a = 400;

    /* renamed from: b  reason: collision with root package name */
    private static final int f8761b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f8762c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f8763d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f8764e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f8765f = 500;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    @RequiresApi(21)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    public interface b {
    }

    public static final class c implements b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final d[] f8766a;

        public c(@NonNull d[] dVarArr) {
            this.f8766a = dVarArr;
        }

        @NonNull
        public d[] a() {
            return this.f8766a;
        }
    }

    public static final class d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final String f8767a;

        /* renamed from: b  reason: collision with root package name */
        private final int f8768b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f8769c;

        /* renamed from: d  reason: collision with root package name */
        private final String f8770d;

        /* renamed from: e  reason: collision with root package name */
        private final int f8771e;

        /* renamed from: f  reason: collision with root package name */
        private final int f8772f;

        public d(@NonNull String str, int i10, boolean z10, @Nullable String str2, int i11, int i12) {
            this.f8767a = str;
            this.f8768b = i10;
            this.f8769c = z10;
            this.f8770d = str2;
            this.f8771e = i11;
            this.f8772f = i12;
        }

        @NonNull
        public String a() {
            return this.f8767a;
        }

        public int b() {
            return this.f8772f;
        }

        public int c() {
            return this.f8771e;
        }

        @Nullable
        public String d() {
            return this.f8770d;
        }

        public int e() {
            return this.f8768b;
        }

        public boolean f() {
            return this.f8769c;
        }
    }

    public static final class e implements b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final f f8773a;

        /* renamed from: b  reason: collision with root package name */
        private final int f8774b;

        /* renamed from: c  reason: collision with root package name */
        private final int f8775c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f8776d;

        public e(@NonNull f fVar, int i10, int i11) {
            this(fVar, i10, i11, (String) null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public e(@NonNull f fVar, int i10, int i11, @Nullable String str) {
            this.f8773a = fVar;
            this.f8775c = i10;
            this.f8774b = i11;
            this.f8776d = str;
        }

        public int a() {
            return this.f8775c;
        }

        @NonNull
        public f b() {
            return this.f8773a;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public String c() {
            return this.f8776d;
        }

        public int d() {
            return this.f8774b;
        }
    }

    private FontResourcesParserCompat() {
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    @androidx.annotation.Nullable
    public static androidx.core.content.res.FontResourcesParserCompat.b b(@androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r3, @androidx.annotation.NonNull android.content.res.Resources r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
        L_0x0000:
            int r0 = r3.next()
            r1 = 2
            if (r0 == r1) goto L_0x000b
            r2 = 1
            if (r0 == r2) goto L_0x000b
            goto L_0x0000
        L_0x000b:
            if (r0 != r1) goto L_0x0012
            androidx.core.content.res.FontResourcesParserCompat$b r3 = d(r3, r4)
            return r3
        L_0x0012:
            org.xmlpull.v1.XmlPullParserException r3 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r4 = "No start tag found"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.FontResourcesParserCompat.b(org.xmlpull.v1.XmlPullParser, android.content.res.Resources):androidx.core.content.res.FontResourcesParserCompat$b");
    }

    @NonNull
    public static List<List<byte[]>> c(@NonNull Resources resources, @ArrayRes int i10) {
        if (i10 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < obtainTypedArray.length(); i11++) {
                    int resourceId = obtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            obtainTypedArray.recycle();
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    @Nullable
    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, (String) null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    @Nullable
    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.j.FontFamily);
        String string = obtainAttributes.getString(a.j.FontFamily_fontProviderAuthority);
        String string2 = obtainAttributes.getString(a.j.FontFamily_fontProviderPackage);
        String string3 = obtainAttributes.getString(a.j.FontFamily_fontProviderQuery);
        int resourceId = obtainAttributes.getResourceId(a.j.FontFamily_fontProviderCerts, 0);
        int integer = obtainAttributes.getInteger(a.j.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = obtainAttributes.getInteger(a.j.FontFamily_fontProviderFetchTimeout, 500);
        String string4 = obtainAttributes.getString(a.j.FontFamily_fontProviderSystemFontFamily);
        obtainAttributes.recycle();
        if (string == null || string2 == null || string3 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(f(xmlPullParser, resources));
                    } else {
                        g(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new c((d[]) arrayList.toArray(new d[0]));
        }
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new e(new f(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.j.FontFamilyFont);
        int i10 = a.j.FontFamilyFont_fontWeight;
        if (!obtainAttributes.hasValue(i10)) {
            i10 = a.j.FontFamilyFont_android_fontWeight;
        }
        int i11 = obtainAttributes.getInt(i10, 400);
        int i12 = a.j.FontFamilyFont_fontStyle;
        if (!obtainAttributes.hasValue(i12)) {
            i12 = a.j.FontFamilyFont_android_fontStyle;
        }
        boolean z10 = 1 == obtainAttributes.getInt(i12, 0);
        int i13 = a.j.FontFamilyFont_ttcIndex;
        if (!obtainAttributes.hasValue(i13)) {
            i13 = a.j.FontFamilyFont_android_ttcIndex;
        }
        int i14 = a.j.FontFamilyFont_fontVariationSettings;
        if (!obtainAttributes.hasValue(i14)) {
            i14 = a.j.FontFamilyFont_android_fontVariationSettings;
        }
        String string = obtainAttributes.getString(i14);
        int i15 = obtainAttributes.getInt(i13, 0);
        int i16 = a.j.FontFamilyFont_font;
        if (!obtainAttributes.hasValue(i16)) {
            i16 = a.j.FontFamilyFont_android_font;
        }
        int resourceId = obtainAttributes.getResourceId(i16, 0);
        String string2 = obtainAttributes.getString(i16);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i11, z10, string, i15, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String decode : strArr) {
            arrayList.add(Base64.decode(decode, 0));
        }
        return arrayList;
    }
}
