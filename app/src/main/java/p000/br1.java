package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class br1 {

    /* JADX INFO: renamed from: a */
    public ViewParent f1414a;

    /* JADX INFO: renamed from: b */
    public ViewParent f1415b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f1416c;

    /* JADX INFO: renamed from: d */
    public boolean f1417d;

    /* JADX INFO: renamed from: e */
    public int[] f1418e;

    public br1(ViewGroup viewGroup) {
        this.f1416c = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1151a(float f, float f2, boolean z) {
        ViewParent viewParentM1155e;
        if (this.f1417d && (viewParentM1155e = m1155e(0)) != null) {
            try {
                return viewParentM1155e.onNestedFling(this.f1416c, f, f2, z);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1155e + " does not implement interface method onNestedFling", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1152b(float f, float f2) {
        ViewParent viewParentM1155e;
        if (this.f1417d && (viewParentM1155e = m1155e(0)) != null) {
            try {
                return viewParentM1155e.onNestedPreFling(this.f1416c, f, f2);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1155e + " does not implement interface method onNestedPreFling", e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1153c(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent viewParentM1155e;
        int i4;
        int i5;
        int[] iArr3;
        if (!this.f1417d || (viewParentM1155e = m1155e(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f1416c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.f1418e == null) {
                this.f1418e = new int[2];
            }
            iArr3 = this.f1418e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentM1155e instanceof cr1) {
            ((cr1) viewParentM1155e).mo325c(viewGroup, i, i2, iArr3, i3);
            viewGroup = viewGroup;
        } else if (i3 == 0) {
            try {
                viewParentM1155e.onNestedPreScroll(viewGroup, i, i2, iArr3);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM1155e + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1154d(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM1155e;
        int i6;
        int i7;
        int[] iArr3;
        if (this.f1417d && (viewParentM1155e = m1155e(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                ViewGroup viewGroup = this.f1416c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (this.f1418e == null) {
                        this.f1418e = new int[2];
                    }
                    int[] iArr4 = this.f1418e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentM1155e instanceof dr1) {
                    ((dr1) viewParentM1155e).mo326d(viewGroup, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentM1155e instanceof cr1) {
                        ((cr1) viewParentM1155e).mo327e(viewGroup, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentM1155e.onNestedScroll(viewGroup, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentM1155e + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final ViewParent m1155e(int i) {
        if (i == 0) {
            return this.f1414a;
        }
        if (i != 1) {
            return null;
        }
        return this.f1415b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1156f(int i) {
        return m1155e(i) != null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1157g(int i, int i2) {
        boolean zOnStartNestedScroll;
        if (!m1156f(i2)) {
            if (this.f1417d) {
                View view = this.f1416c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z = parent instanceof cr1;
                    if (z) {
                        zOnStartNestedScroll = ((cr1) parent).mo328f(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                            zOnStartNestedScroll = false;
                        }
                    } else {
                        zOnStartNestedScroll = false;
                    }
                    if (zOnStartNestedScroll) {
                        if (i2 == 0) {
                            this.f1414a = parent;
                        } else if (i2 == 1) {
                            this.f1415b = parent;
                        }
                        if (z) {
                            ((cr1) parent).mo323a(view2, view, i, i2);
                        } else if (i2 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i);
                            } catch (AbstractMethodError e2) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m1158h(int i) {
        ViewParent viewParentM1155e = m1155e(i);
        if (viewParentM1155e != null) {
            boolean z = viewParentM1155e instanceof cr1;
            ViewGroup viewGroup = this.f1416c;
            if (z) {
                ((cr1) viewParentM1155e).mo324b(viewGroup, i);
            } else if (i == 0) {
                try {
                    viewParentM1155e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM1155e + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.f1414a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f1415b = null;
            }
        }
    }
}
