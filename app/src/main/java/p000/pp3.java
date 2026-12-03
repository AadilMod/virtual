package p000;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class pp3 {

    /* JADX INFO: renamed from: f */
    public static pp3 f10436f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10437a;

    /* JADX INFO: renamed from: b */
    public int f10438b;

    /* JADX INFO: renamed from: c */
    public Object f10439c;

    /* JADX INFO: renamed from: d */
    public Object f10440d;

    /* JADX INFO: renamed from: e */
    public Object f10441e;

    public pp3(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f10437a = 0;
        this.f10441e = new um3(this);
        this.f10438b = 1;
        this.f10440d = scheduledExecutorService;
        this.f10439c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized pp3 m6556a(Context context) {
        try {
            if (f10436f == null) {
                f10436f = new pp3(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new aq1("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10436f;
    }

    /* JADX INFO: renamed from: b */
    public synchronized Task m6557b(wn3 wn3Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(wn3Var.toString());
            }
            if (!((um3) this.f10441e).m7774a(wn3Var)) {
                um3 um3Var = new um3(this);
                this.f10441e = um3Var;
                um3Var.m7774a(wn3Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return wn3Var.f13986b.getTask();
    }

    public String toString() {
        switch (this.f10437a) {
            case 1:
                StringBuilder sb = new StringBuilder("{");
                for (int i = 0; i < this.f10438b; i++) {
                    if (i != 0) {
                        sb.append(", ");
                    }
                    sb.append(((int[]) this.f10440d)[i]);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ pp3() {
        this.f10437a = 2;
    }

    public pp3(int i) {
        this.f10437a = 1;
        this.f10441e = new int[i];
        this.f10440d = new int[i];
        this.f10439c = new wg1[i];
    }
}
