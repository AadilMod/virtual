package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: renamed from: e7 */
/* JADX INFO: loaded from: classes.dex */
public final class C0302e7 {

    /* JADX INFO: renamed from: a */
    public ColorStateList f3356a = null;

    /* JADX INFO: renamed from: b */
    public PorterDuff.Mode f3357b = null;

    /* JADX INFO: renamed from: c */
    public boolean f3358c = false;

    /* JADX INFO: renamed from: d */
    public boolean f3359d = false;

    /* JADX INFO: renamed from: e */
    public boolean f3360e;

    /* JADX INFO: renamed from: f */
    public final TextView f3361f;

    public /* synthetic */ C0302e7(TextView textView) {
        this.f3361f = textView;
    }

    /* JADX INFO: renamed from: a */
    public void m2602a() {
        CompoundButton compoundButton = (CompoundButton) this.f3361f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f3358c || this.f3359d) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f3358c) {
                    drawableMutate.setTintList(this.f3356a);
                }
                if (this.f3359d) {
                    drawableMutate.setTintMode(this.f3357b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2603b() {
        C0266d7 c0266d7 = (C0266d7) this.f3361f;
        Drawable checkMarkDrawable = c0266d7.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f3358c || this.f3359d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f3358c) {
                    drawableMutate.setTintList(this.f3356a);
                }
                if (this.f3359d) {
                    drawableMutate.setTintMode(this.f3357b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c0266d7.getDrawableState());
                }
                c0266d7.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2604c(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f3361f;
        Context context = compoundButton.getContext();
        int[] iArr = k32.f6517m;
        s31 s31VarM7171L = s31.m7171L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s31VarM7171L.f11802c;
        fz2.m3212l(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) s31VarM7171L.f11802c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(xk1.m8590h(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(xk1.m8590h(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(xk1.m8590h(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(s31VarM7171L.m7211v(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(pc0.m6445c(typedArray.getInt(3, -1), null));
            }
        } finally {
            s31VarM7171L.m7189Q();
        }
    }
}
