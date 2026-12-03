package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ua0 implements ra0 {

    /* JADX INFO: renamed from: a */
    public static final ua0 f12714a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ ua0[] f12715b;

    static {
        ua0 ua0Var = new ua0("DISPOSED", 0);
        f12714a = ua0Var;
        f12715b = new ua0[]{ua0Var};
    }

    /* JADX INFO: renamed from: a */
    public static void m7665a(AtomicReference atomicReference) {
        ra0 ra0Var;
        ra0 ra0Var2 = (ra0) atomicReference.get();
        ua0 ua0Var = f12714a;
        if (ra0Var2 == ua0Var || (ra0Var = (ra0) atomicReference.getAndSet(ua0Var)) == ua0Var || ra0Var == null) {
            return;
        }
        ra0Var.mo724c();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7666d(ra0 ra0Var) {
        return ra0Var == f12714a;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m7667q(AtomicReference atomicReference, ra0 ra0Var) {
        while (true) {
            ra0 ra0Var2 = (ra0) atomicReference.get();
            if (ra0Var2 != f12714a) {
                while (!atomicReference.compareAndSet(ra0Var2, ra0Var)) {
                    if (atomicReference.get() != ra0Var2) {
                    }
                }
                return true;
            }
            if (ra0Var == null) {
                return false;
            }
            ra0Var.mo724c();
            return false;
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m7668s(AtomicReference atomicReference, ra0 ra0Var) {
        xk1.m8604v(ra0Var, "d is null");
        while (!atomicReference.compareAndSet(null, ra0Var)) {
            if (atomicReference.get() != null) {
                ra0Var.mo724c();
                if (atomicReference.get() == f12714a) {
                    return false;
                }
                AbstractC0694on.m6246n(new C0885tr("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m7669t(ra0 ra0Var, ra0 ra0Var2) {
        if (ra0Var2 == null) {
            AbstractC0694on.m6246n(new NullPointerException("next is null"));
            return false;
        }
        if (ra0Var == null) {
            return true;
        }
        ra0Var2.mo724c();
        AbstractC0694on.m6246n(new C0885tr("Disposable already set!"));
        return false;
    }

    public static ua0 valueOf(String str) {
        return (ua0) Enum.valueOf(ua0.class, str);
    }

    public static ua0[] values() {
        return (ua0[]) f12715b.clone();
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
    }
}
