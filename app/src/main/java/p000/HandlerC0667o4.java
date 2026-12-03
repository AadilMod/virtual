package p000;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: o4 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0667o4 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8837a = 0;

    /* JADX INFO: renamed from: b */
    public Object f8838b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0667o4(if2 if2Var, Looper looper) {
        super(looper);
        this.f8838b = if2Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        wx0[] wx0VarArr;
        switch (this.f8837a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f8838b).get(), message.what);
                    return;
                } else {
                    if (i != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                if2 if2Var = (if2) this.f8838b;
                do {
                    synchronized (((HashMap) if2Var.f5507c)) {
                        try {
                            size = ((ArrayList) if2Var.f5509e).size();
                            if (size <= 0) {
                                return;
                            }
                            wx0VarArr = new wx0[size];
                            ((ArrayList) if2Var.f5509e).toArray(wx0VarArr);
                            ((ArrayList) if2Var.f5509e).clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (size <= 0);
                wx0 wx0Var = wx0VarArr[0];
                throw null;
        }
    }

    public /* synthetic */ HandlerC0667o4() {
    }
}
