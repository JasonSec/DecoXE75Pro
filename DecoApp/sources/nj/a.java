package nj;

import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private EnumIotCategoryType f87209a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87210b;

    /* renamed from: c  reason: collision with root package name */
    private int f87211c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f87212d = 0;

    /* renamed from: e  reason: collision with root package name */
    private String f87213e;

    public a(EnumIotCategoryType enumIotCategoryType) {
        this.f87209a = enumIotCategoryType;
    }

    public a(EnumIotCategoryType enumIotCategoryType, String str) {
        this.f87209a = enumIotCategoryType;
        this.f87213e = str;
    }

    public EnumIotCategoryType a() {
        return this.f87209a;
    }

    public String b() {
        return this.f87213e;
    }

    public int c() {
        return this.f87212d;
    }

    public int d() {
        return this.f87211c;
    }

    public boolean e() {
        return this.f87210b;
    }

    public boolean f() {
        return "guest".equals(this.f87213e);
    }

    public void g() {
        this.f87212d++;
    }

    public void h() {
        this.f87211c++;
    }

    public void i(boolean z10) {
        this.f87210b = z10;
    }

    public void j(String str) {
        this.f87213e = str;
    }
}
