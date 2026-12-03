package p000;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class xy1 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14630a;

    /* JADX INFO: renamed from: b */
    public int f14631b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14632c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ju0 f14633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xy1(ju0 ju0Var, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f14630a = i;
        this.f14633d = ju0Var;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f14630a;
        ju0 ju0Var = this.f14633d;
        switch (i) {
            case 0:
                xy1 xy1Var = new xy1(ju0Var, interfaceC0659nx, 0);
                xy1Var.f14632c = obj;
                return xy1Var;
            default:
                xy1 xy1Var2 = new xy1(ju0Var, interfaceC0659nx, 1);
                xy1Var2.f14632c = obj;
                return xy1Var2;
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f14630a;
        fu2 fu2Var = fu2.f4218a;
        mp1 mp1Var = (mp1) obj;
        InterfaceC0659nx interfaceC0659nx = (InterfaceC0659nx) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((xy1) create(mp1Var, interfaceC0659nx)).invokeSuspend(fu2Var);
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f14630a;
        ju0 ju0Var = this.f14633d;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        switch (i) {
            case 0:
                int i2 = this.f14631b;
                if (i2 == 0) {
                    iw2.m4236H(obj);
                    mp1 mp1Var = (mp1) this.f14632c;
                    this.f14631b = 1;
                    obj = ju0Var.invoke(mp1Var, this);
                    if (obj == enumC0475iy) {
                        return enumC0475iy;
                    }
                } else {
                    if (i2 != 1) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iw2.m4236H(obj);
                }
                mp1 mp1Var2 = (mp1) obj;
                mp1Var2.getClass();
                ((AtomicBoolean) mp1Var2.f7966b.f6097b).set(true);
                return mp1Var2;
            default:
                int i3 = this.f14631b;
                if (i3 == 0) {
                    iw2.m4236H(obj);
                    mp1 mp1Var3 = new mp1(new LinkedHashMap(((mp1) this.f14632c).m5405a()), false);
                    this.f14632c = mp1Var3;
                    this.f14631b = 1;
                    return ju0Var.invoke(mp1Var3, this) == enumC0475iy ? enumC0475iy : mp1Var3;
                }
                if (i3 != 1) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mp1 mp1Var4 = (mp1) this.f14632c;
                iw2.m4236H(obj);
                return mp1Var4;
        }
    }
}
