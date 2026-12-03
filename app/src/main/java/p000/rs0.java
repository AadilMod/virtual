package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class rs0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final at0 f11662a;

    public rs0(at0 at0Var) {
        this.f11662a = at0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        ht0 ht0VarM701f;
        boolean zEquals = ms0.class.getName().equals(str);
        at0 at0Var = this.f11662a;
        if (zEquals) {
            return new ms0(context, attributeSet, at0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f32.f3754a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = hs0.class.isAssignableFrom(vs0.m8037b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    hs0 hs0VarM672A = resourceId != -1 ? at0Var.m672A(resourceId) : null;
                    if (hs0VarM672A == null && string != null) {
                        hs0VarM672A = at0Var.m673B(string);
                    }
                    if (hs0VarM672A == null && id != -1) {
                        hs0VarM672A = at0Var.m672A(id);
                    }
                    if (hs0VarM672A == null) {
                        vs0 vs0VarM675D = at0Var.m675D();
                        context.getClassLoader();
                        hs0VarM672A = vs0VarM675D.m8039a(attributeValue);
                        hs0VarM672A.f5197t = true;
                        hs0VarM672A.f5157C = resourceId != 0 ? resourceId : id;
                        hs0VarM672A.f5158D = id;
                        hs0VarM672A.f5159E = string;
                        hs0VarM672A.f5198u = true;
                        hs0VarM672A.f5202y = at0Var;
                        js0 js0Var = at0Var.f998t;
                        hs0VarM672A.f5203z = js0Var;
                        ks0 ks0Var = js0Var.f6390n;
                        hs0VarM672A.f5166L = true;
                        if ((js0Var == null ? null : js0Var.f6389m) != null) {
                            hs0VarM672A.f5166L = true;
                        }
                        ht0VarM701f = at0Var.m694a(hs0VarM672A);
                        if (at0.m668F(2)) {
                            hs0VarM672A.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (hs0VarM672A.f5198u) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        hs0VarM672A.f5198u = true;
                        hs0VarM672A.f5202y = at0Var;
                        js0 js0Var2 = at0Var.f998t;
                        hs0VarM672A.f5203z = js0Var2;
                        ks0 ks0Var2 = js0Var2.f6390n;
                        hs0VarM672A.f5166L = true;
                        if ((js0Var2 == null ? null : js0Var2.f6389m) != null) {
                            hs0VarM672A.f5166L = true;
                        }
                        ht0VarM701f = at0Var.m701f(hs0VarM672A);
                        if (at0.m668F(2)) {
                            hs0VarM672A.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    it0 it0Var = jt0.f6404a;
                    jt0.m4584b(new ft0(hs0VarM672A, "Attempting to use <fragment> tag to add fragment " + hs0VarM672A + " to container " + viewGroup));
                    jt0.m4583a(hs0VarM672A).getClass();
                    hs0VarM672A.f5167M = viewGroup;
                    ht0VarM701f.m3875k();
                    ht0VarM701f.m3874j();
                    View view2 = hs0VarM672A.f5168N;
                    if (view2 == null) {
                        C0933v1.m7860g(hl0.m3742g("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (hs0VarM672A.f5168N.getTag() == null) {
                        hs0VarM672A.f5168N.setTag(string);
                    }
                    hs0VarM672A.f5168N.addOnAttachStateChangeListener(new qs0(this, ht0VarM701f));
                    return hs0VarM672A.f5168N;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
