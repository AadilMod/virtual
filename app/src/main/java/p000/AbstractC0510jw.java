package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: jw */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0510jw extends View {

    /* JADX INFO: renamed from: a */
    public int[] f6427a;

    /* JADX INFO: renamed from: b */
    public int f6428b;

    /* JADX INFO: renamed from: c */
    public Context f6429c;

    /* JADX INFO: renamed from: d */
    public C0385gg f6430d;

    /* JADX INFO: renamed from: e */
    public String f6431e;

    /* JADX INFO: renamed from: f */
    public String f6432f;

    /* JADX INFO: renamed from: m */
    public HashMap f6433m;

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX INFO: renamed from: a */
    public final void m4597a(String str) {
        int identifier;
        HashMap map;
        Context context = this.f6429c;
        if (str.length() == 0 || context == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            identifier = 0;
        } else {
            Object obj = (strTrim == null || (map = constraintLayout.f606s) == null || !map.containsKey(strTrim)) ? null : constraintLayout.f606s.get(strTrim);
            if (obj instanceof Integer) {
                identifier = ((Integer) obj).intValue();
            } else {
                identifier = 0;
            }
        }
        if (identifier == 0 && constraintLayout != null) {
            identifier = m4600d(constraintLayout, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = y22.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
        }
        if (identifier != 0) {
            this.f6433m.put(Integer.valueOf(identifier), strTrim);
            m4598b(identifier);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4598b(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.f6428b + 1;
        int[] iArr = this.f6427a;
        if (i2 > iArr.length) {
            this.f6427a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f6427a;
        int i3 = this.f6428b;
        iArr2[i3] = i;
        this.f6428b = i3 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m4599c(String str) {
        if (str.length() == 0 || this.f6429c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof C0584lw) && strTrim.equals(((C0584lw) layoutParams).f7502Y)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m4598b(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m4600d(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f6429c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = constraintLayout.getChildAt(i);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m4601e() {
        if (this.f6430d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof C0584lw) {
            ((C0584lw) layoutParams).f7535p0 = this.f6430d;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f6427a, this.f6428b);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f6431e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f6432f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f6431e = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f6428b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m4597a(str.substring(i));
                return;
            } else {
                m4597a(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f6432f = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f6428b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                m4599c(str.substring(i));
                return;
            } else {
                m4599c(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f6431e = null;
        this.f6428b = 0;
        for (int i : iArr) {
            m4598b(i);
        }
    }

    @Override // android.view.View
    public final void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f6431e == null) {
            m4598b(i);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
