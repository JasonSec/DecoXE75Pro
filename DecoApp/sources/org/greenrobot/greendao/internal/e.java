package org.greenrobot.greendao.internal;

import androidx.exifinterface.media.ExifInterface;
import org.greenrobot.greendao.database.a;
import org.greenrobot.greendao.database.c;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final a f102714a;

    /* renamed from: b  reason: collision with root package name */
    private final String f102715b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f102716c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f102717d;

    /* renamed from: e  reason: collision with root package name */
    private c f102718e;

    /* renamed from: f  reason: collision with root package name */
    private c f102719f;

    /* renamed from: g  reason: collision with root package name */
    private c f102720g;

    /* renamed from: h  reason: collision with root package name */
    private c f102721h;

    /* renamed from: i  reason: collision with root package name */
    private c f102722i;

    /* renamed from: j  reason: collision with root package name */
    private volatile String f102723j;

    /* renamed from: k  reason: collision with root package name */
    private volatile String f102724k;

    /* renamed from: l  reason: collision with root package name */
    private volatile String f102725l;

    /* renamed from: m  reason: collision with root package name */
    private volatile String f102726m;

    public e(a aVar, String str, String[] strArr, String[] strArr2) {
        this.f102714a = aVar;
        this.f102715b = str;
        this.f102716c = strArr;
        this.f102717d = strArr2;
    }

    public c a() {
        if (this.f102722i == null) {
            this.f102722i = this.f102714a.compileStatement(d.i(this.f102715b));
        }
        return this.f102722i;
    }

    public c b() {
        if (this.f102721h == null) {
            c compileStatement = this.f102714a.compileStatement(d.j(this.f102715b, this.f102717d));
            synchronized (this) {
                if (this.f102721h == null) {
                    this.f102721h = compileStatement;
                }
            }
            if (this.f102721h != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f102721h;
    }

    public c c() {
        if (this.f102719f == null) {
            c compileStatement = this.f102714a.compileStatement(d.k("INSERT OR REPLACE INTO ", this.f102715b, this.f102716c));
            synchronized (this) {
                if (this.f102719f == null) {
                    this.f102719f = compileStatement;
                }
            }
            if (this.f102719f != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f102719f;
    }

    public c d() {
        if (this.f102718e == null) {
            c compileStatement = this.f102714a.compileStatement(d.k("INSERT INTO ", this.f102715b, this.f102716c));
            synchronized (this) {
                if (this.f102718e == null) {
                    this.f102718e = compileStatement;
                }
            }
            if (this.f102718e != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f102718e;
    }

    public String e() {
        if (this.f102723j == null) {
            this.f102723j = d.l(this.f102715b, ExifInterface.GPS_DIRECTION_TRUE, this.f102716c, false);
        }
        return this.f102723j;
    }

    public String f() {
        if (this.f102724k == null) {
            StringBuilder sb2 = new StringBuilder(e());
            sb2.append("WHERE ");
            d.e(sb2, ExifInterface.GPS_DIRECTION_TRUE, this.f102717d);
            this.f102724k = sb2.toString();
        }
        return this.f102724k;
    }

    public String g() {
        if (this.f102725l == null) {
            this.f102725l = e() + "WHERE ROWID=?";
        }
        return this.f102725l;
    }

    public String h() {
        if (this.f102726m == null) {
            this.f102726m = d.l(this.f102715b, ExifInterface.GPS_DIRECTION_TRUE, this.f102717d, false);
        }
        return this.f102726m;
    }

    public c i() {
        if (this.f102720g == null) {
            c compileStatement = this.f102714a.compileStatement(d.n(this.f102715b, this.f102716c, this.f102717d));
            synchronized (this) {
                if (this.f102720g == null) {
                    this.f102720g = compileStatement;
                }
            }
            if (this.f102720g != compileStatement) {
                compileStatement.close();
            }
        }
        return this.f102720g;
    }
}
