package rj;

import android.net.wifi.ScanResult;
import java.util.List;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f87334a;

    /* renamed from: b  reason: collision with root package name */
    private String f87335b;

    /* renamed from: c  reason: collision with root package name */
    private List<ScanResult> f87336c;

    public b(int i10, String str, List<ScanResult> list) {
        this.f87334a = i10;
        this.f87335b = str;
        this.f87336c = list;
    }

    public String a() {
        return this.f87335b;
    }

    public int b() {
        return this.f87334a;
    }

    public List<ScanResult> c() {
        return this.f87336c;
    }

    public void d(String str) {
        this.f87335b = str;
    }

    public void e(int i10) {
        this.f87334a = i10;
    }

    public void f(List<ScanResult> list) {
        this.f87336c = list;
    }
}
