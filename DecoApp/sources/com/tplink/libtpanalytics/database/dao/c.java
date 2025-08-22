package com.tplink.libtpanalytics.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import vc.b;

@Dao
public interface c {
    @Query("DELETE FROM EVENT")
    void a();

    @Query("select * from EVENT limit :start, 500")
    List<b> b(int i10);

    @Query("SELECT * FROM EVENT")
    List<b> c();

    @Query("SELECT count(*) FROM EVENT")
    int count();

    @Query("SELECT DISTINCT ACCOUNT_ID FROM EVENT")
    List<String> d();

    @Delete
    void e(b... bVarArr);

    @Query("SELECT EVENT_ID, LEN FROM EVENT Order by TIME Desc , EVENT_ID Desc")
    List<vc.c> f();

    @Delete
    void g(List<b> list);

    @Query("SELECT * FROM EVENT Order by TIME Desc , EVENT_ID Desc")
    List<b> h();

    @Query("SELECT * FROM EVENT WHERE EVENT_ID IN (:ids)")
    List<b> i(List<String> list);

    @Insert(onConflict = 1)
    void j(b... bVarArr);
}
