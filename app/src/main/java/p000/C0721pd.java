package p000;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: pd */
/* JADX INFO: loaded from: classes.dex */
public final class C0721pd extends os2 {

    /* JADX INFO: renamed from: J */
    public int f10280J;

    /* JADX INFO: renamed from: H */
    public ArrayList f10278H = new ArrayList();

    /* JADX INFO: renamed from: I */
    public boolean f10279I = true;

    /* JADX INFO: renamed from: K */
    public boolean f10281K = false;

    /* JADX INFO: renamed from: L */
    public int f10282L = 0;

    public C0721pd() {
        m6452M(1);
        m6449J(new dj0(2));
        m6449J(new C0429hn());
        m6449J(new dj0(1));
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: A */
    public final void mo6306A() {
        ArrayList arrayList;
        if (this.f10278H.isEmpty()) {
            m6313H();
            m6323m();
            return;
        }
        ts2 ts2Var = new ts2();
        ts2Var.f12519b = this;
        ArrayList arrayList2 = this.f10278H;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((os2) obj).m6315a(ts2Var);
        }
        this.f10280J = this.f10278H.size();
        if (this.f10279I) {
            ArrayList arrayList3 = this.f10278H;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ((os2) obj2).mo6306A();
            }
            return;
        }
        int i3 = 1;
        while (true) {
            int size3 = this.f10278H.size();
            arrayList = this.f10278H;
            if (i3 >= size3) {
                break;
            }
            ((os2) arrayList.get(i3 - 1)).m6315a(new ts2((os2) this.f10278H.get(i3)));
            i3++;
        }
        os2 os2Var = (os2) arrayList.get(0);
        if (os2Var != null) {
            os2Var.mo6306A();
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: C */
    public final void mo6308C(k61 k61Var) {
        this.f10282L |= 8;
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6308C(k61Var);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: E */
    public final void mo6310E(sg1 sg1Var) {
        super.mo6310E(sg1Var);
        this.f10282L |= 4;
        if (this.f10278H != null) {
            for (int i = 0; i < this.f10278H.size(); i++) {
                ((os2) this.f10278H.get(i)).mo6310E(sg1Var);
            }
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: F */
    public final void mo6311F() {
        this.f10282L |= 2;
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6311F();
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: G */
    public final void mo6312G(long j) {
        this.f9939b = j;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: I */
    public final String mo6314I(String str) {
        String strMo6314I = super.mo6314I(str);
        for (int i = 0; i < this.f10278H.size(); i++) {
            strMo6314I = strMo6314I + "\n" + ((os2) this.f10278H.get(i)).mo6314I(str.concat("  "));
        }
        return strMo6314I;
    }

    /* JADX INFO: renamed from: J */
    public final void m6449J(os2 os2Var) {
        this.f10278H.add(os2Var);
        os2Var.f9947p = this;
        long j = this.f9940c;
        if (j >= 0) {
            os2Var.mo6307B(j);
        }
        if ((this.f10282L & 1) != 0) {
            os2Var.mo6309D(this.f9941d);
        }
        if ((this.f10282L & 2) != 0) {
            os2Var.mo6311F();
        }
        if ((this.f10282L & 4) != 0) {
            os2Var.mo6310E(this.f9937C);
        }
        if ((this.f10282L & 8) != 0) {
            os2Var.mo6308C(null);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void mo6307B(long j) {
        ArrayList arrayList;
        this.f9940c = j;
        if (j < 0 || (arrayList = this.f10278H) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6307B(j);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void mo6309D(TimeInterpolator timeInterpolator) {
        this.f10282L |= 1;
        ArrayList arrayList = this.f10278H;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((os2) this.f10278H.get(i)).mo6309D(timeInterpolator);
            }
        }
        this.f9941d = timeInterpolator;
    }

    /* JADX INFO: renamed from: M */
    public final void m6452M(int i) {
        if (i == 0) {
            this.f10279I = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(hl0.m3740e(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f10279I = false;
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: c */
    public final void mo6316c() {
        super.mo6316c();
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6316c();
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: d */
    public final void mo2266d(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        if (m6328u(view)) {
            ArrayList arrayList = this.f10278H;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                os2 os2Var = (os2) obj;
                if (os2Var.m6328u(view)) {
                    os2Var.mo2266d(ws2Var);
                    ws2Var.f14036c.add(os2Var);
                }
            }
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: f */
    public final void mo6318f(ws2 ws2Var) {
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6318f(ws2Var);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: g */
    public final void mo2267g(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        if (m6328u(view)) {
            ArrayList arrayList = this.f10278H;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                os2 os2Var = (os2) obj;
                if (os2Var.m6328u(view)) {
                    os2Var.mo2267g(ws2Var);
                    ws2Var.f14036c.add(os2Var);
                }
            }
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final os2 clone() {
        C0721pd c0721pd = (C0721pd) super.clone();
        c0721pd.f10278H = new ArrayList();
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            os2 os2VarClone = ((os2) this.f10278H.get(i)).clone();
            c0721pd.f10278H.add(os2VarClone);
            os2VarClone.f9947p = c0721pd;
        }
        return c0721pd;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: l */
    public final void mo6322l(ViewGroup viewGroup, if2 if2Var, if2 if2Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f9939b;
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            os2 os2Var = (os2) this.f10278H.get(i);
            if (j > 0 && (this.f10279I || i == 0)) {
                long j2 = os2Var.f9939b;
                if (j2 > 0) {
                    os2Var.mo6312G(j2 + j);
                } else {
                    os2Var.mo6312G(j);
                }
            }
            os2Var.mo6322l(viewGroup, if2Var, if2Var2, arrayList, arrayList2);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: n */
    public final void mo6324n() {
        for (int i = 0; i < this.f10278H.size(); i++) {
            ((os2) this.f10278H.get(i)).mo6324n();
        }
        super.mo6324n();
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: x */
    public final void mo6330x(View view) {
        super.mo6330x(view);
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6330x(view);
        }
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: y */
    public final os2 mo6331y(ns2 ns2Var) {
        super.mo6331y(ns2Var);
        return this;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: z */
    public final void mo6332z(View view) {
        super.mo6332z(view);
        int size = this.f10278H.size();
        for (int i = 0; i < size; i++) {
            ((os2) this.f10278H.get(i)).mo6332z(view);
        }
    }
}
