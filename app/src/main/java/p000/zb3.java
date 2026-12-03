package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public interface zb3 {

    /* JADX INFO: renamed from: l */
    public static final e31 f15371l = new e31("FirebaseAuth", new String[]{"GetAuthDomainTaskResponseHandler"});

    /* JADX INFO: renamed from: a */
    Uri.Builder mo1724a(Intent intent, String str, String str2);

    /* JADX INFO: renamed from: c */
    void mo1725c(Status status);

    /* JADX INFO: renamed from: e */
    HttpURLConnection mo1726e(URL url);

    /* JADX INFO: renamed from: h */
    void mo1727h(Uri uri, String str, d12 d12Var);

    Context zza();

    String zzc(String str);
}
