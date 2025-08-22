package com.tplink.tpresourceupdate.resourceload;

import com.tplink.tpresourceupdate.utils.e;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/tpresourceupdate/resourceload/b;", "T", "Lcom/tplink/tpresourceupdate/resourceload/a;", "Lkotlin/d1;", "d", "a", "c", "fetchResult", "b", "(Ljava/lang/Object;)V", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public abstract class b<T> implements a<T> {
    public void a() {
        e.f80154a.a("resource fetch start");
    }

    public abstract void b(T t10);

    public void c() {
        e.f80154a.a("resource fetch fail");
    }

    public void d() {
        e.f80154a.a("fetching resource");
    }
}
