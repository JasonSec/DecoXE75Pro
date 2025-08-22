package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.h;
import com.bumptech.glide.load.model.i;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class a<Model> implements o<Model, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final o<h, InputStream> f19199a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final n<Model, h> f19200b;

    protected a(o<h, InputStream> oVar) {
        this(oVar, (n) null);
    }

    protected a(o<h, InputStream> oVar, @Nullable n<Model, h> nVar) {
        this.f19199a = oVar;
        this.f19200b = nVar;
    }

    private static List<c> c(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (String hVar : collection) {
            arrayList.add(new h(hVar));
        }
        return arrayList;
    }

    @Nullable
    public o.a<InputStream> b(@NonNull Model model, int i10, int i11, @NonNull f fVar) {
        n<Model, h> nVar = this.f19200b;
        h b10 = nVar != null ? nVar.b(model, i10, i11) : null;
        if (b10 == null) {
            String f10 = f(model, i10, i11, fVar);
            if (TextUtils.isEmpty(f10)) {
                return null;
            }
            h hVar = new h(f10, e(model, i10, i11, fVar));
            n<Model, h> nVar2 = this.f19200b;
            if (nVar2 != null) {
                nVar2.c(model, i10, i11, hVar);
            }
            b10 = hVar;
        }
        List<String> d10 = d(model, i10, i11, fVar);
        o.a<InputStream> b11 = this.f19199a.b(b10, i10, i11, fVar);
        return (b11 == null || d10.isEmpty()) ? b11 : new o.a<>(b11.f19174a, c(d10), b11.f19176c);
    }

    /* access modifiers changed from: protected */
    public List<String> d(Model model, int i10, int i11, f fVar) {
        return Collections.emptyList();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public i e(Model model, int i10, int i11, f fVar) {
        return i.f19152b;
    }

    /* access modifiers changed from: protected */
    public abstract String f(Model model, int i10, int i11, f fVar);
}
