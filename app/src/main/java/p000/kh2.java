package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class kh2 {

    /* JADX INFO: renamed from: a */
    public final sp1 f6788a = new sp1();

    /* JADX INFO: renamed from: b */
    public final C0777qv f6789b = new C0777qv(9);

    /* JADX INFO: renamed from: c */
    public final b02 f6790c = new b02(new jh2(2, null));

    public kh2(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m4783a() {
        return new Integer(((AtomicInteger) this.f6789b.f11180b).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kh2] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [sp1] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4784b(vt0 vt0Var, AbstractC0704ox abstractC0704ox) {
        hh2 hh2Var;
        sp1 sp1Var;
        qp1 qp1Var;
        if (abstractC0704ox instanceof hh2) {
            hh2Var = (hh2) abstractC0704ox;
            int i = hh2Var.f4988e;
            if ((i & Integer.MIN_VALUE) != 0) {
                hh2Var.f4988e = i - Integer.MIN_VALUE;
            } else {
                hh2Var = new hh2(this, abstractC0704ox);
            }
        } else {
            hh2Var = new hh2(this, abstractC0704ox);
        }
        Object objInvoke = hh2Var.f4986c;
        int i2 = hh2Var.f4988e;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (i2 == 0) {
                iw2.m4236H(objInvoke);
                hh2Var.f4984a = vt0Var;
                sp1 sp1Var2 = this.f6788a;
                hh2Var.f4985b = sp1Var2;
                hh2Var.f4988e = 1;
                Object objM7340d = sp1Var2.m7340d(hh2Var);
                sp1Var = sp1Var2;
                if (objM7340d != enumC0475iy) {
                }
                return enumC0475iy;
            }
            if (i2 == 1) {
                sp1 sp1Var3 = hh2Var.f4985b;
                vt0Var = (vt0) hh2Var.f4984a;
                iw2.m4236H(objInvoke);
                sp1Var = sp1Var3;
            } else {
                if (i2 != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qp1 qp1Var2 = (qp1) hh2Var.f4984a;
                iw2.m4236H(objInvoke);
                qp1Var = qp1Var2;
            }
            this = (sp1) qp1Var;
            this.m7343g(null);
            return objInvoke;
            hh2Var.f4984a = sp1Var;
            hh2Var.f4985b = null;
            hh2Var.f4988e = 2;
            objInvoke = vt0Var.invoke(hh2Var);
            qp1Var = sp1Var;
        } catch (Throwable th) {
            ((sp1) this).m7343g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m4785c(ju0 ju0Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        ih2 ih2Var;
        sp1 sp1Var;
        boolean z;
        Throwable th;
        if (abstractC0704ox instanceof ih2) {
            ih2Var = (ih2) abstractC0704ox;
            int i = ih2Var.f5567e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ih2Var.f5567e = i - Integer.MIN_VALUE;
            } else {
                ih2Var = new ih2(this, abstractC0704ox);
            }
        } else {
            ih2Var = new ih2(this, abstractC0704ox);
        }
        Object obj = ih2Var.f5565c;
        int i2 = ih2Var.f5567e;
        if (i2 != 0) {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ih2Var.f5564b;
            sp1Var = ih2Var.f5563a;
            try {
                iw2.m4236H(obj);
                if (z) {
                    sp1Var.m7343g(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    sp1Var.m7343g(null);
                }
                throw th;
            }
        }
        iw2.m4236H(obj);
        sp1 sp1Var2 = this.f6788a;
        boolean zM7341e = sp1Var2.m7341e();
        try {
            Object objValueOf = Boolean.valueOf(zM7341e);
            ih2Var.f5563a = sp1Var2;
            ih2Var.f5564b = zM7341e;
            ih2Var.f5567e = 1;
            Object objInvoke = ju0Var.invoke(objValueOf, ih2Var);
            Object obj2 = EnumC0475iy.f5865a;
            if (objInvoke == obj2) {
                return obj2;
            }
            sp1Var = sp1Var2;
            z = zM7341e;
            obj = objInvoke;
            if (z) {
                sp1Var.m7343g(null);
            }
            return obj;
        } catch (Throwable th3) {
            sp1Var = sp1Var2;
            z = zM7341e;
            th = th3;
            if (z) {
                sp1Var.m7343g(null);
            }
            throw th;
        }
    }
}
