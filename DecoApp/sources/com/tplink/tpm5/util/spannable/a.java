package com.tplink.tpm5.util.spannable;

import java.util.Iterator;

public final /* synthetic */ class a implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AutoLinkExtractor f79533a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CharSequence f79534b;

    public /* synthetic */ a(AutoLinkExtractor autoLinkExtractor, CharSequence charSequence) {
        this.f79533a = autoLinkExtractor;
        this.f79534b = charSequence;
    }

    public final Iterator iterator() {
        return this.f79533a.e(this.f79534b);
    }
}
