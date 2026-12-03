package p000;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z50 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f15252a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f15253b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f15254c;

    /* JADX INFO: renamed from: d */
    public boolean f15255d;

    /* JADX INFO: renamed from: e */
    public boolean f15256e;

    public z50(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f15252a = viewGroup;
        this.f15253b = new ArrayList();
        this.f15254c = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    public static final z50 m9069f(ViewGroup viewGroup, at0 at0Var) {
        viewGroup.getClass();
        at0Var.getClass();
        at0Var.m676E().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof z50) {
            return (z50) tag;
        }
        z50 z50Var = new z50(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, z50Var);
        return z50Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9070a(int i, int i2, ht0 ht0Var) {
        synchronized (this.f15253b) {
            C0537km c0537km = new C0537km();
            hs0 hs0Var = ht0Var.f5218c;
            hs0Var.getClass();
            ui2 ui2VarM9073d = m9073d(hs0Var);
            if (ui2VarM9073d != null) {
                ui2VarM9073d.m7728c(i, i2);
                return;
            }
            final ui2 ui2Var = new ui2(i, i2, ht0Var, c0537km);
            this.f15253b.add(ui2Var);
            final int i3 = 0;
            ui2Var.f12815d.add(new Runnable(this) { // from class: ti2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ z50 f12402b;

                {
                    this.f12402b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    ui2 ui2Var2 = ui2Var;
                    z50 z50Var = this.f12402b;
                    switch (i4) {
                        case 0:
                            if (z50Var.f15253b.contains(ui2Var2)) {
                                int i5 = ui2Var2.f12812a;
                                View view = ui2Var2.f12814c.f5168N;
                                view.getClass();
                                hl0.m3736a(view, i5);
                            }
                            break;
                        default:
                            z50Var.f15253b.remove(ui2Var2);
                            z50Var.f15254c.remove(ui2Var2);
                            break;
                    }
                }
            });
            final int i4 = 1;
            ui2Var.f12815d.add(new Runnable(this) { // from class: ti2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ z50 f12402b;

                {
                    this.f12402b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i5 = i4;
                    ui2 ui2Var2 = ui2Var;
                    z50 z50Var = this.f12402b;
                    switch (i5) {
                        case 0:
                            if (z50Var.f15253b.contains(ui2Var2)) {
                                int i6 = ui2Var2.f12812a;
                                View view = ui2Var2.f12814c.f5168N;
                                view.getClass();
                                hl0.m3736a(view, i6);
                            }
                            break;
                        default:
                            z50Var.f15253b.remove(ui2Var2);
                            z50Var.f15254c.remove(ui2Var2);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9071b(ArrayList arrayList, boolean z) {
        Object obj;
        int i;
        Object obj2;
        ArrayList arrayList2;
        int i2;
        z50 z50Var = this;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            obj = null;
            i = 2;
            if (i3 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i3);
            i3++;
            ui2 ui2Var = (ui2) obj2;
            View view = ui2Var.f12814c.f5168N;
            view.getClass();
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility != 0) {
                    if (visibility != 4 && visibility != 8) {
                        pt1.m6581o(hl0.m3740e(visibility, "Unknown visibility "));
                        return;
                    }
                } else if (ui2Var.f12812a != 2) {
                    break;
                }
            }
        }
        ui2 ui2Var2 = (ui2) obj2;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            ui2 ui2Var3 = (ui2) objPrevious;
            View view2 = ui2Var3.f12814c.f5168N;
            view2.getClass();
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    pt1.m6581o(hl0.m3740e(visibility2, "Unknown visibility "));
                    return;
                }
            }
            if (ui2Var3.f12812a == 2) {
                obj = objPrevious;
                break;
            }
        }
        ui2 ui2Var4 = (ui2) obj;
        if (at0.m668F(2)) {
            Objects.toString(ui2Var2);
            Objects.toString(ui2Var4);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(arrayList);
        hs0 hs0Var = ((ui2) AbstractC0617ms.m5432R(arrayList)).f12814c;
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList.get(i4);
            i4++;
            fs0 fs0Var = ((ui2) obj3).f12814c.f5171Q;
            fs0 fs0Var2 = hs0Var.f5171Q;
            fs0Var.f4191b = fs0Var2.f4191b;
            fs0Var.f4192c = fs0Var2.f4192c;
            fs0Var.f4193d = fs0Var2.f4193d;
            fs0Var.f4194e = fs0Var2.f4194e;
        }
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList.get(i5);
            i5++;
            ui2 ui2Var5 = (ui2) obj4;
            C0537km c0537km = new C0537km();
            ui2Var5.m7729d();
            LinkedHashSet linkedHashSet = ui2Var5.f12816e;
            linkedHashSet.add(c0537km);
            arrayList3.add(new v50(ui2Var5, c0537km, z));
            C0537km c0537km2 = new C0537km();
            ui2Var5.m7729d();
            linkedHashSet.add(c0537km2);
            boolean z2 = !z ? ui2Var5 != ui2Var4 : ui2Var5 != ui2Var2;
            hs0 hs0Var2 = ui2Var5.f12814c;
            w50 w50Var = new w50(ui2Var5, c0537km2);
            if (ui2Var5.f12812a == 2) {
                if (z) {
                    fs0 fs0Var3 = hs0Var2.f5171Q;
                } else {
                    hs0Var2.getClass();
                }
            } else if (z) {
                fs0 fs0Var4 = hs0Var2.f5171Q;
            } else {
                hs0Var2.getClass();
            }
            if (ui2Var5.f12812a == 2) {
                if (z) {
                    fs0 fs0Var5 = hs0Var2.f5171Q;
                } else {
                    fs0 fs0Var6 = hs0Var2.f5171Q;
                }
            }
            if (z2) {
                if (z) {
                    fs0 fs0Var7 = hs0Var2.f5171Q;
                } else {
                    hs0Var2.getClass();
                }
            }
            arrayList4.add(w50Var);
            ui2Var5.f12815d.add(new RunnableC0553l1(arrayList5, ui2Var5, z50Var));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList4.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj5 = arrayList4.get(i6);
            i6++;
            if (!((w50) obj5).m6623k()) {
                arrayList6.add(obj5);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList6.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj6 = arrayList6.get(i7);
            i7++;
            ((w50) obj6).getClass();
        }
        int size6 = arrayList7.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj7 = arrayList7.get(i8);
            i8++;
            ((w50) obj7).getClass();
        }
        int size7 = arrayList4.size();
        int i9 = 0;
        while (i9 < size7) {
            Object obj8 = arrayList4.get(i9);
            i9++;
            w50 w50Var2 = (w50) obj8;
            linkedHashMap.put((ui2) w50Var2.f10621a, Boolean.FALSE);
            w50Var2.m6621e();
        }
        boolean zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup = z50Var.f15252a;
        Context context = viewGroup.getContext();
        ArrayList arrayList8 = new ArrayList();
        int size8 = arrayList3.size();
        boolean z3 = false;
        int i10 = 0;
        while (i10 < size8) {
            i10++;
            v50 v50Var = (v50) arrayList3.get(i10);
            if (v50Var.m6623k()) {
                v50Var.m6621e();
            } else {
                context.getClass();
                te0 te0VarM7905x = v50Var.m7905x(context);
                if (te0VarM7905x == null) {
                    v50Var.m6621e();
                } else {
                    Animator animator = (Animator) te0VarM7905x.f12360c;
                    if (animator == null) {
                        arrayList8.add(v50Var);
                    } else {
                        i2 = i;
                        ui2 ui2Var6 = (ui2) v50Var.f10621a;
                        hs0 hs0Var3 = ui2Var6.f12814c;
                        arrayList2 = arrayList8;
                        if (mb1.m5298b(linkedHashMap.get(ui2Var6), Boolean.TRUE)) {
                            if (at0.m668F(i2)) {
                                Objects.toString(hs0Var3);
                            }
                            v50Var.m6621e();
                            z50Var = this;
                            arrayList8 = arrayList2;
                            i = i2;
                        } else {
                            boolean z4 = ui2Var6.f12812a == 3;
                            if (z4) {
                                arrayList5.remove(ui2Var6);
                            }
                            View view3 = hs0Var3.f5168N;
                            viewGroup.startViewTransition(view3);
                            int i11 = size8;
                            LinkedHashMap linkedHashMap2 = linkedHashMap;
                            z50Var = this;
                            animator.addListener(new x50(z50Var, view3, z4, ui2Var6, v50Var));
                            animator.setTarget(view3);
                            animator.start();
                            if (at0.m668F(i2)) {
                                ui2Var6.toString();
                            }
                            ((C0537km) v50Var.f10622b).m4800a(new C0058b5(6, animator, ui2Var6));
                            linkedHashMap = linkedHashMap2;
                            arrayList8 = arrayList2;
                            size8 = i11;
                            i = i2;
                            z3 = true;
                        }
                    }
                }
            }
            arrayList2 = arrayList8;
            i2 = i;
            z50Var = this;
            arrayList8 = arrayList2;
            i = i2;
        }
        ArrayList arrayList9 = arrayList8;
        int i12 = i;
        int size9 = arrayList9.size();
        int i13 = 0;
        while (i13 < size9) {
            Object obj9 = arrayList9.get(i13);
            i13++;
            v50 v50Var2 = (v50) obj9;
            ui2 ui2Var7 = (ui2) v50Var2.f10621a;
            hs0 hs0Var4 = ui2Var7.f12814c;
            if (zContainsValue) {
                if (at0.m668F(i12)) {
                    Objects.toString(hs0Var4);
                }
                v50Var2.m6621e();
            } else if (z3) {
                if (at0.m668F(i12)) {
                    Objects.toString(hs0Var4);
                }
                v50Var2.m6621e();
            } else {
                View view4 = hs0Var4.f5168N;
                context.getClass();
                te0 te0VarM7905x2 = v50Var2.m7905x(context);
                if (te0VarM7905x2 == null) {
                    C0933v1.m7860g("Required value was null.");
                    return;
                }
                Animation animation = (Animation) te0VarM7905x2.f12359b;
                if (animation == null) {
                    C0933v1.m7860g("Required value was null.");
                    return;
                }
                int i14 = size9;
                if (ui2Var7.f12812a != 1) {
                    view4.startAnimation(animation);
                    v50Var2.m6621e();
                } else {
                    viewGroup.startViewTransition(view4);
                    ls0 ls0Var = new ls0(animation, viewGroup, view4);
                    ls0Var.setAnimationListener(new y50(ui2Var7, z50Var, view4, v50Var2));
                    view4.startAnimation(ls0Var);
                    if (at0.m668F(i12)) {
                        ui2Var7.toString();
                    }
                }
                ((C0537km) v50Var2.f10622b).m4800a(new t00(view4, z50Var, v50Var2, ui2Var7));
                size9 = i14;
            }
        }
        int size10 = arrayList5.size();
        int i15 = 0;
        while (i15 < size10) {
            Object obj10 = arrayList5.get(i15);
            i15++;
            ui2 ui2Var8 = (ui2) obj10;
            View view5 = ui2Var8.f12814c.f5168N;
            int i16 = ui2Var8.f12812a;
            view5.getClass();
            hl0.m3736a(view5, i16);
        }
        arrayList5.clear();
        if (at0.m668F(i12)) {
            Objects.toString(ui2Var2);
            Objects.toString(ui2Var4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9072c() {
        if (this.f15256e) {
            return;
        }
        ViewGroup viewGroup = this.f15252a;
        WeakHashMap weakHashMap = fz2.f4305a;
        if (!viewGroup.isAttachedToWindow()) {
            m9074e();
            this.f15255d = false;
            return;
        }
        synchronized (this.f15253b) {
            try {
                if (!this.f15253b.isEmpty()) {
                    ArrayList arrayList = this.f15254c;
                    arrayList.getClass();
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    this.f15254c.clear();
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ui2 ui2Var = (ui2) obj;
                        if (at0.m668F(2)) {
                            Objects.toString(ui2Var);
                        }
                        ui2Var.m7726a();
                        if (!ui2Var.f12818g) {
                            this.f15254c.add(ui2Var);
                        }
                    }
                    m9075g();
                    ArrayList arrayList3 = this.f15253b;
                    arrayList3.getClass();
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    this.f15253b.clear();
                    this.f15254c.addAll(arrayList4);
                    at0.m668F(2);
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        ((ui2) obj2).m7729d();
                    }
                    m9071b(arrayList4, this.f15255d);
                    this.f15255d = false;
                    at0.m668F(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final ui2 m9073d(hs0 hs0Var) {
        Object obj;
        ArrayList arrayList = this.f15253b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            obj = arrayList.get(i);
            i++;
            ui2 ui2Var = (ui2) obj;
            if (mb1.m5298b(ui2Var.f12814c, hs0Var) && !ui2Var.f12817f) {
                return (ui2) obj;
            }
        }
        obj = null;
        return (ui2) obj;
    }

    /* JADX INFO: renamed from: e */
    public final void m9074e() {
        at0.m668F(2);
        ViewGroup viewGroup = this.f15252a;
        WeakHashMap weakHashMap = fz2.f4305a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f15253b) {
            try {
                m9075g();
                ArrayList arrayList = this.f15253b;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ui2) obj).m7729d();
                }
                ArrayList arrayList2 = this.f15254c;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList(arrayList2);
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    ui2 ui2Var = (ui2) obj2;
                    if (at0.m668F(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f15252a);
                        }
                        Objects.toString(ui2Var);
                    }
                    ui2Var.m7726a();
                }
                ArrayList arrayList4 = this.f15253b;
                arrayList4.getClass();
                ArrayList arrayList5 = new ArrayList(arrayList4);
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ui2 ui2Var2 = (ui2) obj3;
                    if (at0.m668F(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.f15252a);
                        }
                        Objects.toString(ui2Var2);
                    }
                    ui2Var2.m7726a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9075g() {
        ArrayList arrayList = this.f15253b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui2 ui2Var = (ui2) obj;
            int i2 = 2;
            if (ui2Var.f12813b == 2) {
                int visibility = ui2Var.f12814c.m3842S().getVisibility();
                if (visibility != 0) {
                    i2 = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            pt1.m6581o(hl0.m3740e(visibility, "Unknown visibility "));
                            return;
                        }
                        i2 = 3;
                    }
                }
                ui2Var.m7728c(i2, 1);
            }
        }
    }
}
