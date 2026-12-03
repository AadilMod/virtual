package p000;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d50 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2855a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f2856b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ j50 f2857c;

    public /* synthetic */ d50(j50 j50Var, ArrayList arrayList, int i) {
        this.f2855a = i;
        this.f2857c = j50Var;
        this.f2856b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        int i = this.f2855a;
        int i2 = 0;
        ArrayList arrayList = this.f2856b;
        switch (i) {
            case 0:
                int size = arrayList.size();
                while (true) {
                    j50 j50Var = this.f2857c;
                    if (i2 >= size) {
                        arrayList.clear();
                        j50Var.f6012m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i2);
                        i2++;
                        i50 i50Var = (i50) obj;
                        q52 q52Var = i50Var.f5385a;
                        int i3 = i50Var.f5386b;
                        int i4 = i50Var.f5387c;
                        int i5 = i50Var.f5388d;
                        int i6 = i50Var.f5389e;
                        j50Var.getClass();
                        View view = q52Var.f10702a;
                        int i7 = i5 - i3;
                        int i8 = i6 - i4;
                        if (i7 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i8 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        j50Var.f6015p.add(q52Var);
                        viewPropertyAnimatorAnimate.setDuration(j50Var.f14239e).setListener(new f50(j50Var, q52Var, i7, view, i8, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                int size2 = arrayList.size();
                while (true) {
                    j50 j50Var2 = this.f2857c;
                    if (i2 >= size2) {
                        arrayList.clear();
                        j50Var2.f6013n.remove(arrayList);
                        break;
                    } else {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        h50 h50Var = (h50) obj2;
                        ArrayList arrayList2 = j50Var2.f6017r;
                        long j = j50Var2.f14240f;
                        q52 q52Var2 = h50Var.f4832a;
                        View view2 = q52Var2 == null ? null : q52Var2.f10702a;
                        q52 q52Var3 = h50Var.f4833b;
                        View view3 = q52Var3 != null ? q52Var3.f10702a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(h50Var.f4832a);
                            duration.translationX(h50Var.f4836e - h50Var.f4834c);
                            duration.translationY(h50Var.f4837f - h50Var.f4835d);
                            duration.alpha(0.0f).setListener(new g50(j50Var2, h50Var, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(h50Var.f4833b);
                            c = 0;
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new g50(j50Var2, h50Var, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        } else {
                            c = 0;
                        }
                    }
                }
                break;
            default:
                int size3 = arrayList.size();
                while (true) {
                    j50 j50Var3 = this.f2857c;
                    if (i2 >= size3) {
                        arrayList.clear();
                        j50Var3.f6011l.remove(arrayList);
                    } else {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        q52 q52Var4 = (q52) obj3;
                        j50Var3.getClass();
                        View view4 = q52Var4.f10702a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        j50Var3.f6014o.add(q52Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(j50Var3.f14237c).setListener(new e50(j50Var3, q52Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
