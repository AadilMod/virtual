package p000;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFutureC0296e1 implements Future {

    /* JADX INFO: renamed from: d */
    public static final boolean f3269d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f3270e = Logger.getLogger(AbstractFutureC0296e1.class.getName());

    /* JADX INFO: renamed from: f */
    public static final zx0 f3271f;

    /* JADX INFO: renamed from: m */
    public static final Object f3272m;

    /* JADX INFO: renamed from: a */
    public volatile Object f3273a;

    /* JADX INFO: renamed from: b */
    public volatile C0002a1 f3274b;

    /* JADX INFO: renamed from: c */
    public volatile C0260d1 f3275c;

    static {
        zx0 c0090c1;
        try {
            c0090c1 = new C0054b1(AtomicReferenceFieldUpdater.newUpdater(C0260d1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0260d1.class, C0260d1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0296e1.class, C0260d1.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0296e1.class, C0002a1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0296e1.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0090c1 = new C0090c1();
        }
        f3271f = c0090c1;
        if (th != null) {
            f3270e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f3272m = new Object();
    }

    /* JADX INFO: renamed from: d */
    public static void m2493d(AbstractFutureC0296e1 abstractFutureC0296e1) {
        C0260d1 c0260d1;
        C0002a1 c0002a1;
        do {
            c0260d1 = abstractFutureC0296e1.f3275c;
        } while (!f3271f.mo833d(abstractFutureC0296e1, c0260d1, C0260d1.f2804c));
        while (c0260d1 != null) {
            Thread thread = c0260d1.f2805a;
            if (thread != null) {
                c0260d1.f2805a = null;
                LockSupport.unpark(thread);
            }
            c0260d1 = c0260d1.f2806b;
        }
        abstractFutureC0296e1.mo1315c();
        do {
            c0002a1 = abstractFutureC0296e1.f3274b;
        } while (!f3271f.mo831b(abstractFutureC0296e1, c0002a1));
        C0002a1 c0002a2 = null;
        while (c0002a1 != null) {
            C0002a1 c0002a3 = c0002a1.f8a;
            c0002a1.f8a = c0002a2;
            c0002a2 = c0002a1;
            c0002a1 = c0002a3;
        }
        while (c0002a2 != null) {
            c0002a2 = c0002a2.f8a;
            try {
                throw null;
            } catch (RuntimeException e) {
                f3270e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static Object m2494q(Object obj) throws ExecutionException {
        if (obj instanceof C1006x0) {
            Throwable th = ((C1006x0) obj).f14168b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C1080z0) {
            throw new ExecutionException(((C1080z0) obj).f15186a);
        }
        if (obj == f3272m) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: s */
    public static Object m2495s(AbstractFutureC0296e1 abstractFutureC0296e1) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = abstractFutureC0296e1.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m2496a(StringBuilder sb) {
        try {
            Object objM2495s = m2495s(this);
            sb.append("SUCCESS, result=[");
            sb.append(objM2495s == this ? "this future" : String.valueOf(objM2495s));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C1006x0 c1006x0;
        Object obj = this.f3273a;
        if (obj == null) {
            if (f3269d) {
                c1006x0 = new C1006x0(new CancellationException("Future.cancel() was called."), z);
            } else {
                c1006x0 = z ? C1006x0.f14165c : C1006x0.f14166d;
            }
            if (f3271f.mo832c(this, obj, c1006x0)) {
                m2493d(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C0260d1 c0260d1 = C0260d1.f2804c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f3273a;
        if (obj != null) {
            return m2494q(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0260d1 c0260d2 = this.f3275c;
            if (c0260d2 != c0260d1) {
                C0260d1 c0260d3 = new C0260d1();
                while (true) {
                    zx0 zx0Var = f3271f;
                    zx0Var.mo834t(c0260d3, c0260d2);
                    if (zx0Var.mo833d(this, c0260d2, c0260d3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m2497t(c0260d3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f3273a;
                            if (obj2 != null) {
                                return m2494q(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m2497t(c0260d3);
                        break;
                    }
                    c0260d2 = this.f3275c;
                    if (c0260d2 == c0260d1) {
                    }
                }
            }
            return m2494q(this.f3273a);
        }
        while (nanos > 0) {
            Object obj3 = this.f3273a;
            if (obj3 != null) {
                return m2494q(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(li2.m5068i(strConcat, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3273a instanceof C1006x0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3273a != null;
    }

    /* JADX INFO: renamed from: t */
    public final void m2497t(C0260d1 c0260d1) {
        c0260d1.f2805a = null;
        while (true) {
            C0260d1 c0260d2 = this.f3275c;
            if (c0260d2 == C0260d1.f2804c) {
                return;
            }
            C0260d1 c0260d3 = null;
            while (c0260d2 != null) {
                C0260d1 c0260d4 = c0260d2.f2806b;
                if (c0260d2.f2805a != null) {
                    c0260d3 = c0260d2;
                } else if (c0260d3 != null) {
                    c0260d3.f2806b = c0260d4;
                    if (c0260d3.f2805a == null) {
                    }
                } else if (!f3271f.mo833d(this, c0260d2, c0260d4)) {
                }
                c0260d2 = c0260d4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3273a instanceof C1006x0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m2496a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m2496a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void mo1315c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C0260d1 c0260d1 = C0260d1.f2804c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3273a;
            if (obj2 != null) {
                return m2494q(obj2);
            }
            C0260d1 c0260d2 = this.f3275c;
            if (c0260d2 != c0260d1) {
                C0260d1 c0260d3 = new C0260d1();
                do {
                    zx0 zx0Var = f3271f;
                    zx0Var.mo834t(c0260d3, c0260d2);
                    if (zx0Var.mo833d(this, c0260d2, c0260d3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3273a;
                            } else {
                                m2497t(c0260d3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m2494q(obj);
                    }
                    c0260d2 = this.f3275c;
                } while (c0260d2 != c0260d1);
            }
            return m2494q(this.f3273a);
        }
        throw new InterruptedException();
    }
}
