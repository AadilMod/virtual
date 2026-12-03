package p000;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class ch3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1705a = 0;

    static {
        Charset.forName("UTF-8");
    }

    /* JADX INFO: renamed from: a */
    public static l93 m1394a(h93 h93Var) {
        i93 i93VarM4999u = l93.m4999u();
        int iM3654v = h93Var.m3654v();
        i93VarM4999u.m5854c();
        ((l93) i93VarM4999u.f8956b).zzd = iM3654v;
        for (g93 g93Var : h93Var.m3655z()) {
            j93 j93VarM4701u = k93.m4701u();
            String strM7950x = g93Var.m3300v().m7950x();
            j93VarM4701u.m5854c();
            k93.m4703w((k93) j93VarM4701u.f8956b, strM7950x);
            int iM3301z = g93Var.m3301z();
            j93VarM4701u.m5854c();
            k93.m4705y((k93) j93VarM4701u.f8956b, iM3301z);
            int iM3298A = g93Var.m3298A();
            j93VarM4701u.m5854c();
            k93.m4704x((k93) j93VarM4701u.f8956b, iM3298A);
            int iM3299u = g93Var.m3299u();
            j93VarM4701u.m5854c();
            ((k93) j93VarM4701u.f8956b).zzf = iM3299u;
            k93 k93Var = (k93) j93VarM4701u.m5853b();
            i93VarM4999u.m5854c();
            l93.m5000v((l93) i93VarM4999u.f8956b, k93Var);
        }
        return (l93) i93VarM4999u.m5853b();
    }
}
