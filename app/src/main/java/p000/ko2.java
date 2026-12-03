package p000;

import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ko2 extends oe3 {

    /* JADX INFO: renamed from: b */
    public final HashMap f6871b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lo2 f6872c;

    public ko2(lo2 lo2Var) {
        this.f6872c = lo2Var;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: m */
    public final void mo970m(d23 d23Var) {
        ArrayList arrayList = this.f6872c.f7375b;
        if ((d23Var.f2835a.mo886d() & 519) != 0) {
            this.f6871b.remove(d23Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j02 j02Var = (j02) arrayList.get(size);
                int i = j02Var.f5928e;
                boolean z = i > 0;
                int i2 = i - 1;
                j02Var.f5928e = i2;
                if (z && i2 == 0) {
                    j02Var.m4329c();
                }
            }
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: n */
    public final void mo971n(d23 d23Var) {
        ArrayList arrayList = this.f6872c.f7375b;
        if ((d23Var.f2835a.mo886d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((j02) arrayList.get(size)).f5928e++;
            }
        }
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: o */
    public final y23 mo972o(y23 y23Var, List list) {
        ArrayList arrayList = this.f6872c.f7375b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            d23 d23Var = (d23) list.get(size);
            Integer num = (Integer) this.f6871b.get(d23Var);
            if (num != null) {
                int iIntValue = num.intValue();
                float fMo883a = d23Var.f2835a.mo883a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fMo883a;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fMo883a;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fMo883a;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fMo883a;
                }
                i |= iIntValue;
            }
        }
        a61 a61VarM95b = a61.m95b(y23Var.f14701a.mo5527h(519), y23Var.f14701a.mo5527h(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            j02 j02Var = (j02) arrayList.get(size2);
            a61 a61Var = j02Var.f5927d;
            ArrayList arrayList2 = j02Var.f5924a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                C0923us c0923us = (C0923us) arrayList2.get(size3);
                int i2 = c0923us.f12972a;
                if ((i2 & i) != 0) {
                    i02 i02Var = c0923us.f12973b;
                    if (!i02Var.f5316d) {
                        i02Var.f5316d = true;
                        ev1 ev1Var = i02Var.f5321i;
                        if (ev1Var != null) {
                            ((View) ev1Var.f3683c).setVisibility(0);
                        }
                    }
                    if (i2 == 1) {
                        int i3 = a61Var.f76a;
                        if (i3 > 0) {
                            c0923us.m7802b(a61VarM95b.f76a / i3);
                        }
                        c0923us.m7801a(rectF.left);
                    } else if (i2 == 2) {
                        int i4 = a61Var.f77b;
                        if (i4 > 0) {
                            c0923us.m7802b(a61VarM95b.f77b / i4);
                        }
                        c0923us.m7801a(rectF.top);
                    } else if (i2 == 4) {
                        int i5 = a61Var.f78c;
                        if (i5 > 0) {
                            c0923us.m7802b(a61VarM95b.f78c / i5);
                        }
                        c0923us.m7801a(rectF.right);
                    } else if (i2 == 8) {
                        int i6 = a61Var.f79d;
                        if (i6 > 0) {
                            c0923us.m7802b(a61VarM95b.f79d / i6);
                        }
                        c0923us.m7801a(rectF.bottom);
                    }
                }
            }
        }
        return y23Var;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: p */
    public final sy2 mo973p(d23 d23Var, sy2 sy2Var) {
        if ((d23Var.f2835a.mo886d() & 519) != 0) {
            a61 a61Var = (a61) sy2Var.f12165c;
            a61 a61Var2 = (a61) sy2Var.f12164b;
            int i = a61Var.f76a != a61Var2.f76a ? 1 : 0;
            if (a61Var.f77b != a61Var2.f77b) {
                i |= 2;
            }
            if (a61Var.f78c != a61Var2.f78c) {
                i |= 4;
            }
            if (a61Var.f79d != a61Var2.f79d) {
                i |= 8;
            }
            this.f6871b.put(d23Var, Integer.valueOf(i));
        }
        return sy2Var;
    }
}
