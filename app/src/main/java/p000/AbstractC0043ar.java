package p000;

import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ar */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0043ar {

    /* JADX INFO: renamed from: a */
    public static final Logger f941a = Logger.getLogger(AbstractC0043ar.class.getName());

    /* JADX INFO: renamed from: b */
    public static final boolean f942b;

    /* JADX INFO: renamed from: c */
    public static final mg3 f943c;

    static {
        f942b = !AbstractC0694on.m6247o(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        f943c = new mg3(4, "internal-stub-type", false);
    }

    /* JADX INFO: renamed from: a */
    public static void m608a(AbstractC0772qq abstractC0772qq, Throwable th) {
        try {
            abstractC0772qq.mo3387a(null, th);
        } catch (Error | RuntimeException e) {
            f941a.log(Level.SEVERE, "RuntimeException encountered while closing call", e);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new AssertionError(th);
        }
        throw ((Error) th);
    }

    /* JADX INFO: renamed from: b */
    public static C0995wq m609b(AbstractC0772qq abstractC0772qq, wj0 wj0Var) {
        C0995wq c0995wq = new C0995wq(abstractC0772qq);
        abstractC0772qq.mo3388e(new C1106zq(c0995wq), new fn1());
        abstractC0772qq.mo4980c(2);
        try {
            abstractC0772qq.mo4981d(wj0Var);
            abstractC0772qq.mo4979b();
            return c0995wq;
        } catch (Error | RuntimeException e) {
            m608a(abstractC0772qq, e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m610c(C0995wq c0995wq) {
        try {
            return c0995wq.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw ak2.f301f.m242h("Thread interrupted").m241g(e).m238a();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            wx0.m8388l(cause, "t");
            for (Throwable cause2 = cause; cause2 != null; cause2 = cause2.getCause()) {
                if (cause2 instanceof ck2) {
                    throw new fk2(((ck2) cause2).f1728a, null);
                }
                if (cause2 instanceof fk2) {
                    fk2 fk2Var = (fk2) cause2;
                    throw new fk2(fk2Var.f4016a, fk2Var.f4017b);
                }
            }
            throw ak2.f302g.m242h("unexpected exception").m241g(cause).m238a();
        }
    }
}
