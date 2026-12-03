package p000;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s30 implements u20 {

    /* JADX INFO: renamed from: a */
    public final kl0 f11787a;

    /* JADX INFO: renamed from: b */
    public final b02 f11788b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0440hy f11789c;

    /* JADX INFO: renamed from: f */
    public int f11792f;

    /* JADX INFO: renamed from: m */
    public jj2 f11793m;

    /* JADX INFO: renamed from: o */
    public final if2 f11795o;

    /* JADX INFO: renamed from: r */
    public final if2 f11798r;

    /* JADX INFO: renamed from: d */
    public final b02 f11790d = new b02(new C0575ln(this, null));

    /* JADX INFO: renamed from: e */
    public final sp1 f11791e = new sp1();

    /* JADX INFO: renamed from: n */
    public final w73 f11794n = new w73(13);

    /* JADX INFO: renamed from: p */
    public final io2 f11796p = new io2(new z20(this, 1));

    /* JADX INFO: renamed from: q */
    public final io2 f11797q = new io2(new z20(this, 0));

    public s30(kl0 kl0Var, List list, b02 b02Var, InterfaceC0440hy interfaceC0440hy) {
        this.f11787a = kl0Var;
        this.f11788b = b02Var;
        this.f11789c = interfaceC0440hy;
        this.f11795o = new if2(this, list);
        this.f11798r = new if2(interfaceC0440hy, new p30(this), new k20(this, null, 2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m7161a(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        g30 g30Var;
        sp1 sp1Var;
        if (abstractC0704ox instanceof g30) {
            g30Var = (g30) abstractC0704ox;
            int i = g30Var.f4346e;
            if ((i & Integer.MIN_VALUE) != 0) {
                g30Var.f4346e = i - Integer.MIN_VALUE;
            } else {
                g30Var = new g30(s30Var, abstractC0704ox);
            }
        } else {
            g30Var = new g30(s30Var, abstractC0704ox);
        }
        Object obj = g30Var.f4344c;
        int i2 = g30Var.f4346e;
        if (i2 == 0) {
            iw2.m4236H(obj);
            sp1Var = s30Var.f11791e;
            g30Var.f4342a = s30Var;
            g30Var.f4343b = sp1Var;
            g30Var.f4346e = 1;
            Object objM7340d = sp1Var.m7340d(g30Var);
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (objM7340d == enumC0475iy) {
                return enumC0475iy;
            }
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sp1 sp1Var2 = g30Var.f4343b;
            s30 s30Var2 = g30Var.f4342a;
            iw2.m4236H(obj);
            sp1Var = sp1Var2;
            s30Var = s30Var2;
        }
        try {
            int i3 = s30Var.f11792f - 1;
            s30Var.f11792f = i3;
            if (i3 == 0) {
                jj2 jj2Var = s30Var.f11793m;
                if (jj2Var != null) {
                    jj2Var.cancel(null);
                }
                s30Var.f11793m = null;
            }
            return fu2.f4218a;
        } finally {
            sp1Var.m7343g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r9 == r6) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b3, code lost:
    
        if (r9 == r6) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [s30] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [s30] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7162b(s30 s30Var, xl1 xl1Var, AbstractC0704ox abstractC0704ox) {
        h30 h30Var;
        C0581lt c0581lt;
        ?? r9;
        ju0 ju0Var;
        InterfaceC1113zx interfaceC1113zx;
        Object objM4784b;
        ?? r10;
        if (abstractC0704ox instanceof h30) {
            h30Var = (h30) abstractC0704ox;
            int i = h30Var.f4814f;
            if ((i & Integer.MIN_VALUE) != 0) {
                h30Var.f4814f = i - Integer.MIN_VALUE;
            } else {
                h30Var = new h30(s30Var, abstractC0704ox);
            }
        } else {
            h30Var = new h30(s30Var, abstractC0704ox);
        }
        Object e92Var = h30Var.f4812d;
        int i2 = h30Var.f4814f;
        boolean z = true;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (i2 != 0) {
                try {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            C0581lt c0581lt2 = h30Var.f4811c;
                            s30 s30Var2 = h30Var.f4810b;
                            xl1 xl1Var2 = (xl1) h30Var.f4809a;
                            iw2.m4236H(e92Var);
                            c0581lt = c0581lt2;
                            r9 = s30Var2;
                            xl1Var = xl1Var2;
                        } else if (i2 != 3) {
                            C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    InterfaceC0544kt interfaceC0544kt = (InterfaceC0544kt) h30Var.f4809a;
                    iw2.m4236H(e92Var);
                    r10 = interfaceC0544kt;
                } catch (Throwable th) {
                    th = th;
                    e92Var = new e92(th);
                    r10 = s30Var;
                }
                Throwable thM3010a = f92.m3010a(e92Var);
                C0581lt c0581lt3 = (C0581lt) r10;
                if (thM3010a == null) {
                    c0581lt3.m6689C(e92Var);
                } else {
                    c0581lt3.m5141U(thM3010a);
                }
                return fu2.f4218a;
            }
            iw2.m4236H(e92Var);
            c0581lt = xl1Var.f14486b;
            try {
                oj2 oj2VarM8165t = s30Var.f11794n.m8165t();
                if (oj2VarM8165t instanceof a20) {
                    ju0 ju0Var2 = xl1Var.f14485a;
                    InterfaceC1113zx interfaceC1113zx2 = xl1Var.f14488d;
                    h30Var.f4809a = c0581lt;
                    h30Var.f4814f = 1;
                    try {
                        objM4784b = s30Var.m7166f().m4784b(new o30((s30) s30Var, interfaceC1113zx2, ju0Var2, (InterfaceC0659nx) null), h30Var);
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        s30Var = c0581lt;
                        e92Var = new e92(th);
                        r10 = s30Var;
                    }
                } else {
                    if (!(oj2VarM8165t instanceof g42)) {
                        z = oj2VarM8165t instanceof yt2;
                    }
                    if (!z) {
                        if (oj2VarM8165t instanceof am0) {
                            throw ((am0) oj2VarM8165t).f330b;
                        }
                        throw new C0961vt(5);
                    }
                    if (oj2VarM8165t != xl1Var.f14487c) {
                        oj2VarM8165t.getClass();
                        throw ((g42) oj2VarM8165t).f4359b;
                    }
                    h30Var.f4809a = xl1Var;
                    h30Var.f4810b = s30Var;
                    h30Var.f4811c = c0581lt;
                    h30Var.f4814f = 2;
                    Object objM7167g = s30Var.m7167g(h30Var);
                    r9 = s30Var;
                    if (objM7167g == enumC0475iy) {
                    }
                }
                return enumC0475iy;
            } catch (Throwable th3) {
                th = th3;
                s30Var = c0581lt;
                e92Var = new e92(th);
                r10 = s30Var;
            }
            objM4784b = r9.m7166f().m4784b(new o30((s30) r9, interfaceC1113zx, ju0Var, (InterfaceC0659nx) null), h30Var);
        } catch (Throwable th4) {
            th = th4;
            th = th;
            s30Var = c0581lt;
            e92Var = new e92(th);
            r10 = s30Var;
        }
        ju0Var = xl1Var.f14485a;
        interfaceC1113zx = xl1Var.f14488d;
        h30Var.f4809a = c0581lt;
        h30Var.f4810b = null;
        h30Var.f4811c = null;
        h30Var.f4814f = 3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m7163c(s30 s30Var, AbstractC0704ox abstractC0704ox) {
        i30 i30Var;
        sp1 sp1Var;
        if (abstractC0704ox instanceof i30) {
            i30Var = (i30) abstractC0704ox;
            int i = i30Var.f5351e;
            if ((i & Integer.MIN_VALUE) != 0) {
                i30Var.f5351e = i - Integer.MIN_VALUE;
            } else {
                i30Var = new i30(s30Var, abstractC0704ox);
            }
        } else {
            i30Var = new i30(s30Var, abstractC0704ox);
        }
        Object obj = i30Var.f5349c;
        int i2 = i30Var.f5351e;
        int i3 = 1;
        InterfaceC0659nx interfaceC0659nx = null;
        if (i2 == 0) {
            iw2.m4236H(obj);
            sp1Var = s30Var.f11791e;
            i30Var.f5347a = s30Var;
            i30Var.f5348b = sp1Var;
            i30Var.f5351e = 1;
            Object objM7340d = sp1Var.m7340d(i30Var);
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (objM7340d == enumC0475iy) {
                return enumC0475iy;
            }
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sp1 sp1Var2 = i30Var.f5348b;
            s30 s30Var2 = i30Var.f5347a;
            iw2.m4236H(obj);
            sp1Var = sp1Var2;
            s30Var = s30Var2;
        }
        try {
            int i4 = s30Var.f11792f + 1;
            s30Var.f11792f = i4;
            if (i4 == 1) {
                s30Var.f11793m = xx0.m8682k(s30Var.f11789c, new a30(s30Var, interfaceC0659nx, i3));
            }
            return fu2.f4218a;
        } finally {
            sp1Var.m7343g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m7164d(s30 s30Var, boolean z, InterfaceC0659nx interfaceC0659nx) throws Throwable {
        k30 k30Var;
        s30 s30Var2;
        oj2 oj2Var;
        s30 s30Var3;
        wv1 wv1Var;
        oj2 oj2Var2;
        if (interfaceC0659nx instanceof k30) {
            k30Var = (k30) interfaceC0659nx;
            int i = k30Var.f6503f;
            if ((i & Integer.MIN_VALUE) != 0) {
                k30Var.f6503f = i - Integer.MIN_VALUE;
            } else {
                k30Var = new k30(s30Var, interfaceC0659nx);
            }
        } else {
            k30Var = new k30(s30Var, interfaceC0659nx);
        }
        Object objM4785c = k30Var.f6501d;
        int i2 = k30Var.f6503f;
        InterfaceC0659nx interfaceC0659nx2 = null;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (i2 == 0) {
            iw2.m4236H(objM4785c);
            oj2 oj2VarM8165t = s30Var.f11794n.m8165t();
            if (oj2VarM8165t instanceof yt2) {
                C0933v1.m7860g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            kh2 kh2VarM7166f = s30Var.m7166f();
            k30Var.f6498a = s30Var;
            k30Var.f6499b = oj2VarM8165t;
            k30Var.f6500c = z;
            k30Var.f6503f = 1;
            Integer numM4783a = kh2VarM7166f.m4783a();
            if (numM4783a != enumC0475iy) {
                s30Var2 = s30Var;
                oj2Var = oj2VarM8165t;
                objM4785c = numM4783a;
            }
            return enumC0475iy;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                s30Var3 = k30Var.f6498a;
                iw2.m4236H(objM4785c);
                wv1Var = (wv1) objM4785c;
                oj2Var2 = (oj2) wv1Var.f14111a;
                if (((Boolean) wv1Var.f14112b).booleanValue()) {
                    s30Var3.f11794n.m8169y(oj2Var2);
                }
                return oj2Var2;
            }
            if (i2 != 3) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s30Var3 = k30Var.f6498a;
            iw2.m4236H(objM4785c);
            wv1Var = (wv1) objM4785c;
            oj2Var2 = (oj2) wv1Var.f14111a;
            if (((Boolean) wv1Var.f14112b).booleanValue()) {
                s30Var3.f11794n.m8169y(oj2Var2);
            }
            return oj2Var2;
        }
        z = k30Var.f6500c;
        oj2Var = k30Var.f6499b;
        s30Var2 = k30Var.f6498a;
        iw2.m4236H(objM4785c);
        int iIntValue = ((Number) objM4785c).intValue();
        boolean z2 = oj2Var instanceof a20;
        int i3 = z2 ? oj2Var.f9103a : -1;
        if (z2 && iIntValue == i3) {
            return oj2Var;
        }
        if (z) {
            kh2 kh2VarM7166f2 = s30Var2.m7166f();
            l30 l30Var = new l30(s30Var2, null);
            k30Var.f6498a = s30Var2;
            k30Var.f6499b = null;
            k30Var.f6503f = 2;
            objM4785c = kh2VarM7166f2.m4784b(l30Var, k30Var);
            if (objM4785c != enumC0475iy) {
                s30Var3 = s30Var2;
                wv1Var = (wv1) objM4785c;
                oj2Var2 = (oj2) wv1Var.f14111a;
                if (((Boolean) wv1Var.f14112b).booleanValue()) {
                    s30Var3.f11794n.m8169y(oj2Var2);
                }
                return oj2Var2;
            }
        } else {
            kh2 kh2VarM7166f3 = s30Var2.m7166f();
            m30 m30Var = new m30(s30Var2, i3, interfaceC0659nx2, 0);
            k30Var.f6498a = s30Var2;
            k30Var.f6499b = null;
            k30Var.f6503f = 3;
            objM4785c = kh2VarM7166f3.m4785c(m30Var, k30Var);
            if (objM4785c != enumC0475iy) {
                s30Var3 = s30Var2;
                wv1Var = (wv1) objM4785c;
                oj2Var2 = (oj2) wv1Var.f14111a;
                if (((Boolean) wv1Var.f14112b).booleanValue()) {
                    s30Var3.f11794n.m8169y(oj2Var2);
                }
                return oj2Var2;
            }
        }
        return enumC0475iy;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: my -> 0x005e, TryCatch #1 {my -> 0x005e, blocks: (B:19:0x0059, B:54:0x00fc, B:24:0x0067, B:51:0x00de, B:32:0x0084, B:40:0x009d, B:42:0x00a3, B:36:0x008d, B:48:0x00cb), top: B:80:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:61:0x012b, B:63:0x013d, B:64:0x0145), top: B:81:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #2 {all -> 0x0169, blocks: (B:61:0x012b, B:63:0x013d, B:64:0x0145), top: B:81:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m7165e(s30 s30Var, boolean z, AbstractC0704ox abstractC0704ox) {
        n30 n30Var;
        w52 w52Var;
        C0623my c0623my;
        s30 s30Var2;
        boolean z2;
        w52 w52Var2;
        u52 u52Var;
        C0623my c0623my2;
        o30 o30Var;
        Object objM4784b;
        u52 u52Var2;
        w52 w52Var3;
        int iHashCode;
        Integer numM4783a;
        s30 s30Var3;
        int i;
        Object obj;
        if (abstractC0704ox instanceof n30) {
            n30Var = (n30) abstractC0704ox;
            int i2 = n30Var.f8172o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n30Var.f8172o = i2 - Integer.MIN_VALUE;
            } else {
                n30Var = new n30(s30Var, abstractC0704ox);
            }
        } else {
            n30Var = new n30(s30Var, abstractC0704ox);
        }
        Object objM4783a = n30Var.f8170m;
        int i3 = n30Var.f8172o;
        int i4 = 1;
        InterfaceC0659nx interfaceC0659nx = null;
        Object a20Var = EnumC0475iy.f5865a;
        try {
            switch (i3) {
                case 0:
                    iw2.m4236H(objM4783a);
                    if (z) {
                        n30Var.f8164a = s30Var;
                        n30Var.f8168e = z;
                        n30Var.f8172o = 1;
                        objM4783a = s30Var.m7168h(n30Var);
                        if (objM4783a != a20Var) {
                            if (objM4783a != null) {
                                iHashCode = objM4783a.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            kh2 kh2VarM7166f = s30Var.m7166f();
                            n30Var.f8164a = s30Var;
                            n30Var.f8165b = objM4783a;
                            n30Var.f8168e = z;
                            n30Var.f8169f = iHashCode;
                            n30Var.f8172o = 2;
                            numM4783a = kh2VarM7166f.m4783a();
                            if (numM4783a != a20Var) {
                                s30Var3 = s30Var;
                                i = iHashCode;
                                obj = objM4783a;
                                objM4783a = numM4783a;
                                return new a20(i, obj, ((Number) objM4783a).intValue());
                            }
                        }
                    } else {
                        kh2 kh2VarM7166f2 = s30Var.m7166f();
                        n30Var.f8164a = s30Var;
                        n30Var.f8168e = z;
                        n30Var.f8172o = 3;
                        objM4783a = kh2VarM7166f2.m4783a();
                        if (objM4783a != a20Var) {
                            int iIntValue = ((Number) objM4783a).intValue();
                            kh2 kh2VarM7166f3 = s30Var.m7166f();
                            m30 m30Var = new m30(s30Var, iIntValue, interfaceC0659nx, i4);
                            n30Var.f8164a = s30Var;
                            n30Var.f8168e = z;
                            n30Var.f8172o = 4;
                            objM4783a = kh2VarM7166f3.m4785c(m30Var, n30Var);
                            if (objM4783a == a20Var) {
                            }
                            return (a20) objM4783a;
                        }
                    }
                    return a20Var;
                case 1:
                    z = n30Var.f8168e;
                    s30Var = (s30) n30Var.f8164a;
                    iw2.m4236H(objM4783a);
                    if (objM4783a != null) {
                        iHashCode = objM4783a.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    kh2 kh2VarM7166f4 = s30Var.m7166f();
                    n30Var.f8164a = s30Var;
                    n30Var.f8165b = objM4783a;
                    n30Var.f8168e = z;
                    n30Var.f8169f = iHashCode;
                    n30Var.f8172o = 2;
                    numM4783a = kh2VarM7166f4.m4783a();
                    if (numM4783a != a20Var) {
                        s30Var3 = s30Var;
                        i = iHashCode;
                        obj = objM4783a;
                        objM4783a = numM4783a;
                        return new a20(i, obj, ((Number) objM4783a).intValue());
                    }
                    return a20Var;
                case 2:
                    i = n30Var.f8169f;
                    z = n30Var.f8168e;
                    obj = n30Var.f8165b;
                    s30Var3 = (s30) n30Var.f8164a;
                    try {
                        iw2.m4236H(objM4783a);
                        return new a20(i, obj, ((Number) objM4783a).intValue());
                    } catch (C0623my e) {
                        e = e;
                        s30Var = s30Var3;
                        w52Var = new w52();
                        b02 b02Var = s30Var.f11788b;
                        n30Var.f8164a = s30Var;
                        n30Var.f8165b = e;
                        n30Var.f8166c = w52Var;
                        n30Var.f8167d = w52Var;
                        n30Var.f8168e = z;
                        n30Var.f8172o = 5;
                        Object objInvoke = ((w81) b02Var.f1076a).invoke(e);
                        if (objInvoke != a20Var) {
                            c0623my = e;
                            objM4783a = objInvoke;
                            s30Var2 = s30Var;
                            z2 = z;
                            w52Var2 = w52Var;
                            w52Var2.f13714a = objM4783a;
                            u52Var = new u52();
                            try {
                                o30Var = new o30(w52Var, s30Var2, u52Var, (InterfaceC0659nx) null);
                                n30Var.f8164a = c0623my;
                                n30Var.f8165b = w52Var;
                                n30Var.f8166c = u52Var;
                                n30Var.f8167d = null;
                                n30Var.f8172o = 6;
                                if (z2) {
                                    s30Var2.getClass();
                                    objM4784b = o30Var.invoke(n30Var);
                                } else {
                                    objM4784b = s30Var2.m7166f().m4784b(new m20(o30Var, interfaceC0659nx, i4), n30Var);
                                }
                                if (objM4784b != a20Var) {
                                    u52Var2 = u52Var;
                                    w52Var3 = w52Var;
                                    Object obj2 = w52Var3.f13714a;
                                    a20Var = new a20(obj2 != null ? obj2.hashCode() : 0, obj2, u52Var2.f12653a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                c0623my2 = c0623my;
                                r43.m6894b(c0623my2, th);
                                throw c0623my2;
                            }
                        }
                        return a20Var;
                    }
                case 3:
                    z = n30Var.f8168e;
                    s30Var = (s30) n30Var.f8164a;
                    iw2.m4236H(objM4783a);
                    int iIntValue2 = ((Number) objM4783a).intValue();
                    kh2 kh2VarM7166f5 = s30Var.m7166f();
                    m30 m30Var2 = new m30(s30Var, iIntValue2, interfaceC0659nx, i4);
                    n30Var.f8164a = s30Var;
                    n30Var.f8168e = z;
                    n30Var.f8172o = 4;
                    objM4783a = kh2VarM7166f5.m4785c(m30Var2, n30Var);
                    if (objM4783a == a20Var) {
                        return a20Var;
                    }
                    return (a20) objM4783a;
                case 4:
                    boolean z3 = n30Var.f8168e;
                    iw2.m4236H(objM4783a);
                    return (a20) objM4783a;
                case 5:
                    z2 = n30Var.f8168e;
                    w52Var2 = n30Var.f8167d;
                    w52Var = (w52) n30Var.f8166c;
                    c0623my = (C0623my) n30Var.f8165b;
                    s30Var2 = (s30) n30Var.f8164a;
                    iw2.m4236H(objM4783a);
                    w52Var2.f13714a = objM4783a;
                    u52Var = new u52();
                    o30Var = new o30(w52Var, s30Var2, u52Var, (InterfaceC0659nx) null);
                    n30Var.f8164a = c0623my;
                    n30Var.f8165b = w52Var;
                    n30Var.f8166c = u52Var;
                    n30Var.f8167d = null;
                    n30Var.f8172o = 6;
                    if (z2) {
                        s30Var2.getClass();
                        objM4784b = o30Var.invoke(n30Var);
                    } else {
                        objM4784b = s30Var2.m7166f().m4784b(new m20(o30Var, interfaceC0659nx, i4), n30Var);
                    }
                    if (objM4784b != a20Var) {
                        u52Var2 = u52Var;
                        w52Var3 = w52Var;
                        Object obj3 = w52Var3.f13714a;
                        a20Var = new a20(obj3 != null ? obj3.hashCode() : 0, obj3, u52Var2.f12653a);
                    }
                    return a20Var;
                case 6:
                    u52Var2 = (u52) n30Var.f8166c;
                    w52Var3 = (w52) n30Var.f8165b;
                    c0623my2 = (C0623my) n30Var.f8164a;
                    try {
                        iw2.m4236H(objM4783a);
                        Object obj4 = w52Var3.f13714a;
                        a20Var = new a20(obj4 != null ? obj4.hashCode() : 0, obj4, u52Var2.f12653a);
                        return a20Var;
                    } catch (Throwable th2) {
                        th = th2;
                        r43.m6894b(c0623my2, th);
                        throw c0623my2;
                    }
                default:
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (C0623my e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final kh2 m7166f() {
        return (kh2) this.f11797q.m4182a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r1.m4067j0(r0) == r4) goto L26;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7167g(AbstractC0704ox abstractC0704ox) throws Throwable {
        j30 j30Var;
        int iIntValue;
        s30 s30Var;
        int i;
        Throwable th;
        if (abstractC0704ox instanceof j30) {
            j30Var = (j30) abstractC0704ox;
            int i2 = j30Var.f5956e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j30Var.f5956e = i2 - Integer.MIN_VALUE;
            } else {
                j30Var = new j30(this, abstractC0704ox);
            }
        } else {
            j30Var = new j30(this, abstractC0704ox);
        }
        Object objM4783a = j30Var.f5954c;
        int i3 = j30Var.f5956e;
        Object obj = EnumC0475iy.f5865a;
        try {
            if (i3 == 0) {
                iw2.m4236H(objM4783a);
                kh2 kh2VarM7166f = m7166f();
                j30Var.f5952a = this;
                j30Var.f5956e = 1;
                objM4783a = kh2VarM7166f.m4783a();
                if (objM4783a != obj) {
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = j30Var.f5953b;
                s30Var = j30Var.f5952a;
                try {
                    iw2.m4236H(objM4783a);
                    return fu2.f4218a;
                } catch (Throwable th2) {
                    th = th2;
                    s30Var.f11794n.m8169y(new g42(i, th));
                    throw th;
                }
            }
            this = j30Var.f5952a;
            iw2.m4236H(objM4783a);
            if2 if2Var = this.f11795o;
            j30Var.f5952a = this;
            j30Var.f5953b = iIntValue;
            j30Var.f5956e = 2;
        } catch (Throwable th3) {
            s30Var = this;
            i = iIntValue;
            th = th3;
            s30Var.f11794n.m8169y(new g42(i, th));
            throw th;
        }
        iIntValue = ((Number) objM4783a).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final Object m7168h(AbstractC0704ox abstractC0704ox) {
        return ((nl0) this.f11796p.m4182a()).m5644a(new d30(3, (InterfaceC0659nx) null), abstractC0704ox);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m7169i(Object obj, boolean z, AbstractC0704ox abstractC0704ox) {
        q30 q30Var;
        u52 u52Var;
        if (abstractC0704ox instanceof q30) {
            q30Var = (q30) abstractC0704ox;
            int i = q30Var.f10650d;
            if ((i & Integer.MIN_VALUE) != 0) {
                q30Var.f10650d = i - Integer.MIN_VALUE;
            } else {
                q30Var = new q30(this, abstractC0704ox);
            }
        } else {
            q30Var = new q30(this, abstractC0704ox);
        }
        Object obj2 = q30Var.f10648b;
        int i2 = q30Var.f10650d;
        if (i2 == 0) {
            iw2.m4236H(obj2);
            u52 u52Var2 = new u52();
            nl0 nl0Var = (nl0) this.f11796p.m4182a();
            r30 r30Var = new r30(u52Var2, this, obj, z, null);
            q30Var.f10647a = u52Var2;
            q30Var.f10650d = 1;
            Object objM5645b = nl0Var.m5645b(r30Var, q30Var);
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (objM5645b == enumC0475iy) {
                return enumC0475iy;
            }
            u52Var = u52Var2;
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u52Var = q30Var.f10647a;
            iw2.m4236H(obj2);
        }
        return new Integer(u52Var.f12653a);
    }

    @Override // p000.u20
    /* JADX INFO: renamed from: k */
    public final Object mo5497k(ju0 ju0Var, cn2 cn2Var) {
        fv2 fv2Var = (fv2) cn2Var.getContext().get(ae0.f205f);
        if (fv2Var != null) {
            fv2Var.m3171a(this);
        }
        return xx0.m8690t(new fv2(fv2Var, this), new C0575ln(this, ju0Var, (InterfaceC0659nx) null, 2), cn2Var);
    }

    @Override // p000.u20
    /* JADX INFO: renamed from: q */
    public final so0 mo5501q() {
        return this.f11790d;
    }
}
