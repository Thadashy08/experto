package com.restaurante.experto.rules;

import com.restaurante.experto.model.ClienteRequest;
import java.util.function.Predicate;

public class Rule {
    private Predicate<ClienteRequest> condition;
    private String action;

    public Rule(Predicate<ClienteRequest> condition, String action) {
        this.condition = condition;
        this.action = action;
    }

    public boolean applies(ClienteRequest cliente) {
        return condition.test(cliente);
    }

    public String getAction() {
        return action;
    }
}
