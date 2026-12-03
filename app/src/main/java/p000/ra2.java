package p000;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ra2 extends ap1 {

    /* JADX INFO: renamed from: E */
    public static final qe1 f11419E = qe1.m6743b("round_robin connecting: TCP/TLS handshake in progress to child balancers");

    /* JADX INFO: renamed from: C */
    public final AtomicInteger f11420C;

    /* JADX INFO: renamed from: D */
    public se1 f11421D;

    public ra2(f40 f40Var) {
        super(f40Var);
        this.f11420C = new AtomicInteger(new Random().nextInt());
        this.f11421D = new oe1(f11419E);
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: K */
    public final void mo595K() {
        EnumC0254cw enumC0254cw;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f911v;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            enumC0254cw = EnumC0254cw.f2726b;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList2.get(i2);
            i2++;
            pa2 pa2Var = (pa2) obj;
            if (pa2Var.f10240c == enumC0254cw) {
                arrayList.add(pa2Var);
            }
        }
        if (!arrayList.isEmpty()) {
            m6935M(enumC0254cw, m6934L(arrayList));
            return;
        }
        ArrayList arrayList3 = this.f911v;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            EnumC0254cw enumC0254cw2 = ((pa2) obj2).f10240c;
            EnumC0254cw enumC0254cw3 = EnumC0254cw.f2725a;
            if (enumC0254cw2 == enumC0254cw3 || enumC0254cw2 == EnumC0254cw.f2728d) {
                m6935M(enumC0254cw3, new oe1(f11419E));
                return;
            }
        }
        m6935M(EnumC0254cw.f2727c, m6934L(this.f911v));
    }

    /* JADX INFO: renamed from: L */
    public final qa2 m6934L(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((pa2) obj).f10241d);
        }
        return new qa2(arrayList2, this.f11420C);
    }

    /* JADX INFO: renamed from: M */
    public final void m6935M(EnumC0254cw enumC0254cw, se1 se1Var) {
        if (enumC0254cw == this.f915z && se1Var.equals(this.f11421D)) {
            return;
        }
        this.f912w.mo2973y(enumC0254cw, se1Var);
        this.f915z = enumC0254cw;
        this.f11421D = se1Var;
    }
}
