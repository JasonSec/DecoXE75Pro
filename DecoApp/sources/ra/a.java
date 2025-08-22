package ra;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.w;

public class a implements w {

    /* renamed from: b  reason: collision with root package name */
    private static final String f51881b = "Referer";

    /* renamed from: c  reason: collision with root package name */
    private static final String f51882c = "Accept";

    /* renamed from: d  reason: collision with root package name */
    private static final String f51883d = "application/json";

    /* renamed from: e  reason: collision with root package name */
    private static final String f51884e = "requestByApp";

    /* renamed from: a  reason: collision with root package name */
    private final String f51885a;

    public a(String str) {
        this.f51885a = str;
    }

    @NonNull
    public d0 intercept(@NonNull w.a aVar) throws IOException {
        return aVar.c(aVar.m().h().a("Referer", this.f51885a).a("Accept", "application/json").a(f51884e, ok.a.f87262g).b());
    }
}
