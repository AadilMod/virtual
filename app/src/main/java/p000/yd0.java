package p000;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.insets.ProtectionLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yd0 extends xd0 {
    @Override // p000.vd0, p000.td0, p000.zd0
    /* JADX INFO: renamed from: b */
    public void mo7235b(mo2 mo2Var, mo2 mo2Var2, Window window, View view, boolean z, boolean z2) {
        gf2 a33Var;
        mo2Var.getClass();
        mo2Var2.getClass();
        window.getClass();
        view.getClass();
        int i = 0;
        mb1.m5316x(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int iM5392a = mo2Var.m5392a(z);
        int iM5392a2 = mo2Var2.m5392a(z2);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i2 = 0;
            while (true) {
                if ((i2 < viewGroup.getChildCount() ? 1 : i) == 0) {
                    if (iM5392a != 0 || iM5392a2 != 0) {
                        List listM5682E = AbstractC0654ns.m5682E(new C0923us(2, iM5392a), new C0923us(1, iM5392a2), new C0923us(4, iM5392a2), new C0923us(8, iM5392a2));
                        ProtectionLayout protectionLayout = new ProtectionLayout(((ViewGroup) view).getContext(), listM5682E);
                        protectionLayout.setTag(listM5682E);
                        viewGroup.addView(protectionLayout);
                        break;
                    }
                    break;
                }
                int i3 = i2 + 1;
                View childAt = viewGroup.getChildAt(i2);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                Object tag = childAt.getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(i) instanceof C0923us)) {
                        for (Object obj : (Iterable) tag) {
                            if ((obj instanceof C0923us ? (C0923us) obj : null) != null) {
                                C0923us c0923us = (C0923us) obj;
                                int i4 = c0923us.f12972a;
                                i02 i02Var = c0923us.f12973b;
                                ColorDrawable colorDrawable = c0923us.f12977f;
                                if (i4 == 1) {
                                    c0923us.f12978g = true;
                                    if (c0923us.f12979h != iM5392a2) {
                                        c0923us.f12979h = iM5392a2;
                                        colorDrawable.setColor(iM5392a2);
                                        i02Var.f5317e = colorDrawable;
                                        ev1 ev1Var = i02Var.f5321i;
                                        if (ev1Var != null) {
                                            ((View) ev1Var.f3683c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 2) {
                                    c0923us.f12978g = true;
                                    if (c0923us.f12979h != iM5392a) {
                                        c0923us.f12979h = iM5392a;
                                        colorDrawable.setColor(iM5392a);
                                        i02Var.f5317e = colorDrawable;
                                        ev1 ev1Var2 = i02Var.f5321i;
                                        if (ev1Var2 != null) {
                                            ((View) ev1Var2.f3683c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 4) {
                                    c0923us.f12978g = true;
                                    if (c0923us.f12979h != iM5392a2) {
                                        c0923us.f12979h = iM5392a2;
                                        colorDrawable.setColor(iM5392a2);
                                        i02Var.f5317e = colorDrawable;
                                        ev1 ev1Var3 = i02Var.f5321i;
                                        if (ev1Var3 != null) {
                                            ((View) ev1Var3.f3683c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 8) {
                                    c0923us.f12978g = true;
                                    if (c0923us.f12979h != iM5392a2) {
                                        c0923us.f12979h = iM5392a2;
                                        colorDrawable.setColor(iM5392a2);
                                        i02Var.f5317e = colorDrawable;
                                        ev1 ev1Var4 = i02Var.f5321i;
                                        if (ev1Var4 != null) {
                                            ((View) ev1Var4.f3683c).setBackground(colorDrawable);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                i2 = i3;
                i = 0;
            }
        }
        window.setNavigationBarContrastEnforced(mo2Var2.f7956c == 0);
        wz1 wz1Var = new wz1(view);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            a33Var = new c33(window, wz1Var);
        } else if (i5 >= 30) {
            a33Var = new b33(window, wz1Var);
        } else {
            a33Var = i5 >= 26 ? new a33(window, wz1Var) : new z23(window, wz1Var);
        }
        a33Var.mo888C(!z);
        a33Var.mo53B(!z2);
    }
}
