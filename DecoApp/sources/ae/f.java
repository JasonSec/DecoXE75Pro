package ae;

import com.tplink.nbu.bean.routerserver.backup.BackupCompleteParams;
import com.tplink.nbu.bean.routerserver.backup.BackupCompleteResult;
import com.tplink.nbu.bean.routerserver.backup.BackupPageCheckParams;
import com.tplink.nbu.bean.routerserver.backup.BackupPageCheckResult;
import com.tplink.nbu.bean.routerserver.backup.BackupResult;
import com.tplink.nbu.bean.routerserver.backup.BackupRetrieveParams;
import com.tplink.nbu.bean.routerserver.backup.BackupRetrieveResult;
import com.tplink.nbu.bean.routerserver.backup.BackupUploadParams;
import com.tplink.nbu.bean.routerserver.backup.BackupUploadResult;
import io.reactivex.z;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface f {
    @POST("{url}/v1/backup/upload-backup")
    z<BackupResult<BackupUploadResult>> a(@Path(encoded = true, value = "url") String str, @Body BackupUploadParams backupUploadParams);

    @POST("{url}/v1/backup/complete-backup-upload")
    z<BackupResult<BackupCompleteResult>> b(@Path(encoded = true, value = "url") String str, @Body BackupCompleteParams backupCompleteParams);

    @POST("{url}/v1/backup/page-backup-info")
    z<BackupResult<BackupPageCheckResult>> c(@Path(encoded = true, value = "url") String str, @Body BackupPageCheckParams backupPageCheckParams);

    @POST("{url}/v1/backup/retrieve-backup")
    z<BackupResult<BackupRetrieveResult>> d(@Path(encoded = true, value = "url") String str, @Body BackupRetrieveParams backupRetrieveParams);
}
