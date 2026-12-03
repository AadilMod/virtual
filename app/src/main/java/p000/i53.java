package p000;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i53 {

    /* JADX INFO: renamed from: a */
    public final String f5394a;

    public i53(String str) {
        this.f5394a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m3974c(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return li2.m5068i(str, " : ", str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m3975a(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", m3974c(this.f5394a, str, objArr), remoteException);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3976b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            m3974c(this.f5394a, str, objArr);
        }
    }
}
