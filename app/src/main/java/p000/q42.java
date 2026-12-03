package p000;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q42 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10691a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RecyclerView f10692b;

    public /* synthetic */ q42(RecyclerView recyclerView, int i) {
        this.f10691a = i;
        this.f10692b = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.f10691a;
        RecyclerView recyclerView = this.f10692b;
        switch (i) {
            case 0:
                if (recyclerView.f799z && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f795x) {
                        recyclerView.requestLayout();
                    } else if (!recyclerView.f731C) {
                        recyclerView.m529k();
                    } else {
                        recyclerView.f729B = true;
                    }
                    break;
                }
                break;
            default:
                x42 x42Var = recyclerView.f749R;
                if (x42Var != null) {
                    j50 j50Var = (j50) x42Var;
                    long j = j50Var.f14238d;
                    ArrayList arrayList = j50Var.f6007h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = j50Var.f6009j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = j50Var.f6010k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = j50Var.f6008i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            q52 q52Var = (q52) obj;
                            View view = q52Var.f10702a;
                            ArrayList arrayList5 = arrayList;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            j50Var.f6016q.add(q52Var);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new e50(j50Var, q52Var, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList5;
                            zIsEmpty = zIsEmpty;
                            zIsEmpty2 = zIsEmpty2;
                        }
                        boolean z2 = zIsEmpty;
                        boolean z3 = zIsEmpty2;
                        arrayList.clear();
                        if (!z3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList2);
                            j50Var.f6012m.add(arrayList6);
                            arrayList2.clear();
                            d50 d50Var = new d50(j50Var, arrayList6, 0);
                            if (z2) {
                                d50Var.run();
                            } else {
                                View view2 = ((i50) arrayList6.get(0)).f5385a.f10702a;
                                WeakHashMap weakHashMap = fz2.f4305a;
                                view2.postOnAnimationDelayed(d50Var, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList3);
                            j50Var.f6013n.add(arrayList7);
                            arrayList3.clear();
                            d50 d50Var2 = new d50(j50Var, arrayList7, 1);
                            if (z2) {
                                d50Var2.run();
                            } else {
                                View view3 = ((h50) arrayList7.get(0)).f4832a.f10702a;
                                WeakHashMap weakHashMap2 = fz2.f4305a;
                                view3.postOnAnimationDelayed(d50Var2, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.addAll(arrayList4);
                            j50Var.f6011l.add(arrayList8);
                            arrayList4.clear();
                            d50 d50Var3 = new d50(j50Var, arrayList8, 2);
                            if (z2 && z3 && zIsEmpty3) {
                                d50Var3.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!z3 ? j50Var.f14239e : 0L, zIsEmpty3 ? 0L : j50Var.f14240f) + j;
                                z = false;
                                View view4 = ((q52) arrayList8.get(0)).f10702a;
                                WeakHashMap weakHashMap3 = fz2.f4305a;
                                view4.postOnAnimationDelayed(d50Var3, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                recyclerView.f786s0 = z;
                break;
        }
    }
}
