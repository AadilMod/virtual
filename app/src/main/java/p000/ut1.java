package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class ut1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12983a = 1;

    /* JADX INFO: renamed from: b */
    public boolean f12984b;

    /* JADX INFO: renamed from: c */
    public final Object f12985c;

    /* JADX INFO: renamed from: d */
    public final Object f12986d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f12987e;

    public ut1(wt1 wt1Var, u21 u21Var) {
        this.f12987e = wt1Var;
        Level level = Level.FINE;
        this.f12985c = new te0(29);
        this.f12984b = true;
        this.f12986d = u21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ak2 ak2VarM242h;
        Executor executorUnconfigurableExecutorService;
        int iM1740a;
        switch (this.f12983a) {
            case 0:
                String name = Thread.currentThread().getName();
                Thread.currentThread().setName("OkHttpClientTransport");
                while (true) {
                    try {
                        boolean zM7614f = ((u21) this.f12986d).m7614f(this);
                        wt1 wt1Var = (wt1) this.f12987e;
                        if (!zM7614f) {
                            synchronized (wt1Var.f14074m) {
                                ak2VarM242h = ((wt1) this.f12987e).f14085x;
                                break;
                            }
                            if (ak2VarM242h == null) {
                                ak2VarM242h = ak2.f309n.m242h("End of stream or IOException");
                            }
                            ((wt1) this.f12987e).m8343s(0, ng0.INTERNAL_ERROR, ak2VarM242h);
                            try {
                                ((u21) this.f12986d).close();
                            } catch (IOException e) {
                                e = e;
                                wt1.f14040V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                            } catch (RuntimeException e2) {
                                if (!"bio == null".equals(e2.getMessage())) {
                                    throw e2;
                                }
                            }
                            break;
                        } else {
                            ma1 ma1Var = wt1Var.f14051J;
                            if (ma1Var != null) {
                                ma1Var.m5281a();
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            wt1 wt1Var2 = (wt1) this.f12987e;
                            ng0 ng0Var = ng0.PROTOCOL_ERROR;
                            ak2 ak2VarM241g = ak2.f308m.m242h("error in frame handler").m241g(th);
                            Map map = wt1.f14039U;
                            wt1Var2.m8343s(0, ng0Var, ak2VarM241g);
                            try {
                                ((u21) this.f12986d).close();
                            } catch (IOException e3) {
                                e = e3;
                                wt1.f14040V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                            } catch (RuntimeException e4) {
                                if (!"bio == null".equals(e4.getMessage())) {
                                    throw e4;
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                ((u21) this.f12986d).close();
                                break;
                            } catch (IOException e5) {
                                wt1.f14040V.log(Level.INFO, "Exception closing frame reader", (Throwable) e5);
                            } catch (RuntimeException e6) {
                                if (!"bio == null".equals(e6.getMessage())) {
                                    throw e6;
                                }
                            }
                            ((wt1) this.f12987e).f14071j.m6494o();
                            Thread.currentThread().setName(name);
                            throw th2;
                        }
                        break;
                    }
                    ((wt1) this.f12987e).f14071j.m6494o();
                    Thread.currentThread().setName(name);
                    return;
                }
            default:
                Intent intent = (Intent) this.f12985c;
                Context context = (Context) this.f12986d;
                boolean z = this.f12984b;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f12987e;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        int iIntValue = 500;
                        if (intent.getExtras() != null) {
                            C0922ur c0922ur = new C0922ur(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.f2433b;
                                    executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new aq1("pscm-ack-executor"));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.f2433b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                                break;
                            }
                            executorUnconfigurableExecutorService.execute(new RunnableC0624mz(context, c0922ur, countDownLatch, 13));
                            try {
                                iIntValue = ((Integer) Tasks.await(new C0097c8(context, 1).m1344u(intent))).intValue();
                            } catch (InterruptedException | ExecutionException e7) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e7);
                            }
                            try {
                                if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e8) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e8.toString()));
                            }
                        }
                        iM1740a = iIntValue;
                        break;
                    } else {
                        iM1740a = FirebaseInstanceIdReceiver.m1740a(intent2);
                    }
                    if (z && pendingResult != null) {
                        pendingResult.setResultCode(iM1740a);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th4;
                }
        }
    }

    public /* synthetic */ ut1(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.f12985c = intent;
        this.f12986d = context;
        this.f12984b = z;
        this.f12987e = pendingResult;
    }
}
