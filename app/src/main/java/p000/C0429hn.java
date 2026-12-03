package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: hn */
/* JADX INFO: loaded from: classes.dex */
public final class C0429hn extends os2 {

    /* JADX INFO: renamed from: H */
    public static final String[] f5078H = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: I */
    public static final C0282dn f5079I = new C0282dn(0, PointF.class, "topLeft");

    /* JADX INFO: renamed from: J */
    public static final C0282dn f5080J = new C0282dn(1, PointF.class, "bottomRight");

    /* JADX INFO: renamed from: K */
    public static final C0282dn f5081K = new C0282dn(2, PointF.class, "bottomRight");

    /* JADX INFO: renamed from: L */
    public static final C0282dn f5082L = new C0282dn(3, PointF.class, "topLeft");

    /* JADX INFO: renamed from: M */
    public static final C0282dn f5083M = new C0282dn(4, PointF.class, "position");

    /* JADX INFO: renamed from: J */
    public static void m3790J(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        HashMap map = ws2Var.f14034a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: d */
    public final void mo2266d(ws2 ws2Var) {
        m3790J(ws2Var);
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: g */
    public final void mo2267g(ws2 ws2Var) {
        m3790J(ws2Var);
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: k */
    public final Animator mo2268k(ViewGroup viewGroup, ws2 ws2Var, ws2 ws2Var2) {
        int i;
        C0429hn c0429hn;
        Animator animatorM7803a;
        if (ws2Var == null) {
            return null;
        }
        HashMap map = ws2Var.f14034a;
        if (ws2Var2 == null) {
            return null;
        }
        HashMap map2 = ws2Var2.f14034a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = ws2Var2.f14035b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        l03.m4911a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            c0429hn = this;
            if (i2 == i3 && i4 == i5) {
                c0429hn.f9937C.getClass();
                animatorM7803a = us1.m7803a(view, f5081K, sg1.m7285a(i6, i8, i7, i9));
            } else {
                c0429hn.f9937C.getClass();
                animatorM7803a = us1.m7803a(view, f5082L, sg1.m7285a(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            c0429hn = this;
            c0429hn.f9937C.getClass();
            animatorM7803a = us1.m7803a(view, f5083M, sg1.m7285a(i2, i4, i3, i5));
        } else {
            c0429hn = this;
            C0392gn c0392gn = new C0392gn(view);
            c0429hn.f9937C.getClass();
            ObjectAnimator objectAnimatorM7803a = us1.m7803a(c0392gn, f5079I, sg1.m7285a(i2, i4, i3, i5));
            c0429hn.f9937C.getClass();
            ObjectAnimator objectAnimatorM7803a2 = us1.m7803a(c0392gn, f5080J, sg1.m7285a(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorM7803a, objectAnimatorM7803a2);
            animatorSet.addListener(new C0318en(c0392gn));
            animatorM7803a = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            by0.m1259z(viewGroup4, true);
            c0429hn.m6326p().m6315a(new C0355fn(viewGroup4));
        }
        return animatorM7803a;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: r */
    public final String[] mo2269r() {
        return f5078H;
    }
}
