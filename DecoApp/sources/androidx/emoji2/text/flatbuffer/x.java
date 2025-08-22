package androidx.emoji2.text.flatbuffer;

import java.util.function.Supplier;

public final /* synthetic */ class x extends ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Supplier f11319a;

    public /* synthetic */ x(Supplier supplier) {
        this.f11319a = supplier;
    }

    /* access modifiers changed from: protected */
    public /* synthetic */ Object initialValue() {
        return this.f11319a.get();
    }
}
