package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n91 extends yu0 implements lu0 {

    /* JADX INFO: renamed from: a */
    public static final n91 f8299a = new n91(3, q91.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
        ay0.m757x(q91Var, true, new k91(q91Var));
        throw null;
    }
}
