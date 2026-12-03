package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: h9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0415h9 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final View f4872a;

    /* JADX INFO: renamed from: b */
    public final String f4873b;

    /* JADX INFO: renamed from: c */
    public Method f4874c;

    /* JADX INFO: renamed from: d */
    public Context f4875d;

    public ViewOnClickListenerC0415h9(View view, String str) {
        this.f4872a = view;
        this.f4873b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f4874c != null) {
            break;
        }
        View view2 = this.f4872a;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.f4873b;
            if (context == null) {
                int id = view2.getId();
                if (id == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                }
                StringBuilder sbM5073n = li2.m5073n("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbM5073n.append(view2.getClass());
                sbM5073n.append(str);
                throw new IllegalStateException(sbM5073n.toString());
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f4874c = method;
                    this.f4875d = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f4874c.invoke(this.f4875d, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }
}
