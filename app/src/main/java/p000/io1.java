package p000;

import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.common.api.internal.zacm;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.io.EOFException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class io1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5684a;

    /* JADX INFO: renamed from: b */
    public Object f5685b;

    /* JADX INFO: renamed from: c */
    public final Object f5686c;

    public io1(te3 te3Var, String str) {
        this.f5684a = 16;
        this.f5686c = te3Var;
        do0.m2304g(str);
        this.f5685b = str;
    }

    /* JADX INFO: renamed from: a */
    private final void m4179a() {
        IBinder iBinder = (IBinder) this.f5686c;
        um3 um3Var = (um3) this.f5685b;
        synchronized (um3Var) {
            if (iBinder == null) {
                um3Var.m7775b("Null service connection");
                return;
            }
            try {
                um3Var.f12889c = new sy2(iBinder);
                um3Var.f12887a = 2;
                ((ScheduledExecutorService) um3Var.f12892f.f10440d).execute(new wk3(um3Var, 1));
            } catch (RemoteException e) {
                um3Var.m7775b(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m4180b() {
        wn3 wn3Var = (wn3) this.f5686c;
        um3 um3Var = (um3) this.f5685b;
        int i = wn3Var.f13985a;
        synchronized (um3Var) {
            SparseArray sparseArray = um3Var.f12891e;
            wn3 wn3Var2 = (wn3) sparseArray.get(i);
            if (wn3Var2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                wn3Var2.m8295c(new tm0("Timed out waiting for response", null));
                um3Var.m7777d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f5685b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        p000.ve2.f13345f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f5685b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r10.f5685b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m4181c() {
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                synchronized (((ve2) this.f5686c).f13347b) {
                    if (z) {
                        runnable = (Runnable) ((ve2) this.f5686c).f13347b.poll();
                        this.f5685b = runnable;
                        if (runnable == null) {
                            ((ve2) this.f5686c).f13348c = 1;
                        }
                    } else {
                        ve2 ve2Var = (ve2) this.f5686c;
                        if (ve2Var.f13348c != 4) {
                            ve2Var.f13349d++;
                            ve2Var.f13348c = 4;
                            z = true;
                            runnable = (Runnable) ((ve2) this.f5686c).f13347b.poll();
                            this.f5685b = runnable;
                            if (runnable == null) {
                                ((ve2) this.f5686c).f13348c = 1;
                            }
                        }
                    }
                }
                if (zInterrupted) {
                    break;
                } else {
                    return;
                }
                this.f5685b = null;
            } catch (Throwable th) {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        Thread.currentThread().interrupt();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x024c A[Catch: all -> 0x0249, TryCatch #3 {all -> 0x0249, blocks: (B:99:0x01ee, B:120:0x027f, B:102:0x01fc, B:104:0x021c, B:106:0x0228, B:111:0x0236, B:115:0x024c, B:119:0x0272, B:118:0x025b), top: B:194:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:117:0x025a  */
    /* JADX WARN: Code duplicated, block: B:118:0x025b A[Catch: all -> 0x0249, TryCatch #3 {all -> 0x0249, blocks: (B:99:0x01ee, B:120:0x027f, B:102:0x01fc, B:104:0x021c, B:106:0x0228, B:111:0x0236, B:115:0x024c, B:119:0x0272, B:118:0x025b), top: B:194:0x01ee }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        v92 v92Var;
        IAccountAccessor iAccountAccessor;
        int i = 6;
        ph2 ph2Var = null;
        str = null;
        String str = null;
        ph2Var = null;
        boolean z = false;
        boolean z2 = true;
        switch (this.f5684a) {
            case 0:
                RunnableC0065bc runnableC0065bc = (RunnableC0065bc) this.f5686c;
                Object obj = this.f5685b;
                boolean z3 = runnableC0065bc.f1236c.get();
                n73 n73Var = runnableC0065bc.f1238e;
                if (!z3) {
                    if (n73Var.f8274g != runnableC0065bc) {
                        if (n73Var.f8275h == runnableC0065bc) {
                            SystemClock.uptimeMillis();
                            n73Var.f8275h = null;
                            n73Var.m5568b();
                        }
                    } else if (!n73Var.f8270c) {
                        SystemClock.uptimeMillis();
                        n73Var.f8274g = null;
                        ye1 ye1Var = n73Var.f8268a;
                        if (ye1Var != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                ye1Var.m5122h(obj);
                            } else {
                                synchronized (ye1Var.f7389a) {
                                    z = ye1Var.f7394f == lp1.f7388k;
                                    ye1Var.f7394f = obj;
                                    break;
                                }
                                if (z) {
                                    C0011aa c0011aaM117D = C0011aa.m117D();
                                    RunnableC0479j1 runnableC0479j1 = ye1Var.f7398j;
                                    a60 a60Var = c0011aaM117D.f130q;
                                    if (a60Var.f74s == null) {
                                        synchronized (a60Var.f72q) {
                                            try {
                                                if (a60Var.f74s == null) {
                                                    a60Var.f74s = a60.m93D(Looper.getMainLooper());
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    a60Var.f74s.post(runnableC0479j1);
                                }
                            }
                        }
                    }
                    break;
                } else if (n73Var.f8275h == runnableC0065bc) {
                    SystemClock.uptimeMillis();
                    n73Var.f8275h = null;
                    n73Var.m5568b();
                }
                runnableC0065bc.f1235b = 3;
                return;
            case 1:
                try {
                    ((CyclicBarrier) this.f5685b).await(1000L, TimeUnit.MILLISECONDS);
                    ((CountDownLatch) this.f5686c).await();
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (BrokenBarrierException | TimeoutException unused2) {
                    return;
                }
            case 2:
                mw2 mw2Var = (mw2) this.f5685b;
                u30 u30Var = (u30) this.f5686c;
                TaskCompletionSource taskCompletionSource = mw2Var.f8079a;
                if (u30Var == null) {
                    taskCompletionSource.setResult(null);
                    return;
                }
                taskCompletionSource.setException(new v30("Firebase Database error: " + u30Var.f12628b));
                return;
            case 3:
                ((ir0) this.f5686c).accept(this.f5685b);
                return;
            case 4:
                ((C0464im) this.f5686c).m4160D((qh0) this.f5685b);
                return;
            case 5:
                synchronized (((fh1) ((io1) this.f5686c).f5686c).f3968i) {
                    try {
                        io1 io1Var = (io1) this.f5686c;
                        if (!((ph2) io1Var.f5685b).f10335b) {
                            fh1 fh1Var = (fh1) io1Var.f5686c;
                            fh1Var.f3974o = fh1Var.f3974o.m7953a((x92) this.f5685b);
                            fh1 fh1Var2 = (fh1) ((io1) this.f5686c).f5686c;
                            if (fh1Var2.m3080t(fh1Var2.f3974o)) {
                                y92 y92Var = ((fh1) ((io1) this.f5686c).f5686c).f3972m;
                                if (y92Var != null) {
                                    if (y92Var.f14803d.get() <= y92Var.f14801b) {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        fh1 fh1Var3 = (fh1) ((io1) this.f5686c).f5686c;
                                        v92Var = fh1Var3.f3974o;
                                        if (v92Var.f13224h) {
                                            v92Var = new v92(v92Var.f13218b, v92Var.f13219c, v92Var.f13220d, v92Var.f13222f, v92Var.f13223g, v92Var.f13217a, true, v92Var.f13221e);
                                        }
                                        fh1Var3.f3974o = v92Var;
                                        ((fh1) ((io1) this.f5686c).f5686c).f3982w = null;
                                    }
                                }
                                fh1 fh1Var4 = (fh1) ((io1) this.f5686c).f5686c;
                                ph2Var = new ph2(fh1Var4.f3968i);
                                fh1Var4.f3982w = ph2Var;
                            } else {
                                fh1 fh1Var5 = (fh1) ((io1) this.f5686c).f5686c;
                                v92Var = fh1Var5.f3974o;
                                if (v92Var.f13224h) {
                                    v92Var = new v92(v92Var.f13218b, v92Var.f13219c, v92Var.f13220d, v92Var.f13222f, v92Var.f13223g, v92Var.f13217a, true, v92Var.f13221e);
                                }
                                fh1Var5.f3974o = v92Var;
                                ((fh1) ((io1) this.f5686c).f5686c).f3982w = null;
                            }
                            z2 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z2) {
                    x92 x92Var = (x92) this.f5685b;
                    x92Var.f14299a.mo2736h(new ev1(14, (fh1) ((io1) this.f5686c).f5686c, x92Var, z));
                    ((x92) this.f5685b).f14299a.mo3070g(ak2.f301f.m242h("Unneeded hedging"));
                    return;
                } else {
                    if (ph2Var != null) {
                        fh1 fh1Var6 = (fh1) ((io1) this.f5686c).f5686c;
                        ph2Var.m6491l(fh1Var6.f3963d.schedule(new io1(i, fh1Var6, ph2Var), fh1Var6.f3966g.f1110b, TimeUnit.NANOSECONDS));
                    }
                    ((fh1) ((io1) this.f5686c).f5686c).m3078r((x92) this.f5685b);
                    return;
                }
            case 6:
                fh1 fh1Var7 = (fh1) this.f5686c;
                x92 x92VarM3076p = fh1Var7.m3076p(fh1Var7.f3974o.f13221e, false, true);
                if (x92VarM3076p == null) {
                    return;
                }
                ((fh1) this.f5686c).f3961b.execute(new io1(5, this, x92VarM3076p));
                return;
            case 7:
                ((fh1) ((ev1) this.f5686c).f3683c).f3980u.mo2833e((fn1) this.f5685b);
                return;
            case 8:
                fh1 fh1Var8 = (fh1) ((ev1) this.f5686c).f3683c;
                x92 x92Var2 = (x92) this.f5685b;
                an1 an1Var = fh1.f3951E;
                fh1Var8.m3078r(x92Var2);
                return;
            case 9:
                ((fh1) ((ev1) this.f5686c).f3683c).f3980u.mo2838k((ja2) this.f5685b);
                return;
            case 10:
                ((ba2) this.f5686c).f1224h = null;
                ((qw1) this.f5685b).run();
                return;
            case 11:
                try {
                    m4181c();
                    return;
                } catch (Error e) {
                    synchronized (((ve2) this.f5686c).f13347b) {
                        ((ve2) this.f5686c).f13348c = 1;
                        throw e;
                    }
                }
            case 12:
                p13 p13Var = (p13) ((sy2) this.f5686c).f12165c;
                String str2 = (String) this.f5685b;
                if (p13Var.f10076c) {
                    return;
                }
                p13Var.m6385e();
                if (p13Var.f10078e != null) {
                    p13Var.m6382b(str2);
                    return;
                }
                if (str2.length() <= 6) {
                    try {
                        int i2 = Integer.parseInt(str2);
                        if (i2 > 0) {
                            p13Var.m6384d(i2);
                        }
                    } catch (NumberFormatException unused3) {
                        p13Var.m6384d(1);
                        str = str2;
                    }
                    break;
                } else {
                    p13Var.m6384d(1);
                    str = str2;
                }
                if (str != null) {
                    p13Var.m6382b(str);
                    return;
                }
                return;
            case 13:
                p13 p13Var2 = (p13) ((sy2) this.f5686c).f12165c;
                k13 k13Var = (k13) this.f5685b;
                if (k13Var.getCause() == null || !(k13Var.getCause() instanceof EOFException)) {
                    p13Var2.f10083j.m7205p("WebSocket error.", k13Var, new Object[0]);
                } else {
                    p13Var2.f10083j.m7205p("WebSocket reached EOF.", null, new Object[0]);
                }
                p13.m6381a(p13Var2);
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                C0926uv c0926uv = (C0926uv) this.f5685b;
                pn1 pn1Var = (pn1) this.f5686c;
                az0 az0Var = (az0) pn1Var.f10398m;
                InterfaceC0558l6 interfaceC0558l6 = (InterfaceC0558l6) pn1Var.f10394c;
                v53 v53Var = (v53) az0Var.f1060j.get((C0864t6) pn1Var.f10395d);
                if (v53Var == null) {
                    return;
                }
                if (c0926uv.f13008b != 0) {
                    v53Var.m7916k(c0926uv, null);
                    return;
                }
                pn1Var.f10393b = true;
                if (interfaceC0558l6.mo4964c()) {
                    if (!pn1Var.f10393b || (iAccountAccessor = (IAccountAccessor) pn1Var.f10396e) == null) {
                        return;
                    }
                    ((AbstractC0679og) interfaceC0558l6).m5868h(iAccountAccessor, (Set) pn1Var.f10397f);
                    return;
                }
                try {
                    py0 py0Var = (py0) interfaceC0558l6;
                    ((AbstractC0679og) interfaceC0558l6).m5868h(null, py0Var.mo4964c() ? py0Var.f10588y : Collections.EMPTY_SET);
                    return;
                } catch (SecurityException e2) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
                    interfaceC0558l6.mo4492a("Failed to get service from broker.");
                    v53Var.m7916k(new C0926uv(10, null, null), null);
                    return;
                }
            case 15:
                ((zacm) this.f5686c).zae((w63) this.f5685b);
                return;
            case 16:
                hm0 hm0VarM3759f = hm0.m3759f((String) this.f5685b);
                ((gb3) hm0VarM3759f.m3764c(gb3.class)).getClass();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(hm0VarM3759f);
                if ((firebaseAuth.m1721e() != null) == true) {
                    Task taskMo981c = firebaseAuth.mo981c(true);
                    te3.f12361f.m2580d("Token refreshing started", new Object[0]);
                    taskMo981c.addOnFailureListener(new s82(this));
                    return;
                }
                return;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                m4179a();
                return;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                m4180b();
                return;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                ((nv0) this.f5685b).m5695a((FirebaseAuth) this.f5686c);
                return;
            default:
                FirebaseAuth firebaseAuth2 = (FirebaseAuth) this.f5685b;
                Iterator it = firebaseAuth2.f2395d.iterator();
                while (it.hasNext()) {
                    ((i31) it.next()).mo1305a((x71) this.f5686c);
                }
                Iterator it2 = firebaseAuth2.f2393b.iterator();
                if (it2.hasNext()) {
                    throw hl0.m3739d(it2);
                }
                return;
        }
    }

    public String toString() {
        String str;
        switch (this.f5684a) {
            case 11:
                Runnable runnable = (Runnable) this.f5685b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((ve2) this.f5686c).f13348c;
                if (i == 1) {
                    str = "IDLE";
                } else if (i == 2) {
                    str = "QUEUING";
                } else if (i != 3) {
                    str = i != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ io1(int i, Object obj, Object obj2, boolean z) {
        this.f5684a = i;
        this.f5685b = obj;
        this.f5686c = obj2;
    }

    public /* synthetic */ io1(int i, Object obj, Object obj2) {
        this.f5684a = i;
        this.f5686c = obj;
        this.f5685b = obj2;
    }

    public io1(ve2 ve2Var) {
        this.f5684a = 11;
        this.f5686c = ve2Var;
    }

    public io1(mw2 mw2Var, u30 u30Var, y30 y30Var) {
        this.f5684a = 2;
        this.f5685b = mw2Var;
        this.f5686c = u30Var;
    }
}
