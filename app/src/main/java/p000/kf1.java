package p000;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class kf1 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f6764a;

    /* JADX INFO: renamed from: b */
    public final boolean f6765b;

    /* JADX INFO: renamed from: c */
    public final int f6766c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f6767d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6760e = AtomicReferenceFieldUpdater.newUpdater(kf1.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ long f6763h = AbstractC0310ef.f3478a.objectFieldOffset(kf1.class.getDeclaredField("_next$volatile"));

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f6761f = AtomicLongFieldUpdater.newUpdater(kf1.class, "_state$volatile");

    /* JADX INFO: renamed from: g */
    public static final ji3 f6762g = new ji3("REMOVE_FROZEN", 5);

    public kf1(int i, boolean z) {
        this.f6764a = i;
        this.f6765b = z;
        int i2 = i - 1;
        this.f6766c = i2;
        this.f6767d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            C0933v1.m7860g("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        C0933v1.m7860g("Check failed.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m4773a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6761f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f6766c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.f6765b;
            AtomicReferenceArray atomicReferenceArray = this.f6767d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                kf1 kf1Var = this;
                if (f6761f.compareAndSet(kf1Var, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    kf1 kf1VarM4776d = kf1Var;
                    while ((atomicLongFieldUpdater.get(kf1VarM4776d) & 1152921504606846976L) != 0) {
                        kf1VarM4776d = kf1VarM4776d.m4776d();
                        AtomicReferenceArray atomicReferenceArray2 = kf1VarM4776d.f6767d;
                        int i4 = kf1VarM4776d.f6766c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof jf1) && ((jf1) obj2).f6170a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            kf1VarM4776d = null;
                        }
                        if (kf1VarM4776d == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = kf1Var;
            } else {
                int i5 = this.f6764a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final kf1 m4774b(long j) {
        kf1 kf1Var;
        while (true) {
            f6760e.getClass();
            Unsafe unsafe = AbstractC0310ef.f3478a;
            long j2 = f6763h;
            kf1 kf1Var2 = (kf1) unsafe.getObjectVolatile(this, j2);
            if (kf1Var2 != null) {
                return kf1Var2;
            }
            kf1 kf1Var3 = new kf1(this.f6764a * 2, this.f6765b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.f6766c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object jf1Var = this.f6767d.get(i4);
                if (jf1Var == null) {
                    jf1Var = new jf1(i);
                }
                kf1Var3.f6767d.set(kf1Var3.f6766c & i, jf1Var);
                i++;
            }
            f6761f.set(kf1Var3, (-1152921504606846977L) & j);
            while (true) {
                Unsafe unsafe2 = AbstractC0310ef.f3478a;
                kf1Var = this;
                if (unsafe2.compareAndSwapObject(kf1Var, f6763h, (Object) null, kf1Var3) || unsafe2.getObjectVolatile(kf1Var, j2) != null) {
                    break;
                }
                this = kf1Var;
            }
            this = kf1Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4775c() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6761f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            kf1 kf1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(kf1Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = kf1Var;
        }
    }

    /* JADX INFO: renamed from: d */
    public final kf1 m4776d() {
        long j;
        kf1 kf1Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6761f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                kf1Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            kf1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(kf1Var, j, j2)) {
                j = j2;
                break;
            }
            this = kf1Var;
        }
        return kf1Var.m4774b(j);
    }

    /* JADX INFO: renamed from: e */
    public final Object m4777e() {
        kf1 kf1VarM4776d = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6761f;
            long j = atomicLongFieldUpdater.get(kf1VarM4776d);
            if ((j & 1152921504606846976L) != 0) {
                return f6762g;
            }
            int i = (int) (j & 1073741823);
            int i2 = kf1VarM4776d.f6766c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) != i3) {
                AtomicReferenceArray atomicReferenceArray = kf1VarM4776d.f6767d;
                Object obj = atomicReferenceArray.get(i3);
                boolean z = kf1VarM4776d.f6765b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof jf1)) {
                    long j2 = (i + 1) & 1073741823;
                    if (f6761f.compareAndSet(kf1VarM4776d, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i3, null);
                        return obj;
                    }
                    kf1VarM4776d = this;
                    if (z) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(kf1VarM4776d);
                            int i4 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                kf1VarM4776d = kf1VarM4776d.m4776d();
                            } else {
                                kf1 kf1Var = kf1VarM4776d;
                                if (f6761f.compareAndSet(kf1Var, j3, (j3 & (-1073741824)) | j2)) {
                                    kf1Var.f6767d.set(i4 & kf1Var.f6766c, null);
                                    kf1VarM4776d = null;
                                } else {
                                    kf1VarM4776d = kf1Var;
                                }
                            }
                            if (kf1VarM4776d == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
