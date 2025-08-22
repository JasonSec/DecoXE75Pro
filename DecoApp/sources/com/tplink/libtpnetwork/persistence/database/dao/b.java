package com.tplink.libtpnetwork.persistence.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import io.reactivex.g;
import io.reactivex.i0;
import io.reactivex.q;
import java.util.List;
import md.a;

@Dao
public abstract class b {
    /* access modifiers changed from: private */
    public /* synthetic */ g e(String str, String str2, String str3, a aVar) throws Exception {
        aVar.f(str);
        aVar.h(str2);
        aVar.j(str3);
        return h(aVar);
    }

    @Query("DELETE FROM billing WHERE purchase_token = :purchaseToken")
    public abstract io.reactivex.a b(String str);

    @Insert(onConflict = 1)
    public abstract io.reactivex.a c(a aVar);

    public io.reactivex.a d(String str, String str2, String str3, String str4) {
        return f(str4).v1(q.n0(c(new a(str, str2, str3, str4)))).e0(new a(this, str, str2, str3));
    }

    @Query("SELECT * FROM billing WHERE purchase_token = :purchaseToken")
    public abstract q<a> f(String str);

    @Query("SELECT * FROM billing WHERE account_id = :accountId")
    public abstract i0<List<a>> g(String str);

    @Update(onConflict = 5)
    public abstract io.reactivex.a h(a aVar);
}
