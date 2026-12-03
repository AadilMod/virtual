package p000;

import android.content.Context;
import android.content.res.TypedArray;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class vj1 extends C0098c9 {
    @Override // p000.C0098c9, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (r43.m6906q(context.getTheme(), R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, j32.f5979s);
            Context context2 = getContext();
            int[] iArr = {2, 4};
            int iM3804h = -1;
            for (int i2 = 0; i2 < 2 && iM3804h < 0; i2++) {
                iM3804h = ho3.m3804h(context2, typedArrayObtainStyledAttributes, iArr[i2], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iM3804h >= 0) {
                setLineHeight(iM3804h);
            }
        }
    }
}
