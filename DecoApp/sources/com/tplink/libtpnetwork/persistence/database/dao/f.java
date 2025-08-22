package com.tplink.libtpnetwork.persistence.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import io.reactivex.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import md.c;

@Dao
public abstract class f {
    @Query("DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey")
    public abstract a a(String str);

    @Query("DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey AND MODULE_TAG = :moduleTag")
    public abstract a b(String str, String str2);

    @Query("DELETE FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract a c(String str, String str2, String str3);

    @Query("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract z<c> d(String str, String str2, String str3);

    @Query("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey AND MODULE_TAG = :moduleTag")
    public abstract q<List<c>> e(String str, String str2);

    @Query("SELECT * FROM NETWORK_MODULE_INFO WHERE NETWORK_KEY = :networkKey AND MODULE_TAG = :moduleTag AND EXTRAS_TAG = :extrasTag")
    public abstract q<c> f(String str, String str2, String str3);

    @Insert(onConflict = 1)
    public abstract a g(List<c> list);

    public a h(String str, String str2, String str3, String str4) {
        return i(new c(str, str2, str3, str4));
    }

    @Insert(onConflict = 1)
    public abstract a i(c cVar);
}
