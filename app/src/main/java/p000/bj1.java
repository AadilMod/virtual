package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class bj1 extends ArrayAdapter {

    /* JADX INFO: renamed from: a */
    public ColorStateList f1311a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f1312b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MaterialAutoCompleteTextView f1313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(MaterialAutoCompleteTextView materialAutoCompleteTextView, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.f1313c = materialAutoCompleteTextView;
        m1067a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1067a() {
        ColorStateList colorStateList;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f1313c;
        ColorStateList colorStateList2 = materialAutoCompleteTextView.f2174s;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f1312b = colorStateList;
        if (materialAutoCompleteTextView.f2173r != 0 && materialAutoCompleteTextView.f2174s != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{AbstractC0997ws.m8323b(materialAutoCompleteTextView.f2174s.getColorForState(iArr3, 0), materialAutoCompleteTextView.f2173r), AbstractC0997ws.m8323b(materialAutoCompleteTextView.f2174s.getColorForState(iArr2, 0), materialAutoCompleteTextView.f2173r), materialAutoCompleteTextView.f2173r});
        }
        this.f1311a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f1313c;
            Drawable drawable = null;
            if (materialAutoCompleteTextView.getText().toString().contentEquals(textView.getText()) && materialAutoCompleteTextView.f2173r != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(materialAutoCompleteTextView.f2173r);
                if (this.f1312b != null) {
                    colorDrawable.setTintList(this.f1311a);
                    RippleDrawable rippleDrawable = new RippleDrawable(this.f1312b, colorDrawable, null);
                    FocusRingDrawable focusRingDrawableM1599e = FocusRingDrawable.m1599e(getContext(), rippleDrawable, null);
                    if (focusRingDrawableM1599e != null) {
                        focusRingDrawableM1599e.f2124u.f1413x = materialAutoCompleteTextView.f2168m;
                    }
                    drawable = rippleDrawable;
                } else {
                    drawable = colorDrawable;
                }
            }
            textView.setBackground(drawable);
        }
        return view2;
    }
}
