package com.food.ordering.system.order.service.domain.ports.output.ai.order.noteinterpreter;

import com.food.ordering.system.domain.valueobjects.OrderPreferences;

public interface OrderNoteInterpreter {
    OrderPreferences interpret(String orderNotes);
}
