package com.sun.tools.javac.javra.dialect;

import com.sun.tools.javac.util.Context;
import com.sun.tools.javac.util.Options;

public final class Javra {

    private static final Context.Key<Javra> javraKey = new Context.Key<>();

    private final Options options;

    private Javra(Context context) {
        this.options = Options.instance(context);
        context.put(javraKey, this);
    }

    public static Javra instance(Context context) {
        Javra instance = context.get(javraKey);
        if (instance == null) {
            instance = new Javra(context);
        }
        return instance;
    }

    public boolean isEnabled() {
        return options.isSet("javra");
    }
}
