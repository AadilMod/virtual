package p000;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Tasks;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b40 {
    private static final long IDLE_MS = 60000;
    private static volatile boolean connected;
    private static volatile boolean offsetKnown;
    private static volatile long serverOffset;
    public static final b40 INSTANCE = new b40();
    private static final eb1 instance$delegate = new io2(new C0294e(4));
    private static final eb1 idleHandler$delegate = new io2(new C0294e(5));
    private static final Runnable goIdle = new RunnableC0556l4(1);
    private static final CopyOnWriteArrayList<tt0> waiters = new CopyOnWriteArrayList<>();
    private static final Runnable reopen = new RunnableC0556l4(2);

    /* JADX INFO: renamed from: a */
    public static void m893a() {
        try {
            INSTANCE.getClass();
            rm0 rm0VarM900h = m900h();
            rm0VarM900h.m7049a();
            l72 l72Var = rm0VarM900h.f11599c;
            n72 n72Var = n72.f8266b;
            l72Var.m4996l(new j72(l72Var, 1));
        } catch (Throwable unused) {
        }
        connected = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m894b(AtomicBoolean atomicBoolean, C0430ho c0430ho, vt0 vt0Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            waiters.remove(c0430ho);
            vt0Var.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m895c(b40 b40Var) {
        b40Var.getClass();
        if (connected) {
            CopyOnWriteArrayList<tt0> copyOnWriteArrayList = waiters;
            List listM5442b0 = AbstractC0617ms.m5442b0(copyOnWriteArrayList);
            copyOnWriteArrayList.clear();
            Iterator it = listM5442b0.iterator();
            while (it.hasNext()) {
                try {
                    ((tt0) it.next()).invoke();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m899g() {
        return connected;
    }

    /* JADX INFO: renamed from: h */
    public static rm0 m900h() {
        Object objM4182a = ((io2) instance$delegate).m4182a();
        objM4182a.getClass();
        return (rm0) objM4182a;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m901i() {
        return offsetKnown;
    }

    /* JADX INFO: renamed from: j */
    public static long m902j() {
        return serverOffset;
    }

    /* JADX INFO: renamed from: k */
    public static String m903k(b40 b40Var, y30 y30Var) {
        String string;
        b40Var.getClass();
        m905m();
        Object objM7408b = ((t20) Tasks.await(y30Var.m8724c(), 15L, TimeUnit.SECONDS)).m7408b();
        String string2 = (objM7408b == null || (string = objM7408b.toString()) == null) ? null : al2.m275d0(string).toString();
        return string2 == null ? "" : string2;
    }

    /* JADX INFO: renamed from: l */
    public static long m904l() {
        return System.currentTimeMillis() + serverOffset;
    }

    /* JADX INFO: renamed from: m */
    public static void m905m() {
        try {
            rm0 rm0VarM900h = m900h();
            rm0VarM900h.m7049a();
            l72 l72Var = rm0VarM900h.f11599c;
            n72 n72Var = n72.f8266b;
            l72Var.m4996l(new j72(l72Var, 2));
        } catch (Throwable unused) {
        }
        eb1 eb1Var = idleHandler$delegate;
        Handler handler = (Handler) ((io2) eb1Var).m4182a();
        Runnable runnable = goIdle;
        handler.removeCallbacks(runnable);
        ((Handler) ((io2) eb1Var).m4182a()).postDelayed(runnable, IDLE_MS);
    }

    /* JADX INFO: renamed from: n */
    public static void m906n(long j, boolean z, vt0 vt0Var) {
        m900h();
        Handler handler = new Handler(Looper.getMainLooper());
        if (connected && !z) {
            m905m();
            handler.post(new a40(vt0Var, 0));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C0430ho c0430ho = new C0430ho(atomicBoolean, handler, vt0Var, 3);
        waiters.add(c0430ho);
        handler.postDelayed(new RunnableC0563lb(atomicBoolean, c0430ho, vt0Var, 5), j);
        eb1 eb1Var = idleHandler$delegate;
        ((Handler) ((io2) eb1Var).m4182a()).removeCallbacks(goIdle);
        ((Handler) ((io2) eb1Var).m4182a()).removeCallbacks(reopen);
        try {
            rm0 rm0VarM900h = m900h();
            rm0VarM900h.m7049a();
            l72 l72Var = rm0VarM900h.f11599c;
            n72 n72Var = n72.f8266b;
            l72Var.m4996l(new j72(l72Var, 1));
        } catch (Throwable unused) {
        }
        connected = false;
        ((Handler) ((io2) idleHandler$delegate).m4182a()).postDelayed(reopen, 300L);
    }
}
