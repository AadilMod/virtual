package p000;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: wq */
/* JADX INFO: loaded from: classes.dex */
public final class C0995wq extends AbstractFutureC0478j0 {

    /* JADX INFO: renamed from: n */
    public final AbstractC0772qq f14015n;

    public C0995wq(AbstractC0772qq abstractC0772qq) {
        this.f14015n = abstractC0772qq;
    }

    /* JADX INFO: renamed from: d */
    public static void m8304d(C0995wq c0995wq, boolean z) {
        for (C0443i0 c0443i0Mo810B = AbstractFutureC0478j0.f5908m.mo810B(c0995wq); c0443i0Mo810B != null; c0443i0Mo810B = c0443i0Mo810B.f5302b) {
            Thread thread = c0443i0Mo810B.f5301a;
            if (thread != null) {
                c0443i0Mo810B.f5301a = null;
                LockSupport.unpark(thread);
            }
        }
        if (z) {
            c0995wq.f14015n.mo3387a("GrpcFuture was cancelled", null);
        }
        C0001a0 c0001a0Mo809A = AbstractFutureC0478j0.f5908m.mo809A(c0995wq);
        C0001a0 c0001a0 = null;
        while (c0001a0Mo809A != null) {
            C0001a0 c0001a1 = c0001a0Mo809A.f2a;
            c0001a0Mo809A.f2a = c0001a0;
            c0001a0 = c0001a0Mo809A;
            c0001a0Mo809A = c0001a1;
        }
        if (c0001a0 != null) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m8305e(Object obj) throws ExecutionException {
        if (obj instanceof C1005x) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((C1005x) obj).f14164a);
            throw cancellationException;
        }
        if (obj instanceof C1079z) {
            throw new ExecutionException(((C1079z) obj).f15185a);
        }
        if (obj == AbstractFutureC0478j0.f5905d) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m8306f(C0995wq c0995wq) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = c0995wq.get();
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

    /* JADX INFO: renamed from: b */
    public final void m8307b(StringBuilder sb) {
        try {
            Object objM8306f = m8306f(this);
            sb.append("SUCCESS, result=[");
            m8308c(sb, objM8306f);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8308c(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C1005x c1005x;
        Object obj = this.f5909a;
        if (obj != null) {
            return false;
        }
        if (AbstractFutureC0478j0.f5907f) {
            c1005x = new C1005x(z, new CancellationException("Future.cancel() was called."));
        } else {
            c1005x = z ? C1005x.f14162b : C1005x.f14163c;
            Objects.requireNonNull(c1005x);
        }
        if (!AbstractFutureC0478j0.f5908m.mo813c(this, obj, c1005x)) {
            return false;
        }
        m8304d(this, z);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        C0443i0 c0443i0 = C0443i0.f5300c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5909a;
        if (obj != null) {
            return m8305e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0443i0 c0443i1 = this.f5911c;
            if (c0443i1 != c0443i0) {
                C0443i0 c0443i2 = new C0443i0();
                while (true) {
                    wx0 wx0Var = AbstractFutureC0478j0.f5908m;
                    wx0Var.mo811I(c0443i2, c0443i1);
                    if (wx0Var.mo814d(this, c0443i1, c0443i2)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m4324a(c0443i2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5909a;
                            if (obj2 != null) {
                                return m8305e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m4324a(c0443i2);
                        break;
                    }
                    long j4 = j3;
                    c0443i1 = this.f5911c;
                    if (c0443i1 != c0443i0) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.f5909a;
            Objects.requireNonNull(obj3);
            return m8305e(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.f5909a;
            if (obj4 != null) {
                return m8305e(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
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
        return this.f5909a instanceof C1005x;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5909a != null;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.f5909a instanceof C1005x) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m8307b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                y90 y90VarM8980u = yx0.m8980u(this);
                y90VarM8980u.m8760d(this.f14015n, "clientCall");
                string = y90VarM8980u.toString();
                if (AbstractC0694on.m6247o(string)) {
                    string = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                string = "Exception thrown from implementation: " + th.getClass();
            }
            if (string != null) {
                sb.append(", info=[");
                sb.append(string);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m8307b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C0443i0 c0443i0 = C0443i0.f5300c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5909a;
            if (obj2 != null) {
                return m8305e(obj2);
            }
            C0443i0 c0443i1 = this.f5911c;
            if (c0443i1 != c0443i0) {
                C0443i0 c0443i2 = new C0443i0();
                do {
                    wx0 wx0Var = AbstractFutureC0478j0.f5908m;
                    wx0Var.mo811I(c0443i2, c0443i1);
                    if (wx0Var.mo814d(this, c0443i1, c0443i2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5909a;
                            } else {
                                m4324a(c0443i2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m8305e(obj);
                    }
                    c0443i1 = this.f5911c;
                } while (c0443i1 != c0443i0);
            }
            Object obj3 = this.f5909a;
            Objects.requireNonNull(obj3);
            return m8305e(obj3);
        }
        throw new InterruptedException();
    }
}
