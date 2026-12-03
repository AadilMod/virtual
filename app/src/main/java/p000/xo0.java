package p000;

/* JADX INFO: loaded from: classes.dex */
public final class xo0 implements so0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ my0 f14528a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d30 f14529b;

    public xo0(my0 my0Var, d30 d30Var) {
        this.f14528a = my0Var;
        this.f14529b = d30Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.so0
    /* JADX INFO: renamed from: t */
    public final Object mo822t(to0 to0Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        wo0 wo0Var;
        vb2 vb2Var;
        vb2 vb2Var2;
        if (abstractC0704ox instanceof wo0) {
            wo0Var = (wo0) abstractC0704ox;
            int i = wo0Var.f13991b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wo0Var.f13991b = i - Integer.MIN_VALUE;
            } else {
                wo0Var = new wo0(this, abstractC0704ox);
            }
        } else {
            wo0Var = new wo0(this, abstractC0704ox);
        }
        Object obj = wo0Var.f13990a;
        int i2 = wo0Var.f13991b;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            try {
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    my0 my0Var = this.f14528a;
                    wo0Var.f13993d = this;
                    wo0Var.f13994e = to0Var;
                    wo0Var.f13991b = 1;
                    if (my0Var.mo822t(to0Var, wo0Var) != enumC0475iy) {
                    }
                    return enumC0475iy;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        Throwable th = (Throwable) wo0Var.f13993d;
                        iw2.m4236H(obj);
                        throw th;
                    }
                    if (i2 != 3) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vb2Var2 = (vb2) wo0Var.f13993d;
                    try {
                        iw2.m4236H(obj);
                        vb2Var2.releaseIntercepted();
                        return fu2.f4218a;
                    } catch (Throwable th2) {
                        th = th2;
                        vb2Var2.releaseIntercepted();
                        throw th;
                    }
                }
                to0Var = wo0Var.f13994e;
                this = (xo0) wo0Var.f13993d;
                iw2.m4236H(obj);
                d30 d30Var = this.f14529b;
                wo0Var.f13993d = vb2Var;
                wo0Var.f13994e = null;
                wo0Var.f13991b = 3;
                if (d30Var.mo2179a(vb2Var, null, wo0Var) != enumC0475iy) {
                    vb2Var2 = vb2Var;
                    vb2Var2.releaseIntercepted();
                    return fu2.f4218a;
                }
            } catch (Throwable th3) {
                th = th3;
                vb2Var2 = vb2Var;
                vb2Var2.releaseIntercepted();
                throw th;
            }
            vb2Var = new vb2(to0Var, wo0Var.getContext());
        } catch (Throwable th4) {
            xo0 xo0Var = this;
            sq2 sq2Var = new sq2(th4);
            d30 d30Var2 = xo0Var.f14529b;
            wo0Var.f13993d = th4;
            wo0Var.f13994e = null;
            wo0Var.f13991b = 2;
            if (wx0.m8379a(sq2Var, d30Var2, th4, wo0Var) != enumC0475iy) {
                throw th4;
            }
        }
        return enumC0475iy;
    }
}
