package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u02 {

    /* JADX INFO: renamed from: c */
    public static final u02 f12596c = new u02();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f12598b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final w73 f12597a = new w73(24);

    /* JADX INFO: renamed from: a */
    public final nd2 m7612a(Class cls) {
        nd2 nd2VarM4497A;
        ConcurrentHashMap concurrentHashMap = this.f12598b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (nd2) obj;
        }
        w73 w73Var = this.f12597a;
        w73Var.getClass();
        ae0 ae0Var = e20.f3295b;
        Class cls2 = rd2.f11480a;
        if (!kw0.class.isAssignableFrom(cls)) {
            Class cls3 = AbstractC1010x4.f14227a;
            Class cls4 = rd2.f11480a;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                pt1.m6581o("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        Class cls5 = AbstractC1010x4.f14227a;
        if (!kw0.class.isAssignableFrom(cls)) {
            pt1.m6581o("Full runtime messages are not supported by this schema factory: ".concat(cls.getName()));
            return null;
        }
        ((vg3) w73Var.f13766a).getClass();
        if (!kw0.class.isAssignableFrom(cls)) {
            pt1.m6581o("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            e42 e42Var = (e42) kw0.m4878i(cls.asSubclass(kw0.class)).mo5h(3);
            if ((e42Var.f3332d & 2) == 2) {
                nd2VarM4497A = new lm1(rd2.f11481b, e42Var.f3329a);
            } else {
                vg3 vg3Var = rd2.f11481b;
                if (li2.m5079t(e42Var.m2588a()) == 1) {
                    ae0Var = null;
                }
                if (jm1.f6257l == null) {
                    pt1.m6575i("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
                    return null;
                }
                if (!(e42Var instanceof e42)) {
                    qm0.m6792b();
                    return null;
                }
                nd2VarM4497A = jm1.m4497A(e42Var, vg3Var, ae0Var);
            }
            byte[] bArr = z61.f15270a;
            nd2 nd2Var = (nd2) concurrentHashMap.putIfAbsent(cls, nd2VarM4497A);
            return nd2Var != null ? nd2Var : nd2VarM4497A;
        } catch (Exception e) {
            C0933v1.m7863j("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
