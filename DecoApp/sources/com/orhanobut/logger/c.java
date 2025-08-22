package com.orhanobut.logger;

import android.os.Environment;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.orhanobut.logger.e;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class c implements f {

    /* renamed from: e  reason: collision with root package name */
    private static final String f27767e = System.getProperty("line.separator");

    /* renamed from: f  reason: collision with root package name */
    private static final String f27768f = " <br> ";

    /* renamed from: g  reason: collision with root package name */
    private static final String f27769g = ",";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Date f27770a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final SimpleDateFormat f27771b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final h f27772c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f27773d;

    public static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f27774e = 512000;

        /* renamed from: a  reason: collision with root package name */
        Date f27775a;

        /* renamed from: b  reason: collision with root package name */
        SimpleDateFormat f27776b;

        /* renamed from: c  reason: collision with root package name */
        h f27777c;

        /* renamed from: d  reason: collision with root package name */
        String f27778d;

        private b() {
            this.f27778d = "PRETTY_LOGGER";
        }

        @NonNull
        public c a() {
            if (this.f27775a == null) {
                this.f27775a = new Date();
            }
            if (this.f27776b == null) {
                this.f27776b = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS", Locale.UK);
            }
            if (this.f27777c == null) {
                String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separatorChar + "logger";
                HandlerThread handlerThread = new HandlerThread("AndroidFileLogger." + str);
                handlerThread.start();
                this.f27777c = new e(new e.a(handlerThread.getLooper(), str, f27774e));
            }
            return new c(this);
        }

        @NonNull
        public b b(@Nullable Date date) {
            this.f27775a = date;
            return this;
        }

        @NonNull
        public b c(@Nullable SimpleDateFormat simpleDateFormat) {
            this.f27776b = simpleDateFormat;
            return this;
        }

        @NonNull
        public b d(@Nullable h hVar) {
            this.f27777c = hVar;
            return this;
        }

        @NonNull
        public b e(@Nullable String str) {
            this.f27778d = str;
            return this;
        }
    }

    private c(@NonNull b bVar) {
        o.a(bVar);
        this.f27770a = bVar.f27775a;
        this.f27771b = bVar.f27776b;
        this.f27772c = bVar.f27777c;
        this.f27773d = bVar.f27778d;
    }

    @Nullable
    private String b(@Nullable String str) {
        if (o.d(str) || o.b(this.f27773d, str)) {
            return this.f27773d;
        }
        return this.f27773d + "-" + str;
    }

    @NonNull
    public static b c() {
        return new b();
    }

    public void a(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        String b10 = b(str);
        this.f27770a.setTime(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Long.toString(this.f27770a.getTime()));
        sb2.append(",");
        sb2.append(this.f27771b.format(this.f27770a));
        sb2.append(",");
        sb2.append(o.e(i10));
        sb2.append(",");
        sb2.append(b10);
        String str3 = f27767e;
        if (str2.contains(str3)) {
            str2 = str2.replaceAll(str3, f27768f);
        }
        sb2.append(",");
        sb2.append(str2);
        sb2.append(str3);
        this.f27772c.a(i10, b10, sb2.toString());
    }
}
