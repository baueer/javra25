package com.sun.tools.javac.javra.lexer;

import com.sun.tools.javac.parser.Tokens.TokenKind;
import com.sun.tools.javac.util.Context;
import com.sun.tools.javac.util.Name;

import java.util.Map;

public final class JavraTokens {

    private static final Context.Key<JavraTokens> javraTokensKey = new Context.Key<>();

    private final Map<String, TokenKind> keywords = Map.of(
            "clasa", TokenKind.CLASS
    );

    private JavraTokens(Context context) {
        context.put(javraTokensKey, this);
    }

    public static JavraTokens instance(Context context) {
        JavraTokens instance = context.get(javraTokensKey);
        if (instance == null) {
            instance = new JavraTokens(context);
        }
        return instance;
    }

    /**
     * Returns the token kind associated with a JAVrA keyword,
     * or IDENTIFIER if no mapping exists.
     */
    public TokenKind lookupKind(Name name) {
        return lookupKind(name.toString());
    }

    public TokenKind lookupKind(String name) {
        return keywords.getOrDefault(name, TokenKind.IDENTIFIER);
    }
}
