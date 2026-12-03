package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wk3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ um3 f13954b;

    public /* synthetic */ wk3(um3 um3Var, int i) {
        this.f13953a = i;
        this.f13954b = um3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13953a) {
            case 0:
                um3 um3Var = this.f13954b;
                synchronized (um3Var) {
                    if (um3Var.f12887a == 1) {
                        um3Var.m7775b("Timed out while binding");
                    }
                    break;
                }
                return;
            case 1:
                break;
            default:
                this.f13954b.m7775b("Service disconnected");
                return;
        }
        while (true) {
            um3 um3Var2 = this.f13954b;
            synchronized (um3Var2) {
                try {
                    if (um3Var2.f12887a != 2) {
                        return;
                    }
                    ArrayDeque arrayDeque = um3Var2.f12890d;
                    if (arrayDeque.isEmpty()) {
                        um3Var2.m7777d();
                        return;
                    }
                    wn3 wn3Var = (wn3) arrayDeque.poll();
                    SparseArray sparseArray = um3Var2.f12891e;
                    int i = wn3Var.f13985a;
                    sparseArray.put(i, wn3Var);
                    ((ScheduledExecutorService) um3Var2.f12892f.f10440d).schedule(new io1(18, um3Var2, wn3Var, false), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(wn3Var));
                    }
                    pp3 pp3Var = um3Var2.f12892f;
                    Messenger messenger = um3Var2.f12888b;
                    int i2 = wn3Var.f13987c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    messageObtain.arg1 = i;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", wn3Var.m8293a());
                    bundle.putString("pkg", ((Context) pp3Var.f10439c).getPackageName());
                    bundle.putBundle("data", wn3Var.f13988d);
                    messageObtain.setData(bundle);
                    try {
                        sy2 sy2Var = um3Var2.f12889c;
                        Messenger messenger2 = (Messenger) sy2Var.f12164b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            ph3 ph3Var = (ph3) sy2Var.f12165c;
                            if (ph3Var == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            ph3Var.f10338a.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        um3Var2.m7775b(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
