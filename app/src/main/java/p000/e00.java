package p000;

import android.os.Bundle;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes.dex */
public final class e00 {
    /* JADX INFO: renamed from: a */
    public static tw0 m2486a(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1567968963) {
                if (iHashCode != -154594663) {
                    if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new mr1(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new uw0(str2, 0);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new qw0(str2);
            }
        }
        return new uw0(str2, 2);
    }

    /* JADX INFO: renamed from: b */
    public static void m2487b(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
    }
}
