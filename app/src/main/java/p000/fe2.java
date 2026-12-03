package p000;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class fe2 {

    /* JADX INFO: renamed from: a */
    public static final de2 f3905a = new de2(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b */
    public static final int f3906b;

    /* JADX INFO: renamed from: c */
    public static final AtomicReference[] f3907c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f3906b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f3907c = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m3052a(de2 de2Var) {
        de2Var.getClass();
        if (de2Var.f2969f != null || de2Var.f2970g != null) {
            pt1.m6581o("Failed requirement.");
            return;
        }
        if (de2Var.f2967d) {
            return;
        }
        AtomicReference atomicReference = f3907c[(int) (Thread.currentThread().getId() & (((long) f3906b) - 1))];
        de2 de2Var2 = f3905a;
        de2 de2Var3 = (de2) atomicReference.getAndSet(de2Var2);
        if (de2Var3 == de2Var2) {
            return;
        }
        int i = de2Var3 != null ? de2Var3.f2966c : 0;
        if (i >= 65536) {
            atomicReference.set(de2Var3);
            return;
        }
        de2Var.f2969f = de2Var3;
        de2Var.f2965b = 0;
        de2Var.f2966c = i + 8192;
        atomicReference.set(de2Var);
    }

    /* JADX INFO: renamed from: b */
    public static final de2 m3053b() {
        AtomicReference atomicReference = f3907c[(int) (Thread.currentThread().getId() & (((long) f3906b) - 1))];
        de2 de2Var = f3905a;
        de2 de2Var2 = (de2) atomicReference.getAndSet(de2Var);
        if (de2Var2 == de2Var) {
            return new de2();
        }
        if (de2Var2 == null) {
            atomicReference.set(null);
            return new de2();
        }
        atomicReference.set(de2Var2.f2969f);
        de2Var2.f2969f = null;
        de2Var2.f2966c = 0;
        return de2Var2;
    }
}
