package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v02 {

    /* JADX INFO: renamed from: c */
    public static final v02 f13073c = new v02();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f13075b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final w73 f13074a = new w73(1);

    /* JADX INFO: renamed from: a */
    public final od2 m7854a(Class cls) {
        si0 si0Var;
        od2 od2VarM4804w;
        Class cls2;
        a71.m104a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f13075b;
        od2 od2Var = (od2) concurrentHashMap.get(cls);
        if (od2Var != null) {
            return od2Var;
        }
        w73 w73Var = this.f13074a;
        w73Var.getClass();
        Class cls3 = sd2.f11929a;
        if (!lw0.class.isAssignableFrom(cls) && (cls2 = sd2.f11929a) != null && !cls2.isAssignableFrom(cls)) {
            pt1.m6581o("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        f42 f42VarMo1396a = ((ci1) w73Var.f13766a).mo1396a(cls);
        if ((f42VarMo1396a.f3783d & 2) == 2) {
            if (lw0.class.isAssignableFrom(cls)) {
                od2VarM4804w = new mm1(sd2.f11931c, ti0.f12398a, f42VarMo1396a.f3780a);
            } else {
                mu2 mu2Var = sd2.f11930b;
                si0 si0Var2 = ti0.f12399b;
                if (si0Var2 == null) {
                    C0933v1.m7860g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                od2VarM4804w = new mm1(mu2Var, si0Var2, f42VarMo1396a.f3780a);
            }
        } else if (lw0.class.isAssignableFrom(cls)) {
            hr1 hr1Var = ir1.f5742b;
            nd1 nd1Var = od1.f8954b;
            mu2 mu2Var2 = sd2.f11931c;
            si0 si0Var3 = li2.m5079t(f42VarMo1396a.m2982a()) != 1 ? ti0.f12398a : null;
            ni1 ni1Var = oi1.f9044b;
            if (!(f42VarMo1396a instanceof f42)) {
                int[] iArr = km1.f6845n;
                qm0.m6792b();
                return null;
            }
            od2VarM4804w = km1.m4804w(f42VarMo1396a, hr1Var, nd1Var, mu2Var2, si0Var3, ni1Var);
        } else {
            hr1 hr1Var2 = ir1.f5741a;
            nd1 nd1Var2 = od1.f8953a;
            mu2 mu2Var3 = sd2.f11930b;
            if (li2.m5079t(f42VarMo1396a.m2982a()) != 1) {
                si0 si0Var4 = ti0.f12399b;
                if (si0Var4 == null) {
                    C0933v1.m7860g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                si0Var = si0Var4;
            } else {
                si0Var = null;
            }
            ni1 ni1Var2 = oi1.f9043a;
            if (!(f42VarMo1396a instanceof f42)) {
                int[] iArr2 = km1.f6845n;
                qm0.m6792b();
                return null;
            }
            od2VarM4804w = km1.m4804w(f42VarMo1396a, hr1Var2, nd1Var2, mu2Var3, si0Var, ni1Var2);
        }
        od2 od2Var2 = (od2) concurrentHashMap.putIfAbsent(cls, od2VarM4804w);
        return od2Var2 != null ? od2Var2 : od2VarM4804w;
    }
}
