package p000;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hn1 {

    /* JADX INFO: renamed from: a */
    public final te0 f5091a;

    /* JADX INFO: renamed from: b */
    public final o51 f5092b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5093c;

    public hn1(Context context, o51 o51Var) {
        te0 te0Var = new te0(context, 25);
        this.f5093c = new HashMap();
        this.f5091a = te0Var;
        this.f5092b = o51Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ys2 m3791a(String str) {
        if (this.f5093c.containsKey(str)) {
            return (ys2) this.f5093c.get(str);
        }
        CctBackendFactory cctBackendFactoryM7502B = this.f5091a.m7502B(str);
        if (cctBackendFactoryM7502B == null) {
            return null;
        }
        o51 o51Var = this.f5092b;
        ys2 ys2VarCreate = cctBackendFactoryM7502B.create(new C0945vd((Context) o51Var.f8859b, (vh1) o51Var.f8860c, (vh1) o51Var.f8861d, str));
        this.f5093c.put(str, ys2VarCreate);
        return ys2VarCreate;
    }
}
