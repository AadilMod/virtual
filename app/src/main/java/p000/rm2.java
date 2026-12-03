package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rm2 implements lm2 {

    /* JADX INFO: renamed from: a */
    public static final rm2 f11600a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ rm2[] f11601b;

    static {
        rm2 rm2Var = new rm2("CANCELLED", 0);
        f11600a = rm2Var;
        f11601b = new rm2[]{rm2Var};
    }

    /* JADX INFO: renamed from: a */
    public static void m7058a(AtomicReference atomicReference) {
        lm2 lm2Var;
        lm2 lm2Var2 = (lm2) atomicReference.get();
        rm2 rm2Var = f11600a;
        if (lm2Var2 == rm2Var || (lm2Var = (lm2) atomicReference.getAndSet(rm2Var)) == rm2Var || lm2Var == null) {
            return;
        }
        lm2Var.cancel();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7059c(AtomicReference atomicReference, lm2 lm2Var) {
        xk1.m8604v(lm2Var, "s is null");
        while (!atomicReference.compareAndSet(null, lm2Var)) {
            if (atomicReference.get() != null) {
                lm2Var.cancel();
                if (atomicReference.get() == f11600a) {
                    return false;
                }
                AbstractC0694on.m6246n(new C0885tr("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m7060q(long j) {
        if (j > 0) {
            return true;
        }
        AbstractC0694on.m6246n(new IllegalArgumentException(ky2.m4902c("n > 0 required but it was ", j)));
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m7061s(lm2 lm2Var, lm2 lm2Var2) {
        if (lm2Var2 == null) {
            AbstractC0694on.m6246n(new NullPointerException("next is null"));
            return false;
        }
        if (lm2Var == null) {
            return true;
        }
        lm2Var2.cancel();
        AbstractC0694on.m6246n(new C0885tr("Subscription already set!"));
        return false;
    }

    public static rm2 valueOf(String str) {
        return (rm2) Enum.valueOf(rm2.class, str);
    }

    public static rm2[] values() {
        return (rm2[]) f11601b.clone();
    }

    @Override // p000.lm2
    public final void cancel() {
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
    }
}
