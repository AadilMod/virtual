package p000;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class r30 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public u52 f11346a;

    /* JADX INFO: renamed from: b */
    public int f11347b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11348c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ u52 f11349d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ s30 f11350e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f11351f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f11352m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(u52 u52Var, s30 s30Var, Object obj, boolean z, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f11349d = u52Var;
        this.f11350e = s30Var;
        this.f11351f = obj;
        this.f11352m = z;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        r30 r30Var = new r30(this.f11349d, this.f11350e, this.f11351f, this.f11352m, interfaceC0659nx);
        r30Var.f11348c = obj;
        return r30Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        return ((r30) create((xl0) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2.f4218a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
    
        if (r6.m8610b(r2, r8) == r7) goto L16;
     */
    @Override // p000.AbstractC0422hg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xl0 xl0Var;
        u52 u52Var;
        int i = this.f11347b;
        Object obj2 = this.f11351f;
        s30 s30Var = this.f11350e;
        u52 u52Var2 = this.f11349d;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (i != 0) {
            if (i == 1) {
                u52Var = this.f11346a;
                xl0Var = (xl0) this.f11348c;
                iw2.m4236H(obj);
            } else {
                if (i != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iw2.m4236H(obj);
            }
            if (this.f11352m) {
                s30Var.f11794n.m8169y(new a20(obj2 != null ? obj2.hashCode() : 0, obj2, u52Var2.f12653a));
            }
            return fu2.f4218a;
        }
        iw2.m4236H(obj);
        xl0 xl0Var2 = (xl0) this.f11348c;
        kh2 kh2VarM7166f = s30Var.m7166f();
        this.f11348c = xl0Var2;
        this.f11346a = u52Var2;
        this.f11347b = 1;
        Integer num = new Integer(((AtomicInteger) kh2VarM7166f.f6789b.f11180b).incrementAndGet());
        if (num != enumC0475iy) {
            xl0Var = xl0Var2;
            obj = num;
            u52Var = u52Var2;
        }
        return enumC0475iy;
        u52Var.f12653a = ((Number) obj).intValue();
        this.f11348c = null;
        this.f11346a = null;
        this.f11347b = 2;
    }
}
