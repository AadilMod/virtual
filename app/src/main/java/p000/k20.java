package p000;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class k20 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6482a;

    /* JADX INFO: renamed from: b */
    public int f6483b;

    /* JADX INFO: renamed from: c */
    public Object f6484c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k20(Object obj, Object obj2, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f6482a = i;
        this.f6484c = obj;
        this.f6485d = obj2;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f6482a;
        Object obj2 = this.f6485d;
        switch (i) {
            case 0:
                k20 k20Var = new k20((List) obj2, interfaceC0659nx, 0);
                k20Var.f6484c = obj;
                return k20Var;
            case 1:
                return new k20((ju0) this.f6484c, (a20) obj2, interfaceC0659nx, 1);
            case 2:
                k20 k20Var2 = new k20((s30) obj2, interfaceC0659nx, 2);
                k20Var2.f6484c = obj;
                return k20Var2;
            case 3:
                return new k20((y81) this.f6484c, (vt0) obj2, interfaceC0659nx, 3);
            case 4:
                return new k20((if2) obj2, interfaceC0659nx, 4);
            default:
                k20 k20Var3 = new k20((to0) obj2, interfaceC0659nx, 5);
                k20Var3.f6484c = obj;
                return k20Var3;
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f6482a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return ((k20) create((x20) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 1:
                return ((k20) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 2:
                return ((k20) create((xl1) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 3:
                return ((k20) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 4:
                return ((k20) create((InterfaceC0440hy) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            default:
                return ((k20) create(obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e A[PHI: r0 r9
      0x007e: PHI (r0v9 k20) = (r0v11 k20), (r0v13 k20) binds: [B:24:0x007b, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r9v21 java.lang.Object) = (r9v29 java.lang.Object), (r9v0 java.lang.Object) binds: [B:24:0x007b, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r0.invoke(r9, r8) == r4) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0086 -> B:29:0x008a). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC0422hg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        k20 k20Var;
        int i = this.f6482a;
        fu2 fu2Var = fu2.f4218a;
        Object obj2 = this.f6485d;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        int i2 = 1;
        InterfaceC0659nx interfaceC0659nx = null;
        switch (i) {
            case 0:
                int i3 = this.f6483b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    x20 x20Var = (x20) this.f6484c;
                    this.f6483b = 1;
                    return lt2.m5160d((List) obj2, x20Var, this) == enumC0475iy ? enumC0475iy : fu2Var;
                }
                if (i3 == 1) {
                    iw2.m4236H(obj);
                    return fu2Var;
                }
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i4 = this.f6483b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        iw2.m4236H(obj);
                        return obj;
                    }
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
                ju0 ju0Var = (ju0) this.f6484c;
                Object obj3 = ((a20) obj2).f21b;
                this.f6483b = 1;
                Object objInvoke = ju0Var.invoke(obj3, this);
                return objInvoke == enumC0475iy ? enumC0475iy : objInvoke;
            case 2:
                int i5 = this.f6483b;
                if (i5 == 0) {
                    iw2.m4236H(obj);
                    xl1 xl1Var = (xl1) this.f6484c;
                    this.f6483b = 1;
                    return s30.m7162b((s30) obj2, xl1Var, this) == enumC0475iy ? enumC0475iy : fu2Var;
                }
                if (i5 == 1) {
                    iw2.m4236H(obj);
                    return fu2Var;
                }
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                y81 y81Var = (y81) this.f6484c;
                ThreadLocal threadLocal = y81Var.f14788b;
                int i6 = this.f6483b;
                try {
                    if (i6 != 0) {
                        if (i6 != 1) {
                            C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        iw2.m4236H(obj);
                        mp1 mp1Var = (mp1) obj;
                        threadLocal.set(Boolean.FALSE);
                        return mp1Var;
                    }
                    iw2.m4236H(obj);
                    Object obj4 = threadLocal.get();
                    Boolean bool = Boolean.TRUE;
                    if (mb1.m5298b(obj4, bool)) {
                        C0933v1.m7860g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool);
                    my0 my0Var = y81Var.f14789c;
                    c30 c30Var = new c30((vt0) obj2, interfaceC0659nx, i2);
                    this.f6483b = 1;
                    obj = my0Var.mo5497k(new xy1(c30Var, interfaceC0659nx, i2), this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                    mp1 mp1Var2 = (mp1) obj;
                    threadLocal.set(Boolean.FALSE);
                    return mp1Var2;
                } catch (Throwable th) {
                    threadLocal.set(Boolean.FALSE);
                    throw th;
                }
            case 4:
                if2 if2Var = (if2) obj2;
                int i7 = this.f6483b;
                if (i7 == 0) {
                    iw2.m4236H(obj);
                    if (((AtomicInteger) ((C0777qv) if2Var.f5509e).f11180b).get() <= 0) {
                        C0933v1.m7860g("Check failed.");
                    }
                    ay0.m754l(((InterfaceC0440hy) if2Var.f5506b).mo3907b());
                    k20Var = (k20) if2Var.f5507c;
                    C0914uj c0914uj = (C0914uj) if2Var.f5508d;
                    this.f6484c = k20Var;
                    this.f6483b = 1;
                    c0914uj.getClass();
                    obj = C0914uj.m7730A(c0914uj, this);
                    if (obj != enumC0475iy) {
                        this.f6484c = null;
                        this.f6483b = 2;
                        break;
                    }
                    return enumC0475iy;
                }
                if (i7 == 1) {
                    k20Var = (k20) this.f6484c;
                    iw2.m4236H(obj);
                    this.f6484c = null;
                    this.f6483b = 2;
                    break;
                } else if (i7 == 2) {
                    iw2.m4236H(obj);
                } else {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                }
                if (((AtomicInteger) ((C0777qv) if2Var.f5509e).f11180b).decrementAndGet() == 0) {
                    return fu2Var;
                }
                ay0.m754l(((InterfaceC0440hy) if2Var.f5506b).mo3907b());
                k20Var = (k20) if2Var.f5507c;
                C0914uj c0914uj2 = (C0914uj) if2Var.f5508d;
                this.f6484c = k20Var;
                this.f6483b = 1;
                c0914uj2.getClass();
                obj = C0914uj.m7730A(c0914uj2, this);
                if (obj != enumC0475iy) {
                    this.f6484c = null;
                    this.f6483b = 2;
                    break;
                }
                return enumC0475iy;
                return null;
            default:
                int i8 = this.f6483b;
                if (i8 == 0) {
                    iw2.m4236H(obj);
                    Object obj5 = this.f6484c;
                    this.f6483b = 1;
                    return ((to0) obj2).mo592b(obj5, this) == enumC0475iy ? enumC0475iy : fu2Var;
                }
                if (i8 == 1) {
                    iw2.m4236H(obj);
                    return fu2Var;
                }
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k20(Object obj, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f6482a = i;
        this.f6485d = obj;
    }
}
