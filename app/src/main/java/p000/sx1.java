package p000;

import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class sx1 extends v41 {

    /* JADX INFO: renamed from: y */
    public static final qe1 f12153y = qe1.m6743b("pick_first: attempting to connect");

    /* JADX INFO: renamed from: v */
    public final f40 f12154v;

    /* JADX INFO: renamed from: w */
    public do0 f12155w;

    /* JADX INFO: renamed from: x */
    public EnumC0254cw f12156x = EnumC0254cw.f2728d;

    public sx1(f40 f40Var) {
        this.f12154v = f40Var;
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        Boolean bool;
        List listM6602K = re1Var.f11486a;
        if (listM6602K.isEmpty()) {
            ak2 ak2VarM242h = ak2.f309n.m242h("NameResolver returned no usable address. addrs=" + listM6602K + ", attrs=" + re1Var.f11487b);
            mo597o(ak2VarM242h);
            return ak2VarM242h;
        }
        Object obj = re1Var.f11488c;
        if ((obj instanceof qx1) && (bool = ((qx1) obj).f11269a) != null && bool.booleanValue()) {
            listM6602K = px1.m6602K(listM6602K, new Random());
        }
        do0 do0Var = this.f12155w;
        if (do0Var == null) {
            ne1 ne1Var = new ne1();
            ne1Var.f8410b = C0490jc.f6117b;
            ne1Var.f8411c = ne1.f8408d;
            ne1Var.m5612c(listM6602K);
            s31 s31VarM5611b = ne1Var.m5611b();
            f40 f40Var = this.f12154v;
            do0 do0VarMo2966g = f40Var.mo2966g(s31VarM5611b);
            do0VarMo2966g.mo2321E(new t11(3, this, do0VarMo2966g));
            this.f12155w = do0VarMo2966g;
            oe1 oe1Var = new oe1(f12153y);
            EnumC0254cw enumC0254cw = EnumC0254cw.f2725a;
            this.f12156x = enumC0254cw;
            f40Var.mo2973y(enumC0254cw, oe1Var);
            do0VarMo2966g.mo2319A();
        } else {
            do0Var.mo2322H(listM6602K);
        }
        return ak2.f300e;
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        do0 do0Var = this.f12155w;
        if (do0Var != null) {
            do0Var.mo2320D();
            this.f12155w = null;
        }
        oe1 oe1Var = new oe1(qe1.m6742a(ak2Var));
        EnumC0254cw enumC0254cw = EnumC0254cw.f2727c;
        this.f12156x = enumC0254cw;
        this.f12154v.mo2973y(enumC0254cw, oe1Var);
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: r */
    public final void mo1015r() {
        do0 do0Var = this.f12155w;
        if (do0Var != null) {
            do0Var.mo2319A();
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        do0 do0Var = this.f12155w;
        if (do0Var != null) {
            do0Var.mo2320D();
        }
    }
}
