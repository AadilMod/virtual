package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class um3 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public int f12887a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f12888b;

    /* JADX INFO: renamed from: c */
    public sy2 f12889c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f12890d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f12891e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ pp3 f12892f;

    public um3(pp3 pp3Var) {
        this.f12892f = pp3Var;
        a73 a73Var = new a73(Looper.getMainLooper(), new ox0(this, 2));
        Looper.getMainLooper();
        this.f12888b = new Messenger(a73Var);
        this.f12890d = new ArrayDeque();
        this.f12891e = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m7774a(wn3 wn3Var) throws Throwable {
        Throwable th;
        um3 um3Var;
        try {
            try {
                int i = this.f12887a;
                int i2 = 0;
                if (i != 0) {
                    try {
                        if (i == 1) {
                            this.f12890d.add(wn3Var);
                            return true;
                        }
                        if (i != 2) {
                            return false;
                        }
                        this.f12890d.add(wn3Var);
                        ((ScheduledExecutorService) this.f12892f.f10440d).execute(new wk3(this, 1));
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        um3Var = this;
                    }
                } else {
                    this.f12890d.add(wn3Var);
                    try {
                        if (this.f12887a == 0) {
                            Log.isLoggable("MessengerIpcClient", 2);
                            this.f12887a = 1;
                            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                            intent.setPackage("com.google.android.gms");
                            try {
                                C0777qv c0777qvM6859F = C0777qv.m6859F();
                                pp3 pp3Var = this.f12892f;
                                try {
                                    Context context = (Context) pp3Var.f10439c;
                                    try {
                                        um3Var = this;
                                        try {
                                            try {
                                                if (c0777qvM6859F.m6867K(context, context.getClass().getName(), intent, um3Var, 1, null)) {
                                                    wk3 wk3Var = new wk3(um3Var, i2);
                                                    ((ScheduledExecutorService) pp3Var.f10440d).schedule(wk3Var, 30L, TimeUnit.SECONDS);
                                                } else {
                                                    um3Var.m7775b("Unable to bind to service");
                                                }
                                            } catch (SecurityException e) {
                                                e = e;
                                                um3Var.m7776c("Unable to bind to service", e);
                                            }
                                            return true;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        um3Var = this;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    um3Var = this;
                                }
                            } catch (SecurityException e2) {
                                e = e2;
                                um3Var = this;
                            }
                        } else {
                            um3Var = this;
                            try {
                                throw new IllegalStateException();
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    th = th;
                }
            } catch (Throwable th8) {
                th = th8;
                um3Var = this;
                th = th;
            }
        } catch (Throwable th9) {
            th = th9;
        }
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m7775b(String str) {
        m7776c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m7776c(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i = this.f12887a;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.f12887a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f12887a = 4;
            C0777qv.m6859F().m6864G((Context) this.f12892f.f10439c, this);
            tm0 tm0Var = new tm0(str, securityException);
            ArrayDeque arrayDeque = this.f12890d;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((wn3) it.next()).m8295c(tm0Var);
            }
            arrayDeque.clear();
            int i2 = 0;
            while (true) {
                SparseArray sparseArray = this.f12891e;
                if (i2 >= sparseArray.size()) {
                    sparseArray.clear();
                    return;
                } else {
                    ((wn3) sparseArray.valueAt(i2)).m8295c(tm0Var);
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m7777d() {
        if (this.f12887a == 2 && this.f12890d.isEmpty() && this.f12891e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f12887a = 3;
            C0777qv.m6859F().m6864G((Context) this.f12892f.f10439c, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f12892f.f10440d).execute(new io1(17, this, iBinder, false));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f12892f.f10440d).execute(new wk3(this, 2));
    }
}
