package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y20 extends cn2 implements vt0 {

    /* JADX INFO: renamed from: a */
    public Object f14688a;

    /* JADX INFO: renamed from: b */
    public Serializable f14689b;

    /* JADX INFO: renamed from: c */
    public Object f14690c;

    /* JADX INFO: renamed from: d */
    public Object f14691d;

    /* JADX INFO: renamed from: e */
    public Iterator f14692e;

    /* JADX INFO: renamed from: f */
    public int f14693f;

    /* JADX INFO: renamed from: m */
    public int f14694m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ s30 f14695n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ if2 f14696o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(s30 s30Var, if2 if2Var, InterfaceC0659nx interfaceC0659nx) {
        super(1, interfaceC0659nx);
        this.f14695n = s30Var;
        this.f14696o = if2Var;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(InterfaceC0659nx interfaceC0659nx) {
        return new y20(this.f14695n, this.f14696o, interfaceC0659nx);
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        return ((y20) create((InterfaceC0659nx) obj)).invokeSuspend(fu2.f4218a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x009f->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        qp1 sp1Var;
        t52 t52Var;
        w52 w52Var;
        w52 w52Var2;
        Iterator it;
        qp1 qp1Var;
        t52 t52Var2;
        w52 w52Var3;
        x20 x20Var;
        sp1 sp1Var2;
        w52 w52Var4;
        t52 t52Var3;
        ju0 ju0Var;
        qp1 qp1Var2;
        Object obj2;
        int iHashCode;
        Integer numM4783a;
        Object obj3;
        int i = this.f14694m;
        if2 if2Var = this.f14696o;
        s30 s30Var = this.f14695n;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (i == 0) {
            iw2.m4236H(obj);
            sp1Var = new sp1();
            t52Var = new t52();
            w52Var = new w52();
            this.f14688a = sp1Var;
            this.f14689b = t52Var;
            this.f14690c = w52Var;
            this.f14691d = w52Var;
            this.f14694m = 1;
            obj = s30.m7165e(s30Var, true, this);
            if (obj != enumC0475iy) {
                w52Var2 = w52Var;
            }
            return enumC0475iy;
        }
        if (i == 1) {
            w52Var = (w52) this.f14691d;
            w52Var2 = (w52) this.f14690c;
            t52Var = (t52) this.f14689b;
            sp1Var = (qp1) this.f14688a;
            iw2.m4236H(obj);
        } else {
            if (i == 2) {
                it = this.f14692e;
                x20Var = (x20) this.f14691d;
                w52Var3 = (w52) this.f14690c;
                t52Var2 = (t52) this.f14689b;
                qp1Var = (qp1) this.f14688a;
                iw2.m4236H(obj);
                while (it.hasNext()) {
                    ju0Var = (ju0) it.next();
                    this.f14688a = qp1Var;
                    this.f14689b = t52Var2;
                    this.f14690c = w52Var3;
                    this.f14691d = x20Var;
                    this.f14692e = it;
                    this.f14694m = 2;
                    if (ju0Var.invoke(x20Var, this) == enumC0475iy) {
                        return enumC0475iy;
                    }
                }
                w52Var2 = w52Var3;
                t52Var = t52Var2;
                sp1Var = qp1Var;
                if2Var.f5508d = null;
                this.f14688a = t52Var;
                this.f14689b = w52Var2;
                this.f14690c = sp1Var;
                this.f14691d = null;
                this.f14692e = null;
                this.f14694m = 3;
                sp1Var2 = (sp1) sp1Var;
                if (sp1Var2.m7340d(this) != enumC0475iy) {
                    w52Var4 = w52Var2;
                    t52Var3 = t52Var;
                    qp1Var2 = sp1Var2;
                    t52Var3.f12256a = true;
                    ((sp1) qp1Var2).m7343g(null);
                    obj2 = w52Var4.f13714a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    kh2 kh2VarM7166f = s30Var.m7166f();
                    this.f14688a = obj2;
                    this.f14689b = null;
                    this.f14690c = null;
                    this.f14693f = iHashCode;
                    this.f14694m = 4;
                    numM4783a = kh2VarM7166f.m4783a();
                    if (numM4783a != enumC0475iy) {
                        obj = numM4783a;
                        obj3 = obj2;
                    }
                }
                return enumC0475iy;
            }
            if (i == 3) {
                qp1 qp1Var3 = (qp1) this.f14690c;
                w52Var4 = (w52) this.f14689b;
                t52Var3 = (t52) this.f14688a;
                iw2.m4236H(obj);
                qp1Var2 = qp1Var3;
                try {
                    t52Var3.f12256a = true;
                    ((sp1) qp1Var2).m7343g(null);
                    obj2 = w52Var4.f13714a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    kh2 kh2VarM7166f2 = s30Var.m7166f();
                    this.f14688a = obj2;
                    this.f14689b = null;
                    this.f14690c = null;
                    this.f14693f = iHashCode;
                    this.f14694m = 4;
                    numM4783a = kh2VarM7166f2.m4783a();
                    if (numM4783a != enumC0475iy) {
                        obj = numM4783a;
                        obj3 = obj2;
                    }
                    return enumC0475iy;
                } catch (Throwable th) {
                    ((sp1) qp1Var2).m7343g(null);
                    throw th;
                }
            }
            if (i != 4) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iHashCode = this.f14693f;
            obj3 = this.f14688a;
            iw2.m4236H(obj);
        }
        return new a20(iHashCode, obj3, ((Number) obj).intValue());
        w52Var.f13714a = ((a20) obj).f21b;
        x20 x20Var2 = new x20(sp1Var, t52Var, w52Var2, s30Var);
        List list = (List) if2Var.f5508d;
        if (list != null) {
            it = list.iterator();
            qp1Var = sp1Var;
            t52Var2 = t52Var;
            w52Var3 = w52Var2;
            x20Var = x20Var2;
            while (it.hasNext()) {
                ju0Var = (ju0) it.next();
                this.f14688a = qp1Var;
                this.f14689b = t52Var2;
                this.f14690c = w52Var3;
                this.f14691d = x20Var;
                this.f14692e = it;
                this.f14694m = 2;
                if (ju0Var.invoke(x20Var, this) == enumC0475iy) {
                }
            }
            w52Var2 = w52Var3;
            t52Var = t52Var2;
            sp1Var = qp1Var;
            if2Var.f5508d = null;
            this.f14688a = t52Var;
            this.f14689b = w52Var2;
            this.f14690c = sp1Var;
            this.f14691d = null;
            this.f14692e = null;
            this.f14694m = 3;
            sp1Var2 = (sp1) sp1Var;
            if (sp1Var2.m7340d(this) != enumC0475iy) {
                w52Var4 = w52Var2;
                t52Var3 = t52Var;
                qp1Var2 = sp1Var2;
                t52Var3.f12256a = true;
                ((sp1) qp1Var2).m7343g(null);
                obj2 = w52Var4.f13714a;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                kh2 kh2VarM7166f3 = s30Var.m7166f();
                this.f14688a = obj2;
                this.f14689b = null;
                this.f14690c = null;
                this.f14693f = iHashCode;
                this.f14694m = 4;
                numM4783a = kh2VarM7166f3.m4783a();
                if (numM4783a != enumC0475iy) {
                    obj = numM4783a;
                    obj3 = obj2;
                    return new a20(iHashCode, obj3, ((Number) obj).intValue());
                }
            }
        } else {
            if2Var.f5508d = null;
            this.f14688a = t52Var;
            this.f14689b = w52Var2;
            this.f14690c = sp1Var;
            this.f14691d = null;
            this.f14692e = null;
            this.f14694m = 3;
            sp1Var2 = (sp1) sp1Var;
            if (sp1Var2.m7340d(this) != enumC0475iy) {
                w52Var4 = w52Var2;
                t52Var3 = t52Var;
                qp1Var2 = sp1Var2;
                t52Var3.f12256a = true;
                ((sp1) qp1Var2).m7343g(null);
                obj2 = w52Var4.f13714a;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                kh2 kh2VarM7166f4 = s30Var.m7166f();
                this.f14688a = obj2;
                this.f14689b = null;
                this.f14690c = null;
                this.f14693f = iHashCode;
                this.f14694m = 4;
                numM4783a = kh2VarM7166f4.m4783a();
                if (numM4783a != enumC0475iy) {
                    obj = numM4783a;
                    obj3 = obj2;
                    return new a20(iHashCode, obj3, ((Number) obj).intValue());
                }
            }
        }
        return enumC0475iy;
    }
}
