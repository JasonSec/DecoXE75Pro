package vc;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "EVENT")
public class b {
    @ColumnInfo(name = "EVENT_ID")
    @NonNull
    @PrimaryKey

    /* renamed from: a  reason: collision with root package name */
    private String f68148a;
    @ColumnInfo(name = "EVENT_NAME")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private String f68149b;
    @ColumnInfo(name = "USER_ID")

    /* renamed from: c  reason: collision with root package name */
    private String f68150c;
    @ColumnInfo(name = "TIME")
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private long f68151d;
    @ColumnInfo(name = "ENCRYPTED_PARAM")

    /* renamed from: e  reason: collision with root package name */
    private String f68152e;
    @ColumnInfo(name = "PLAINTEXT_PARAM")

    /* renamed from: f  reason: collision with root package name */
    private String f68153f;
    @ColumnInfo(name = "LEN")
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private int f68154g;
    @ColumnInfo(name = "ENCRYPT_VER")

    /* renamed from: h  reason: collision with root package name */
    private int f68155h;
    @ColumnInfo(name = "APP_VER")

    /* renamed from: i  reason: collision with root package name */
    private String f68156i;
    @ColumnInfo(name = "REGION")

    /* renamed from: j  reason: collision with root package name */
    private String f68157j;
    @ColumnInfo(name = "OS_VER")

    /* renamed from: k  reason: collision with root package name */
    private String f68158k;
    @ColumnInfo(name = "LANGUAGE")

    /* renamed from: l  reason: collision with root package name */
    private String f68159l;
    @ColumnInfo(name = "ENCRYPT_VERSION_ID")
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    private String f68160m;
    @ColumnInfo(name = "ACCOUNT_ID")
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private String f68161n;

    public void A(long j10) {
        this.f68151d = j10;
    }

    public void B(String str) {
        this.f68150c = str;
    }

    public c C() {
        return new c();
    }

    public String a() {
        return this.f68161n;
    }

    public String b() {
        return this.f68156i;
    }

    public int c() {
        return this.f68155h;
    }

    @NonNull
    public String d() {
        return this.f68160m;
    }

    public String e() {
        return this.f68152e;
    }

    public String f() {
        return this.f68148a;
    }

    public String g() {
        return this.f68149b;
    }

    public String h() {
        return this.f68159l;
    }

    public int i() {
        return this.f68154g;
    }

    public String j() {
        return this.f68158k;
    }

    public String k() {
        return this.f68153f;
    }

    public String l() {
        return this.f68157j;
    }

    public long m() {
        return this.f68151d;
    }

    public String n() {
        return this.f68150c;
    }

    public void o(String str) {
        this.f68161n = str;
    }

    public void p(String str) {
        this.f68156i = str;
    }

    public void q(int i10) {
        this.f68155h = i10;
    }

    public void r(@NonNull String str) {
        this.f68160m = str;
    }

    public void s(String str) {
        this.f68152e = str;
    }

    public void t(String str) {
        this.f68148a = str;
    }

    public String toString() {
        return "Event{eventId='" + this.f68148a + '\'' + ", eventName='" + this.f68149b + '\'' + ", accountId='" + this.f68161n + '\'' + ", userId='" + this.f68150c + '\'' + ", time=" + this.f68151d + ", encryptedParam='" + this.f68152e + '\'' + ", plaintextParam='" + this.f68153f + '\'' + ", len=" + this.f68154g + ", encryptVer=" + this.f68155h + ", appVer='" + this.f68156i + '\'' + ", region='" + this.f68157j + '\'' + ", osVer='" + this.f68158k + '\'' + ", language='" + this.f68159l + '\'' + ", encryptVersionId='" + this.f68160m + '\'' + '}';
    }

    public void u(String str) {
        this.f68149b = str;
    }

    public void v(String str) {
        this.f68159l = str;
    }

    public void w(int i10) {
        this.f68154g = i10;
    }

    public void x(String str) {
        this.f68158k = str;
    }

    public void y(String str) {
        this.f68153f = str;
    }

    public void z(String str) {
        this.f68157j = str;
    }
}
