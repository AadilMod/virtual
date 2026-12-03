package p000;

/* JADX INFO: loaded from: classes.dex */
public final class x20 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qp1 f14211a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t52 f14212b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ w52 f14213c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ s30 f14214d;

    public x20(qp1 qp1Var, t52 t52Var, w52 w52Var, s30 s30Var) {
        this.f14211a = qp1Var;
        this.f14212b = t52Var;
        this.f14213c = w52Var;
        this.f14214d = s30Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00aa, B:37:0x00b2), top: B:53:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m8445a(n20 n20Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        w20 w20Var;
        t52 t52Var;
        w52 w52Var;
        s30 s30Var;
        qp1 qp1Var;
        ju0 ju0Var;
        qp1 qp1Var2;
        qp1 qp1Var3;
        w52 w52Var2;
        Object obj;
        qp1 qp1Var4;
        if (abstractC0704ox instanceof w20) {
            w20Var = (w20) abstractC0704ox;
            int i = w20Var.f13699n;
            if ((i & Integer.MIN_VALUE) != 0) {
                w20Var.f13699n = i - Integer.MIN_VALUE;
            } else {
                w20Var = new w20(this, abstractC0704ox);
            }
        } else {
            w20Var = new w20(this, abstractC0704ox);
        }
        Object obj2 = w20Var.f13697f;
        int i2 = w20Var.f13699n;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (i2 == 0) {
                iw2.m4236H(obj2);
                w20Var.f13692a = n20Var;
                qp1 qp1Var5 = this.f14211a;
                w20Var.f13693b = qp1Var5;
                t52Var = this.f14212b;
                w20Var.f13694c = t52Var;
                w52Var = this.f14213c;
                w20Var.f13695d = w52Var;
                s30Var = this.f14214d;
                w20Var.f13696e = s30Var;
                w20Var.f13699n = 1;
                sp1 sp1Var = (sp1) qp1Var5;
                Object objM7340d = sp1Var.m7340d(w20Var);
                ju0Var = n20Var;
                qp1Var = sp1Var;
                if (objM7340d != enumC0475iy) {
                }
                return enumC0475iy;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = w20Var.f13694c;
                    w52Var2 = (w52) w20Var.f13693b;
                    qp1Var2 = (qp1) w20Var.f13692a;
                    try {
                        iw2.m4236H(obj2);
                        qp1Var4 = qp1Var2;
                        w52Var2.f13714a = obj;
                        qp1Var2 = qp1Var4;
                        Object obj3 = w52Var2.f13714a;
                        ((sp1) qp1Var2).m7343g(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        ((sp1) qp1Var2).m7343g(null);
                        throw th;
                    }
                }
                s30Var = (s30) w20Var.f13694c;
                w52Var2 = (w52) w20Var.f13693b;
                qp1Var3 = (qp1) w20Var.f13692a;
                try {
                    iw2.m4236H(obj2);
                    qp1Var3 = qp1Var3;
                    if (!mb1.m5298b(obj2, w52Var2.f13714a)) {
                        w20Var.f13692a = qp1Var3;
                        w20Var.f13693b = w52Var2;
                        w20Var.f13694c = obj2;
                        w20Var.f13699n = 3;
                        if (s30Var.m7169i(obj2, false, w20Var) != enumC0475iy) {
                            obj = obj2;
                            qp1Var4 = qp1Var3;
                            w52Var2.f13714a = obj;
                            qp1Var2 = qp1Var4;
                        }
                        return enumC0475iy;
                    }
                    qp1Var2 = qp1Var3;
                    Object obj4 = w52Var2.f13714a;
                    ((sp1) qp1Var2).m7343g(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    qp1Var2 = qp1Var3;
                    ((sp1) qp1Var2).m7343g(null);
                    throw th;
                }
            }
            s30Var = w20Var.f13696e;
            w52 w52Var3 = w20Var.f13695d;
            t52Var = (t52) w20Var.f13694c;
            qp1 qp1Var6 = (qp1) w20Var.f13693b;
            ju0 ju0Var2 = (ju0) w20Var.f13692a;
            iw2.m4236H(obj2);
            w52Var = w52Var3;
            ju0Var = ju0Var2;
            qp1Var = qp1Var6;
            if (t52Var.f12256a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = w52Var.f13714a;
            w20Var.f13692a = qp1Var;
            w20Var.f13693b = w52Var;
            w20Var.f13694c = s30Var;
            w20Var.f13695d = null;
            w20Var.f13696e = null;
            w20Var.f13699n = 2;
            Object objInvoke = ju0Var.invoke(obj5, w20Var);
            if (objInvoke != enumC0475iy) {
                qp1Var3 = qp1Var;
                obj2 = objInvoke;
                w52Var2 = w52Var;
                if (!mb1.m5298b(obj2, w52Var2.f13714a)) {
                    w20Var.f13692a = qp1Var3;
                    w20Var.f13693b = w52Var2;
                    w20Var.f13694c = obj2;
                    w20Var.f13699n = 3;
                    if (s30Var.m7169i(obj2, false, w20Var) != enumC0475iy) {
                        obj = obj2;
                        qp1Var4 = qp1Var3;
                        w52Var2.f13714a = obj;
                        qp1Var2 = qp1Var4;
                    }
                } else {
                    qp1Var2 = qp1Var3;
                }
                Object obj6 = w52Var2.f13714a;
                ((sp1) qp1Var2).m7343g(null);
                return obj6;
            }
            return enumC0475iy;
        } catch (Throwable th3) {
            th = th3;
            qp1Var2 = qp1Var;
            ((sp1) qp1Var2).m7343g(null);
            throw th;
        }
    }
}
