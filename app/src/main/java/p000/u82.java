package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.aadil.virtual.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u82 {

    /* JADX INFO: renamed from: g */
    public static u82 f12698g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap f12700a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f12701b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f12702c;

    /* JADX INFO: renamed from: d */
    public boolean f12703d;

    /* JADX INFO: renamed from: e */
    public C0865t7 f12704e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f12697f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final t82 f12699h = new t82(6);

    /* JADX INFO: renamed from: c */
    public static synchronized u82 m7657c() {
        try {
            if (f12698g == null) {
                f12698g = new u82();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12698g;
    }

    /* JADX INFO: renamed from: f */
    public static synchronized PorterDuffColorFilter m7658f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        t82 t82Var = f12699h;
        t82Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) t82Var.m6754f(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: a */
    public final void m7659a(Context context, int i, ColorStateList colorStateList) {
        if (this.f12700a == null) {
            this.f12700a = new WeakHashMap();
        }
        si2 si2Var = (si2) this.f12700a.get(context);
        if (si2Var == null) {
            si2Var = new si2();
            this.f12700a.put(context, si2Var);
        }
        int i2 = si2Var.f11977c;
        if (i2 != 0 && i <= si2Var.f11975a[i2 - 1]) {
            si2Var.m7293a(i, colorStateList);
            return;
        }
        if (i2 >= si2Var.f11975a.length) {
            int i3 = (i2 + 1) * 4;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            si2Var.f11975a = Arrays.copyOf(si2Var.f11975a, i6);
            si2Var.f11976b = Arrays.copyOf(si2Var.f11976b, i6);
        }
        si2Var.f11975a[i2] = i;
        si2Var.f11976b[i2] = colorStateList;
        si2Var.f11977c = i2 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m7660b(Context context, int i) {
        LayerDrawable layerDrawableM7427m;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        if (this.f12702c == null) {
            this.f12702c = new TypedValue();
        }
        TypedValue typedValue = this.f12702c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            ig1 ig1Var = (ig1) this.f12701b.get(context);
            layerDrawableM7427m = null;
            if (ig1Var != null && (weakReference = (WeakReference) ig1Var.m4089b(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iM7886e = v41.m7886e(ig1Var.f5522b, ig1Var.f5524d, j);
                    if (iM7886e >= 0) {
                        Object[] objArr = ig1Var.f5523c;
                        Object obj = objArr[iM7886e];
                        Object obj2 = mb1.f7699d;
                        if (obj != obj2) {
                            objArr[iM7886e] = obj2;
                            ig1Var.f5521a = true;
                        }
                    }
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.f12704e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableM7427m = new LayerDrawable(new Drawable[]{m7661d(context, R.drawable.abc_cab_background_internal_bg), m7661d(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableM7427m = C0865t7.m7427m(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM7427m = C0865t7.m7427m(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableM7427m = C0865t7.m7427m(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM7427m == null) {
            return layerDrawableM7427m;
        }
        layerDrawableM7427m.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableM7427m.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableM7427m;
                }
                ig1 ig1Var2 = (ig1) this.f12701b.get(context);
                if (ig1Var2 == null) {
                    ig1Var2 = new ig1();
                    this.f12701b.put(context, ig1Var2);
                }
                ig1Var2.m4091d(new WeakReference(constantState2), j);
                return layerDrawableM7427m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m7661d(Context context, int i) {
        return m7662e(context, i, false);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Drawable m7662e(Context context, int i, boolean z) {
        Drawable drawableM7660b;
        try {
            if (!this.f12703d) {
                this.f12703d = true;
                Drawable drawableM7661d = m7661d(context, R.drawable.abc_vector_test);
                if (drawableM7661d == null || (!(drawableM7661d instanceof by2) && !"android.graphics.drawable.VectorDrawable".equals(drawableM7661d.getClass().getName()))) {
                    this.f12703d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM7660b = m7660b(context, i);
            if (drawableM7660b == null) {
                drawableM7660b = context.getDrawable(i);
            }
            if (drawableM7660b != null) {
                drawableM7660b = m7664h(context, i, z, drawableM7660b);
            }
            if (drawableM7660b != null) {
                pc0.m6443a(drawableM7660b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM7660b;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized ColorStateList m7663g(Context context, int i) {
        ColorStateList colorStateList;
        si2 si2Var;
        Object obj;
        WeakHashMap weakHashMap = this.f12700a;
        ColorStateList colorStateListM7432n = null;
        if (weakHashMap == null || (si2Var = (si2) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iM7885d = v41.m7885d(si2Var.f11977c, i, si2Var.f11975a);
            if (iM7885d < 0 || (obj = si2Var.f11976b[iM7885d]) == ay0.f1043d) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            C0865t7 c0865t7 = this.f12704e;
            if (c0865t7 != null) {
                colorStateListM7432n = c0865t7.m7432n(context, i);
            }
            if (colorStateListM7432n != null) {
                m7659a(context, i, colorStateListM7432n);
            }
            colorStateList = colorStateListM7432n;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4 A[RETURN] */
    /* JADX INFO: renamed from: h */
    public final Drawable m7664h(Context context, int i, boolean z, Drawable drawable) {
        int iRound;
        ColorStateList colorStateListM7663g = m7663g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListM7663g != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListM7663g);
            if (this.f12704e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        C0865t7 c0865t7 = this.f12704e;
        int i2 = R.attr.colorControlNormal;
        if (c0865t7 != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iM4194c = iq2.m4194c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0902u7.f12681b;
                C0865t7.m7428u(drawableFindDrawableByLayerId, iM4194c, mode2);
                C0865t7.m7428u(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), iq2.m4194c(context, R.attr.colorControlNormal), mode2);
                C0865t7.m7428u(layerDrawable.findDrawableByLayerId(android.R.id.progress), iq2.m4194c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iM4193b = iq2.m4193b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0902u7.f12681b;
                C0865t7.m7428u(drawableFindDrawableByLayerId2, iM4193b, mode3);
                C0865t7.m7428u(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), iq2.m4194c(context, R.attr.colorControlActivated), mode3);
                C0865t7.m7428u(layerDrawable2.findDrawableByLayerId(android.R.id.progress), iq2.m4194c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        if (c0865t7 != null) {
            PorterDuff.Mode mode4 = C0902u7.f12681b;
            boolean z2 = true;
            if (C0865t7.m7425i((int[]) c0865t7.f12272a, i)) {
                iRound = -1;
            } else {
                if (C0865t7.m7425i((int[]) c0865t7.f12274c, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zM7425i = C0865t7.m7425i((int[]) c0865t7.f12275d, i);
                    i2 = android.R.attr.colorBackground;
                    if (zM7425i) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        z2 = false;
                    }
                }
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                drawableMutate2.setColorFilter(C0902u7.m7647c(iq2.m4194c(context, i2), mode4));
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                    return drawable;
                }
            } else if (z) {
                return null;
            }
        } else if (z) {
            return null;
        }
        return drawable;
    }
}
