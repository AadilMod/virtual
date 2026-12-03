package p000;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ey0 extends ContextWrapper {

    /* JADX INFO: renamed from: k */
    public static final nw0 f3703k;

    /* JADX INFO: renamed from: a */
    public final cw1 f3704a;

    /* JADX INFO: renamed from: b */
    public final i12 f3705b;

    /* JADX INFO: renamed from: c */
    public final w11 f3706c;

    /* JADX INFO: renamed from: d */
    public final vg3 f3707d;

    /* JADX INFO: renamed from: e */
    public final List f3708e;

    /* JADX INFO: renamed from: f */
    public final C0942va f3709f;

    /* JADX INFO: renamed from: g */
    public final bg0 f3710g;

    /* JADX INFO: renamed from: h */
    public final C0777qv f3711h;

    /* JADX INFO: renamed from: i */
    public final int f3712i;

    /* JADX INFO: renamed from: j */
    public c82 f3713j;

    static {
        nw0 nw0Var = new nw0();
        nw0Var.f8715a = pr1.f10458a;
        f3703k = nw0Var;
    }

    public ey0(Context context, cw1 cw1Var, ph2 ph2Var, w11 w11Var, vg3 vg3Var, C0942va c0942va, List list, bg0 bg0Var, C0777qv c0777qv) {
        super(context.getApplicationContext());
        this.f3704a = cw1Var;
        this.f3706c = w11Var;
        this.f3707d = vg3Var;
        this.f3708e = list;
        this.f3709f = c0942va;
        this.f3710g = bg0Var;
        this.f3711h = c0777qv;
        this.f3712i = 4;
        this.f3705b = new i12(ph2Var);
    }

    /* JADX INFO: renamed from: a */
    public final n62 m2866a() {
        return (n62) this.f3705b.get();
    }
}
