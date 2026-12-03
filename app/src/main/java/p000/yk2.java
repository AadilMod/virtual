package p000;

/* JADX INFO: loaded from: classes.dex */
public final class yk2 implements ju0 {

    /* JADX INFO: renamed from: b */
    public static final yk2 f15012b = new yk2(0);

    /* JADX INFO: renamed from: c */
    public static final yk2 f15013c = new yk2(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15014a;

    public /* synthetic */ yk2(int i) {
        this.f15014a = i;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        gx2 gx2VarM7128n;
        int i;
        boolean z;
        gx2 gx2VarM7128n2;
        kw1 kw1VarM4892a = null;
        switch (this.f15014a) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                try {
                    kw1VarM4892a = kw1.m4892a(str2);
                    break;
                } catch (Exception unused) {
                }
                if (kw1VarM4892a == null) {
                    return sg0.f11959d;
                }
                xi1 xi1Var = new xi1(kw1VarM4892a, str);
                if (!kw1VarM4892a.f6983b.m5540a(xi1Var.f14427d, 0, xi1Var.f14428e, 0, xi1Var.f14425b, 1)) {
                    return rg0.f11503c;
                }
                xi1Var.f14429f = true;
                xi1Var.f14430g = false;
                xi1Var.f14431h = 0;
                try {
                    ug0 ug0Var = rg0.f11501a;
                    int i2 = xi1Var.f14426c;
                    if (i2 > 1) {
                        throw new IllegalArgumentException("At most one capture group is supported");
                    }
                    if (i2 == 0) {
                        String strM8558a = xi1Var.m8558a(0);
                        strM8558a.getClass();
                        gx2VarM7128n = rx2.m7128n(strM8558a);
                    } else if (xi1Var.m8558a(1) != null) {
                        String strM8558a2 = xi1Var.m8558a(1);
                        strM8558a2.getClass();
                        gx2VarM7128n = rx2.m7128n(strM8558a2);
                    } else {
                        gx2VarM7128n = rx2.f11717c;
                    }
                    gx2VarM7128n.getClass();
                    return new ug0(gx2VarM7128n);
                } catch (IllegalArgumentException unused2) {
                    return sg0.f11959d;
                }
            default:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                str3.getClass();
                str4.getClass();
                try {
                    kw1VarM4892a = kw1.m4892a(str4);
                    break;
                } catch (Exception unused3) {
                }
                if (kw1VarM4892a == null) {
                    return sg0.f11959d;
                }
                C0477j c0477jM8729w = y31.m8729w();
                xi1 xi1Var2 = new xi1(kw1VarM4892a, str3);
                while (true) {
                    try {
                        int[] iArr = xi1Var2.f14425b;
                        if (xi1Var2.f14429f) {
                            int i3 = iArr[1];
                            if (iArr[0] == i3) {
                                i3++;
                            }
                            i = i3;
                        } else {
                            i = 0;
                        }
                        if (xi1Var2.f14424a.f6983b.m5540a(xi1Var2.f14427d, i, xi1Var2.f14428e, 0, iArr, 1)) {
                            xi1Var2.f14429f = true;
                            xi1Var2.f14430g = false;
                            xi1Var2.f14431h = 0;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            ug0 ug0Var2 = rg0.f11501a;
                            c0477jM8729w.f5903b = true;
                            o62 o62VarM8728v = y31.m8728v(c0477jM8729w.f5902a, (Object[]) c0477jM8729w.f5904c);
                            o62VarM8728v.getClass();
                            return w11.m8120B(o62VarM8728v);
                        }
                        int i4 = xi1Var2.f14426c;
                        if (i4 > 1) {
                            throw new IllegalArgumentException("At most one capture group is supported");
                        }
                        if (i4 == 0) {
                            String strM8558a3 = xi1Var2.m8558a(0);
                            strM8558a3.getClass();
                            gx2VarM7128n2 = rx2.m7128n(strM8558a3);
                        } else if (xi1Var2.m8558a(1) != null) {
                            String strM8558a4 = xi1Var2.m8558a(1);
                            strM8558a4.getClass();
                            gx2VarM7128n2 = rx2.m7128n(strM8558a4);
                        } else {
                            gx2VarM7128n2 = rx2.f11717c;
                        }
                        c0477jM8729w.m4318d(gx2VarM7128n2);
                    } catch (IllegalArgumentException unused4) {
                        return sg0.f11959d;
                    }
                }
                break;
        }
    }
}
