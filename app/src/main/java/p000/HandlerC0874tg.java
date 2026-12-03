package p000;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: renamed from: tg */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0874tg extends a73 {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ((BasePendingResult) message.obj).m1515c(Status.f1892n);
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("BasePendingResult", sb.toString(), new Exception());
            return;
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            qm0.m6792b();
            return;
        }
        try {
            throw null;
        } catch (RuntimeException e) {
            gj0 gj0Var = BasePendingResult.f1898j;
            throw e;
        }
    }
}
