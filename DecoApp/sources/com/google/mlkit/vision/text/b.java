package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsa;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzse;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final List f26729a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26730b;

    public static class a extends d {
        @GuardedBy("this")

        /* renamed from: e  reason: collision with root package name */
        private final List f26731e;

        /* renamed from: f  reason: collision with root package name */
        private final float f26732f;

        /* renamed from: g  reason: collision with root package name */
        private final float f26733g;

        a(@NonNull zzsc zzsc, @Nullable Matrix matrix) {
            super(zzsc.zze(), zzsc.zzc(), zzsc.zzf(), zzsc.zzd(), matrix);
            this.f26732f = zzsc.zzb();
            this.f26733g = zzsc.zza();
            List zzg = zzsc.zzg();
            this.f26731e = zzbx.zza(zzg == null ? new ArrayList() : zzg, new f(matrix));
        }

        public a(@NonNull String str, @NonNull Rect rect, @NonNull List list, @NonNull String str2, @Nullable Matrix matrix, float f10, float f11, @NonNull List list2) {
            super(str, rect, list, str2, matrix);
            this.f26732f = f10;
            this.f26733g = f11;
            this.f26731e = list2;
        }

        public float e() {
            return this.f26733g;
        }

        public float f() {
            return this.f26732f;
        }

        @NonNull
        public synchronized List<c> g() {
            return this.f26731e;
        }

        @NonNull
        public String h() {
            return d();
        }
    }

    /* renamed from: com.google.mlkit.vision.text.b$b  reason: collision with other inner class name */
    public static class C0278b extends d {
        @GuardedBy("this")

        /* renamed from: e  reason: collision with root package name */
        private final List f26734e;

        /* renamed from: f  reason: collision with root package name */
        private final float f26735f;

        /* renamed from: g  reason: collision with root package name */
        private final float f26736g;

        C0278b(@NonNull zzse zzse, @Nullable Matrix matrix, float f10, float f11) {
            super(zzse.zze(), zzse.zzc(), zzse.zzf(), zzse.zzd(), matrix);
            this.f26734e = zzbx.zza(zzse.zzg(), new g(matrix));
            this.f26735f = f10;
            this.f26736g = f11;
        }

        public C0278b(@NonNull String str, @NonNull Rect rect, @NonNull List list, @NonNull String str2, @Nullable Matrix matrix, @NonNull List list2, float f10, float f11) {
            super(str, rect, list, str2, matrix);
            this.f26734e = list2;
            this.f26735f = f10;
            this.f26736g = f11;
        }

        @NonNull
        public /* bridge */ /* synthetic */ String c() {
            return super.c();
        }

        public float e() {
            return this.f26736g;
        }

        public float f() {
            return this.f26735f;
        }

        @NonNull
        public synchronized List<a> g() {
            return this.f26734e;
        }

        @NonNull
        public String h() {
            return d();
        }
    }

    public static class c extends d {

        /* renamed from: e  reason: collision with root package name */
        private final float f26737e;

        /* renamed from: f  reason: collision with root package name */
        private final float f26738f;

        c(@NonNull zzsk zzsk, @Nullable Matrix matrix) {
            super(zzsk.zzd(), zzsk.zzc(), zzsk.zze(), "", matrix);
            this.f26737e = zzsk.zzb();
            this.f26738f = zzsk.zza();
        }

        public float e() {
            return this.f26738f;
        }

        public float f() {
            return this.f26737e;
        }

        @NonNull
        public String g() {
            return d();
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f26739a;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f26740b;

        /* renamed from: c  reason: collision with root package name */
        private final Point[] f26741c;

        /* renamed from: d  reason: collision with root package name */
        private final String f26742d;

        d(String str, Rect rect, List list, String str2, @Nullable Matrix matrix) {
            this.f26739a = str;
            Rect rect2 = new Rect(rect);
            if (matrix != null) {
                com.google.mlkit.vision.common.internal.c.g(rect2, matrix);
            }
            this.f26740b = rect2;
            Point[] pointArr = new Point[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                pointArr[i10] = new Point((Point) list.get(i10));
            }
            if (matrix != null) {
                com.google.mlkit.vision.common.internal.c.d(pointArr, matrix);
            }
            this.f26741c = pointArr;
            this.f26742d = str2;
        }

        @Nullable
        public Rect a() {
            return this.f26740b;
        }

        @Nullable
        public Point[] b() {
            return this.f26741c;
        }

        @NonNull
        public String c() {
            return this.f26742d;
        }

        /* access modifiers changed from: protected */
        @NonNull
        public final String d() {
            String str = this.f26739a;
            return str == null ? "" : str;
        }
    }

    public static class e extends d {
        @GuardedBy("this")

        /* renamed from: e  reason: collision with root package name */
        private final List f26743e;

        e(@NonNull zzsa zzsa, @Nullable Matrix matrix) {
            super(zzsa.zzc(), zzsa.zza(), zzsa.zzd(), zzsa.zzb(), matrix);
            this.f26743e = zzbx.zza(zzsa.zze(), new h(matrix));
        }

        public e(@NonNull String str, @NonNull Rect rect, @NonNull List list, @NonNull String str2, @Nullable Matrix matrix, @NonNull List list2) {
            super(str, rect, list, str2, matrix);
            this.f26743e = list2;
        }

        @NonNull
        public synchronized List<C0278b> e() {
            return this.f26743e;
        }

        @NonNull
        public String f() {
            return d();
        }
    }

    public b(@NonNull zzsg zzsg, @Nullable Matrix matrix) {
        ArrayList arrayList = new ArrayList();
        this.f26729a = arrayList;
        this.f26730b = zzsg.zza();
        arrayList.addAll(zzbx.zza(zzsg.zzb(), new e(matrix)));
    }

    public b(@NonNull String str, @NonNull List list) {
        ArrayList arrayList = new ArrayList();
        this.f26729a = arrayList;
        arrayList.addAll(list);
        this.f26730b = str;
    }

    @NonNull
    public String a() {
        return this.f26730b;
    }

    @NonNull
    public List<e> b() {
        return Collections.unmodifiableList(this.f26729a);
    }
}
