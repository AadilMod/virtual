package p000;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v91 implements rf0 {

    /* JADX INFO: renamed from: f */
    public static final t91 f13210f;

    /* JADX INFO: renamed from: g */
    public static final t91 f13211g;

    /* JADX INFO: renamed from: a */
    public final HashMap f13213a;

    /* JADX INFO: renamed from: b */
    public final HashMap f13214b;

    /* JADX INFO: renamed from: c */
    public final s91 f13215c;

    /* JADX INFO: renamed from: d */
    public boolean f13216d;

    /* JADX INFO: renamed from: e */
    public static final s91 f13209e = new s91(0);

    /* JADX INFO: renamed from: h */
    public static final u91 f13212h = new u91();

    /* JADX WARN: Type inference failed for: r0v1, types: [t91] */
    /* JADX WARN: Type inference failed for: r0v2, types: [t91] */
    static {
        final int i = 0;
        f13210f = new hx2() { // from class: t91
            @Override // p000.pf0
            /* JADX INFO: renamed from: a */
            public final void mo144a(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((ix2) obj2).mo4279b((String) obj);
                        break;
                    default:
                        ((ix2) obj2).mo4280c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        f13211g = new hx2() { // from class: t91
            @Override // p000.pf0
            /* JADX INFO: renamed from: a */
            public final void mo144a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((ix2) obj2).mo4279b((String) obj);
                        break;
                    default:
                        ((ix2) obj2).mo4280c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public v91() {
        HashMap map = new HashMap();
        this.f13213a = map;
        HashMap map2 = new HashMap();
        this.f13214b = map2;
        this.f13215c = f13209e;
        this.f13216d = false;
        map2.put(String.class, f13210f);
        map.remove(String.class);
        map2.put(Boolean.class, f13211g);
        map.remove(Boolean.class);
        map2.put(Date.class, f13212h);
        map.remove(Date.class);
    }

    /* JADX INFO: renamed from: a */
    public final rf0 m7952a(Class cls, vs1 vs1Var) {
        this.f13213a.put(cls, vs1Var);
        this.f13214b.remove(cls);
        return this;
    }
}
