package md;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "billing")
public class a {
    @PrimaryKey(autoGenerate = true)

    /* renamed from: a  reason: collision with root package name */
    private int f67295a;
    @ColumnInfo(name = "account_id")

    /* renamed from: b  reason: collision with root package name */
    private String f67296b;
    @ColumnInfo(name = "package_name")

    /* renamed from: c  reason: collision with root package name */
    private String f67297c;
    @ColumnInfo(name = "sku")

    /* renamed from: d  reason: collision with root package name */
    private String f67298d;
    @ColumnInfo(name = "purchase_token")

    /* renamed from: e  reason: collision with root package name */
    private String f67299e;

    public a() {
    }

    @Ignore
    public a(String str, String str2, String str3, String str4) {
        this.f67296b = str;
        this.f67297c = str2;
        this.f67298d = str3;
        this.f67299e = str4;
    }

    public String a() {
        return this.f67296b;
    }

    public int b() {
        return this.f67295a;
    }

    public String c() {
        return this.f67297c;
    }

    public String d() {
        return this.f67299e;
    }

    public String e() {
        return this.f67298d;
    }

    public void f(String str) {
        this.f67296b = str;
    }

    public void g(int i10) {
        this.f67295a = i10;
    }

    public void h(String str) {
        this.f67297c = str;
    }

    public void i(String str) {
        this.f67299e = str;
    }

    public void j(String str) {
        this.f67298d = str;
    }
}
