package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import androidx.core.util.x;
import com.google.firebase.messaging.Constants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public final class ContentInfoCompat {

    /* renamed from: b  reason: collision with root package name */
    public static final int f9490b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9491c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9492d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f9493e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f9494f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f9495g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f9496h = 1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final g f9497a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    @RequiresApi(31)
    private static final class a {
        private a() {
        }

        @DoNotInline
        @NonNull
        public static Pair<ContentInfo, ContentInfo> a(@NonNull ContentInfo contentInfo, @NonNull Predicate<ClipData.Item> predicate) {
            ClipData a10 = contentInfo.getClip();
            if (a10.getItemCount() == 1) {
                boolean test = predicate.test(a10.getItemAt(0));
                ContentInfo contentInfo2 = test ? contentInfo : null;
                if (test) {
                    contentInfo = null;
                }
                return Pair.create(contentInfo2, contentInfo);
            }
            Objects.requireNonNull(predicate);
            Pair<ClipData, ClipData> h10 = ContentInfoCompat.h(a10, new g(predicate));
            return h10.first == null ? Pair.create((Object) null, contentInfo) : h10.second == null ? Pair.create(contentInfo, (Object) null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) h10.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) h10.second).build());
        }
    }

    public static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final d f9498a;

        public b(@NonNull ClipData clipData, int i10) {
            this.f9498a = Build.VERSION.SDK_INT >= 31 ? new c(clipData, i10) : new e(clipData, i10);
        }

        public b(@NonNull ContentInfoCompat contentInfoCompat) {
            this.f9498a = Build.VERSION.SDK_INT >= 31 ? new c(contentInfoCompat) : new e(contentInfoCompat);
        }

        @NonNull
        public ContentInfoCompat a() {
            return this.f9498a.c();
        }

        @NonNull
        public b b(@NonNull ClipData clipData) {
            this.f9498a.d(clipData);
            return this;
        }

        @NonNull
        public b c(@Nullable Bundle bundle) {
            this.f9498a.setExtras(bundle);
            return this;
        }

        @NonNull
        public b d(int i10) {
            this.f9498a.setFlags(i10);
            return this;
        }

        @NonNull
        public b e(@Nullable Uri uri) {
            this.f9498a.b(uri);
            return this;
        }

        @NonNull
        public b f(int i10) {
            this.f9498a.a(i10);
            return this;
        }
    }

    @RequiresApi(31)
    private static final class c implements d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo.Builder f9499a;

        c(@NonNull ClipData clipData, int i10) {
            this.f9499a = new ContentInfo.Builder(clipData, i10);
        }

        c(@NonNull ContentInfoCompat contentInfoCompat) {
            this.f9499a = new ContentInfo.Builder(contentInfoCompat.l());
        }

        public void a(int i10) {
            ContentInfo.Builder unused = this.f9499a.setSource(i10);
        }

        public void b(@Nullable Uri uri) {
            ContentInfo.Builder unused = this.f9499a.setLinkUri(uri);
        }

        @NonNull
        public ContentInfoCompat c() {
            return new ContentInfoCompat(new f(this.f9499a.build()));
        }

        public void d(@NonNull ClipData clipData) {
            ContentInfo.Builder unused = this.f9499a.setClip(clipData);
        }

        public void setExtras(@Nullable Bundle bundle) {
            ContentInfo.Builder unused = this.f9499a.setExtras(bundle);
        }

        public void setFlags(int i10) {
            ContentInfo.Builder unused = this.f9499a.setFlags(i10);
        }
    }

    private interface d {
        void a(int i10);

        void b(@Nullable Uri uri);

        @NonNull
        ContentInfoCompat c();

        void d(@NonNull ClipData clipData);

        void setExtras(@Nullable Bundle bundle);

        void setFlags(int i10);
    }

    private static final class e implements d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        ClipData f9500a;

        /* renamed from: b  reason: collision with root package name */
        int f9501b;

        /* renamed from: c  reason: collision with root package name */
        int f9502c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        Uri f9503d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        Bundle f9504e;

        e(@NonNull ClipData clipData, int i10) {
            this.f9500a = clipData;
            this.f9501b = i10;
        }

        e(@NonNull ContentInfoCompat contentInfoCompat) {
            this.f9500a = contentInfoCompat.c();
            this.f9501b = contentInfoCompat.g();
            this.f9502c = contentInfoCompat.e();
            this.f9503d = contentInfoCompat.f();
            this.f9504e = contentInfoCompat.d();
        }

        public void a(int i10) {
            this.f9501b = i10;
        }

        public void b(@Nullable Uri uri) {
            this.f9503d = uri;
        }

        @NonNull
        public ContentInfoCompat c() {
            return new ContentInfoCompat(new h(this));
        }

        public void d(@NonNull ClipData clipData) {
            this.f9500a = clipData;
        }

        public void setExtras(@Nullable Bundle bundle) {
            this.f9504e = bundle;
        }

        public void setFlags(int i10) {
            this.f9502c = i10;
        }
    }

    @RequiresApi(31)
    private static final class f implements g {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo f9505a;

        f(@NonNull ContentInfo contentInfo) {
            this.f9505a = (ContentInfo) r.l(contentInfo);
        }

        @Nullable
        public Uri a() {
            return this.f9505a.getLinkUri();
        }

        @NonNull
        public ContentInfo b() {
            return this.f9505a;
        }

        @NonNull
        public ClipData c() {
            return this.f9505a.getClip();
        }

        @Nullable
        public Bundle getExtras() {
            return this.f9505a.getExtras();
        }

        public int getFlags() {
            return this.f9505a.getFlags();
        }

        public int getSource() {
            return this.f9505a.getSource();
        }

        @NonNull
        public String toString() {
            return "ContentInfoCompat{" + this.f9505a + "}";
        }
    }

    private interface g {
        @Nullable
        Uri a();

        @Nullable
        ContentInfo b();

        @NonNull
        ClipData c();

        @Nullable
        Bundle getExtras();

        int getFlags();

        int getSource();
    }

    private static final class h implements g {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ClipData f9506a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9507b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9508c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final Uri f9509d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f9510e;

        h(e eVar) {
            this.f9506a = (ClipData) r.l(eVar.f9500a);
            this.f9507b = r.g(eVar.f9501b, 0, 5, Constants.ScionAnalytics.PARAM_SOURCE);
            this.f9508c = r.k(eVar.f9502c, 1);
            this.f9509d = eVar.f9503d;
            this.f9510e = eVar.f9504e;
        }

        @Nullable
        public Uri a() {
            return this.f9509d;
        }

        @Nullable
        public ContentInfo b() {
            return null;
        }

        @NonNull
        public ClipData c() {
            return this.f9506a;
        }

        @Nullable
        public Bundle getExtras() {
            return this.f9510e;
        }

        public int getFlags() {
            return this.f9508c;
        }

        public int getSource() {
            return this.f9507b;
        }

        @NonNull
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f9506a.getDescription());
            sb2.append(", source=");
            sb2.append(ContentInfoCompat.k(this.f9507b));
            sb2.append(", flags=");
            sb2.append(ContentInfoCompat.b(this.f9508c));
            String str2 = "";
            if (this.f9509d == null) {
                str = str2;
            } else {
                str = ", hasLinkUri(" + this.f9509d.toString().length() + ")";
            }
            sb2.append(str);
            if (this.f9510e != null) {
                str2 = ", hasExtras";
            }
            sb2.append(str2);
            sb2.append("}");
            return sb2.toString();
        }
    }

    ContentInfoCompat(@NonNull g gVar) {
        this.f9497a = gVar;
    }

    @NonNull
    static ClipData a(@NonNull ClipDescription clipDescription, @NonNull List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipData.addItem(list.get(i10));
        }
        return clipData;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static String b(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    @NonNull
    static Pair<ClipData, ClipData> h(@NonNull ClipData clipData, @NonNull x<ClipData.Item> xVar) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            ClipData.Item itemAt = clipData.getItemAt(i10);
            if (xVar.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        return arrayList == null ? Pair.create((Object) null, clipData) : arrayList2 == null ? Pair.create(clipData, (Object) null) : Pair.create(a(clipData.getDescription(), arrayList), a(clipData.getDescription(), arrayList2));
    }

    @RequiresApi(31)
    @NonNull
    public static Pair<ContentInfo, ContentInfo> i(@NonNull ContentInfo contentInfo, @NonNull Predicate<ClipData.Item> predicate) {
        return a.a(contentInfo, predicate);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static String k(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    @RequiresApi(31)
    @NonNull
    public static ContentInfoCompat m(@NonNull ContentInfo contentInfo) {
        return new ContentInfoCompat(new f(contentInfo));
    }

    @NonNull
    public ClipData c() {
        return this.f9497a.c();
    }

    @Nullable
    public Bundle d() {
        return this.f9497a.getExtras();
    }

    public int e() {
        return this.f9497a.getFlags();
    }

    @Nullable
    public Uri f() {
        return this.f9497a.a();
    }

    public int g() {
        return this.f9497a.getSource();
    }

    @NonNull
    public Pair<ContentInfoCompat, ContentInfoCompat> j(@NonNull x<ClipData.Item> xVar) {
        ClipData c10 = this.f9497a.c();
        ContentInfoCompat contentInfoCompat = null;
        if (c10.getItemCount() == 1) {
            boolean test = xVar.test(c10.getItemAt(0));
            ContentInfoCompat contentInfoCompat2 = test ? this : null;
            if (!test) {
                contentInfoCompat = this;
            }
            return Pair.create(contentInfoCompat2, contentInfoCompat);
        }
        Pair<ClipData, ClipData> h10 = h(c10, xVar);
        return h10.first == null ? Pair.create((Object) null, this) : h10.second == null ? Pair.create(this, (Object) null) : Pair.create(new b(this).b((ClipData) h10.first).a(), new b(this).b((ClipData) h10.second).a());
    }

    @RequiresApi(31)
    @NonNull
    public ContentInfo l() {
        ContentInfo b10 = this.f9497a.b();
        Objects.requireNonNull(b10);
        ContentInfo contentInfo = b10;
        return b10;
    }

    @NonNull
    public String toString() {
        return this.f9497a.toString();
    }
}
