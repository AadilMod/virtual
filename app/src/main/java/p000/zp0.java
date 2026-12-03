package p000;

/* JADX INFO: loaded from: classes.dex */
public final class zp0 extends AbstractC0532kh {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f15687f;

    /* JADX INFO: renamed from: m */
    public final Object f15688m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zp0(InterfaceC0739pv interfaceC0739pv, Object obj, int i) {
        super(interfaceC0739pv);
        this.f15687f = i;
        this.f15688m = obj;
    }

    @Override // p000.xq0
    /* JADX INFO: renamed from: e */
    public final void mo603e(Object obj) {
        switch (this.f15687f) {
            case 0:
                if (!mo604f(obj)) {
                    this.f6782b.mo2348d(1L);
                }
                break;
            default:
                if (!this.f6784d) {
                    int i = this.f6785e;
                    InterfaceC0739pv interfaceC0739pv = this.f6781a;
                    if (i != 0) {
                        interfaceC0739pv.mo603e(null);
                    } else {
                        try {
                            Object objApply = ((ku0) this.f15688m).apply(obj);
                            xk1.m8604v(objApply, "The mapper function returned a null value.");
                            interfaceC0739pv.mo603e(objApply);
                        } catch (Throwable th) {
                            m4779b(th);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC0739pv
    /* JADX INFO: renamed from: f */
    public final boolean mo604f(Object obj) {
        int i = this.f15687f;
        InterfaceC0739pv interfaceC0739pv = this.f6781a;
        Object obj2 = this.f15688m;
        switch (i) {
            case 0:
                if (!this.f6784d) {
                    if (this.f6785e != 0) {
                        return interfaceC0739pv.mo604f(null);
                    }
                    try {
                        if (((vy1) obj2).test(obj) && interfaceC0739pv.mo604f(obj)) {
                            return true;
                        }
                    } catch (Throwable th) {
                        m4779b(th);
                        return true;
                    }
                }
                return false;
            default:
                if (this.f6784d) {
                    return false;
                }
                try {
                    Object objApply = ((ku0) obj2).apply(obj);
                    xk1.m8604v(objApply, "The mapper function returned a null value.");
                    return interfaceC0739pv.mo604f(objApply);
                } catch (Throwable th2) {
                    m4779b(th2);
                    return true;
                }
        }
    }

    @Override // p000.dh2
    public final Object poll() {
        int i = this.f15687f;
        Object obj = this.f15688m;
        switch (i) {
            case 0:
                x22 x22Var = this.f6783c;
                vy1 vy1Var = (vy1) obj;
                while (true) {
                    Object objPoll = x22Var.poll();
                    if (objPoll == null) {
                        return null;
                    }
                    if (vy1Var.test(objPoll)) {
                        return objPoll;
                    }
                    if (this.f6785e == 2) {
                        x22Var.mo2348d(1L);
                    }
                }
                break;
            default:
                Object objPoll2 = this.f6783c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objApply = ((ku0) obj).apply(objPoll2);
                xk1.m8604v(objApply, "The mapper function returned a null value.");
                return objApply;
        }
    }
}
