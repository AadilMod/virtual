package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p91 extends yu0 implements lu0 {

    /* JADX INFO: renamed from: a */
    public static final p91 f10228a = new p91(3, q91.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p000.lu0
    /* JADX INFO: renamed from: a */
    public final Object mo2179a(Object obj, Object obj2, Object obj3) {
        Object objM6716w;
        q91 q91Var = (q91) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q91.f10813a;
        do {
            objM6716w = q91Var.m6716w();
            if (!(objM6716w instanceof y41)) {
                throw null;
            }
        } while (q91Var.m6698N(objM6716w) < 0);
        ay0.m757x(q91Var, true, new l91());
        throw null;
    }
}
