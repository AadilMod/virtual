package p000;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aadil.virtual.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class dj0 extends os2 {

    /* JADX INFO: renamed from: I */
    public static final String[] f3015I = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: H */
    public final int f3016H;

    public dj0() {
        this.f3016H = 3;
    }

    /* JADX INFO: renamed from: J */
    public static void m2262J(ws2 ws2Var) {
        View view = ws2Var.f14035b;
        int visibility = view.getVisibility();
        HashMap map = ws2Var.f14034a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: L */
    public static float m2263L(ws2 ws2Var, float f) {
        Float f2;
        return (ws2Var == null || (f2 = (Float) ws2Var.f14034a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX INFO: renamed from: M */
    public static a13 m2264M(ws2 ws2Var, ws2 ws2Var2) {
        a13 a13Var = new a13();
        a13Var.f15a = false;
        a13Var.f16b = false;
        if (ws2Var != null) {
            HashMap map = ws2Var.f14034a;
            if (map.containsKey("android:visibility:visibility")) {
                a13Var.f17c = ((Integer) map.get("android:visibility:visibility")).intValue();
                a13Var.f19e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                a13Var.f17c = -1;
                a13Var.f19e = null;
            }
        } else {
            a13Var.f17c = -1;
            a13Var.f19e = null;
        }
        if (ws2Var2 != null) {
            HashMap map2 = ws2Var2.f14034a;
            if (map2.containsKey("android:visibility:visibility")) {
                a13Var.f18d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                a13Var.f20f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                a13Var.f18d = -1;
                a13Var.f20f = null;
            }
        } else {
            a13Var.f18d = -1;
            a13Var.f20f = null;
        }
        if (ws2Var != null && ws2Var2 != null) {
            int i = a13Var.f17c;
            int i2 = a13Var.f18d;
            if (i != i2 || a13Var.f19e != a13Var.f20f) {
                if (i != i2) {
                    if (i == 0) {
                        a13Var.f16b = false;
                        a13Var.f15a = true;
                        return a13Var;
                    }
                    if (i2 == 0) {
                        a13Var.f16b = true;
                        a13Var.f15a = true;
                        return a13Var;
                    }
                } else {
                    if (a13Var.f20f == null) {
                        a13Var.f16b = false;
                        a13Var.f15a = true;
                        return a13Var;
                    }
                    if (a13Var.f19e == null) {
                        a13Var.f16b = true;
                        a13Var.f15a = true;
                        return a13Var;
                    }
                }
            }
        } else {
            if (ws2Var == null && a13Var.f18d == 0) {
                a13Var.f16b = true;
                a13Var.f15a = true;
                return a13Var;
            }
            if (ws2Var2 == null && a13Var.f17c == 0) {
                a13Var.f16b = false;
                a13Var.f15a = true;
            }
        }
        return a13Var;
    }

    /* JADX INFO: renamed from: K */
    public final ObjectAnimator m2265K(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        l03.f7010a.mo7154u(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, l03.f7011b, f2);
        cj0 cj0Var = new cj0(view);
        objectAnimatorOfFloat.addListener(cj0Var);
        m6326p().m6315a(cj0Var);
        return objectAnimatorOfFloat;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: d */
    public final void mo2266d(ws2 ws2Var) {
        m2262J(ws2Var);
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: g */
    public final void mo2267g(ws2 ws2Var) {
        m2262J(ws2Var);
        View view = ws2Var.f14035b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(l03.f7010a.mo7153n(view)) : Float.valueOf(0.0f);
        }
        ws2Var.f14034a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0213  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (m2264M(m6325o(r3, false), m6327s(r3, false)).f15a != false) goto L9;
     */
    @Override // p000.os2
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator mo2268k(ViewGroup viewGroup, ws2 ws2Var, ws2 ws2Var2) {
        boolean z;
        View view;
        int i;
        char c;
        int i2;
        View view2;
        Animator animator;
        View view3;
        View view4;
        int id;
        ImageView imageView;
        boolean zIsAttachedToWindow;
        boolean z2;
        ViewGroup viewGroup2;
        int i3;
        int iRound;
        Bitmap bitmapCreateBitmap;
        a13 a13VarM2264M = m2264M(ws2Var, ws2Var2);
        if (a13VarM2264M.f15a && (a13VarM2264M.f19e != null || a13VarM2264M.f20f != null)) {
            boolean z3 = a13VarM2264M.f16b;
            int i4 = this.f3016H;
            int i5 = 1;
            if (!z3) {
                int i6 = a13VarM2264M.f18d;
                if ((i4 & 2) == 2 && ws2Var != null) {
                    View view5 = ws2Var.f14035b;
                    View view6 = ws2Var2 != null ? ws2Var2.f14035b : null;
                    View view7 = (View) view5.getTag(R.id.save_overlay_view);
                    if (view7 != null) {
                        i = i6;
                        c = 1;
                        i2 = 0;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view6 == null || view6.getParent() == null) {
                            if (view6 != null) {
                                z = false;
                            }
                            view = null;
                            if (!z) {
                                i = i6;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i5 = i2;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i = i6;
                                c = 1;
                                i5 = 0;
                                i2 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    animator = null;
                                    i2 = 0;
                                    if (m2264M(m6327s(view4, true), m6325o(view4, true)).f15a) {
                                        i = i6;
                                        c = 1;
                                        view2 = view;
                                        id = view4.getId();
                                        if (view4.getParent() == null && id != -1) {
                                            viewGroup.findViewById(id);
                                        }
                                    } else {
                                        boolean z4 = vs2.f13538a;
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        r03 r03Var = l03.f7010a;
                                        r03Var.mo6883K(view5, matrix);
                                        r03Var.mo6884L(viewGroup, matrix);
                                        RectF rectF = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix.mapRect(rectF);
                                        int iRound2 = Math.round(rectF.left);
                                        int iRound3 = Math.round(rectF.top);
                                        c = 1;
                                        int iRound4 = Math.round(rectF.right);
                                        int iRound5 = Math.round(rectF.bottom);
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null && viewGroup.isAttachedToWindow()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            viewGroup2 = null;
                                            i3 = 0;
                                        } else {
                                            if (z2) {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild = viewGroup2.indexOfChild(view5);
                                                viewGroup.getOverlay().add(view5);
                                                i3 = iIndexOfChild;
                                            } else {
                                                i = i6;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                            view7 = imageView;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF.width());
                                        i = i6;
                                        int iRound6 = Math.round(rectF.height());
                                        if (iRound > 0 || iRound6 <= 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                            int iRound7 = Math.round(iRound * fMin);
                                            int iRound8 = Math.round(iRound6 * fMin);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(fMin, fMin);
                                            if (vs2.f13538a) {
                                                Picture picture = new Picture();
                                                Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                                canvasBeginRecording.concat(matrix);
                                                view5.draw(canvasBeginRecording);
                                                picture.endRecording();
                                                bitmapCreateBitmap = us2.m7804a(picture);
                                            } else {
                                                bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                canvas.concat(matrix);
                                                view5.draw(canvas);
                                            }
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i3);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view7 = imageView;
                                    }
                                    i5 = i2;
                                    view3 = view2;
                                } else {
                                    i = i6;
                                    c = 1;
                                    i2 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i5 = i2;
                                view3 = view2;
                            }
                        } else {
                            if (i6 == 4 || view5 == view6) {
                                z = false;
                                view = view6;
                                view6 = null;
                            }
                            if (!z) {
                                i = i6;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i5 = i2;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i = i6;
                                c = 1;
                                i5 = 0;
                                i2 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    animator = null;
                                    i2 = 0;
                                    if (m2264M(m6327s(view4, true), m6325o(view4, true)).f15a) {
                                        boolean z5 = vs2.f13538a;
                                        Matrix matrix2 = new Matrix();
                                        matrix2.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        r03 r03Var2 = l03.f7010a;
                                        r03Var2.mo6883K(view5, matrix2);
                                        r03Var2.mo6884L(viewGroup, matrix2);
                                        RectF rectF2 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix2.mapRect(rectF2);
                                        int iRound9 = Math.round(rectF2.left);
                                        int iRound10 = Math.round(rectF2.top);
                                        c = 1;
                                        int iRound11 = Math.round(rectF2.right);
                                        int iRound12 = Math.round(rectF2.bottom);
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            if (z2) {
                                                i = i6;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            } else {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild2 = viewGroup2.indexOfChild(view5);
                                                viewGroup.getOverlay().add(view5);
                                                i3 = iIndexOfChild2;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                            imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                            view7 = imageView;
                                        } else {
                                            viewGroup2 = null;
                                            i3 = 0;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF2.width());
                                        i = i6;
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i3);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view7 = imageView;
                                    } else {
                                        i = i6;
                                        c = 1;
                                        view2 = view;
                                        id = view4.getId();
                                        if (view4.getParent() == null) {
                                            viewGroup.findViewById(id);
                                        }
                                    }
                                    i5 = i2;
                                    view3 = view2;
                                } else {
                                    i = i6;
                                    c = 1;
                                    i2 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i5 = i2;
                                view3 = view2;
                            }
                        }
                        z = true;
                        view6 = null;
                        view = null;
                        if (!z) {
                            i = i6;
                            c = 1;
                            i2 = 0;
                            view2 = view;
                            animator = null;
                            view7 = view6;
                            i5 = i2;
                            view3 = view2;
                        } else if (view5.getParent() == null) {
                            i = i6;
                            c = 1;
                            i5 = 0;
                            i2 = 0;
                            view3 = view;
                            animator = null;
                            view7 = view5;
                        } else {
                            if (view5.getParent() instanceof View) {
                                view4 = (View) view5.getParent();
                                animator = null;
                                i2 = 0;
                                if (m2264M(m6327s(view4, true), m6325o(view4, true)).f15a) {
                                    boolean z6 = vs2.f13538a;
                                    Matrix matrix3 = new Matrix();
                                    matrix3.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                    r03 r03Var3 = l03.f7010a;
                                    r03Var3.mo6883K(view5, matrix3);
                                    r03Var3.mo6884L(viewGroup, matrix3);
                                    RectF rectF3 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                    matrix3.mapRect(rectF3);
                                    int iRound14 = Math.round(rectF3.left);
                                    int iRound15 = Math.round(rectF3.top);
                                    c = 1;
                                    int iRound16 = Math.round(rectF3.right);
                                    int iRound17 = Math.round(rectF3.bottom);
                                    imageView = new ImageView(view5.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    zIsAttachedToWindow = view5.isAttachedToWindow();
                                    if (viewGroup == null) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (zIsAttachedToWindow) {
                                        if (z2) {
                                            i = i6;
                                            view2 = view;
                                            bitmapCreateBitmap = null;
                                        } else {
                                            viewGroup2 = (ViewGroup) view5.getParent();
                                            int iIndexOfChild3 = viewGroup2.indexOfChild(view5);
                                            viewGroup.getOverlay().add(view5);
                                            i3 = iIndexOfChild3;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                        imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                        view7 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i3 = 0;
                                    }
                                    view2 = view;
                                    iRound = Math.round(rectF3.width());
                                    i = i6;
                                    int iRound18 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view5);
                                        viewGroup2.addView(view5, i3);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view7 = imageView;
                                } else {
                                    i = i6;
                                    c = 1;
                                    view2 = view;
                                    id = view4.getId();
                                    if (view4.getParent() == null) {
                                        viewGroup.findViewById(id);
                                    }
                                }
                                i5 = i2;
                                view3 = view2;
                            } else {
                                i = i6;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                            }
                            view7 = view6;
                            i5 = i2;
                            view3 = view2;
                        }
                    }
                    if (view7 == null) {
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        l03.m4912b(view3, i2);
                        r03 r03Var4 = l03.f7010a;
                        r03Var4.getClass();
                        ObjectAnimator objectAnimatorM2265K = m2265K(view3, m2263L(ws2Var, 1.0f), 0.0f);
                        if (objectAnimatorM2265K == null) {
                            r03Var4.mo7154u(view3, m2263L(ws2Var2, 1.0f));
                        }
                        if (objectAnimatorM2265K == null) {
                            l03.m4912b(view3, visibility);
                            return objectAnimatorM2265K;
                        }
                        y03 y03Var = new y03(view3, i);
                        objectAnimatorM2265K.addListener(y03Var);
                        m6326p().m6315a(y03Var);
                        return objectAnimatorM2265K;
                    }
                    if (i5 == 0) {
                        int[] iArr = (int[]) ws2Var.f14034a.get("android:visibility:screenLocation");
                        int i7 = iArr[i2];
                        int i8 = iArr[c];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i7 - iArr2[i2]) - view7.getLeft());
                        view7.offsetTopAndBottom((i8 - iArr2[c]) - view7.getTop());
                        viewGroup.getOverlay().add(view7);
                    }
                    r03 r03Var5 = l03.f7010a;
                    r03Var5.getClass();
                    ObjectAnimator objectAnimatorM2265K2 = m2265K(view7, m2263L(ws2Var, 1.0f), 0.0f);
                    if (objectAnimatorM2265K2 == null) {
                        r03Var5.mo7154u(view7, m2263L(ws2Var2, 1.0f));
                    }
                    if (i5 == 0) {
                        if (objectAnimatorM2265K2 == null) {
                            viewGroup.getOverlay().remove(view7);
                            return objectAnimatorM2265K2;
                        }
                        view5.setTag(R.id.save_overlay_view, view7);
                        z03 z03Var = new z03(this, viewGroup, view7, view5);
                        objectAnimatorM2265K2.addListener(z03Var);
                        objectAnimatorM2265K2.addPauseListener(z03Var);
                        m6326p().m6315a(z03Var);
                    }
                    return objectAnimatorM2265K2;
                }
            } else if ((i4 & 1) == 1 && ws2Var2 != null) {
                View view8 = ws2Var2.f14035b;
                if (ws2Var == null) {
                    View view9 = (View) view8.getParent();
                }
                l03.f7010a.getClass();
                return m2265K(view8, m2263L(ws2Var, 0.0f), 1.0f);
            }
        }
        return null;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: r */
    public final String[] mo2269r() {
        return f3015I;
    }

    @Override // p000.os2
    /* JADX INFO: renamed from: t */
    public final boolean mo2270t(ws2 ws2Var, ws2 ws2Var2) {
        if (ws2Var == null && ws2Var2 == null) {
            return false;
        }
        if (ws2Var != null && ws2Var2 != null && ws2Var2.f14034a.containsKey("android:visibility:visibility") != ws2Var.f14034a.containsKey("android:visibility:visibility")) {
            return false;
        }
        a13 a13VarM2264M = m2264M(ws2Var, ws2Var2);
        if (a13VarM2264M.f15a) {
            return a13VarM2264M.f17c == 0 || a13VarM2264M.f18d == 0;
        }
        return false;
    }

    public dj0(int i) {
        this();
        this.f3016H = i;
    }
}
