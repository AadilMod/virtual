package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class zu0 {

    /* JADX INFO: renamed from: a */
    public static final Map f15736a;

    static {
        wv1 wv1Var = new wv1("and", k61.f6613e);
        wv1 wv1Var2 = new wv1("or", k61.f6614f);
        wv1 wv1Var3 = new wv1("xor", k61.f6615g);
        wv1 wv1Var4 = new wv1("not", cy0.f2758g);
        wv1 wv1Var5 = new wv1("round", f40.f3765h);
        wv1 wv1Var6 = new wv1("ceil", f40.f3759b);
        wv1 wv1Var7 = new wv1("floor", f40.f3761d);
        wv1 wv1Var8 = new wv1("pow", f40.f3764g);
        wv1 wv1Var9 = new wv1("sqrt", f40.f3766i);
        wv1 wv1Var10 = new wv1("add", f40.f3758a);
        wv1 wv1Var11 = new wv1("subtract", f40.f3767j);
        wv1 wv1Var12 = new wv1("multiply", f40.f3763f);
        wv1 wv1Var13 = new wv1("divide", f40.f3760c);
        wv1 wv1Var14 = new wv1("mod", f40.f3762e);
        wv1 wv1Var15 = new wv1("eq_any", AbstractC0636na.f8302b);
        wv1 wv1Var16 = new wv1("not_eq_any", AbstractC0636na.f8303c);
        wv1 wv1Var17 = new wv1("is_nan", k61.f6619k);
        wv1 wv1Var18 = new wv1("is_not_nan", k61.f6620l);
        wv1 wv1Var19 = new wv1("is_null", k61.f6621m);
        wv1 wv1Var20 = new wv1("is_not_null", k61.f6622n);
        wv1 wv1Var21 = new wv1("char_length", cy0.f2764m);
        wv1 wv1Var22 = new wv1("byte_length", cy0.f2763l);
        wv1 wv1Var23 = new wv1("like", cy0.f2773v);
        wv1 wv1Var24 = new wv1("regex_contains", cy0.f2769r);
        wv1 wv1Var25 = new wv1("regex_find", cy0.f2771t);
        wv1 wv1Var26 = new wv1("regex_find_all", cy0.f2772u);
        wv1 wv1Var27 = new wv1("regex_match", cy0.f2770s);
        wv1 wv1Var28 = new wv1("logical_max", k61.f6617i);
        wv1 wv1Var29 = new wv1("logical_min", k61.f6618j);
        wv1 wv1Var30 = new wv1("reverse", cy0.f2767p);
        wv1 wv1Var31 = new wv1("str_contains", cy0.f2760i);
        wv1 wv1Var32 = new wv1("starts_with", cy0.f2761j);
        wv1 wv1Var33 = new wv1("ends_with", cy0.f2762k);
        wv1 wv1Var34 = new wv1("to_lowercase", cy0.f2765n);
        wv1 wv1Var35 = new wv1("to_uppercase", cy0.f2766o);
        wv1 wv1Var36 = new wv1("trim", cy0.f2768q);
        wv1 wv1Var37 = new wv1("str_concat", cy0.f2759h);
        wv1 wv1Var38 = new wv1("map", xk1.f14467c);
        wv1 wv1Var39 = new wv1("map_get", xk1.f14466b);
        wv1 wv1Var40 = new wv1("is_error", k61.f6611c);
        wv1 wv1Var41 = new wv1("exists", k61.f6612d);
        wv1 wv1Var42 = new wv1("cond", k61.f6616h);
        wv1 wv1Var43 = new wv1("eq", cy0.f2752a);
        wv1 wv1Var44 = new wv1("neq", cy0.f2753b);
        wv1 wv1Var45 = new wv1("gt", cy0.f2754c);
        wv1 wv1Var46 = new wv1("gte", cy0.f2755d);
        wv1 wv1Var47 = new wv1("lt", cy0.f2756e);
        wv1 wv1Var48 = new wv1("lte", cy0.f2757f);
        wv1 wv1Var49 = new wv1("array", AbstractC0636na.f8301a);
        wv1 wv1Var50 = new wv1("array_contains", AbstractC0636na.f8304d);
        wv1 wv1Var51 = new wv1("array_contains_any", AbstractC0636na.f8305e);
        wv1 wv1Var52 = new wv1("array_contains_all", AbstractC0636na.f8306f);
        wv1 wv1Var53 = new wv1("array_get", AbstractC0636na.f8316p);
        wv1 wv1Var54 = new wv1("array_length", AbstractC0636na.f8307g);
        wv1 wv1Var55 = new wv1("array_first", AbstractC0636na.f8308h);
        wv1 wv1Var56 = new wv1("array_last", AbstractC0636na.f8309i);
        wv1 wv1Var57 = new wv1("array_first_n", AbstractC0636na.f8310j);
        wv1 wv1Var58 = new wv1("array_last_n", AbstractC0636na.f8311k);
        wv1 wv1Var59 = new wv1("array_minimum", AbstractC0636na.f8312l);
        wv1 wv1Var60 = new wv1("array_maximum", AbstractC0636na.f8313m);
        wv1 wv1Var61 = new wv1("array_minimum_n", AbstractC0636na.f8314n);
        wv1 wv1Var62 = new wv1("array_maximum_n", AbstractC0636na.f8315o);
        wv1 wv1Var63 = new wv1("array_index_of", AbstractC0636na.f8317q);
        wv1 wv1Var64 = new wv1("array_index_of_all", AbstractC0636na.f8318r);
        wv1 wv1Var65 = new wv1("timestamp_add", k61.f6623o);
        wv1 wv1Var66 = new wv1("timestamp_sub", k61.f6624p);
        wv1 wv1Var67 = new wv1("timestamp_to_unix_micros", k61.f6625q);
        wv1 wv1Var68 = new wv1("timestamp_to_unix_millis", k61.f6626r);
        wv1 wv1Var69 = new wv1("timestamp_to_unix_seconds", k61.f6627s);
        wv1 wv1Var70 = new wv1("unix_micros_to_timestamp", k61.f6628t);
        wv1 wv1Var71 = new wv1("unix_millis_to_timestamp", k61.f6629u);
        wv1 wv1Var72 = new wv1("unix_seconds_to_timestamp", k61.f6630v);
        uw2 uw2Var = uw2.f13023b;
        f15736a = ui1.m7722S(wv1Var, wv1Var2, wv1Var3, wv1Var4, wv1Var5, wv1Var6, wv1Var7, wv1Var8, wv1Var9, wv1Var10, wv1Var11, wv1Var12, wv1Var13, wv1Var14, wv1Var15, wv1Var16, wv1Var17, wv1Var18, wv1Var19, wv1Var20, wv1Var21, wv1Var22, wv1Var23, wv1Var24, wv1Var25, wv1Var26, wv1Var27, wv1Var28, wv1Var29, wv1Var30, wv1Var31, wv1Var32, wv1Var33, wv1Var34, wv1Var35, wv1Var36, wv1Var37, wv1Var38, wv1Var39, wv1Var40, wv1Var41, wv1Var42, wv1Var43, wv1Var44, wv1Var45, wv1Var46, wv1Var47, wv1Var48, wv1Var49, wv1Var50, wv1Var51, wv1Var52, wv1Var53, wv1Var54, wv1Var55, wv1Var56, wv1Var57, wv1Var58, wv1Var59, wv1Var60, wv1Var61, wv1Var62, wv1Var63, wv1Var64, wv1Var65, wv1Var66, wv1Var67, wv1Var68, wv1Var69, wv1Var70, wv1Var71, wv1Var72, new wv1("bit_and", uw2Var), new wv1("bit_or", uw2Var), new wv1("bit_xor", uw2Var), new wv1("bit_not", uw2Var), new wv1("bit_left_shift", uw2Var), new wv1("bit_right_shift", uw2Var), new wv1("is_absent", uw2Var), new wv1("rand", uw2Var), new wv1("map_merge", uw2Var), new wv1("map_remove", uw2Var), new wv1("map_set", uw2Var), new wv1("map_keys", uw2Var), new wv1("map_values", uw2Var), new wv1("map_entries", uw2Var), new wv1("cosine_distance", uw2Var), new wv1("dot_product", uw2Var), new wv1("timestamp_trunc", uw2Var), new wv1("type", uw2Var), new wv1("is_type", uw2Var), new wv1("substring", uw2Var), new wv1("string_repeat", uw2Var), new wv1("string_replace_all", uw2Var), new wv1("string_replace_one", uw2Var), new wv1("string_index_of", uw2Var), new wv1("ltrim", uw2Var), new wv1("rtrim", uw2Var), new wv1("split", uw2Var));
    }
}
