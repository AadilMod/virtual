package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class aj1 extends ug1 {

    /* JADX INFO: renamed from: f */
    public final sj1 f289f;

    /* JADX INFO: renamed from: m */
    public final Rect f290m;

    /* JADX WARN: Illegal instructions before constructor call */
    public aj1(Context context) {
        TypedValue typedValueM6905p = r43.m6905p(context.getTheme(), R.attr.materialAlertDialogTheme);
        int i = typedValueM6905p == null ? 0 : typedValueM6905p.data;
        Context contextM3343J = gf2.m3343J(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        contextM3343J = i != 0 ? new C0622mx(contextM3343J, i) : contextM3343J;
        TypedValue typedValueM6905p2 = r43.m6905p(context.getTheme(), R.attr.materialAlertDialogTheme);
        super(contextM3343J, typedValueM6905p2 == null ? 0 : typedValueM6905p2.data);
        ContextThemeWrapper contextThemeWrapper = ((C0630n4) this.f12786c).f8188a;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        dy0.m2451b(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = j32.f5971k;
        dy0.m2452c(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        int layoutDirection = contextThemeWrapper.getResources().getConfiguration().getLayoutDirection();
        this.f290m = new Rect(layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize2, layoutDirection != 1 ? dimensionPixelSize3 : dimensionPixelSize, dimensionPixelSize4);
        TypedValue typedValueM6907r = r43.m6907r(R.attr.colorSurface, contextThemeWrapper, aj1.class.getCanonicalName());
        int i2 = typedValueM6907r.resourceId;
        int color = i2 != 0 ? contextThemeWrapper.getColor(i2) : typedValueM6907r.data;
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color2 = typedArrayObtainStyledAttributes2.getColor(4, color);
        typedArrayObtainStyledAttributes2.recycle();
        sj1 sj1Var = new sj1(sf2.m7272e(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents).m8534d());
        sj1Var.m7303j(contextThemeWrapper);
        sj1Var.m7307n(ColorStateList.valueOf(color2));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(((C0630n4) this.f12786c).f8188a.getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                sj1Var.setShapeAppearanceModel(sj1Var.f11998b.f11003a.mo6986a(dimension));
            }
        }
        this.f289f = sj1Var;
    }

    @Override // p000.ug1
    /* JADX INFO: renamed from: d */
    public final DialogInterfaceC0787r4 mo232d() {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = super.mo232d();
        Window window = dialogInterfaceC0787r4Mo232d.getWindow();
        View decorView = window.getDecorView();
        sj1 sj1Var = this.f289f;
        if (sj1Var != null) {
            sj1Var.m7306m(decorView.getElevation());
        }
        Rect rect = this.f290m;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) sj1Var, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new z51(dialogInterfaceC0787r4Mo232d, rect));
        return dialogInterfaceC0787r4Mo232d;
    }
}
