package p000;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: gj */
/* JADX INFO: loaded from: classes.dex */
public final class C0388gj extends ay0 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f4543m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC0741px f4544n;

    public /* synthetic */ C0388gj(AbstractC0741px abstractC0741px, int i) {
        this.f4543m = i;
        this.f4544n = abstractC0741px;
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: D */
    public final void mo761D(int i) {
        int i2 = this.f4543m;
        AbstractC0741px abstractC0741px = this.f4544n;
        switch (i2) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0741px;
                    if (bottomSheetBehavior.f2011L) {
                        bottomSheetBehavior.m1552L(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0741px;
                    if (sideSheetBehavior.f2138g) {
                        sideSheetBehavior.m1608w(1);
                    }
                }
                break;
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: E */
    public final void mo762E(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3 = this.f4543m;
        AbstractC0741px abstractC0741px = this.f4544n;
        switch (i3) {
            case 0:
                ((BottomSheetBehavior) abstractC0741px).m1570z(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0741px;
                WeakReference weakReference = sideSheetBehavior.f2148q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    mb1 mb1Var = sideSheetBehavior.f2132a;
                    int left = view.getLeft();
                    int right = view.getRight();
                    switch (mb1Var.f7705a) {
                        case 0:
                            if (left <= mb1Var.f7706b.f2144m) {
                                marginLayoutParams.leftMargin = right;
                            }
                            break;
                        default:
                            int i4 = mb1Var.f7706b.f2144m;
                            if (left <= i4) {
                                marginLayoutParams.rightMargin = i4 - left;
                            }
                            break;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f2153v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                mb1 mb1Var2 = sideSheetBehavior.f2132a;
                switch (mb1Var2.f7705a) {
                    case 0:
                        mb1Var2.m5321n();
                        mb1Var2.m5320m();
                        break;
                    default:
                        int i5 = mb1Var2.f7706b.f2144m;
                        mb1Var2.m5320m();
                        break;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw hl0.m3739d(it);
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c A[PHI: r2
      0x013c: PHI (r2v2 int) = (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v0 int), (r2v0 int) binds: [B:108:0x01c6, B:100:0x01a7, B:92:0x0177, B:95:0x018d, B:77:0x013a, B:75:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x002c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0062. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0012. Please report as an issue. */
    @Override // p000.ay0
    /* JADX INFO: renamed from: F */
    public final void mo763F(View view, float f, float f2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i = this.f4543m;
        int i2 = 3;
        int i3 = 5;
        AbstractC0741px abstractC0741px = this.f4544n;
        switch (i) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0741px;
                if (f2 < 0.0f) {
                    if (!bottomSheetBehavior.f2028b) {
                        int top = view.getTop();
                        SystemClock.uptimeMillis();
                        if (top > bottomSheetBehavior.f2005F) {
                            i2 = 6;
                        }
                    }
                } else if (!bottomSheetBehavior.f2009J || !bottomSheetBehavior.m1553M(view, f2)) {
                    i3 = 4;
                    if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                        int top2 = view.getTop();
                        if (!bottomSheetBehavior.f2028b) {
                            int i4 = bottomSheetBehavior.f2005F;
                            if (top2 < i4) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior.f2007H)) {
                                }
                            } else if (Math.abs(top2 - i4) >= Math.abs(top2 - bottomSheetBehavior.f2007H)) {
                                i2 = i3;
                            }
                            i2 = 6;
                        } else if (Math.abs(top2 - bottomSheetBehavior.f2004E) >= Math.abs(top2 - bottomSheetBehavior.f2007H)) {
                            i2 = i3;
                        }
                    } else {
                        if (!bottomSheetBehavior.f2028b) {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - bottomSheetBehavior.f2005F) < Math.abs(top3 - bottomSheetBehavior.f2007H)) {
                                i2 = 6;
                            }
                        }
                        i2 = i3;
                    }
                } else if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.f2032d) {
                    if (view.getTop() > (bottomSheetBehavior.m1544D() + bottomSheetBehavior.f2023X) / 2) {
                        i2 = i3;
                    } else if (!bottomSheetBehavior.f2028b && Math.abs(view.getTop() - bottomSheetBehavior.m1544D()) >= Math.abs(view.getTop() - bottomSheetBehavior.f2005F)) {
                        i2 = 6;
                    }
                } else {
                    i2 = i3;
                }
                bottomSheetBehavior.m1554N(view, i2, true);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0741px;
                boolean z4 = false;
                switch (sideSheetBehavior.f2132a.f7705a) {
                    case 0:
                        if (f <= 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        break;
                    default:
                        if (f >= 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        break;
                }
                if (!z) {
                    mb1 mb1Var = sideSheetBehavior.f2132a;
                    switch (mb1Var.f7705a) {
                        case 0:
                            if (Math.abs((mb1Var.f7706b.f2142k * f) + view.getLeft()) <= 0.5f) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            break;
                        default:
                            if (Math.abs((mb1Var.f7706b.f2142k * f) + view.getRight()) <= 0.5f) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            break;
                    }
                    if (z2) {
                        switch (sideSheetBehavior.f2132a.f7705a) {
                            case 0:
                                if (Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                break;
                            default:
                                if (Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                break;
                        }
                        if (z3) {
                            i2 = 5;
                        } else {
                            mb1 mb1Var2 = sideSheetBehavior.f2132a;
                            switch (mb1Var2.f7705a) {
                                case 0:
                                    if (view.getRight() < (mb1Var2.m5320m() - mb1Var2.m5321n()) / 2) {
                                        z4 = true;
                                    }
                                    break;
                                default:
                                    if (view.getLeft() > (mb1Var2.m5320m() + mb1Var2.f7706b.f2144m) / 2) {
                                        z4 = true;
                                    }
                                    break;
                            }
                            if (z4) {
                                i2 = 5;
                            }
                        }
                    } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                        int left = view.getLeft();
                        if (Math.abs(left - sideSheetBehavior.f2132a.m5320m()) >= Math.abs(left - sideSheetBehavior.f2132a.m5321n())) {
                            i2 = 5;
                        }
                    } else {
                        i2 = 5;
                    }
                }
                sideSheetBehavior.m1610y(view, i2, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    @Override // p000.ay0
    /* JADX INFO: renamed from: T */
    public final boolean mo774T(View view, int i) {
        WeakReference weakReference;
        WeakReference weakReference2;
        int i2 = this.f4543m;
        AbstractC0741px abstractC0741px = this.f4544n;
        switch (i2) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0741px;
                int i3 = bottomSheetBehavior.f2015P;
                if (i3 != 1 && !bottomSheetBehavior.f2039g0) {
                    if (i3 == 3 && bottomSheetBehavior.f2033d0 == i) {
                        View view2 = null;
                        if (bottomSheetBehavior.f2034e) {
                            WeakReference weakReference3 = bottomSheetBehavior.f2037f0;
                            if (weakReference3 != null) {
                                view2 = (View) weakReference3.get();
                            }
                        } else {
                            ArrayList arrayList = bottomSheetBehavior.f2025Z;
                            if (!arrayList.isEmpty()) {
                                view2 = (View) ((WeakReference) arrayList.get(0)).get();
                            }
                        }
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            SystemClock.uptimeMillis();
                            weakReference = bottomSheetBehavior.f2024Y;
                            if (weakReference != null) {
                                return true;
                            }
                        }
                    } else {
                        SystemClock.uptimeMillis();
                        weakReference = bottomSheetBehavior.f2024Y;
                        if (weakReference != null && weakReference.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0741px;
                return (sideSheetBehavior.f2139h == 1 || (weakReference2 = sideSheetBehavior.f2147p) == null || weakReference2.get() != view) ? false : true;
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: d */
    public final int mo775d(View view, int i) {
        int iM5320m;
        int i2;
        switch (this.f4543m) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4544n;
                mb1 mb1Var = sideSheetBehavior.f2132a;
                switch (mb1Var.f7705a) {
                    case 0:
                        iM5320m = -mb1Var.f7706b.f2143l;
                        break;
                    default:
                        iM5320m = mb1Var.m5320m();
                        break;
                }
                mb1 mb1Var2 = sideSheetBehavior.f2132a;
                switch (mb1Var2.f7705a) {
                    case 0:
                        i2 = mb1Var2.f7706b.f2146o;
                        break;
                    default:
                        i2 = mb1Var2.f7706b.f2144m;
                        break;
                }
                return e20.m2537c(i, iM5320m, i2);
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: e */
    public final int mo776e(View view, int i) {
        switch (this.f4543m) {
            case 0:
                return e20.m2537c(i, ((BottomSheetBehavior) this.f4544n).m1544D(), mo779p());
            default:
                return view.getTop();
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: o */
    public int mo778o(View view) {
        switch (this.f4543m) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4544n;
                return sideSheetBehavior.f2143l + sideSheetBehavior.f2146o;
            default:
                return super.mo778o(view);
        }
    }

    @Override // p000.ay0
    /* JADX INFO: renamed from: p */
    public int mo779p() {
        switch (this.f4543m) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f4544n;
                return bottomSheetBehavior.f2009J ? bottomSheetBehavior.f2023X : bottomSheetBehavior.f2007H;
            default:
                return super.mo779p();
        }
    }
}
