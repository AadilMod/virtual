package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class rj2 extends AbstractC0370g1 implements so0, av0, pj2, to0 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11570e = AtomicReferenceFieldUpdater.newUpdater(rj2.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f11571f = AbstractC0310ef.f3478a.objectFieldOffset(rj2.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    public int f11572d;

    public rj2(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX INFO: renamed from: D */
    public final Object m7037D() {
        ji3 ji3Var = ho3.f5104c;
        f11570e.getClass();
        Object objectVolatile = AbstractC0310ef.f3478a.getObjectVolatile(this, f11571f);
        if (objectVolatile == ji3Var) {
            return null;
        }
        return objectVolatile;
    }

    /* JADX INFO: renamed from: E */
    public final void m7038E(Object obj) {
        if (obj == null) {
            obj = ho3.f5104c;
        }
        m7039F(null, obj);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m7039F(Object obj, Object obj2) {
        int i;
        sj2[] sj2VarArr;
        ji3 ji3Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11570e;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !mb1.m5298b(obj3, obj)) {
                return false;
            }
            if (mb1.m5298b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.f11572d;
            if ((i2 & 1) != 0) {
                this.f11572d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.f11572d = i3;
            sj2[] sj2VarArr2 = (sj2[]) this.f4326c;
            while (true) {
                if (sj2VarArr2 != null) {
                    for (sj2 sj2Var : sj2VarArr2) {
                        if (sj2Var != null) {
                            AtomicReference atomicReference = sj2Var.f12017a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (ji3Var = by0.f1486d)) {
                                    break;
                                }
                                ji3 ji3Var2 = by0.f1485c;
                                if (obj4 != ji3Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, ji3Var2)) {
                                            ((C0464im) obj4).resumeWith(fu2.f4218a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, ji3Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f11572d;
                    if (i == i3) {
                        this.f11572d = i3 + 1;
                        return true;
                    }
                    sj2VarArr = (sj2[]) this.f4326c;
                }
                sj2VarArr2 = sj2VarArr;
                i3 = i;
            }
        }
    }

    @Override // p000.to0
    /* JADX INFO: renamed from: b */
    public final Object mo592b(Object obj, InterfaceC0659nx interfaceC0659nx) {
        m7038E(obj);
        return fu2.f4218a;
    }

    @Override // p000.av0
    /* JADX INFO: renamed from: g */
    public final so0 mo740g(InterfaceC1113zx interfaceC1113zx, int i, EnumC0839sj enumC0839sj) {
        return by0.m1247l(this, interfaceC1113zx, i, enumC0839sj);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cd A[Catch: all -> 0x003f, TryCatch #4 {all -> 0x003f, blocks: (B:14:0x0039, B:53:0x00c5, B:55:0x00cd, B:58:0x00d4, B:59:0x00d8, B:61:0x00db, B:71:0x00fc, B:74:0x010c, B:75:0x0128, B:81:0x0138, B:78:0x012f, B:80:0x0135, B:63:0x00e1, B:67:0x00e8, B:21:0x0052), top: B:111:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00db A[Catch: all -> 0x003f, TryCatch #4 {all -> 0x003f, blocks: (B:14:0x0039, B:53:0x00c5, B:55:0x00cd, B:58:0x00d4, B:59:0x00d8, B:61:0x00db, B:71:0x00fc, B:74:0x010c, B:75:0x0128, B:81:0x0138, B:78:0x012f, B:80:0x0135, B:63:0x00e1, B:67:0x00e8, B:21:0x0052), top: B:111:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb A[PHI: r1 r4 r5 r10 r11 r12
      0x00fb: PHI (r1v5 java.lang.Object) = (r1v11 java.lang.Object), (r1v14 java.lang.Object) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r4v14 c91) = (r4v16 c91), (r4v19 c91) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r5v1 int) = (r5v6 int), (r5v0 int) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r10v7 sj2) = (r10v9 sj2), (r10v12 sj2) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r11v4 to0) = (r11v6 to0), (r11v8 to0) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r12v5 rj2) = (r12v7 rj2), (r12v10 rj2) binds: [B:68:0x00f8, B:21:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x010b -> B:53:0x00c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public final java.lang.Object mo822t(p000.to0 r18, p000.AbstractC0704ox r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rj2.mo822t(to0, ox):java.lang.Object");
    }
}
