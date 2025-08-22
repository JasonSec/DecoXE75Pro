package com.tplink.libtpanalytics.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import vc.c;

@Dao
public interface e {
    @Query("DELETE FROM TEMP_EVENT")
    void a();

    @Query("select EVENT_ID from TEMP_EVENT limit :start, 300")
    List<String> b(int i10);

    @Query("SELECT * FROM TEMP_EVENT")
    List<c> c();

    @Query("SELECT count(*) FROM TEMP_EVENT")
    int count();

    @Insert(onConflict = 1)
    void d(List<c> list);
}
