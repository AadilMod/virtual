package p000;

import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ov1 extends zr0 {

    /* JADX INFO: renamed from: o */
    public final do0 f9970o;

    /* JADX INFO: renamed from: p */
    public fv1 f9971p;

    /* JADX INFO: renamed from: q */
    public boolean f9972q;

    /* JADX INFO: renamed from: r */
    public C0290dw f9973r;

    /* JADX INFO: renamed from: s */
    public te1 f9974s;

    /* JADX INFO: renamed from: t */
    public final AbstractC0694on f9975t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ pv1 f9976u;

    public ov1(pv1 pv1Var, s31 s31Var, v11 v11Var) {
        this.f9976u = pv1Var;
        te0 te0Var = v41.f13142e;
        te1 te1Var = (te1) s31Var.m7176B(te0Var);
        if (te1Var != null) {
            this.f9974s = te1Var;
            t11 t11Var = new t11(1, this, te1Var);
            ne1 ne1Var = new ne1();
            ne1Var.f8410b = C0490jc.f6117b;
            ne1Var.f8411c = ne1.f8408d;
            ne1Var.m5612c((List) s31Var.f11802c);
            C0490jc c0490jc = (C0490jc) s31Var.f11801b;
            wx0.m8388l(c0490jc, "attrs");
            ne1Var.f8410b = c0490jc;
            Object[][] objArr = (Object[][]) s31Var.f11803d;
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
            ne1Var.f8411c = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            ne1Var.m5610a(te0Var, t11Var);
            this.f9970o = v11Var.mo2966g(ne1Var.m5611b());
        } else {
            this.f9970o = v11Var.mo2966g(s31Var);
        }
        this.f9975t = this.f9970o.mo2326v();
    }

    @Override // p000.zr0, p000.do0
    /* JADX INFO: renamed from: D */
    public final void mo2320D() {
        fv1 fv1Var = this.f9971p;
        if (fv1Var != null) {
            this.f9971p = null;
            fv1Var.f4232f.remove(this);
        }
        super.mo2320D();
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: E */
    public final void mo2321E(te1 te1Var) {
        if (this.f9974s != null) {
            mo6351M().mo2321E(te1Var);
            return;
        }
        this.f9974s = te1Var;
        mo6351M().mo2321E(new t11(1, this, te1Var));
    }

    @Override // p000.zr0, p000.do0
    /* JADX INFO: renamed from: H */
    public final void mo2322H(List list) {
        pv1 pv1Var = this.f9976u;
        if (pv1.m6593I(mo2324t()) && pv1.m6593I(list)) {
            gv1 gv1Var = pv1Var.f10523v;
            if (gv1Var.f4705a.containsValue(this.f9971p)) {
                fv1 fv1Var = this.f9971p;
                fv1Var.getClass();
                this.f9971p = null;
                fv1Var.f4232f.remove(this);
            }
            SocketAddress socketAddress = (SocketAddress) ((lg0) list.get(0)).f7227a.get(0);
            if (pv1Var.f10524w.containsKey(socketAddress)) {
                ((fv1) pv1Var.f10524w.get(socketAddress)).m3166a(this);
            }
        } else if (!pv1.m6593I(mo2324t()) || pv1.m6593I(list)) {
            if (!pv1.m6593I(mo2324t()) && pv1.m6593I(list)) {
                SocketAddress socketAddress2 = (SocketAddress) ((lg0) list.get(0)).f7227a.get(0);
                if (pv1Var.f10524w.containsKey(socketAddress2)) {
                    ((fv1) pv1Var.f10524w.get(socketAddress2)).m3166a(this);
                }
            }
        } else if (pv1Var.f10524w.containsKey(m2323s().f7227a.get(0))) {
            fv1 fv1Var2 = (fv1) pv1Var.f10524w.get(m2323s().f7227a.get(0));
            fv1Var2.getClass();
            this.f9971p = null;
            fv1Var2.f4232f.remove(this);
            ev1 ev1Var = fv1Var2.f4228b;
            ((AtomicLong) ev1Var.f3682b).set(0L);
            ((AtomicLong) ev1Var.f3683c).set(0L);
            ev1 ev1Var2 = fv1Var2.f4229c;
            ((AtomicLong) ev1Var2.f3682b).set(0L);
            ((AtomicLong) ev1Var2.f3683c).set(0L);
        }
        this.f9970o.mo2322H(list);
    }

    @Override // p000.zr0
    /* JADX INFO: renamed from: M */
    public final do0 mo6351M() {
        return this.f9970o;
    }

    /* JADX INFO: renamed from: N */
    public final void m6352N() {
        this.f9972q = true;
        te1 te1Var = this.f9974s;
        ak2 ak2VarM242h = ak2.f309n.m242h("The subchannel has been ejected by outlier detection");
        wx0.m8383g("The error status must not be OK", true ^ ak2VarM242h.m240f());
        te1Var.mo4278a(new C0290dw(EnumC0254cw.f2727c, ak2VarM242h));
        this.f9975t.mo6260k(2, "Subchannel ejected: {0}", this);
    }

    @Override // p000.zr0
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f9970o.mo2324t() + '}';
    }

    @Override // p000.do0
    /* JADX INFO: renamed from: u */
    public final C0490jc mo2325u() {
        fv1 fv1Var = this.f9971p;
        do0 do0Var = this.f9970o;
        if (fv1Var == null) {
            return do0Var.mo2325u();
        }
        C0490jc c0490jcMo2325u = do0Var.mo2325u();
        c0490jcMo2325u.getClass();
        IdentityHashMap identityHashMap = c0490jcMo2325u.f6118a;
        ii3 ii3Var = pv1.f10518E;
        fv1 fv1Var2 = this.f9971p;
        IdentityHashMap identityHashMap2 = new IdentityHashMap(identityHashMap.size() + 1);
        identityHashMap2.putAll(identityHashMap);
        identityHashMap2.put(ii3Var, fv1Var2);
        return new C0490jc(identityHashMap2);
    }
}
