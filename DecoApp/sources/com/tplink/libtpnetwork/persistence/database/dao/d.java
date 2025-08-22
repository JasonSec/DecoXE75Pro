package com.tplink.libtpnetwork.persistence.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import io.reactivex.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import md.b;

@Dao
public abstract class d {
    @Query("DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey")
    public abstract a a(String str);

    @Query("DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey AND MODULE_TAG = :moduleTag")
    public abstract a b(String str, String str2);

    @Query("DELETE FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract a c(String str, String str2, String str3);

    @Query("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract z<b> d(String str, String str2, String str3);

    @Query("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey AND MODULE_TAG = :moduleTag")
    public abstract q<List<b>> e(String str, String str2);

    @Query("SELECT * FROM CLOUD_MODULE_INFO WHERE ACCOUNT_KEY = :accountKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract q<b> f(String str, String str2, String str3);

    @Insert(onConflict = 1)
    public abstract a g(List<b> list);

    public a h(String str, String str2, String str3, String str4) {
        return i(new b(str, str2, str3, str4));
    }

    @Insert(onConflict = 1)
    public abstract a i(b bVar);
}
